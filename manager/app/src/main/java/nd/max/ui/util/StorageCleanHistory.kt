/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 * Proprietary and confidential — not licensed for use, copying, or distribution
 * without prior written permission from the copyright holder.
 */
/*
 * سجلّ تنظيف التخزين: **ما جرى فعلًا، لا ما طُلب**.
 *
 * الشاشة تعرض «حُرِّر X» من فرق قبل/بعد داخل `StorageCareEngine`؛ وهذا السجلّ يحفظ ذلك
 * الرقم مع زمانه والفئات التي نُفِّذت، فلا يبدأ المستخدم من الصفر في كل فتح. وهو سجلّ
 * **محلّي صغير** (SharedPreferences) لا قاعدة بيانات ولا خدمة خلفية: عشرون جولة تكفي
 * لسؤال «ماذا حدث آخر مرّة؟»، وما زاد يُسقط الأقدم.
 *
 * **والصيغة نصّية صريحة لا JSON:** الحقول أربعة (`atMs|freedBytes|verified|keys`)،
 * والقراءة تتجاهل السطر المشوّه ولا تُخرج استثناءً إلى الواجهة. والاختبار يقيس
 * الترميز والفكّ على JVM بلا أندرويد، فيبقى العقد مقيسًا.
 */
package nd.max.ui.util

import android.content.Context
import android.content.SharedPreferences

/** جولة تنظيف واحدة كما وقعت: الزمان، والمحرَّر المقيس، والفئات، وهل تحقّق الحذف. */
data class StorageCleanRun(
    val atMs: Long,
    val freedBytes: Long,
    val categories: List<StorageCareCategory>,
    val verified: Boolean,
)

object StorageCleanHistoryCodec {

    /** أقصى ما يُحفظ: عشرون جولة. الأقدم يُسقط، فلا ينمو الملفّ بلا حدّ. */
    const val MAX_RUNS = 20

    private const val FIELD_SEPARATOR = "|"
    private const val CATEGORY_SEPARATOR = ","

    fun encode(runs: List<StorageCleanRun>): String = runs
        .take(MAX_RUNS)
        .joinToString("\n") { run ->
            listOf(
                run.atMs.toString(),
                run.freedBytes.coerceAtLeast(0L).toString(),
                if (run.verified) "1" else "0",
                run.categories.joinToString(CATEGORY_SEPARATOR) { it.key },
            ).joinToString(FIELD_SEPARATOR)
        }

    /**
     * فكّ السجلّ. السطر المشوّه يُسقط وحده، لا السجلّ كله — والقراءة لا ترمي.
     *
     * والفئة المجهولة تُسقط من قائمتها (حُذفت في إصدار أحدث)، وإن لم يبقَ منها شيء
     * فالسطر لا يصف جولة قابلة للعرض ويُسقط.
     */
    fun decode(raw: String?): List<StorageCleanRun> {
        if (raw.isNullOrBlank()) return emptyList()
        return raw.lineSequence()
            .mapNotNull { line -> decodeLine(line) }
            .take(MAX_RUNS)
            .toList()
    }

    private fun decodeLine(line: String): StorageCleanRun? {
        val fields = line.split(FIELD_SEPARATOR)
        if (fields.size != 4) return null
        val atMs = fields[0].toLongOrNull()?.takeIf { it > 0L } ?: return null
        val freed = fields[1].toLongOrNull() ?: return null
        val verified = fields[2] == "1"
        val categories = fields[3]
            .split(CATEGORY_SEPARATOR)
            .mapNotNull { key -> StorageCareCategory.entries.firstOrNull { it.key == key } }
            .distinct()
        if (categories.isEmpty()) return null
        return StorageCleanRun(
            atMs = atMs,
            freedBytes = freed.coerceAtLeast(0L),
            categories = categories,
            verified = verified,
        )
    }

    /** يُضيف جولة في المقدّمة ويُسقط ما زاد على [MAX_RUNS]. */
    fun add(runs: List<StorageCleanRun>, run: StorageCleanRun): List<StorageCleanRun> =
        (listOf(run) + runs).take(MAX_RUNS)
}

/**
 * مخزن السجلّ في SharedPreferences — صغير، متزامن، وقراءته لا تحتاج IO.
 *
 * و`apply()` كافٍ هنا: القيمة تصبح مرئية في الذاكرة فورًا، والقراءة التالية تراها.
 */
class StorageCleanHistoryStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun load(): List<StorageCleanRun> =
        StorageCleanHistoryCodec.decode(prefs.getString(KEY_RUNS, null))

    fun record(run: StorageCleanRun) {
        if (run.atMs <= 0L || run.categories.isEmpty()) return
        val next = StorageCleanHistoryCodec.add(load(), run)
        prefs.edit().putString(KEY_RUNS, StorageCleanHistoryCodec.encode(next)).apply()
    }

    fun clear() {
        prefs.edit().remove(KEY_RUNS).apply()
    }

    private companion object {
        const val PREFS = "maxmanager_storage_clean_history"
        const val KEY_RUNS = "runs"
    }
}
