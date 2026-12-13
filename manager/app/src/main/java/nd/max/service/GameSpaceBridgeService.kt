/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 *
 * MaxManager proprietary source. See LICENSE at the repository root: this file is
 * MaxManager-owned and carries no third-party licence obligations.
 */

package nd.max.service

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import nd.max.core.gamespace.GameSpaceBridgeContract
import nd.max.core.gamespace.PanelControls
import nd.max.core.gamespace.PanelToggles
import nd.max.core.gamespace.SidePanelArmedStore

/**
 * خدمة الجسر العابر للتطبيقات بين **MaxManager (`nd.max`)** وتطبيق **مساحة الألعاب المستقل
 * (`nd.max.gamespace`)**.
 *
 * محميّة في `AndroidManifest.xml` بصلاحية `nd.max.permission.GAMESPACE_BRIDGE` ذات المستوى
 * `signature` — فلا يقدر على الربط بها إلا تطبيق موقَّع بنفس مفتاح التوقيع.
 *
 * تعمل كل الطلبات على خيط عمل مستقل (`HandlerThread`) فلا يُحجب خيط الواجهة ولا خيط Binder.
 */
class GameSpaceBridgeService : Service() {

    private var workerThread: HandlerThread? = null
    private var messenger: Messenger? = null

    override fun onCreate() {
        super.onCreate()
        val thread = HandlerThread("MaxGameSpaceBridge").apply { start() }
        workerThread = thread
        messenger = Messenger(BridgeHandler(thread.looper))
    }

    override fun onBind(intent: Intent?): IBinder? {
        if (intent?.action != GameSpaceBridgeContract.ACTION_BIND_BRIDGE) return null
        return messenger?.binder
    }

    override fun onDestroy() {
        workerThread?.quitSafely()
        workerThread = null
        messenger = null
        super.onDestroy()
    }

    private class BridgeHandler(looper: Looper) : Handler(looper) {
        override fun handleMessage(msg: Message) {
            val replyTo = msg.replyTo ?: return
            val payload = msg.data ?: Bundle.EMPTY
            val response = Bundle().apply {
                putInt(GameSpaceBridgeContract.KEY_PROTOCOL_VERSION, GameSpaceBridgeContract.PROTOCOL_VERSION)
            }
            when (msg.what) {
                GameSpaceBridgeContract.MSG_PING -> {
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, true)
                }

                GameSpaceBridgeContract.MSG_READ_CONTROLS -> {
                    val state = PanelControls.readDirect()
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, true)
                    if (state.profile != null) response.putString(GameSpaceBridgeContract.KEY_PROFILE, state.profile)
                    response.putBoolean(GameSpaceBridgeContract.KEY_AUTO, state.auto)
                    response.putString(GameSpaceBridgeContract.KEY_BYPASS, state.bypass.name)
                }

                GameSpaceBridgeContract.MSG_APPLY_PROFILE -> {
                    val profile = payload.getString(GameSpaceBridgeContract.KEY_PROFILE).orEmpty()
                    val ok = profile.isNotBlank() && PanelControls.applyProfileDirect(profile)
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, ok)
                }

                GameSpaceBridgeContract.MSG_SET_BYPASS -> {
                    val enabled = payload.getBoolean(GameSpaceBridgeContract.KEY_ENABLED, false)
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, PanelControls.setBypassDirect(enabled))
                }

                GameSpaceBridgeContract.MSG_TOUCH_STATE -> {
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, true)
                    response.putBoolean(GameSpaceBridgeContract.KEY_AVAILABLE, PanelToggles.touchAvailableDirect())
                    response.putBoolean(GameSpaceBridgeContract.KEY_ENABLED, PanelToggles.touchOnDirect())
                }

                GameSpaceBridgeContract.MSG_SET_TOUCH -> {
                    val enabled = payload.getBoolean(GameSpaceBridgeContract.KEY_ENABLED, false)
                    PanelToggles.setTouchDirect(enabled)
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, true)
                }

                GameSpaceBridgeContract.MSG_SYNC_ARMED -> {
                    val packages = payload.getStringArrayList(GameSpaceBridgeContract.KEY_PACKAGES).orEmpty().toSet()
                    val outcome = SidePanelArmedStore.syncDirect(packages)
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, outcome.ok)
                    response.putString(GameSpaceBridgeContract.KEY_REASON, outcome.reason)
                    response.putInt(GameSpaceBridgeContract.KEY_PACKAGES, outcome.packages)
                    response.putBoolean(GameSpaceBridgeContract.KEY_WROTE, outcome.wrote)
                }

                else -> {
                    response.putBoolean(GameSpaceBridgeContract.KEY_OK, false)
                }
            }
            val reply = Message.obtain(null, msg.what).apply { data = response }
            runCatching { replyTo.send(reply) }
        }
    }
}
