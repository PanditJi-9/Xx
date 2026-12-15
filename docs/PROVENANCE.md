# PROVENANCE — أصل كل ملف ورخصته وما يجب عمله

> **مُولَّد آليًّا — لا يُحرَّر يدويًّا:**
> `python3 tools/license_audit.py --provenance`
> （و`build/license-report.json` هو نفس القياس بصيغة يقرؤها CI）

**الطريقة:** يُصنَّف كل ملف متعقّب في git من **ترويسته الفعلية** (أول 30 سطرًا) لا من اسمه ولا من مجلّده. ومن لا ترويسة له يُصنَّف بعائلة وحدته ويُكتب ذلك صراحةً في عمود الدليل. والأصول وتراخيصها ومراجعها مقيّدة في جدول `SOURCES` داخل الأداة، فكل حكم هنا قابل لإعادة الاشتقاق بأمر واحد.

## الخلاصة

| المقياس | العدد |
| --- | --- |
| ملفات متعقّبة | 6124 |
| ملفات مشتقّة من GPL | **0** |
| منها داخل مسار الإصدار | **0** |
| ملفات مجهولة الترخيص | 0 |
| ملفات مملوكة (MaxManager) | 5513 |
| ملفات برخصة طرف ثالث حُرّة | 611 |
| تبعيات Gradle | 41 |
| صناديق Cargo | 121 |
| ثغرات ABI | 0 |
| تناقضات ترويسة (GPL + Apache-2.0) | 0 |

## بوابة GPL (PHASE 10)

| السؤال | الجواب |
| --- | --- |
| GPL source in MaxManager-owned code | **NO** |
| GPL dependency | **NO** |
| GPL native binary | **NO** |
| GPL code in APK | **NO** |
| GPL-derived source remaining | **NO** |
| GPL declared in body — pending diff review | **NO** |
| Unknown-license component | **NO** |
| Hidden origin under a proprietary header | **NO** |

**وما دام أيٌّ منها `YES` فالتنظيف غير مكتمل** — والأداة تُفشل CI (`--assert`) عند `gpl_code_in_apk = YES` أو `gpl_native_binary = YES` أو `gpl_dependency = YES` أو `hidden_origin_under_proprietary_header = YES` (إشعار رخصة مُمحى بترويسة ملكية).

## الإزالة وإعادة التأليف — سجل التغيير، والحالة النهائية المقيسة

قائمة ما أُزيل وما أُعيد تأليفه — بالأرقام التي قُيست وقت التنفيذ — في `docs/ai/HANDOFF.md` (جولات التنقية)، **وهنا موضع الإثبات**: لا يُسرد تاريخ التنقية في `THIRD_PARTY_NOTICES.md` (وظيفته ذكر ما أضفناه لا ما أزلناه بأمر المالك). ولا يُعاد كتابة الأرقام التاريخية هنا (تُنسخ فتنحرف)؛ وما يُقاس في هذا الملف هو **الحالة الراهنة**: مشتقّ من GPL = 0، وGPL في مسار الإصدار = 0، ومجهول الترخيص = 0.

وحالة «استقلال النصّ» عن أصل GPL **لا تُدَّعى من هذا الجدول**: تُقاس بأداة مستقلة مقابلةً للأصل (`tools/upstream_similarity.py --assert --upstream …`)، ونتيجتها وبقاياها المُعلَنة تُطبع في كل تشغيل.

## أ‌) ملفات مشتقّة من GPL — تُعاد كتابتها أو تُحذف

لا شيء. ✅

## ج) ملفات بلا أصل خارجي مُعلَن

العدد: **4715** ملفًا (موارد، أيقونات، خطوط، بيانات، ومصادر بترويسة ملكية داخلية بلا ذكر أصل خارجي). وتفصيلها الكامل في `build/license-report.json`.

## د) التبعيات الخارجية

### Gradle

