/*
 * Copyright (C) 2026 Nader Magdy. All rights reserved.
 *
 * MaxManager proprietary source. See LICENSE at the repository root: this file is
 * MaxManager-owned and carries no third-party licence obligations.
 */

package nd.max.core.locale

/**
 * واجهة `cmd locale` في أندرويد ١٣+ — **بناء الأوامر وقراءة مخرجها فقط**، بلا تنفيذ.
 *
 * **ولماذا ملفٌ نقيّ:** الأمر يُنفَّذ بامتياز (جذر/Shizuku) عبر [nd.max.core.privilege.PrivilegedShell]،
 * ولا يمكن اختباره على جهاز في هذه البيئة. فما يمكن إثباته بلا جهاز هو **العقد**: أسماء الحزم
 * والوسوم المقبولة، وشكل الأمر، وتفسير المخرج. وهذا الملف هو موضع ذلك العقد، ويُختبر في JVM.
 *
 * **وحارس الحقن جزء من العقد لا زيادة:** اسم الحزمة والوسم يُلصقان في سطر أوامر يمرّ إلى صدفة
 * الجذر. لذلك تُرفض أي حزمة أو وسم لا يطابق صيغة أندرويد الصارمة قبل بناء النصّ — فلا فاصلة
 * منقوطة ولا مسافة ولا `$` تصل إلى الصدفة.
 *
 * **وحدّ التحقق:** نجاح الأمر لا يعني أن التطبيق الهدف أعاد إنشاء واجهته باللغة الجديدة
 * (وقد لا يقرأ `localeConfig` أصلًا). لذلك يقرأ المستدعي `get` بعد `set` ويعرض **ما يقوله النظام**،
 * لا ما توقّعناه.
 */
object PerAppLocaleCommand {

    /** لغة كل تطبيق صارت واجهةً نظامية في أندرويد ١٣ (API 33). */
    const val MIN_API: Int = 33

    /**
     * صيغة اسم حزمة أندرويد: مقاطع مفصولة بنقطة، كل مقطع يبدأ بحرف ويحتوي حروفًا/أرقامًا/شرطة سفلية.
     * ترفض الفراغات و`;` و`|` و`$` والأقواس — أي مادة صدفة.
     */
    private val PACKAGE = Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+$")

    /**
     * وسم BCP-47 المبسّط: لغة من حرفين أو ثلاثة، ثم مقاطع اختيارية من ٢-٨ محارف.
     * يقبل `ar` و`en-US` و`sr-Latn` و`es-419`، ويرفض `en US` و`en_US` و`-ar`.
     */
    private val TAG = Regex("^[A-Za-z]{2,3}(-[A-Za-z0-9]{2,8})*$")

    fun isSupported(sdkInt: Int): Boolean = sdkInt >= MIN_API

    fun validPackage(pkg: String?): Boolean = pkg != null && PACKAGE.matches(pkg)

    fun validTag(tag: String?): Boolean = tag != null && TAG.matches(tag)

    /** `cmd locale get-app-locales <pkg> --user current`، أو `null` إن كانت الحزمة غير صالحة. */
    fun getCommand(pkg: String?): String? =
        if (validPackage(pkg)) "cmd locale get-app-locales $pkg --user current" else null

    /**
     * `cmd locale set-app-locales <pkg> --user current [--locales <tag>]`.
     *
     * **وغياب `--locales` ليس خطأ:** `runSetAppLocales` في AOSP يبدأ بقائمة فارغة، فلا يُغيّرها
     * إلّا وجود الوسيط. فالأمر بلا `--locales` يعيد التطبيق إلى **لغة النظام**، وهذا هو المقصود
     * عند اختيار «لغة النظام» في الواجهة.
     */
    fun setCommand(pkg: String?, tag: String?): String? {
        if (!validPackage(pkg)) return null
        val base = "cmd locale set-app-locales $pkg --user current"
        if (tag.isNullOrBlank()) return base
        if (!validTag(tag)) return null
        return "$base --locales $tag"
    }

    /**
     * يقرأ مخرج `get-app-locales` قراءةً صارمة: `null` تعني **مخرجًا غير مفهوم**، لا «قائمة فارغة».
     *
     * والفرق ليس لفظيًّا: `[]` من AOSP تعني «لغة النظام» وهي نجاح، أمّا نصّ خطأ بلا أقواس
     * فيجب ألّا يُعرض «لغة النظام» كأنّ القراءة نجحت. والمستدعي يميّز الحالتين.
     */
    fun parseLocalesStrict(output: String?): List<String>? {
        if (output.isNullOrBlank()) return null
        val text = output.trim()
        val open = text.lastIndexOf('[')
        val close = text.lastIndexOf(']')
        if (open >= 0 && close > open) {
            return text.substring(open + 1, close)
                .split(',', ' ', '\n', '\r', '\t')
                .mapNotNull { it.trim().trim('"').takeIf(::validTag) }
                .distinct()
        }
        val parts = text.split(',').map { it.trim().trim('"') }
        if (parts.isEmpty() || parts.any { !validTag(it) }) return null
        return parts.distinct()
    }

    /** يقرأ مخرج `get-app-locales`، ويعطي قائمة فارغة عند مخرج غير مفهوم. */
    fun parseLocales(output: String?): List<String> =
        parseLocalesStrict(output).orEmpty()
}
