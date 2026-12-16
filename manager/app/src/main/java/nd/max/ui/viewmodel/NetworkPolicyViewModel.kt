/*
 * Copyright (C) 2026-2027 MaxManager contributors
 *
 * Licensed under the Apache License, Version 2.0.
 */
package nd.max.ui.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import nd.max.ui.util.NetworkPolicyEngine
import nd.max.ui.util.NetworkPolicySnapshot

/**
 * حالة سياسة الشبكة كما قرأها الجهاز، لا كما طلبها المستخدم.
 *
 * وكل عملية كتابة تتبعها [NetworkPolicySnapshot] جديدة؛ فإن رفض الجهاز
 * القيمة يظهر الصف بالقيمة الفعلية ويُعلن الفشل بدل إبقاء الحالة المطلوبة.
 */
@HiltViewModel
class NetworkPolicyViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
) : ViewModel() {

    companion object {
        const val MODE_OFF = "off"
        const val MODE_OPPORTUNISTIC = "opportunistic"
        const val MODE_HOSTNAME = "hostname"

        val providers = NetworkPolicyEngine.providers
        val mtuPresets = NetworkPolicyEngine.mtuPresets
    }

    var privateDnsSupported by mutableStateOf(true); private set
    var privateDnsMode by mutableStateOf(MODE_OFF); private set
    var privateDnsSpecifier by mutableStateOf(""); private set
    var privateDnsBusy by mutableStateOf(false); private set
    var privateDnsFailed by mutableStateOf(false); private set

    var wifiScanAvailable by mutableStateOf(false); private set
    var wifiScanEnabled by mutableStateOf(false); private set
    var wifiScanBusy by mutableStateOf(false); private set
    var wifiScanFailed by mutableStateOf(false); private set

    var wifiScanThrottleAvailable by mutableStateOf(false); private set
    var wifiScanThrottleEnabled by mutableStateOf(true); private set
    var wifiScanThrottleBusy by mutableStateOf(false); private set
    var wifiScanThrottleFailed by mutableStateOf(false); private set

    var mobileDataAlwaysOnAvailable by mutableStateOf(false); private set
    var mobileDataAlwaysOnEnabled by mutableStateOf(false); private set
    var mobileDataAlwaysOnBusy by mutableStateOf(false); private set
    var mobileDataAlwaysOnFailed by mutableStateOf(false); private set

    var wifiEnabled by mutableStateOf<Boolean?>(null); private set
    var wifiRestartBusy by mutableStateOf(false); private set
    var wifiRestartFailed by mutableStateOf(false); private set

    var interfaceName by mutableStateOf<String?>(null); private set
    var mtu by mutableStateOf<Int?>(null); private set
    var mtuBusy by mutableStateOf(false); private set
    var mtuFailed by mutableStateOf(false); private set

    /** قائمة MTU الشائعة؛ الثابت في المحرّك والـcompanion، والنسخة توفّرها للشاشة. */
    val mtuPresets: List<Int> get() = Companion.mtuPresets

    fun loadState() {
        viewModelScope.launch(Dispatchers.IO) {
            privateDnsFailed = false
            wifiScanFailed = false
            wifiScanThrottleFailed = false
            mobileDataAlwaysOnFailed = false
            wifiRestartFailed = false
            mtuFailed = false
            applySnapshot(NetworkPolicyEngine.snapshot(context))
        }
    }

    private fun applySnapshot(snapshot: NetworkPolicySnapshot) {
        privateDnsSupported = snapshot.privateDnsSupported
        privateDnsMode = snapshot.privateDnsMode
        privateDnsSpecifier = snapshot.privateDnsSpecifier
        wifiScanAvailable = snapshot.wifiScanAvailable
        wifiScanEnabled = snapshot.wifiScanEnabled
        wifiScanThrottleAvailable = snapshot.wifiScanThrottleAvailable
        wifiScanThrottleEnabled = snapshot.wifiScanThrottleEnabled
        mobileDataAlwaysOnAvailable = snapshot.mobileDataAlwaysOnAvailable
        mobileDataAlwaysOnEnabled = snapshot.mobileDataAlwaysOnEnabled
        wifiEnabled = snapshot.wifiEnabled
        interfaceName = snapshot.interfaceName
        mtu = snapshot.mtu
    }

    fun setPrivateDns(mode: String, specifier: String = "") {
        if (privateDnsBusy) return
        privateDnsBusy = true
        privateDnsFailed = false
        viewModelScope.launch(Dispatchers.IO) {
            val accepted = NetworkPolicyEngine.setPrivateDns(mode, specifier)
            applySnapshot(NetworkPolicyEngine.snapshot(context))
            privateDnsFailed = !accepted
            privateDnsBusy = false
        }
    }

    fun setWifiScan(enabled: Boolean) {
        if (wifiScanBusy) return
        wifiScanBusy = true
        wifiScanFailed = false
        viewModelScope.launch(Dispatchers.IO) {
            val accepted = NetworkPolicyEngine.setWifiScan(enabled)
            applySnapshot(NetworkPolicyEngine.snapshot(context))
            wifiScanFailed = !accepted
            wifiScanBusy = false
        }
    }

    fun setWifiScanThrottle(enabled: Boolean) {
        if (wifiScanThrottleBusy) return
        wifiScanThrottleBusy = true
        wifiScanThrottleFailed = false
        viewModelScope.launch(Dispatchers.IO) {
            val accepted = NetworkPolicyEngine.setWifiScanThrottle(enabled)
            applySnapshot(NetworkPolicyEngine.snapshot(context))
            wifiScanThrottleFailed = !accepted
            wifiScanThrottleBusy = false
        }
    }

    fun setMobileDataAlwaysOn(enabled: Boolean) {
        if (mobileDataAlwaysOnBusy) return
        mobileDataAlwaysOnBusy = true
        mobileDataAlwaysOnFailed = false
        viewModelScope.launch(Dispatchers.IO) {
            val accepted = NetworkPolicyEngine.setMobileDataAlwaysOn(enabled)
            applySnapshot(NetworkPolicyEngine.snapshot(context))
            mobileDataAlwaysOnFailed = !accepted
            mobileDataAlwaysOnBusy = false
        }
    }

    fun restartWifi() {
        if (wifiRestartBusy) return
        wifiRestartBusy = true
        wifiRestartFailed = false
        viewModelScope.launch(Dispatchers.IO) {
            val restarted = NetworkPolicyEngine.restartWifi(context)
            applySnapshot(NetworkPolicyEngine.snapshot(context))
            wifiRestartFailed = !restarted
            wifiRestartBusy = false
        }
    }

    fun setMtu(value: Int) {
        val iface = interfaceName ?: return
        if (mtuBusy) return
        mtuBusy = true
        mtuFailed = false
        viewModelScope.launch(Dispatchers.IO) {
            val outcome = NetworkPolicyEngine.setMtu(iface, value)
            applySnapshot(NetworkPolicyEngine.snapshot(context))
            mtuFailed = !outcome.executed || outcome.actual != value
            mtuBusy = false
        }
    }
}