| COORDINATE | SCOPE | SHIPPED | LICENSE |
| --- | --- | --- | --- |
| `androidx.activity:activity-compose:1.11.0` | implementation | نعم | Apache-2.0 |
| `androidx.appcompat:appcompat:1.8.0` | implementation | نعم | Apache-2.0 |
| `androidx.compose.animation:animation` | implementation | نعم | Apache-2.0 |
| `androidx.compose.animation:animation-core` | implementation | نعم | Apache-2.0 |
| `androidx.compose.foundation:foundation` | implementation | نعم | Apache-2.0 |
| `androidx.compose.material3:material3:1.4.0` | implementation | نعم | Apache-2.0 |
| `androidx.compose.material:material` | implementation | نعم | Apache-2.0 |
| `androidx.compose.material:material-icons-extended` | implementation | نعم | Apache-2.0 |
| `androidx.compose.ui:ui` | implementation | نعم | Apache-2.0 |
| `androidx.compose.ui:ui-text-google-fonts` | implementation | نعم | Apache-2.0 |
| `androidx.compose.ui:ui-tooling-preview` | implementation | نعم | Apache-2.0 |
| `androidx.compose:compose-bom:2025.10.01` | implementation | نعم | Apache-2.0 |
| `androidx.documentfile:documentfile:1.1.0` | implementation | نعم | Apache-2.0 |
| `androidx.glance:glance-appwidget:1.1.1` | implementation | نعم | Apache-2.0 |
| `androidx.hilt:hilt-navigation-compose:1.2.0` | implementation | نعم | Apache-2.0 |
| `androidx.lifecycle:lifecycle-runtime-compose:2.9.4` | implementation | نعم | Apache-2.0 |
| `androidx.lifecycle:lifecycle-service:2.9.4` | implementation | نعم | Apache-2.0 |
| `androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4` | implementation | نعم | Apache-2.0 |
| `androidx.navigation:navigation-compose:2.9.4` | implementation | نعم | Apache-2.0 |
| `androidx.transition:transition:1.7.1` | implementation | نعم | Apache-2.0 |
| `com.android.tools.build:apksig:9.2.0` | implementation | نعم | Apache-2.0 |
| `com.github.Fox2Code.AndroidANSI:library-ktx:1.2.1` | implementation | نعم | MIT |
| `com.github.Fox2Code.AndroidANSI:library:1.2.1` | implementation | نعم | MIT |
| `com.github.topjohnwu.libsu:core:6.0.0` | implementation | نعم | Apache-2.0 |
| `com.github.topjohnwu.libsu:io:6.0.0` | implementation | نعم | Apache-2.0 |
| `com.github.topjohnwu.libsu:service:6.0.0` | implementation | نعم | Apache-2.0 |
| `com.github.yalantis:ucrop:2.2.11-native` | implementation | نعم | Apache-2.0 |
| `com.google.dagger:hilt-android:2.59.2` | implementation | نعم | Apache-2.0 |
| `com.google.dagger:hilt-compiler:2.59.2` | ksp | نعم | Apache-2.0 |
| `com.materialkolor:material-kolor:5.0.0-alpha07` | implementation | نعم | MIT |
| `dev.chrisbanes.haze:haze-android:2.0.0-alpha02` | implementation | نعم | Apache-2.0 |
| `dev.chrisbanes.haze:haze-blur-materials:2.0.0-alpha02` | implementation | نعم | Apache-2.0 |
| `dev.chrisbanes.haze:haze-blur:2.0.0-alpha02` | implementation | نعم | Apache-2.0 |
| `dev.rikka.shizuku:api:13.1.5` | implementation | نعم | Apache-2.0 |
| `dev.rikka.shizuku:provider:13.1.5` | implementation | نعم | Apache-2.0 |
| `io.coil-kt:coil-compose:2.7.0` | implementation | نعم | Apache-2.0 |
| `io.coil-kt:coil-gif:2.7.0` | implementation | نعم | Apache-2.0 |
| `junit:junit:4.13.2` | testImplementation | لا (اختبار) | EPL-1.0 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0` | implementation | نعم | Apache-2.0 |
| `org.json:json:20260814` | testImplementation | لا (اختبار) | Public-Domain |
| `org.lsposed.hiddenapibypass:hiddenapibypass:6.1` | implementation | نعم | Apache-2.0 |

### Cargo

| CRATE | VERSION | LOCAL | LICENSE |
| --- | --- | --- | --- |
| `android_system_properties` | 0.1.5 | لا | MIT OR Apache-2.0 |
| `autocfg` | 1.5.0 | لا | MIT OR Apache-2.0 |
| `bincode` | 2.0.1 | لا | MIT OR Apache-2.0 |
| `bincode_derive` | 2.0.1 | لا | MIT OR Apache-2.0 |
| `bitflags` | 2.10.0 | لا | MIT OR Apache-2.0 |
| `block-buffer` | 0.10.4 | لا | MIT OR Apache-2.0 |
| `bumpalo` | 3.19.0 | لا | MIT OR Apache-2.0 |
| `bytes` | 1.12.1 | لا | MIT OR Apache-2.0 |
| `cc` | 1.2.43 | لا | MIT OR Apache-2.0 |
| `cesu8` | 1.1.0 | لا | MIT OR Apache-2.0 |
| `cfg-if` | 1.0.4 | لا | MIT OR Apache-2.0 |
| `cfg_aliases` | 0.2.1 | لا | MIT OR Apache-2.0 |
| `chrono` | 0.4.42 | لا | MIT OR Apache-2.0 |
| `combine` | 4.6.8 | لا | MIT OR Apache-2.0 |
| `constant_time_eq` | 0.6.1 | لا | MIT OR Apache-2.0 |
| `core-foundation-sys` | 0.8.7 | لا | MIT OR Apache-2.0 |
| `cpufeatures` | 0.2.17 | لا | MIT OR Apache-2.0 |
| `crc32fast` | 1.5.2 | لا | MIT OR Apache-2.0 |
| `crypto-common` | 0.1.7 | لا | MIT OR Apache-2.0 |
| `digest` | 0.10.7 | لا | MIT OR Apache-2.0 |
| `equivalent` | 1.0.2 | لا | MIT OR Apache-2.0 |
| `find-msvc-tools` | 0.1.4 | لا | MIT OR Apache-2.0 |
| `flate2` | 1.1.10 | لا | MIT OR Apache-2.0 |
| `futures-core` | 0.3.31 | لا | MIT OR Apache-2.0 |
| `generic-array` | 0.14.7 | لا | MIT OR Apache-2.0 |
| `getrandom` | 0.4.3 | لا | MIT OR Apache-2.0 |
| `glob` | 0.3.3 | لا | MIT OR Apache-2.0 |
| `hashbrown` | 0.17.1 | لا | MIT OR Apache-2.0 |
| `iana-time-zone` | 0.1.64 | لا | MIT OR Apache-2.0 |
| `iana-time-zone-haiku` | 0.1.2 | لا | MIT OR Apache-2.0 |
| `indexmap` | 2.14.2 | لا | MIT OR Apache-2.0 |
| `inotify` | 0.11.0 | لا | MIT OR Apache-2.0 |
| `inotify-sys` | 0.1.5 | لا | MIT OR Apache-2.0 |
| `itoa` | 1.0.15 | لا | MIT OR Apache-2.0 |
| `jni` | 0.21.1 | لا | MIT OR Apache-2.0 |
| `jni-sys` | 0.4.1 | لا | MIT OR Apache-2.0 |
| `jni-sys-macros` | 0.4.1 | لا | MIT OR Apache-2.0 |
| `js-sys` | 0.3.82 | لا | MIT OR Apache-2.0 |
| `lazy_static` | 1.5.0 | لا | MIT OR Apache-2.0 |
| `libc` | 0.2.177 | لا | MIT OR Apache-2.0 |
| `log` | 0.4.28 | لا | MIT OR Apache-2.0 |
| `matrixmultiply` | 0.3.11 | لا | MIT OR Apache-2.0 |
| `maxmanager-profilesettings` | 1.0.0 | نعم | Apache-2.0 |
| `maxmanager-utilityconf` | 1.0.0 | نعم | Apache-2.0 |
| `maxmanager_native` | 0.1.0 | نعم | Apache-2.0 |
| `memchr` | 2.7.6 | لا | MIT OR Apache-2.0 |
| `mio` | 1.1.0 | لا | MIT OR Apache-2.0 |
| `ndarray` | 0.15.6 | لا | MIT OR Apache-2.0 |
| `nix` | 0.30.1 | لا | MIT OR Apache-2.0 |
| `ntapi` | 0.4.1 | لا | MIT OR Apache-2.0 |
| `num-complex` | 0.4.6 | لا | MIT OR Apache-2.0 |
| `num-integer` | 0.1.47 | لا | MIT OR Apache-2.0 |
| `num-traits` | 0.2.19 | لا | MIT OR Apache-2.0 |
| `objc2-core-foundation` | 0.3.2 | لا | MIT OR Apache-2.0 |
| `objc2-io-kit` | 0.3.2 | لا | MIT OR Apache-2.0 |
| `once_cell` | 1.21.3 | لا | MIT OR Apache-2.0 |
| `pin-project-lite` | 0.2.16 | لا | MIT OR Apache-2.0 |
| `proc-macro2` | 1.0.103 | لا | MIT OR Apache-2.0 |
| `quote` | 1.0.41 | لا | MIT OR Apache-2.0 |
| `r-efi` | 6.0.0 | لا | MIT OR Apache-2.0 |
| `rawpointer` | 0.2.1 | لا | MIT OR Apache-2.0 |
| `rianixia-thermalcore` | 2.0.0 | نعم | Apache-2.0 |
| `rustversion` | 1.0.22 | لا | MIT OR Apache-2.0 |
| `ryu` | 1.0.20 | لا | MIT OR Apache-2.0 |
| `same-file` | 1.0.6 | لا | MIT OR Apache-2.0 |
| `serde` | 1.0.228 | لا | MIT OR Apache-2.0 |
| `serde_core` | 1.0.228 | لا | MIT OR Apache-2.0 |
| `serde_derive` | 1.0.228 | لا | MIT OR Apache-2.0 |
| `serde_json` | 1.0.145 | لا | MIT OR Apache-2.0 |
| `sha2` | 0.10.9 | لا | MIT OR Apache-2.0 |
| `shlex` | 1.3.0 | لا | MIT OR Apache-2.0 |
| `signal-hook` | 0.3.18 | لا | MIT OR Apache-2.0 |
| `signal-hook-registry` | 1.4.6 | لا | MIT OR Apache-2.0 |
| `socket2` | 0.6.1 | لا | MIT OR Apache-2.0 |
| `syn` | 2.0.108 | لا | MIT OR Apache-2.0 |
| `sysinfo` | 0.37.2 | لا | MIT OR Apache-2.0 |
| `thiserror` | 1.0.69 | لا | MIT OR Apache-2.0 |
| `thiserror-impl` | 1.0.69 | لا | MIT OR Apache-2.0 |
| `tokio` | 1.48.0 | لا | MIT OR Apache-2.0 |
| `typed-path` | 0.13.0 | لا | MIT OR Apache-2.0 |
| `typenum` | 1.20.1 | لا | MIT OR Apache-2.0 |
| `unicode-ident` | 1.0.22 | لا | MIT OR Apache-2.0 |
| `unty` | 0.0.4 | لا | MIT OR Apache-2.0 |
| `version_check` | 0.9.5 | لا | MIT OR Apache-2.0 |
| `virtue` | 0.0.18 | لا | MIT OR Apache-2.0 |
| `walkdir` | 2.5.0 | لا | MIT OR Apache-2.0 |
| `wasi` | 0.11.1+wasi-snapshot-preview1 | لا | MIT OR Apache-2.0 |
| `wasm-bindgen` | 0.2.105 | لا | MIT OR Apache-2.0 |
| `wasm-bindgen-macro` | 0.2.105 | لا | MIT OR Apache-2.0 |
| `wasm-bindgen-macro-support` | 0.2.105 | لا | MIT OR Apache-2.0 |
| `wasm-bindgen-shared` | 0.2.105 | لا | MIT OR Apache-2.0 |
| `winapi` | 0.3.9 | لا | MIT OR Apache-2.0 |
| `winapi-i686-pc-windows-gnu` | 0.4.0 | لا | MIT OR Apache-2.0 |
| `winapi-util` | 0.1.11 | لا | MIT OR Apache-2.0 |
| `winapi-x86_64-pc-windows-gnu` | 0.4.0 | لا | MIT OR Apache-2.0 |
| `windows` | 0.61.3 | لا | MIT OR Apache-2.0 |
| `windows-collections` | 0.2.0 | لا | MIT OR Apache-2.0 |
| `windows-core` | 0.62.2 | لا | MIT OR Apache-2.0 |
| `windows-future` | 0.2.1 | لا | MIT OR Apache-2.0 |
| `windows-implement` | 0.60.2 | لا | MIT OR Apache-2.0 |
| `windows-interface` | 0.59.3 | لا | MIT OR Apache-2.0 |
| `windows-link` | 0.2.1 | لا | MIT OR Apache-2.0 |
| `windows-numerics` | 0.2.0 | لا | MIT OR Apache-2.0 |
| `windows-result` | 0.4.1 | لا | MIT OR Apache-2.0 |
| `windows-strings` | 0.5.1 | لا | MIT OR Apache-2.0 |
| `windows-sys` | 0.61.2 | لا | MIT OR Apache-2.0 |
| `windows-targets` | 0.53.5 | لا | MIT OR Apache-2.0 |
| `windows-threading` | 0.1.0 | لا | MIT OR Apache-2.0 |
| `windows_aarch64_gnullvm` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_aarch64_msvc` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_i686_gnu` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_i686_gnullvm` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_i686_msvc` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_x86_64_gnu` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_x86_64_gnullvm` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `windows_x86_64_msvc` | 0.53.1 | لا | MIT OR Apache-2.0 |
| `zeroize` | 1.9.2 | لا | MIT OR Apache-2.0 |
| `zeroize_derive` | 1.5.0 | لا | MIT OR Apache-2.0 |
| `zip` | 9.8.1 | لا | MIT OR Apache-2.0 |
| `zlib-rs` | 0.6.8 | لا | Zlib |
| `zmij` | 1.0.23 | لا | MIT OR Apache-2.0 |

## هـ) الثنائيات ومعمارياتها

| FILE | ARCH | ORIGIN | LICENSE | ACTION |
| --- | --- | --- | --- | --- |
| `manager/gradle/wrapper/gradle-wrapper.jar` | — | MaxManager app | Proprietary (All rights reserved) | **ATTRIBUTE** |
| `redlab/gradle/wrapper/gradle-wrapper.jar` | — | MaxManager (repository default) | Proprietary (All rights reserved) | **ATTRIBUTE** |

## و) حدود هذا التدقيق

* الحكم مبنيّ على **ما هو مُعلَن في الترويسة**، لا على تشابه دلالي يُقاس بالـdiff. فملف بلا ترويسة قد يكون مُشتقًّا وهو غير معروف — وهذا احتمال يُدار بالمراجعة البشرية لا يُدَّعى نفيه. ولذلك تُفصل حالة `GPL_REFERENCED` عن `GPL_DERIVED`: الأولى **دعوى استقلال** لم تُختبر بعد، والثانية **إقرار بأصل**.
* الاسم في الترويسة يُحتسب أصلًا **فقط** إذا جاء في سطر يحمل سياق نسبة (مأخوذ · مبني على · حقوق · رخصة). بلا هذا الشرط كانت ثوابت مسارات مثل `/data/data/com.termux/files/usr/bin` تُصنّف ملفاتها «مشتقّة من Termux» — وهي إيجابية كاذبة أُزيلت بقياس لا بتقدير.
* `docs/` و`tools/` تُصنَّفان بعائلة وحدتهما ولا يُستنتج أصلهما من أسماء مشاريع تُذكر فيهما وصفًا؛ فلا يظهر نثر الأدوات «مشتقًّا» من كل من يُسمّى فيه.
* ما لا أصل خارجي له ولا عائلة وحدة معروفة يُصنَّف **افتراضًا مُعلَنًا**: رخصة المستودع، بحالة `REPO_DEFAULT`. وهذا افتراض عن نطاق المشروع لا قياس — يُكتب كما هو ولا يُقدَّم كإثبات.
* وبيانات المستودع (`devices.db` · `socs.json` · `maxmanagerApplist.json`) **لا** تدخل في ذلك الافتراض العام، ولا تبقى `Unknown`: تُقرأ من جدول `DECLARED_DATA_ASSETS` بدليل مكتوب بجانب كل سطر (حالة `DATA_ASSET_DECLARED`) — والقياس الذي أعلنها: لا نظير لها في أي أصل خارجي مُدقَّق (ZKM ٤٤٣ ملفًا · vtools · أشجار raw)، وأُضيفت في الالتزام الأول `581fe5d`. وحدّه معلَن: هذا ينفي ما فُحص لا كل شيء في العالم.
* لا تصل الأداة إلى الشبكة: التراخيص من جدول مُنتقى بسند، وما ليس فيه يُكتب `Unknown`.
* جدول `DEP_LICENSES` يغطّي التبعيات المستعملة اليوم؛ وإضافة تبعية جديدة بدون سطر له تظهر `Unknown` لا `Apache-2.0`.

## ز) جدول الملفات المصدرية الكامل

| FILE | ORIGIN | LICENSE | STATUS | ACTION |
| --- | --- | --- | --- | --- |
| `.github/scripts/build_developer_bundle.sh` | MaxManager CI | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `.github/scripts/changelog.sh` | MaxManager CI | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `.github/scripts/compile_zip.sh` | MaxManager CI | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `.github/scripts/generatesha256.sh` | MaxManager CI | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `.github/scripts/module_payload.sh` | MaxManager CI | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.github/scripts/re_apk_analyze.sh` | MaxManager CI | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.github/scripts/telebot.sh` | MaxManager CI | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `.github/scripts/verify.sh` | MaxManager CI | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `.opencode/skills/brand/scripts/tests/test_sync_brand_to_tokens.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/fetch-background.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/generate-slide.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/html-token-validator.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/search-slides.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/slide-token-validator.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/slide_search_core.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design-system/scripts/tests/test_validate_tokens.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/cip/core.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/cip/generate.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/cip/render-html.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/cip/search.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/icon/generate.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/logo/core.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/logo/generate.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/design/scripts/logo/search.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-styling/scripts/shadcn_add.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-styling/scripts/tailwind_config_gen.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-styling/scripts/tests/test_shadcn_add.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-styling/scripts/tests/test_tailwind_config_gen.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/core.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/design_system.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/reasoning_contract.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/search.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_core.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_core_data_quality.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_native_desktop_stack_freshness.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_style_taxonomy.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_text_layout_resilience.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/tests/test_web_stack_freshness.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `.opencode/skills/ui-ux-pro-max/scripts/validate_data.py` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `android/aosp/Android.bp` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/aosp/BoardConfig.mk` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/aosp/maxmanager.rc` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/aosp/product-inclusion.mk` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/aosp/sepolicy/make_sepolicy.py` | MaxManager platform integration | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `android/aosp/sepolicy/maxmanager.te` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/aosp/sepolicy/maxmanager_app.te` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/aosp/sepolicy/maxmanager_permissive.te` | MaxManager platform integration | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `android/kernelsu/action.sh` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/kernelsu/customize.sh` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/kernelsu/service.sh` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `android/kernelsu/uninstall.sh` | MaxManager platform integration | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `app/build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/Api.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/Config.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/CustomizeTab.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/DataTab.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/Draft.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/KeysTab.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/MainActivity.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/PublishTab.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/Validators.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/Widgets.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/data/CloudProfileRepository.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/data/SessionBenchmarkStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/domain/AutomationEngine.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/ui/MicroHudEngine.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/main/java/com/maxmanager/control/ui/UxHaptics.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `app/src/test/java/com/maxmanager/control/MaxLegendaryUnitTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `app/src/test/java/com/maxmanager/control/ValidatorsTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/Android.mk` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/Application.mk` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/Main.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/include/AtlasDiscovery.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/CgroupFreezer.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/ForegroundObserver.h` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/include/InputBoost.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/IpcServer.h` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/include/KernelProcEvents.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/MaxLegendary.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/MaxManager.h` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/include/MemoryGuard.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/NetworkQoS.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/SepolicyGen.h` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/include/ShaderPrewarm.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/SpoofTemplates.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/StealthIpc.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/SysfsDirect.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/include/ThreadAffinity.h` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/AppLoader/AppLoader.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/AppLoader/StatusMonitor.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/AppLoader/VisibleApps.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/BinaryCLI/BinaryCLI.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/BinaryCLI/BypassCompatibility.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/BinaryCLI/CLIUtility.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/BypassCharge/ChargingNodes.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/BypassCharge/ChargingUtility.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/ConfigHandler/RefreshRateHandler.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/ConfigHandler/RenderingHandler.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/ConfigHandler/ResolutionChanger.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/ConfigHandler/SpoofTemplates.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/ConfigHandler/StateHandler.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/FileUtility/FileHandler.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/FileUtility/LockFile.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/GamePreload/GamePreload.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/GamePreload/MemoryGuard.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/GamePreload/ShaderPrewarm.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/InotifyHandler/InotifyWatcher.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/Ipc/IpcServer.c` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/src/Ipc/SepolicyGen.c` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/src/Ipc/StealthIpc.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/MaxManagerUtility/AppPriority.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/MaxManagerUtility/DaemonUtility.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/MaxManagerUtility/InputBoost.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/MaxManagerUtility/MaxLegendary.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/MaxManagerUtility/ModuleIntegrity.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/MaxManagerUtility/ThreadAffinity.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/PidTracker/KernelProcEvents.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/PidTracker/PidTracker.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/ShellUtility/ExecuteCommand.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/ShellUtility/ExecuteDirect.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/ShellUtility/SysfsDirect.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/ShellUtility/SystemvUtility.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/Standalone/ForegroundObserver.c` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/src/StartupInit/ConfigLoader.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/StartupInit/DaemonContext.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/StartupInit/DaemonStartup.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/StartupInit/PropValidator.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/System/AtlasDiscovery.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/System/CgroupFreezer.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/System/NetworkQoS.c` | Encore Daemon (via AZenith) | Apache-2.0 | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `archdaemon/jni/src/System/System.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/SystemLogger/SystemLogger.c` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `archdaemon/jni/src/SystemProfile/MaxAiMode.c` | Encore Daemon (via AZenith) | Apache-2.0 | NO_HEADER | KEEP |
| `archdaemon/jni/src/SystemProfile/PerAppKernel.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/SystemProfile/PerAppThermal.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/SystemProfile/ProfileUtility.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/jni/src/SystemProfile/SystemProfiles.c` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `archdaemon/tests/app_loader.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/broadcast.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/cli_profile.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/file_protocols.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/host/fopen_router.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/host/host.h` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/host/props.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/host/shim/host_prelude.h` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/host/shim/sys/system_properties.h` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/host/stubs.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `archdaemon/tests/parity_test.c` | MaxManager (host parity tests) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/chipsets/exynos.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/chipsets/mediatek.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/chipsets/mod.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/chipsets/snapdragon.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/chipsets/tensor.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/chipsets/unisoc.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/main.rs` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `binprofiles/src/plan.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/profiles/mod.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binprofiles/src/prop_read.rs` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `binprofiles/src/props.rs` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `binprofiles/src/utils/mod.rs` | MaxManager binprofiles | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binutils/src/main.rs` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `binutils/src/utils/logger.rs` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `binutils/src/utils/mod.rs` | MaxManager binutils | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `binutils/src/utils/plan.rs` | MaxManager binutils | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `mainfiles/action.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/customize.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/post-fs-data.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/preferenced-tweaks.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/props.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/service.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/uninstall.sh` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `mainfiles/verify.sh` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/build.gradle.kts` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/proguard-rules.pro` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/debug/java/nd/max/ui/component/StudioPreviews.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/aidl/nd/max/core/ipc/IRootNodeService.aidl` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/aidl/nd/max/core/privilege/IShizukuShell.aidl` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/assets-internal/scripts/diagnostics.sh` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/AppMonitor.kt` | Encore Tweaks | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/AppMonitorLogger.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/GameLobbyEntryActivity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/MainActivity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/MaxManagerApplication.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/MaxManagerPaths.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/MaxManagerProps.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/PerAppRefreshRateController.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/RefreshRate.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/TileService/BatteryHistoryTileService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/TileService/BypassChgTileService.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/TileService/FpsOverlayTileService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/TileService/FreezeManagerTileService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/TileService/GameLobbyTileService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/TileService/NightLightTileService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/TileService/ProfileTileService.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/TileService/StatusBarTileService.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/TileService/SunlightTileService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/XiaomiVendorFeatures.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/access/CommunityStats.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/access/FeatureAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/access/PromoState.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/access/PromoWindow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/access/RemoteAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasAvailability.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasBackendProvider.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasCapabilityMap.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasCapabilityState.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasCommunityBank.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasControlIntent.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasDeviceIdentity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasDeviceProfile.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasDiscovery.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasEvidenceStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFailureLedger.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFileReadTransport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFileStoreIo.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFixture.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFixtureRecorder.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFixtureStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasFreshness.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasModels.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasPlatformProvider.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasProbeSchedule.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasQuietHealing.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasQuirk.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasRecordingTransport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasRepository.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasResolver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasRoutePlanner.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasSafetyPolicy.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/AtlasSessionCoordinator.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/atlas/MaxAtlas.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioApplyVerification.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioBackendLadder.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioBackendMeasurement.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioCapabilities.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioCapabilityProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioClarityMapping.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioDeviceCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioDynamicsModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioDynamicsParam.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEffectBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEffectKind.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEffectLibraryStaging.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEffectProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEffectSession.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEffectsXml.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEngineCapability.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioEqModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioInventory.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioKnobVerdict.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioLatencyModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioLatencyProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioMixerBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioMixerModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioPresetController.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioProfileStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioProfileV2.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioRoutingBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSessionTracker.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSoundPreset.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSpectrumCapture.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSpectrumModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioStreamBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioStreamCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioStreamVerdict.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioStrengthModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSystemEffectBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSystemEffectsModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSystemModuleModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AudioSystemVerdict.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/AutoEqProfile.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/core/audio/DolbyDapProtocol.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/core/audio/MaxFxControlBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/MaxFxModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/VendorAudioAdapter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/VendorAudioBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/VendorAudioDiscovery.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/audio/VendorAudioModel.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/core/audio/VendorEffectSession.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/backup/ConfigDiff.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/battery/BatteryDrain.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/battery/BatteryHistoryStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/battery/BatteryUidPower.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/battery/ChargeCurve.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/daemon/CompanionPollPolicy.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/daemon/DaemonControl.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/daemon/DaemonIpc.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/daemon/DaemonSupervisor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/daemon/ModuleWatchman.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/daemon/RomRuntime.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/di/AppModule.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/di/DataModule.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/AtlasDoctor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/AtlasReportExporter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/AtlasSupportReport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/DeviceBlueprint.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/diagnostics/DeviceFactsReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/DiagnosticCenter.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/diagnostics/HardwareRouteHealth.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/LogCodeGlossary.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/LogDiagnosticReport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/LogEventLine.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/LogHeader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/diagnostics/LogSettingsDigest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/display/DisplayFeatureNodes.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/display/NightLightSchedule.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/display/NightLightWindow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/display/PanelColorTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/emuhub/LaunchExecutor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/emuhub/LaunchRecipe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/emuhub/RomIndexStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/emuhub/RomLibrary.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/emuhub/RomLibraryAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/emuhub/RomSystems.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/BypassVerdict.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/CareerLedger.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/ClipAlbum.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/ClipTrim.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/ClipTrimmer.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/CockpitModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/Crosshair.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/CubeLayout.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/DisplayVeil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/DndControl.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/FloatingGuestStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameCapabilities.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameForeground.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameForegroundSources.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameLibrary.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameLibraryAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameLobbyMeta.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameMemo.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GamePanelEnrollment.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameProfileDocument.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameProfilePersistence.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameProfileRepository.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameSessionPanel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameSpaceHostBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameSpaceRepository.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameSpaceShortcut.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GameThermalProfiles.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/GpuLiveRead.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/InAppProfile.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/InAppProfileApplier.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/InAppRun.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbyDeckMath.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbyEntranceTimeline.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbyInsights.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbyModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbyPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbyPrefsModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/LobbySoundPolicy.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelClockMath.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelClocks.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelControls.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelDevice.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelFloating.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelHandleMath.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelHandleSettings.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelOverlayGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelResolution.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelShelf.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PanelToggles.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PerAppSessionRules.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PlaySessionLedger.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PlaySessionStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/PortraitLayout.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/SidePanelArmed.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/gamespace/SidePanelArmedStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AdaptiveProfileEngine.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasAdapters.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasAdaptiveExecutor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasDiscoveredControl.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasGpuAdapters.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasMemoryUfsAdapters.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasPrivilegedReadTransport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasRouteMemory.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasRouteMemoryFactory.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/AtlasTouchAdapter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/CatalogControlIndex.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/ChargingHardwareBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ContextData.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ControlOwnership.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/CpuHardwareBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/CpuStateDistribution.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/DeviceStateCollector.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/DeviceWriteRecording.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/DriftGuard.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/GovernorTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuCeilingPolicy.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuDiscoverySnapshot.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuFrequencyWindow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuHardwareBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuLockAnchor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuPinCeiling.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/GpuTweakPersistence.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HapticTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareCapability.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareCapabilityResolver.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareControlArbiter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareControlKey.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareDataSource.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareDeviceOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareOverlayStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareRepairExecutor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareRepairModels.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareRuntime.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HardwareVerification.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HealthLedger.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/HealthModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ManualControlLocks.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/MemoryPressureReader.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/MemoryUfsHardwareBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/MemoryUfsTuningStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/MtkGpuFixedIndex.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/MtkGpuOppTable.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/NodeCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/NodeCatalogReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/NodeTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PerAppConfigFingerprint.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PerAppControlRegistry.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PerAppFrequencyController.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PerAppHardwareStatus.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PerAppRecoveryStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PlatformCeilingAuthority.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PlatformDefaultsReset.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/PredictiveSafety.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ProfileApplier.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/ReadOnlyProbeAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/RecipeBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/RecipeCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/RecipePlan.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/RecipeRun.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/RootFileAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/RouteEvidenceFacts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/SharedControlStorage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/SharedHardwareOwnershipStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/StorageTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ThermalCeilingRouter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ThermalCurve.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ThermalGuard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/TouchControlBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/TouchControllerIdentity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/TouchInputProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/TouchRateChannels.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/TouchRateProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/VerifiedControl.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/WriteReceipt.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/hardware/WriteVerification.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hardware/ZramHardwareBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/hidden/HiddenSettingsCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/A11yGestureInjector.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/FingerProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/GameExtras.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/GyroAim.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/GyroAimController.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/MacroRunner.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/ShoulderPad.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/TouchInjection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/input/TouchInjector.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/ipc/RootNodeChannel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/ipc/RootNodeService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ArchiveBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ArchivePacket.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ContextBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/PredictorBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ProbeBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ProbePacket.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/PropBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ScanBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/jni/ScanPacket.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/lab/LabRecord.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/lab/LabResultStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/DeviceIdentity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/DeviceProof.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/LicenseCertificate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/LicenseCiphers.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/LicenseClient.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/LicenseKey.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/LicenseState.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/license/LicenseStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/locale/PerAppLocaleCommand.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ActiveObjectiveNotice.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ClampVerdict.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/CoalescingCycleRunner.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ControlOutcomeModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ControlPlane.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ControlRegistry.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/CpuCeilingKnobs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/CredibilityStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/DynamicIntentLearner.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/InterventionGuard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiBehavior.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiBehaviorTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiCadence.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiDutyCycle.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiEngine.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiEpisode.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiInsights.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiJournal.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiJournalCodec.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiLookahead.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiMode.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiModels.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiThermalBudget.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MaxAiThermalCurve.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MemoryStall.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/MinimalPlanner.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/Objective.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ResponseModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/SafetyEngine.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/SafetyGovernor.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/ThermalCapDistribution.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/maxai/TrustModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/module/ModuleBootstrap.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/net/LinkProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/net/NetworkUsageReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/net/WifiChannel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/persist/BootLoopGuard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/persist/PersistRestorer.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/persist/PersistSnapshot.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/persist/PersistStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/AppStatusProtocol.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/ChipsetIdentity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/ChipsetMatcher.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/EventLog.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/ForegroundAppResolver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/FpsMonitorUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/FrameStats.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/FrameWindow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/GameSessionInsight.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/GameSessionStore.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/GameWatch.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/HardwareUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/HudChart.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/HudDeepReaders.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/HudSession.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/LmkTuning.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/PackageFeatures.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/ProcessFeed.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/ProcessReadGuard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/ProcessWatch.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/PropertyUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/SensorCadence.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/SensorInventory.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/SensorMonitorUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/SessionThreadLoad.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/SettingsAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/StatusBarIcons.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/ThermalHeadroom.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/ThermalStatus.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/platform/ThermalUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/platform/VmTuning.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/policy/DangerConsent.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/privilege/AccessPreferences.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/privilege/ExecutionMode.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/privilege/ExecutionModeStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/privilege/PlatformCommandRules.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/PlatformShell.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/PrivilegeLevel.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/PrivilegeManager.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/PrivilegedShell.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/PrivilegedShellRules.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/RootCommands.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/privilege/ShizukuExec.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/ShizukuExecRules.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/ShizukuGateway.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/privilege/ShizukuShellService.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/recommendation/RecommendationModels.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/recommendation/RecommendationTextClassifier.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/ConfigBootGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/ConfigClient.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/ConfigSignature.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/ConfigStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/InstallIdentity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/RemoteConfig.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/RemoteFlags.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/StatsRules.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/StatsStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/remote/TrackClient.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/ApkContentVerification.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/ApkSigningBlock.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/AssetVault.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/IntegrityDigest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/IntegrityLedger.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/IntegrityModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/IntegrityPolicy.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/IntegrityProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/P256Signatures.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/SecurityBridge.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/SecurityEnforcement.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/SecurityGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/security/SecurityPin.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/CopgTag.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/ImeiSpoof.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/ImeiSpoofStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/PerAppDeviceModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SampleDevice.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofApplyBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofApplyEngine.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofBarrierStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofCapabilityMatrix.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofConfigTransaction.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofConfigurationRepository.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofCopgBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofCopgContract.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofCpuCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofCustomDevice.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofDeviceCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofEngineAdapter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofEngineGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofEngineRegistry.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofExistingPerApp.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofFileTransaction.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofFpsTargets.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofGlobalBackend.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofGlobalContract.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofIdentityModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofImpersonation.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofProfile.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofProfileStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofRecoveryModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/spoof/SpoofRecoveryStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/stats/DailyUsage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/thermal/ThermalHistory.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/threading/DispatcherProvider.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/core/update/ConfigUpdates.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdateClient.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdateGate.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdateInstaller.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdateManager.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdateManifest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdatePolicy.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/core/update/UpdateStore.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/data/datasources/HardwareDataSourceImpl.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/IslandActivity.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/IslandBootRestore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/IslandLayout.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/IslandSettings.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/core/IslandText.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/NativeIsland.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/NativeIslandProbe.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/core/Palette.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/core/Perms.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/ArtColor.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandA11yService.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandController.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandDualUi.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/engine/IslandListener.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandOverlay.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandService.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandStyles.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/island/engine/IslandUi.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/island/engine/IslandUiWidgets.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/receiver/AudioSessionReceiver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/receiver/BatterySampleReceiver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/receiver/GameInstallReceiver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/receiver/MaxManagerReceiver.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/receiver/ModuleWatchReceiver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/receiver/NightLightScheduleReceiver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/receiver/PersistRestoreReceiver.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/AudioEffectService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/CrosshairOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/DisplayVeilOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/FpsOverlayService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/GameExtrasOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/GameMemoOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/GamePanelService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/GameSpaceBridgeService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/GameTurboStrip.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/IslandService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/MacroPadOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/MaxNotificationListener.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/OverlayForeground.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/ProcessOverlayService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/ScoutZoomOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/ScreenRecordRequest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/ScreenRecordService.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/SessionSummaryNotifier.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/service/ShoulderPadOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/activitylauncher/ActivityIndex.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/activitylauncher/ActivityLauncherScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/activitylauncher/ActivityLauncherViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AboutAppsComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/AccentSwatches.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AccessEntryButton.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AccessModeDialog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AccessRevealSwitch.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AccessibilitySemantics.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AdaptiveLayout.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/AppIconComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/AppShelfPicker.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/BottomSheetComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/CanvasScaleText.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CapabilityMatrixCard.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/CockpitDeck.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/ui/component/CockpitRails.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/ConfigBackupFlow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/ConfigUpdateHost.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/ContentStateComponents.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CubeCanvas.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CubeParts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CubeRail.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CyberAudioVortex.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CyberCurveEqualizer.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CyberPalette.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/CyberRotaryKnob.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/DangerGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/DecisionHierarchy.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/DestinationAccessGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/DialogComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/ExpressiveListComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileBottomBars.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileCompressDialog.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileDrawerContent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileEditorDialog.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileEntryList.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FilePropertiesDialog.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileSearchDialog.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/FileWindowChrome.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/GamePanelCockpit.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GamePanelHandle.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GamePanelPortrait.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GamePanelSkinChooser.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GamePanelSurface.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/ui/component/GamePanelTurbo.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GameTurboNeonDraw.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GameTurboNeonPanel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GameTurboNeonParts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GameTurboStyleChooser.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/GaugeComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/HomeComponents.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/HudSurface.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/IslandAppsSheet.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/component/IslandKindSheet.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/component/IslandLiveCard.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/component/IslandParts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/IslandPreview.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/IslandStyleSelector.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/IslandSurface.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/IslandUiKit.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/component/LiveGraphComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/LobbyChrome.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/LobbyEntrance.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/LobbyMotion.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/LobbySounds.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/LobbyStage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/LobbyVisuals.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxAiEntryButton.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxAiShortcut.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxControls.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxDesignSystem.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxDeviceInfoShortcut.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxFeedback.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxInteractionComponents.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxMotion.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxOrbitScene.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxRollingTicker.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxSignatureMark.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MaxValueWithUnit.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/MemoryLedgerFields.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/ModuleBackupComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/NeuralDashboardKit.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/NeuralPill.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/NeuralSparkline.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/NodeTuningControls.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/PrivilegePanel.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/ProcessSurface.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/PulseFieldEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/RecipeCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/RefreshRateComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/RendererComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/RouteVerdictLabel.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/ScreenChrome.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/SensorInventoryCard.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/SettingsHeaderComponent.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/ShelfRomCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/StudioButtons.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/StudioComponents.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/StudioSectionHeader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/ThermalTiles.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/ui/component/ThermalTint.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/component/UnavailableFeatures.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/UpdateSurface.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/component/WarningBanner.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxAiCinematics.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxAudioVisuals.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/design/MaxBar.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxCardShell.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxCommandMenu.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxCondition.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxContextMenu.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxControlRows.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxCurvePlot.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/design/MaxDialogs.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxDomainCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxDrawer.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxEdgeFade.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxFloatingNotice.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxGovernance.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxHelp.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxIllustration.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxIllustrationModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxInk.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxInstrument.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxMetric.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxProgressStrip.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxScreenScaffold.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxScrollToTop.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxSearchField.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxStructure.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxTabStrip.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxTabbedDialog.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/design/MaxTokens.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/design/MaxVerticalEdgeFade.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/ui/design/MaxViewMenu.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/CommandPalette.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/CommandPaletteModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/GameSpaceAccent.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/LobbyBackdrop.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/MonolithField.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/MonolithSurfaces.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/MonolithTheme.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/NexusPage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/NexusScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/NexusState.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/gamespace/NexusTelemetry.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/hidden/HiddenSettingsLabels.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/hidden/HiddenSettingsRepository.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/hidden/HiddenSettingsScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/hidden/HiddenSettingsViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/license/FeatureGate.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/license/LicenseScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/license/MaxAiCapabilityTree.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/license/MaxAiIntroScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ActivityCardSettings.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ActivityFormat.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ApplistScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/AtlasDiagnosticsSection.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ControlLayoutModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ControlScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/GetStartedScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeActionRow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeActivityRules.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeCapacityCards.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeCommandDeck.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeDashboardComponents.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeDeckModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeDeckSettingsSheet.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeFocusModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeFormat.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeGuideModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeHeroCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeNoteWindow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeOrbitPowerCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeTimeLeftModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeTourModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeTourOverlay.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeTrendModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/HomeVitalsGrid.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/LegacyTweakComponents.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/mainscreens/LegendaryHomeDashboard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/MaxAiPresentation.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/MaxAiRuntimeStatus.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/MaxAiScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/MaxLiveScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/PersistRestoreItem.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ScreenFinderModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/ScreenFinderSheet.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/SettingsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/mainscreens/StoryboardHome.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/StoryboardModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/mainscreens/UnifiedActivityModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/DestinationAccess.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/DestinationAccessState.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/LaunchRoutes.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/MaxDestinationCatalog.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/MaxDestinationIllustrations.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/MaxDestinations.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/MaxNavActions.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/MaxNavBar.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/MaxNavGraph.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/PrimaryDeck.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/SwipeGestureArbiter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/SwipeNavigation.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/navigation/SwipeNavigationGesture.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/overlay/DisplayCutouts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/overlay/OverlayGeometry.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/overlay/OverlayWindow.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/overlay/SilkDragController.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/settings/AdvancedMode.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/settings/AppDefaults.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/settings/AppLanguage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/settings/LanguagePicker.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/settings/SettingsPreference.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/settings/SettingsViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/AboutScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/AccentSwatchRow.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/AppSettingsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/AppSpoofDialogs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/AppSpoofSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/BatteryHistoryScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/BypassChargeScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/BypassCheckScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ChargeMath.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ChargingScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ClipAlbumScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ColorSchemeScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/CommunityStatsScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ConfigBackupScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/CpuCoreControlScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/CrosshairSettingsCard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/CustomThemeScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/DebloatFreezeScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoAudioFacts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoCollect.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoEntryPoints.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoFacts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoFormat.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoHero.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoHeroModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceInfoScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceLabScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DeviceLabTests.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/Dex2oatScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/DisplayStudioScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/DozeModeScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/DynamicIslandScreen.kt` | Islandify | MIT | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/subscreens/DynamicIslandTabs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/EmulatorHubScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/FasRates.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/FasSettingsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerActions.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerCommands.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerDialogs.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerPanes.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerPersistence.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerSelection.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FileManagerState.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FpsGoSettingsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/FpsOverlayScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameCoverStore.kt` | Rapli | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameLobbyScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GamePickerSheet.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSessionReport.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSessionReportModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSessionsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSessionsViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceCockpit.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceCockpitScene.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceFrame.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceShell.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceStage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceStageFx.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceStageHero.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GameSpaceStageParts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GovSettingsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/GovernorTuningSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/GpuStudioScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/HapticTuningSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/InAppRunRows.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/IslandActivitiesTab.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/IslandAppsTab.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/IslandTabBar.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/KernelLogPanel.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/main/java/nd/max/ui/subscreens/LmkSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LobbyControlCenter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LobbyExplore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LobbyInsightsPanel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LobbyPage.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LobbyProfileComponents.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LogsViewerScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/LogsViewerSections.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ManifestInspectorScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/MaxBackupHubScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/MaxBackupPickerScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/MaxBackupRecentItem.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/MaxBackupScheduleSection.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/MaxBackupScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/MaxBackupSystemSection.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/MemoryUfsScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/NetworkDetailScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/NetworkScannerScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/NetworkSchedulerScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/PanelColorTuningSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/PermissionsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/PluginsScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/PreferencedTweakScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/PrivilegeScreen.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ProcessDetailExtras.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ProcessManagerScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ProcessThreadsSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ResolutionScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/SessionThreadsSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/SetEditScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/StorageCareAnalysis.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/StorageCareDashboard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/StorageCareScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/StorageCareSheets.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/StorageDetailScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/StorageTuningSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/ThemeStudioSections.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ThermalDetailScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ThermalZoneNames.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/TouchBoostScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/UsageStatsScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/VmTuningSection.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/ZramManagerScreen.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioAutoEqSection.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioBackendSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioCapabilitySection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioEngineSections.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioLevelsSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioModuleDeck.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioMotionDeck.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioPresetResources.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioSoundPresetsSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioStudioHero.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioStudioScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioStudioTabBar.kt` | DolbyUI (Lunaris AOSP) | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/AudioSystemSections.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/audio/MaxFxSection.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/subscreens/hubs/MaxDomainHubScreen.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/theme/Fonts.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/theme/MaxTypography.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/theme/Shape.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/theme/Theme.kt` | KowX | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/theme/ThemeSettings.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/theme/Type.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ActivityCardPreferences.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ApkInspector.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/AppConfigUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/AppOpsBatch.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/AppOpsUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/AppStorageReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/AppVersionUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/AudioEffectPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/BackgroundGovernanceUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/BackupManagerUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/BannerImageUtil.kt` | Rapli | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/BatteryHealthUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/BidiText.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/BootHistoryUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/CaptureConsentPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ChargeLedger.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ClockMeterModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ClockWaveModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ConfigBackupInventory.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/CoreClockMath.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/CpuTopologyUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/CrashLogUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/CrosshairPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/DailyUsageReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/DebloatFreezeUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/DeviceNameUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/Dex2oatUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/DisplayUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/DisplayVeilPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/DozeModeUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/FileActionModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileArchiveEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileBookmarkModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileClipboardModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileConflictModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileDeleteModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileHomeModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileOpenModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileOperationRunner.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FilePermissionModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FilePermissionOps.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileSearchEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileSearchFilters.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileSearchPlan.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileStore.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileSystemEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileSystemModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileTarCodec.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileTaskModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FileWindowModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/FpsOverlayPrefs.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/GameExtrasPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/GameLobbyIcon.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/GameMemoPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/GamePanelPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/GameSpaceShortcutPinner.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/GameTurboStylePrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/GyroAimPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/HardwareChoice.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/HomeActivityModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/HomeDeckStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/HomeLiveReadings.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/HomeNoteStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/HudFilter.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/InjectionConsentPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/InstallSourceUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/IslandGeometry.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/IslandLive.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/IslandModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/IslandPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/LmkPendingAction.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/LoadHistory.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/LogUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MainThreadStallDetector.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ManifestFacts.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupCounts.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupFavorites.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupFolders.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupRetention.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupSchedule.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupScheduler.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupStorage.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupSystemEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxBackupSystemModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxPrefsBundle.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MaxSearch.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/MemoryBoostEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MemoryLedger.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MemoryUfsModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ModuleHealthUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ModuleInventory.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/MonitorGate.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/MonitorPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/MtkUtils.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/NetworkPolicyEngine.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/OverlayPermission.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/PackageFeaturesReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/PerAppKernelUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/PermissionPolicy.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/PluginContract.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/PluginDirectory.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/PrefsDelta.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/PrivilegedShell.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ProcessOverlayPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ProfilePresetStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ProfileSharing.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/RebootUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/RefreshRatesUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/RootMount.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/RootShell.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/RootUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/SELinuxCheckerUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ScreenUsageStore.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/SetEditBoot.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/SetEditUtil.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/SettingsVisibilityUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ShareFile.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ShoulderPadPrefs.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/SpectrumModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/StorageAppFilter.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/StorageCareCache.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/StorageCareEngine.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/StorageCareModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/StorageCleanHistory.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/StorageHealthUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/StorageScanModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/StorageUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/StoryboardSources.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/ThermalModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/VersionIdentity.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/WallpaperUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/WifiChannelReader.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/util/XiaomiVendorHalUtil.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/util/ZramPlatformUtil.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/AppSettingsViewmodel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/ApplistViewmodel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/AtlasViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/AudioStudioUiState.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/AudioStudioViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/ChargingViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/CpuCoreControlViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/DebloatFreezeViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/Dex2oatViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/DisplayStudioViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/DozeModeViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/EmulatorHubViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/GameSpaceViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/GpuStudioViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/HomeActivityViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/HomeDashboardViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/HomeViewmodel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/KernelTuningViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/LogsLineParser.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/LogsViewerViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/MaxAiViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/MemoryUfsViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/NetworkPolicyViewModel.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/NetworkSchedulerViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/PerAppLocaleViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/ProcessManagerViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/RecipeViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/ResolutionViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/SetEditViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/SettingViewmodel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/SpoofStudioViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/StorageCareViewModel.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/main/java/nd/max/ui/viewmodel/TouchBoostViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/TweakViewmodel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/UpdateViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/ui/viewmodel/ZramViewModel.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/MaxGlanceWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/WidgetConfigActivity.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/WidgetKit.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/controls/ControlsReceiver.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/controls/ControlsWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/core/WidgetActions.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/core/WidgetConfig.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/core/WidgetData.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/core/WidgetTheme.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/AppFreezerWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/AudioMaxFxWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/BatteryTurboWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/CockpitWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/CpuClusterWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/DisplayStudioWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/FpsMeterWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/GameComboWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/GameFocusWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/GameLauncherWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/GpuTurboWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/IslandRemoteWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/KernelBlueprintWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/MiniGamingPillWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/NetworkPingWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/QuickSetEditWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/RamCleanerWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/ThermalShieldWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/legendary/TouchBoostWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/pulse/PulseReceiver.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/pulse/PulseWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/storage/StorageReceiver.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/widget/storage/StorageWidget.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/main/java/nd/max/xposed/ImeiHook.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ScenarioMatrixTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/UnavailableFeaturesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/architecture/LayeringArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/AppStatusProtocolContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/BroadcastContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/ContractFixtures.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/DaemonCliContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/ExecOwnershipContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/FilePathsContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/FileProtocolContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/GamelistContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/MaxControlProtocolContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/ModuleWatchmanContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/PerAppHardwareStatusContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/RootNodeContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/RootNodeSemanticsContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/SharedControlPlaneContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/ShizukuShellContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/contract/SystemPropertiesContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/access/FeatureAccessTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasBackendProviderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasCapabilityMapTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasCatalogTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasChildScopeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasCommunityBankTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasCompletionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasDeviceIdentityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasDeviceProfileTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasFailureLedgerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasFileReadTransportTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasFixtureRecorderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasFixtureStoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasFixtureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasFreshnessTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasHarnessTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasPlatformProviderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasQuietHealingTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasQuirkTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasRealReadIntegrationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasRecordingTransportTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasResolverTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasRoutePlannerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasSafetyPolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/AtlasSessionCoordinatorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/MaxAtlasTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/support/AtlasBudgets.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/support/AtlasCanaries.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/support/AtlasClock.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/support/AtlasFakeTransport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/atlas/support/AtlasSourceGuard.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioApplyVerificationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioBackendLadderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioCapabilitiesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioClarityMappingTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioDynamicsModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioEffectsXmlTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioEngineCapabilityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioEqModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioKnobVerdictTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioLatencyModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioMixerSpectrumTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioProfileV2Test.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioSessionTrackerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioSoundPresetTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioStreamCatalogTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioStreamVerdictTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioSystemEffectsModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioSystemModuleModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AudioSystemVerdictTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/AutoEqProfileTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/DolbyDapProtocolTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/MaxFxModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/audio/VendorAudioModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/backup/ConfigDiffTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/battery/BatteryDrainTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/battery/BatteryHistoryCsvTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/battery/BatteryUidPowerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/battery/ChargeCurveTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/daemon/CompanionPollPolicyTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/daemon/DaemonControlTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/daemon/DaemonIpcTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/daemon/DaemonSupervisorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/daemon/FootprintContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/daemon/ModuleWatchmanTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/daemon/RomModeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/AtlasDoctorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/AtlasSupportReportTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/DiagnosticCenterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/HardwareRouteHealthTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/LogCodeGlossaryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/LogDiagnosticReportTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/LogEventLineTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/diagnostics/LogHeaderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/display/NightLightWindowTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/emuhub/LaunchRecipeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/emuhub/RomIndexStoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/emuhub/RomSystemsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/BypassVerdictTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/CareerLedgerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/ClipAlbumTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/ClipTrimMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/CockpitModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/CrosshairTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/CubeLayoutTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/DeckRailClearanceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/DisplayVeilTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/DndControlTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameCapabilitiesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameForegroundTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameLibraryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameLobbyMetaTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameMemoTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GamePanelProbePolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GamePanelSamplerFieldsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GamePanelStepTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameProfileDocumentTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameProfilePersistenceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameSessionPanelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameSpaceExecutionGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameSpaceHostBridgeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameSpaceProbeParityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GameSpaceShortcutTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/GpuLiveReadTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/InAppProfileTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/InAppProfileWiringTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/InAppRunLogTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbyDeckMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbyEntranceTimelineTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbyInsightsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbyModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbyOrderPlayStatsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbyPrefsModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/LobbySoundPolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelClockMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelHandleGeometryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelHandleMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelOverlayGateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelResolutionTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelShelfModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PanelTogglesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PerAppSessionRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PlaySessionLedgerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/PortraitLayoutTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/gamespace/SidePanelArmedTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AdaptiveProfileEngineTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasAdapterRegistryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasAdaptiveExecutorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasAdaptiveReadTransportTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasDiscoveredControlTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasGpuAdaptersTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasMemoryUfsAdaptersTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasRouteMemoryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasRouteMemoryWiringTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/AtlasTouchAdapterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/CatalogControlIndexTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/CeilingRaiseTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ChargingHardwareBackendTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ControlCatalogParityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ControlPlaneArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/CpuAvailableFrequencySnapTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/CpuProvenRangeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/CpuStateDistributionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/DriftGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuCeilingPolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuControlModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuDiscoveryBatchingTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuDiscoverySnapshotTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuFrequencyWindowTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/core/hardware/GpuLockAnchorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuNodeRoleTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuPinCeilingTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/GpuPinClampTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/HardwareControlArbiterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/HardwareControlArbiterVerificationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/HardwareDeviceOverlayTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/HardwareRepairExecutorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/HardwareVerificationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/HealthModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/KernelTuningDiscoveryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ManualControlLocksTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/MemoryPressureReaderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/MemoryUfsHardwareBackendTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/NodeCatalogReaderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/NodeTuningTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/PerAppConfigFingerprintTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/PerAppControlRegistryRetargetTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/PerAppControlRegistryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/PerAppHardwareStatusTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/PlatformCeilingAuthorityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ReadOnlyProbeAccessTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RecipeBridgeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RecipeCatalogTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RecipePlanTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RecipeRunTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RecordedDeviceWriteTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RootFileAccessDiscoveryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/RootFileAccessNativeMergeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/SharedHardwareOwnershipStoreLockTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ThermalCeilingRouterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ThermalCurveTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/ThermalGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/TouchControlBackendTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/TouchControllerIdentityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/TouchRateChannelsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/TouchRateProbeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/WriteRoutingTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/hardware/WriteVerificationTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/hidden/HiddenSettingsCatalogTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/input/GameExtrasMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/input/GyroAimMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/input/HandTouchMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/input/MacroMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/input/ShoulderPadMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/input/TouchInjectionRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/jni/ArchivePacketTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/jni/LogPacketTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/jni/ProbePacketTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/jni/PropBridgeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/jni/ScanPacketTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/lab/LabRecordTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/DeviceIdentityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/LicenseCertificateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/LicenseClientTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/LicenseKeyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/LicenseStateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/LicenseStoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/license/LicenseTestSupport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/locale/PerAppLocaleCommandTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ActiveObjectiveNoticeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ClampVerdictTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/maxai/CoalescingCycleRunnerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ControlOutcomeModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ControlRegistryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/CpuCeilingKnobsAtlasTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/InterventionGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiBehaviorResolutionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiBehaviorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiBehaviorTuningTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiCadenceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiDutyCycleTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiInsightsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiInterruptSafetyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiJournalCodecTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiLookaheadTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiMasterSwitchTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiModeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiThermalBudgetTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MaxAiThermalCurveTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MemoryStallTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/MinimalPlannerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ObjectiveTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ResponseModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/maxai/ThermalCapDistributionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/net/LinkProbeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/net/WifiChannelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/persist/BootLoopGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/persist/PersistSnapshotTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ChipsetIdentityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ChipsetPartCodeLineTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ForegroundAppResolverTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/FrameStatsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/FrameWindowTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/FreezeManagerTileTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/GameSessionInsightTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/core/platform/GameSessionStoreTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/platform/HudSessionDepthTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/platform/HudSessionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/LmkArbiterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/LmkTuningTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/PackageFeaturesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ProcessFeedTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ProcessReadGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/SensorCadenceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/SessionThreadProbeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/SettingsAccessTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/StatusBarIconsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ThermalHeadroomTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/ThermalStatusTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/platform/VmTuningTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/policy/DangerConsentTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/policy/KernelTuningArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/policy/LiveFeaturePolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/privilege/ExecutionModeRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/privilege/PlatformCommandRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/privilege/PrivilegedShellRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/privilege/ShizukuExecRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/recommendation/RecommendationTextClassifierTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/ConfigBootGateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/ConfigClientTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/ConfigStoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/InstallIdentityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/RemoteConfigAdmissionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/RemoteConfigArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/RemoteConfigTestSupport.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/RemoteFlagsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/StatsRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/remote/StatsStoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/security/ApkContentVerificationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/security/ApkSigningBlockTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/security/DeviceCatalogCanaryTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/core/security/IntegrityLedgerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/security/SealedAssetsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/CopgTagTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/ImeiSpoofTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/PerAppDeviceModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofApplyBackendTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofCapabilityMatrixTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofCopgContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofCustomDeviceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofDeviceCatalogTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofEngineAdapterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofEngineGateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofEngineRegistryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofExistingPerAppTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofFileTransactionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofFpsTargetsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofIdentityModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofImpersonationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofProfileTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/spoof/SpoofRecoveryModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/stats/DailyUsageEventsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/stats/DailyUsageTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/stats/DailyUsageWeekOverWeekTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/thermal/ThermalHistoryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/core/update/ConfigUpdatesTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/update/UpdateManifestTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/core/update/UpdatePolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/core/update/UpdatePublishedManifestTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/core/update/UpdateTransportTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/island/core/IslandActivityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/island/core/IslandBootRestoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/island/core/IslandLayoutTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/island/core/IslandTextTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/island/core/NativeIslandTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/AccessRevealSwitchTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/BottomSheetKeyboardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/CapabilityMatrixEvidenceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/ComponentReachabilityTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/component/FileDrawerHistoryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/GameTurboNeonMirrorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/HomeShapeContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/ProfileStripWiringTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/ThermalTintTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/component/UserScaleRequestsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxCardSizeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxEdgeFadeContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxGovernanceOrderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxIllustrationModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxProvenanceGateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxTabStripContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/design/MaxViewMenuContractTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/design/OutcomeFromCodeNotWordingTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/design/VisualIdentityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/gamespace/CommandPaletteModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/gamespace/NexusStateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/license/MaxAiIntroTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ActiveObjectiveTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ActivityFormatTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ApplistPresentationArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ControlLayoutModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/HomeActivityRulesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/HomeDeckModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/HomeFocusModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/mainscreens/HomeTimeLeftModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/mainscreens/HomeTrendModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/mainscreens/LobbyExploreContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/MaxAiPresentationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/MaxAiTimelineFilterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/MaxLivePresentationArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/OwnerDecisionsGuardTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/RowSubtitleBrevityTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ScreenArchetypeTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ScreenFinderTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/ScreenUsageLedgerTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/StoryboardModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/mainscreens/UnifiedActivityModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/navigation/AtlasReadOnlyEntryTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/navigation/DestinationAccessTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/navigation/DestinationDoorTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/navigation/LaunchRouteTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/navigation/MaxDestinationIllustrationsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/navigation/MergedDestinationCleanupTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/navigation/SettingsDestinationReachabilityTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/navigation/SwipeGestureArbiterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/navigation/SwipeNavigationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/overlay/OverlayGeometryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/AppSettingsRootKnobsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/ChargeMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/ClipAlbumRefreshTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DetailScreensLanguageContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceInfoControlConvergenceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceInfoFactsTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceInfoFormatTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceInfoModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceInfoShortcutEntryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceInfoShortcutOrdersTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/DeviceLabTestsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/FasRatesTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/FileManagerCompressModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/subscreens/FileManagerSelectionTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/subscreens/GameSessionReportModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/InAppRunRowsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/OverlayRejectionSplitTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/audio/AudioEngineWritePathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/subscreens/audio/AudioStudioWiringTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/theme/NavBarStyleTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/theme/ScrollEffectsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/theme/ThemeStudioTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/theme/TopBarStyleTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ApkDigestsTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/BackgroundGovernanceUtilTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/BootHistoryUtilTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/CanvasScaleTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ChargeLedgerTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/ClockMeterModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/ClockWaveTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ConfigBackupInventoryTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/CoreClockMathTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/CrashLogUtilTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/DiagnosticScriptAssetTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/DozeStateParseTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/EventLogResultTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileActionModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/FileArchiveEngineTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileBookmarkModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileClipboardModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileConflictModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileDeleteModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileHomeModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileOpenPlanTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FilePermissionModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FilePermissionOpsTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileSearchEngineTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileSearchFiltersTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileSearchPlanTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileStoreTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileSystemModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/FileTarCodecTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileTaskModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FileWindowModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/FpsMonitorCooldownTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/FpsMonitorParseTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/FpsOverlayPresetTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/GameTurboStyleTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/GovernorPresetValidationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/GpuCeilingChoiceTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/HardwareChoiceTest.kt` | MaxManager app | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `manager/app/src/test/java/nd/max/ui/util/HealthParsersTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/HomeActivityModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/InstallSourceUtilTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/IslandGeometryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/IslandModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/LmkPendingActionTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/LoadHistoryTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MainThreadStallDetectorTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupCountsTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupFavoritesTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupRetentionTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupSchedulePlanTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupStorageTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupSystemPermissionsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/MaxBackupSystemTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/MaxSearchTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/MemoryLedgerTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/ModuleHealthUtilTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/MonitorGateTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/MonitorPrefsTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/NetworkPolicyEngineTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/PermissionPolicyTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/PluginContractTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/PrefsDeltaTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ProfileSharingTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/RootMountTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/ScreenOpenLatencyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ScreenUsageStoreTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/SensorInventoryTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/SetEditBootTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/SetEditUtilTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/SetEditValueKindTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/SpectrumModelTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/StorageAppFilterTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/StorageCareCacheTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/StorageCareModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/StorageCleanHistoryTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/StorageScanModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/StorageScanNativeMappingTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ThermalModelTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/ThermalZoneBatchTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/util/VersionIdentityTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/util/ZramPlatformUtilTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/ui/viewmodel/AtlasPresentationTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/viewmodel/DashboardPulseLatencyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/viewmodel/DisplayStudioBlurTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/viewmodel/HomeTemperaturePolicyTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/viewmodel/LogsLineParserTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/viewmodel/MaxAiPresentationArchitectureTest.kt` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/app/src/test/java/nd/max/ui/viewmodel/ViewModelInstantiationTest.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/app/src/test/java/nd/max/widget/WidgetCoreTest.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `manager/build.gradle.kts` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/settings.gradle.kts` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/archive.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/contextual_engine.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/digital_twin.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/lib.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/logparse.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/power_predictor.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/probe.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/rl_agent.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/scan.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/security.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/src/main/rust/src/sysprop.rs` | MaxManager (native engine) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/build.gradle.kts` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/IXposedHookLoadPackage.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/IXposedMod.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/XC_MethodHook.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/XCallback.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/XSharedPreferences.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/XposedBridge.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/XposedHelpers.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `manager/xposedapi/src/main/java/de/robv/android/xposed/callbacks/XC_LoadPackage.java` | MaxManager app | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/aidl/android/hardware/audio/effect/AcousticEchoCanceler.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/AutomaticGainControlV1.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/AutomaticGainControlV2.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/BassBoost.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Capability.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/CommandId.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/DefaultExtension.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Descriptor.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Downmix.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/DynamicsProcessing.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/EnvironmentalReverb.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Equalizer.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Flags.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/HapticGenerator.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/IEffect.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/IFactory.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/LoudnessEnhancer.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/NoiseSuppression.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Parameter.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/PresetReverb.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Processing.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Range.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/State.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/VendorExtension.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Virtualizer.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Visualizer.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/audio/effect/Volume.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/Ashmem.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/MappableFile.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/NativeHandle.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/fmq/GrantorDescriptor.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/fmq/MQDescriptor.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/fmq/SynchronizedReadWrite.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/hardware/common/fmq/UnsynchronizedWrite.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioAttributes.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioChannelLayout.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioConfig.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioConfigBase.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioContentType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioDevice.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioDeviceAddress.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioDeviceDescription.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioDeviceType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioDualMonoMode.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioEncapsulationMetadataType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioEncapsulationMode.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioEncapsulationType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioFlag.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioFormatDescription.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioFormatType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioGain.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioGainConfig.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioGainMode.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalAttributesGroup.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalCapCriterion.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalCapCriterionType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalEngineConfig.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalProductStrategy.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalVolumeCurve.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioHalVolumeGroup.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioInputFlags.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioIoFlags.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioLatencyMode.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioMMapPolicy.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioMMapPolicyInfo.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioMMapPolicyType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioMode.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioOffloadInfo.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioOutputFlags.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPlaybackRate.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPort.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPortConfig.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPortDeviceExt.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPortExt.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPortMixExt.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioPortMixExtUseCase.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioProductStrategyType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioProfile.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioSource.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioStandard.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioStreamType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioUsage.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/AudioUuid.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Boolean.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Byte.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Double.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/ExtraAudioDescriptor.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Float.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Int.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Long.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/MicrophoneDynamicInfo.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/MicrophoneInfo.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/PcmType.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/android/media/audio/common/Void.aidl` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/aidl/gen.sh` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/build-and-verify.sh` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `maxfx/include/maxfx_effect_abi.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/jni/Android.mk` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/jni/Application.mk` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_aidl.cpp` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_dsp.c` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_dsp.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_effect.c` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_effect.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_props.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/src/maxfx_props_android.c` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/tests/dsp_test.c` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/tests/props_stub.c` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_auto_utils.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_enums.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_interface_utils.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_internal_logging.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_parcel_utils.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_parcelable_utils.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_stability.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libbinder_ndk_cpp/android/binder_to_string.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/base/fmq/MQDescriptorBase.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/compat/android-base/logging.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/android-base/unique_fd.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/cutils/ashmem.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/cutils/native_handle.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/logging_surface_test.cpp` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/native_handle_shim.cpp` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/utils/Errors.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/utils/Log.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/compat/utils/SystemClock.h` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `maxfx/third_party/libfmq/include/fmq/AidlMQDescriptorShim.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/AidlMQDescriptorShimBase.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/AidlMQDescriptorShimCpp.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/AidlMessageQueue.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/AidlMessageQueueBase.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/AidlMessageQueueCpp.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/ConvertMQDescriptors.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/EventFlag.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/MessageQueue.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/include/fmq/MessageQueueBase.h` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/src/EventFlag.cpp` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxfx/third_party/libfmq/src/FmqInternal.cpp` | Android Open Source Project | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `maxmanagerApplist.json` | MaxManager declared data asset | Proprietary (All rights reserved) | DATA_ASSET_DECLARED | KEEP |
| `preloadbin/jni/Android.mk` | MaxManager preloadbin | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `preloadbin/jni/Application.mk` | MaxManager preloadbin | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `preloadbin/jni/main.c` | VMTouch | BSD-3-Clause | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `redlab/apps/gameassist/build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gameassist/src/main/java/dev/redlab/gameassist/MainActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/cn/nubia/common/view/NubiaFanView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/cn/nubia/gamelauncher/redmagicplanet/ui/CustomHorizontalScrollView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/cn/nubia/gamelauncher/redmagicplanet/ui/RedMagicVideoPlayer.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/cn/nubia/gamelauncher/view/OneMoreThing.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/AppAddActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/ControlMode.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/GameCenterActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/GameLibrary.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/GameListActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/MainActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/ModeProbe.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/PortLayoutInflater.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/ProofActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/view/GamePlayLayout.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/view/GameStartView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/main/java/dev/redlab/gamespace/view/SelectedScaleView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/arkbase/nbaccount/INbAccountLogin.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/arkbase/nbaccount/INbAccountLoginCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/BuildConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/GameKeyObserver.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/R.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/app/NubiaAlertController.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/helper/ImageCache.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/helper/WorkHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/util/FileOperator.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/util/SharedPreferencesUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/util/WorkThread.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/view/BatteryView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/view/CircleFramedDrawable.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/view/NubiaFontTextClockView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/view/NubiaFontTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/view/ProgressView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/view/ZoomLottieAnimationView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/wallpaper/WallpaperItemBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/wallpaper/WallpaperList.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/common/widget/AlertDialogLayout.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/config/android/NubiaFeatureConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/game/networkacceleration/service/INetworkAccelerationCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/game/networkacceleration/service/INetworkAccelerationService.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/BaseFragment.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/BuildConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/CategoryInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/FragmentInterface.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/GameCenterFileProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/GameCenterTester.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/GcsAnimationUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/R.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/applearning/AppDbSchema.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/applearning/PackageLockRecord.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/barrageMessage/AppBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/basic/GameRefreshRateActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/basic/GameRefreshRateFragment.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/CheckBoxPreference.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/GameKeysHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/GameModeHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/ListPreference.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/Preference.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/PreferenceCategory.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/PreferenceFragment.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/PreferenceViewHolder.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/compatible/SwitchPreference.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/datamanager/DataManagerColumnView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/datamanager/DataManagerPieChartView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/gamekeylamp/EffectSelectView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/gamekeylamp/GradientSegmentDrawable.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/gamekeylamp/ThirdBezierInterpolator.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/helper/AnimatorHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/net/WifiStateChangedReceiver.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/other/Item.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/preference/GameCenterDividerGridItemDecoration.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/preference/GameCenterSwitchPreference.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/preference/GameRecordPreferenceCategory.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/preference/GameSpaceListPreference.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordSettings/GameManualActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordSettings/GameManualHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordSettings/GameRecordActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordSettings/GameRecordHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordSettings/GuidePageAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordSettings/StartInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/RecordsTester.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/RecyclerListImageViewHolder.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/RecyclerListViewHolder.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/StartInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/VideoFile.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/bean/HighlightsFile.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/bean/Position.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/utils/DateUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/view/RecordsGridView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/view/RoundImageDrawable.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/records/view/WrapContentLinearLayoutManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordsdb/HighLightsDb.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/recordsdb/RTimeDataBaseHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/ArkBaseHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/ArkBaseRecordAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/SummaryDataHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/SummaryDataTester.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/SummaryPageHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/SummaryRankHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/entities/AccountLabel.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/entities/GameAppInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/entities/GameRecord.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/entities/GameTimeInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/entities/OneGameTimeAndLaunchTimesInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/model/IGameTimeMode.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/presenter/ICallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/presenter/IGameParmsCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/summary/presenter/IGameParmsPresenter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/utils/FlickerUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/utils/IStreamGameMgr.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/utils/LogUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/utils/MarqueeTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/utils/NoFocusCheckBox.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/utils/ReflectUtilities.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/wallpaper/WallpaperItemDecoration.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/watermark/WaterMarkWatcher.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/CircleClipImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/ClipImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/GradientTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/LinesView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/MultiStateInterpolator.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/NumberTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/IParticleSystem.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/MatrixState.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/OpenGLUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/Particle.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/ParticleShaderProgram.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/ShaderProgram.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamecenter/settings/widget/particle/absParticle.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/BR.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/BuildConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/DataBindingTriggerClass.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/R.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/adapter/ScoreWinAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/aimhelper/IActivityEventsCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/aimhelper/LogUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/aimhelper/PermissionChecker.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/aimhelper/SelectableImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/aimhelper/TopActivityMonitor.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/anim/AnimBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/anim/AnimHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/atmosphere/CustomBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/atmosphere/LiveAtmosphereBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/AtmosphereBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/CheckStateBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/CheckStateResponse.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/DailyScoreBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/GameItemBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/ItemBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/OMTInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/RelevantBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/ResponseBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/bean/ScoreOneBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/ICheckStateRequestListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/ICoverUrlCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/IGetPackageIsAutoAddGame.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/INeoGameChangeListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/IOnAppAddedListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/IRequestListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/commoninterface/OnSelectedCountChangeListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ActivityControlCenterGuideBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ActivityToupingBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AiOperationAdjustLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AimSettingLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AntialiasingLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AntialiasingLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AppAddItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AppAddLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AppAddTitlebarLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/AtmosphereItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/BehaviorLearnedActivityMainBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/BehaviorLearnedWidgetSwitchBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ChargeSeparationCusttomDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ChatAssistantContentItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ControlPanelTgkCaseListItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ControlPanelTgkRenameLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfBottomLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogHelpBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogPlanSelectorItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogRenameBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogRenameTitleBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogSelectorItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogSelectorListBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfDialogTextContentBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfGroupTitleLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfHeaderLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfSeekbarLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfSelectorLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomPerfSwitchLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/CustomToastDialogBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/DialogTextExitBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/DialogTextShieldphoneBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FollowLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FragmentPreviewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FunctionRedmagicTimeLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FunctionRedmagicTimeLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FunctionResourcePreDownloadLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FunctionResourcePreDownloadLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/FunctionVirtualControllerLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameActionbarTitlebarLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameAgentActivityMainBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameCtrlLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameCtrlLayoutPureBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameItemMediumBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameLobbyEntryPureBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameNetSettingsLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameNetSettingsLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameSpaceExperienceBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameSpaceMainBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GameStartButtonBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GamelauncherCtaPermissionBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GpuUpdateLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GuideListLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GuidePageItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GuideViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GuildPageItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GyroSensitiveLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/GyroSensitiveLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldItemAllgameBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldItemImageBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldItemRectangleBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldItemSquareBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldStreamImageBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HandheldStreamLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HeterosexualLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HeterosexualLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HostAppAddItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HostModeGameLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/HostModeLowViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/InternationalMojiBroadcastLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/InternationalMojiNoteLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/InternationalPluginUnitLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/InternationalRedmagicStudioLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ItemArrowBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ItemImageBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ItemPipMoudleBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/KeenLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/LargeGameLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/LargeTabLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ManualRecordCusttomDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/MicroSensitivityLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/MipmapLodLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/MipmapLodLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/MojiBroadcastLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameGyroSensitivitySeekbarLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenPerformanceCenterAnimViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenPerformanceRectangleViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenPerformanceSuperConfirmDialogViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewFunctionBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewFunctionPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewIndicatorBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewIndicatorPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewPlugBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewResourceBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewVoiceItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaGameStrengthenViewVoiceItemPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaSuperResolutionSettingsLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/NubiaTransientNotificationBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/OneMoreThingLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/OneMoreThingLayoutPureBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlanetGameAgentLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlanetLearnedBehaviorLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlanetMultiScreenLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlugFragmentBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlugGridviewItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlugInUnitLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PlugUnitActivityBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PopupwindowSwitchModeBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PowerPanelEnableDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PowerPanelViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PrecisionControlLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PreventAccidentialTouchLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/PreventAccidentialTouchLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/QsCustomizeDividerBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/QsCustomizePanelContentBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/QsCustomizeTileFrameBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/QuickHideFloatviewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RecordAsYouLikeLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RecordAsYouLikeLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RecorderSoundLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RedmagicBroadcastCusttomDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RedmagicPlanetLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RedmagicVideoViewpagerItemBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RequestPermissionCustomDialogBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RootAdjustOperationBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/RootAdjustOperationPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ScoreEnableDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ScoreWinListItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SelectableImageviewLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ShowContentLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SnapdragonAdrenoGpuLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SnapdragonAdrenoGpuLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SplashScreenBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SprdMipmapLodLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SprdTexturefilterLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SpreadtrumAdrenoGpuLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SuperResolutionSettingsItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SwitchLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/SwitchLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TexturefilterLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TexturefilterLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkCaseListRadiobuttonLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkCaseShowLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkCenterVisualEffectLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkFilePickActivityLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkGuideDialogBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkGuideDialogOldBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkGuideDialogSlide1Binding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkGuideDialogSlide1OldBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkGuideDialogSlide3Binding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkGuideDialogSlide3OldBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkLayoutMulitclicksSeekbarViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMapViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMenuPopWindowLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMenuViewLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMoreLayout769jBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMoreLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMoreLayoutMidddleBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMoveImgVgLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkMultclicksViewLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkPopCaseListViewLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkRadiobuttonLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkRenameLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkRotationGuidancePanelLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkSensitivityViewLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkShowCaseListItemLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkShowPopCaseListViewLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkTopVisualEffectLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TgkVisualEffectTransparencyLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToastLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TopGameLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TopStateDetectorBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TouchScreenLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/TouchScreenLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToupingComputerBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToupingGravitationActivityLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToupingGravitationTitleBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToupingIndicatorBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToupingTitleBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/ToupingTvBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/UninstallLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/UninstallTitlebarLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/UpgradeDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/UpperViewBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/UpperViewPureBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/VirtualSettingsDeleteDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/VirtualSettingsRenameDialogLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/WallpaperListLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/WelcomeBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/XAxisSensitiveLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/XAxisSensitiveLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/XGravitationEntryLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/XgravitationActivityMainBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/YAxisSensitiveLayoutBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/databinding/YAxisSensitiveLayoutPortBinding.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/fragment/TopGameFragment.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecenter/ApiSignUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecenter/BannerRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecenter/MD5Util.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecenter/PackageParams.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/GamePlugData.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/GameStrengthenPerformanceRectangle.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/GuidePageAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/GyroSenSeekBar.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/PanelDismissListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/TgkCaseRenameDialog.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/TgkProcessListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/Vibration4dGamePlugData.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/performancetuning/CustomPerfProfile.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/performancetuning/adapter/AdapterHeadItem.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/performancetuning/adapter/AdapterItem.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/performancetuning/adapter/SettingType.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/performancetuning/ui/CustomPerfSeekBar.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/performancetuning/ui/SelectorListDialog.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/superresolution/AppMapConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/superresolution/ItemAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/superresolution/ItemData.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/superresolution/ReflectSystemPropertiesUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/superresolution/RestartAppWarningDialogCallBack.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/utils/LogUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/utils/PerformanceConstant.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/virtual/MyVideoView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/virtual/db/AppGameHandleItem.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/virtual/db/DBConstant.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/widget/CustomSeekBar.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamecontrolpanel/widget/TickMarkType.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamehandle/IGameHandleService.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamelist/GameItemDecoration.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamelist/GameListPagerAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamelist/HandheldExpandDecoration.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamelist/HandheldItemDecoration.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/gamelist/IndicatorView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/guide/GuideBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/helper/FlavorsHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/helper/GameHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/helper/ShowNotificationManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/layoutmanager/AutoAdjustColumnGridLayoutManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/layoutmanager/HandheldLayoutManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/layoutmanager/ScrollLinearLayoutManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/observer/OperationKeyObserver.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/processmanager/IProcessManagerService.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/recycler/BannerRecyclerView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/recycler/QuadrangleHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/recycler/ScrollHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/IRedMagicVideoPlayer.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/VideoFile.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/ui/CommonVideoPlayerController.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/ui/FullScreenOutlineProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/ui/GameAgentViewPagerAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/ui/RedMagicRoundDrawable.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/ui/RedMagicTextureView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/util/LogUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/redmagicplanet/util/NetUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/test/CopyTestDataUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/test/TestDataReceiver.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/tools/ToolsCmd.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/upgrade/NetworkHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/upgrade/UpgradeFileProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/BluetoothUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/BuildDeviceUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/ByteUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/GameKeysConstant.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/HTTPUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/HttpsUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/LogUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/NetworkAccelerationState.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/NetworkStateMonitor.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/TimerServiceUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/WorkThread.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/AlphaGroup.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/CustomImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/CustomRoundImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/DrawableLeftTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/HandheldItemLayout.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/HandheldItemView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/LargeGameTabView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/MarqueeTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/MySeekBar.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/MyVideoView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/SelectedButton.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/StartGameButton.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/TestView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/ZoomButton.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/ZoomButtonX.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/ZoomImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/view/ZoomTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/wallpaper/MemUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/IController.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/IVideoPlayerController.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/ui/TextureVideoViewOutlineProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/ui/XGravitationMarqueeTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/ui/XGravitationTextureView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/util/InterUIController.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/util/LogUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/util/PlaySoundController.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/util/RandomUntil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/xgravitation/util/TipsHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepad/GamepadService.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepad/utils/GamepadContentHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepad/utils/GamepadHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepanel/ArkBaseTrackManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepanel/CpsMpmData.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepanel/MathUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepanel/PowerPanelView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepi/IGameSceneCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gamepi/IGameSceneInterface.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/globalsearch/GlobalSearchConstants.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gpu/drivers/gpuprofile/GpuSettingsEntry.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gpu/drivers/gpuprofile/IGpuCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/gpu/drivers/gpuprofile/IGpuProfileControl.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/api/NubiaNgcApi.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/api/callback/ICallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/api/model/CallbackInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/api/model/ErrorMsg.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/api/model/NubiaGameCardInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/api/model/NubiaGameNotice.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/data/bean/GPGiftInfoBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/data/bean/RevelantAppInfoBean.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/gameplace/GameListView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/gameplace/popup/PopupCallbacks.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/gameplace/popup/PopupConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/neostore/gameplace/popup/PopupManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/permissioncapsule/INbUsageStatsManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/Constant.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/view/PlugMarqueeTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/view/PlugVideoView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/view/plugRatingBarView/PlugScoreDrawable.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/view/plugRatingBarView/PlugScoreRatingBar.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/view/plugRatingBarView/RatingBarAttr.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/plug/view/plugRatingBarView/RatingBarDrawable.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/resourcelibrary/ResourceLibProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/resourcelibrary/ResourceLibraryActivity.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/resourcelibrary/util/SmallRedPointerHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/service/IProcessManagerService.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/settings/trackclient/NubiaTrackManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/studio/TouPingAdapter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/systemwrapper/RotationWrapper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/TouchGameKeyHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/data/TgkDataContract.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/proxy/InputManagerProxy.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/trackclient/NubiaTrackManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/util/ColorfulLightShoulderParser.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/util/ImeHeightUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/util/SecurityUtils.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/util/TgkLampHelper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/FakeFloatView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/LampCaseListPopView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/MarqueeTextView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/MovableImageViewGroup.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkCaseListPopView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkCaseListShowView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkCaseShowView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkCenterVisualEffectView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkCustomRadioButton.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkMenuPopView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkMenuView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkMultSeekBarView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkSensitivityView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkTopVisualEffectView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/tgk/widget/TgkVisualEffectTransparencyView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/api/NubiaUpdateConfiguration.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/api/NubiaUpgradeManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/api/RunMode.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/constants/ErrorCode.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/http/IDownLoadListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/http/IGetVersionListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/upgrade/model/VersionData.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/AuthFailureError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/Cache.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/CacheDispatcher.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/ClientError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/DefaultRetryPolicy.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/ExecutorDelivery.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/Header.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/Network.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/NetworkDispatcher.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/NetworkError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/NetworkResponse.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/NoConnectionError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/ParseError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/Request.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/RequestQueue.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/Response.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/ResponseDelivery.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/RetryPolicy.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/ServerError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/TimeoutError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/VolleyError.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/VolleyLog.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/AdaptedHttpStack.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/AndroidAuthenticator.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/Authenticator.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/BaseHttpStack.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/BasicNetwork.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/ByteArrayPool.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/ClearCacheRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/DiskBasedCache.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/HttpClientStack.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/HttpHeaderParser.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/HttpResponse.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/HttpStack.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/HurlStack.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/ImageLoader.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/ImageRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/JsonArrayRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/JsonObjectRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/JsonRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/NetworkImageView.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/NoCache.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/PoolingByteArrayOutputStream.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/StringRequest.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/Threads.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/cn/nubia/volley/toolbox/Volley.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/activityevent/IActivityEventsCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/activityevent/IActivityEventsServer.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/activityevent/IActivityInnerListenerCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/gameassist/ai/AIFlickerTips.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/gameassist/aidl/ICallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/gameassist/ext/R.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/gameassist/ext/common/MutableData.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/gameassist/ext/networkacceleration/NetworkAccelerationConfig.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/gameassist/plugui/R.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/mifavor/widget/TextViewZTE.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/performance/scene/ITaskCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/performance/zperf/ITGPASceneCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/shared/wrapper/ActivityEventTypeWrapper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/shared/wrapper/ContentResolverWrapper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/shared/wrapper/MathUtilsWrapper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/shared/wrapper/VirtualHandleWrapper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/shared/wrapper/WindowConfigurationWrapper.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/streamgame/aidl/IStreamGame.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/streamgame/aidl/IStreamGameCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/R.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/common/CardProviderContract.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/common/Constants.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/common/SharedPrefs.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/common/ToolsCapabilityFilter.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/consumer/AppStatusManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/consumer/FunctionCallback.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/consumer/SharedPrefsContentProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/entity/CardPriority.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/entity/SdkInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/producer/AnimationEndContentProvider.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/producer/CardIdConstants.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/producer/ToolsParams.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsdk/utils/ResourceUtil.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsmanager/IToolsListener.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsmanager/IToolsManager.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/apps/gamespace/src/ported/java/com/zte/toolsmanager/ToolsInfo.java` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/capability/Capability.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/capability/CapabilityRegistry.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/capability/GuardedNode.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/capability/HardwareControlArbiter.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/capability/SysfsDiscovery.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/seat/ControlSeat.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/seat/Seat.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/main/kotlin/dev/redlab/core/session/SessionMachine.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/test/kotlin/dev/redlab/core/capability/CapabilityRegistryTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/test/kotlin/dev/redlab/core/capability/GuardedNodeTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/test/kotlin/dev/redlab/core/capability/HardwareControlArbiterTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/test/kotlin/dev/redlab/core/capability/SysfsDiscoveryTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/test/kotlin/dev/redlab/core/seat/SeatTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/core/src/test/kotlin/dev/redlab/core/session/SessionMachineTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/build.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AdaptiveProfileEngine.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasAdapters.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasAdaptiveExecutor.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasDiscoveredControl.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasGpuAdapters.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasMemoryUfsAdapters.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasPrivilegedReadTransport.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasRouteMemory.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasRouteMemoryFactory.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/AtlasTouchAdapter.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/CatalogControlIndex.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ChargingHardwareBackend.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ContextData.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ControlOwnership.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/CpuHardwareBackend.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/CpuStateDistribution.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/DeviceStateCollector.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/DeviceWriteRecording.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/DriftGuard.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/GovernorTuning.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/GpuCeilingPolicy.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/GpuDiscoverySnapshot.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/GpuFrequencyWindow.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/GpuHardwareBackend.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/GpuTweakPersistence.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HapticTuning.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareCapability.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareCapabilityResolver.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareControlArbiter.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareControlKey.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareDataSource.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareDeviceOverlay.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareOverlayStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareRepairExecutor.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareRepairModels.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareRuntime.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HardwareVerification.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HealthLedger.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/HealthModel.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ManualControlLocks.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/MemoryPressureReader.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/MemoryUfsHardwareBackend.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/MemoryUfsTuningStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/MtkGpuFixedIndex.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/MtkGpuOppTable.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/NodeCatalog.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/NodeCatalogReader.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/NodeTuning.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PerAppConfigFingerprint.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PerAppControlRegistry.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PerAppFrequencyController.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PerAppHardwareStatus.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PerAppRecoveryStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PlatformCeilingAuthority.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/PredictiveSafety.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ProfileApplier.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ReadOnlyProbeAccess.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/RecipeBridge.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/RecipeCatalog.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/RecipePlan.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/RecipeRun.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/RootFileAccess.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/RouteEvidenceFacts.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/SharedControlStorage.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/SharedHardwareOwnershipStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/StorageTuning.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ThermalCeilingRouter.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ThermalCurve.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ThermalGuard.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/TouchControlBackend.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/TouchControllerIdentity.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/TouchInputProbe.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/TouchRateChannels.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/TouchRateProbe.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/VerifiedControl.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/WriteReceipt.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/WriteVerification.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/dev/redlab/hardware/ZramHardwareBackend.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/MaxManagerPaths.kt` | Zexshia | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/R.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasAvailability.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasBackendProvider.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasCapabilityMap.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasCapabilityState.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasCatalog.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasCommunityBank.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasControlIntent.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasDeviceIdentity.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasDeviceProfile.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasDiscovery.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasEvidenceStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFailureLedger.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFileReadTransport.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFileStoreIo.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFixture.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFixtureRecorder.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFixtureStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasFreshness.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasModels.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasPlatformProvider.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasProbeSchedule.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasQuietHealing.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasQuirk.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasRecordingTransport.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasRepository.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasResolver.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasRoutePlanner.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasSafetyPolicy.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/AtlasSessionCoordinator.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/atlas/MaxAtlas.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/daemon/DaemonIpc.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/src/main/kotlin/nd/max/core/ipc/RootNodeChannel.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/src/main/kotlin/nd/max/core/jni/ProbeBridge.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/src/main/kotlin/nd/max/core/platform/EventLog.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/AccessPreferences.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/ExecutionMode.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/ExecutionModeStore.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/PlatformCommandRules.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/PlatformShell.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/PrivilegeLevel.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/PrivilegeManager.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/PrivilegedShell.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/PrivilegedShellRules.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/RootCommands.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/ShizukuExec.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/ShizukuExecRules.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/ShizukuGateway.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/main/kotlin/nd/max/core/privilege/ShizukuShellService.kt` | MaxManager contributors | Apache-2.0 | APACHE_HEADER_RETAINED | REVIEW |
| `redlab/hardware/src/test/kotlin/dev/redlab/hardware/DriftGuardTest.kt` | MaxManager (repository default) | Proprietary (All rights reserved) | NO_HEADER | KEEP |
| `redlab/settings.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `settings.gradle.kts` | MaxManager (repository default) | Proprietary (All rights reserved) | REPO_DEFAULT | ADD_COPYRIGHT_HEADER |
| `thermalcore/src/android_ffi.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/constants.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/context.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/cooling.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/cpu.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/effectiveness.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/learning.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/lib.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/main.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/monitor.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/policy_manager.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/prediction.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/simulator.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/state.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/thermal_zones.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `thermalcore/src/utils.rs` | Rianixia-ThermalCore | Apache-2.0 | APACHE_DERIVED | REWRITE_FOR_IDENTITY |
| `tools/apk_inventory.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/apk_ipc.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/apk_leak_scan.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/apk_repack.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/apk_resources.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/apk_xref.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/build_watermark.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/bundle_contract.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/code_health.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/dead_modules.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/design_doc.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/design_tokens.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/dex_integrity.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/dex_strip_source_names.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/feature_catalog.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/fetch_maxfx_aidl.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gamespace_shell_probe.sh` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gen_capabilities_doc.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gen_catalog_schema.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gen_control_catalog.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gen_lobby_sounds.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gen_readme_assets.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/gt_closure.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/hardcoded_ui_text.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/hardening_guard.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/home_snapshots.sh` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/i18n_coverage.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/i18n_translate.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/jni_symbols.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/kotlin_visibility_guard.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/kt_balance.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/license_audit.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/license_tool.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/log_gate.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/make_component_catalog.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/makers_mark.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/maxfx_contract.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/port_frontier.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/port_materials.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/port_repairs.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/port_slice.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/port_triage.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/provenance_guard.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/provenance_sign.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/publish_docs_repo.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/publish_update.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_apk_report.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_apk_signature.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_dex_classes.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_diagnose_launch.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_disable_bitmap_recycle.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_force_true.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_force_type_literal.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_force_window_type.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_inject_broadcast.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_inject_call.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_inject_call_end.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_patch_launcher.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_patch_smali.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_scrub_manifest_permission.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/re_strip_invoke.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/read_image_text.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/readme_assets.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/refbundle.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/refdump.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/repo_audit.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/resource_compile.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/restore_statusbar.sh` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/rtl_guard.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/screenshot_gallery.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/seal_ported.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/sepolicy_matrix.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/source_manifest.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/store_thumbnails.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/svg_review.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_atlas_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_footprint_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_license_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_maxai_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_maxctl_pure.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_platform_commands_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_remote_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_report_summary.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_security_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_tour_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_ui_identity_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/test_update_jvm.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
| `tools/upstream_similarity.py` | MaxManager tooling | Proprietary (All rights reserved) | PROSE_SCOPE | KEEP |
