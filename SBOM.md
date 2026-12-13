# SBOM — MaxManager (manual manifest inventory)

Date (UTC): 2026-12-12. **Generation disclosure:** this is a manual inventory parsed this session from the named manifests with Python `tomllib` (full parse in session evidence `/tmp/audit/sbom-inventory.log`, not committed) plus read build files. It is **not** Syft output (Syft: not installed, not run — see `TOOLS_AND_AUDIT_RESULTS.md`), claims no SPDX validity, and was produced offline: no CVE/license databases were queried. Per-row **License = unverified offline** unless stated; the repo gate `license_audit.py --assert` passed this session within its GPL-focused scope (6098 tracked files, 0 GPL/unknown by gate definitions) — that is not per-component license verification. Canonical in-repo license record: `THIRD_PARTY_NOTICES.md`. Gradle transitive resolution was **not** performed (no local build per AGENTS §0.10) — Gradle rows are direct/declared dependencies only. Cargo rows distinguish *direct* (manifest) from *lockfile-listed* (includes platform/transitive crates not necessarily shipped to Android).

## Toolchain / build inputs (measured)

| Component | Version / fact | Source |
|---|---|---|
| Gradle wrapper | 9.5.1-bin (`distributionUrl=...gradle-9.5.1-bin.zip`) ×2 | `manager/gradle/wrapper/gradle-wrapper.properties`, `redlab/gradle/wrapper/...` |
| AGP / Kotlin / KSP | 9.2.0 / 2.3.10 / 2.3.10 | `manager/gradle/libs.versions.toml` `[versions]` |
| Compose BOM | 2025.10.01 (manages Compose rows marked BOM below) | same |
| NDK modules | `archdaemon` (module `sys.maxmanager-service`), `maxfx`, `preloadbin` via `Android.mk`/`Application.mk`; archdaemon flags `-std=c23 -Wall -Wextra -Werror -pedantic-errors -O2 -fPIC -flto`, `-llog` | `archdaemon/jni/Android.mk`, `maxfx/jni/Android.mk`, `preloadbin/jni/Android.mk` |
| Rust crates | editions 2024 (`thermalcore`, `binprofiles`, `binutils`), 2021 (`manager_native` cdylib); host toolchain measured cargo/rustc 1.99.0 (CI toolchain unverified) | 4× `Cargo.toml` |
| Python | runtime stdlib-only per skill requirements comment (declared "Python 3.10+ required"); host measured 3.14.4 | `.opencode/skills/ui-styling/scripts/requirements.txt` |
| CI actions (build.yml, versions as pinned) | `actions/checkout@v6.0.2`, `nttld/setup-ndk@v1.6.0`, `dtolnay/rust-toolchain@stable`, `Swatinem/rust-cache@v2`, `actions/cache@v4`, `actions/setup-java@v5`, `gradle/actions/setup-gradle@v6`, `android-actions/setup-android@v3`, `actions/setup-node@v4`, `actions/upload-artifact@v4/v7`, `hendrikmuhs/ccache-action@v1.2` | `.github/workflows/build.yml` (grep-measured lines) |

## Gradle — version catalog (`manager/gradle/libs.versions.toml`: 48 library aliases, 6 plugins)

Plugins: `com.android.application` 9.2.0 · `org.jetbrains.kotlin.android` 2.3.10 · `org.jetbrains.kotlin.plugin.compose` 2.3.10 · `stringfog` 5.1.0 · `org.jetbrains.kotlin.plugin.serialization` 2.3.10 · `com.google.devtools.ksp` 2.3.10.

Libraries (alias → module@version; `ref` = `[versions]` key; BOM = managed by Compose BOM 2025.10.01):

| Alias | Module | Version | License |
|---|---|---|---|
| material | com.google.android.material:material | ref material=1.14.0 | unverified offline |
| androidx-core-splashscreen | androidx.core:core-splashscreen | 1.2.0 | unverified offline |
| androidx-glance-appwidget | androidx.glance:glance-appwidget | 1.2.0 | unverified offline |
| compose-markdown | com.github.jeziellago:compose-markdown | 0.7.2 | unverified offline |
| junit | junit:junit | 4.13.2 | unverified offline |
| androidx-junit | androidx.test.ext:junit | 1.3.0 | unverified offline |
| hiddenapibypass | (module alias in catalog) | 6.1 | unverified offline |
| apksig | (module alias in catalog) | 9.2.0 | unverified offline* |
| ansi-library / ansi-library-ktx | (module aliases) | 1.2.1 | unverified offline |
| androidx-transition | androidx.transition:transition | 1.7.1 | unverified offline |
| androidx-compose-animation / -core / foundation / material / material3 / ui / ui-text-google-fonts / ui-tooling(-preview) / icons-extended | androidx.compose.* | BOM / material3 1.4.0 | unverified offline |
| androidx-activity-compose | androidx.activity:activity-compose | 1.11.0 | unverified offline |
| androidx-lifecycle-runtime-compose / -service / -viewmodel-compose | androidx.lifecycle:* | 2.9.4 | unverified offline |
| androidx-navigation-compose | androidx.navigation:navigation-compose | 2.9.4 | unverified offline |
| androidx-appcompat | androidx.appcompat:appcompat | 1.8.0 | unverified offline |
| androidx-compose-bom | androidx.compose:compose-bom | 2025.10.01 | unverified offline |
| material-kolor | com.materialkolor:material-kolor | 5.0.0-alpha07 | unverified offline |
| io-coil-kt-coil-compose / coil-gif | io.coil-kt:* | 2.7.0 | unverified offline |
| media3-exoplayer / media3-ui | androidx.media3:* | 1.3.0 | unverified offline |
| me-zhanghai-android-appiconloader-coil | me.zhanghai.android.appiconloader:appiconloader-coil | 1.5.0 | unverified offline |
| yalantis-ucrop | com.github.yalantis:ucrop | 2.2.11-native | unverified offline |
| stringfog-xor | com.github.megatronking.stringfog:xor | 5.0.0 | unverified offline |
| haze / haze-blur / haze-materials | (module aliases) | 2.0.0-alpha02 | unverified offline |
| androidx-documentfile | androidx.documentfile:documentfile | 1.1.0 | unverified offline |
| shizuku-api / shizuku-provider | dev.rikka.shizuku:* | 13.1.5 | unverified offline |
| com-github-topjohnwu-libsu-core/-service/-io | com.github.topjohnwu.libsu:* | 6.0.0 | unverified offline |
| kotlinx-serialization-json | org.jetbrains.kotlinx:kotlinx-serialization-json | 1.11.0 | unverified offline |

\* The catalog comment records apksig as Google's Apache-2.0 verifier aligned to AGP 9.2.0 — recorded here as an in-repo comment, not independently license-verified this audit.

Direct `manager/app` dependencies read at `manager/app/build.gradle.kts:564–638` use the catalog above (Compose BOM platform, material3, navigation-compose, glance, coil, libsu, shizuku, activity-compose, lifecycle, ucrop, appcompat, transition, kotlinx-serialization-json, ansi, hiddenapibypass, apksig, coil-gif, haze×3, material-kolor, documentfile) **plus hard-coded extras**: `com.google.dagger:hilt-android:2.59.2`, `ksp("com.google.dagger:hilt-compiler:2.59.2")`, `androidx.hilt:hilt-navigation-compose:1.2.0` — note the catalog also defines `hilt = 2.60.1`; both are reported as-found, the discrepancy is not adjudicated here. Other modules read as-found: `redlab/hardware/build.gradle.kts:21–24` — org.json:json:20240303, kotlinx-serialization-json:1.7.3, kotlinx-coroutines-android:1.9.0, androidx.annotation:1.9.1; top-level `app/build.gradle.kts:65–86` — compose ui/foundation 1.11.0, material3 1.5.0-alpha14, activity-compose 1.13.0, core-ktx 1.18.0, coroutines-android 1.9.0, tracing 1.3.0, savedstate(-compose) 1.4.0, collection-ktx 1.6.0, transition 1.7.1, dynamicanimation 1.1.0, material-ripple 1.11.0-alpha05, serialization-core 1.11.0 (labelled by path only; shipped-vs-legacy status not asserted).

## Cargo — direct dependencies (manifests) and lockfile inventory

| Crate | Direct dependencies (declared) | Lockfile packages |
|---|---|---|
| `thermalcore` (rianixia-thermalcore 2.0.0) | nix 0.30 (poll,time) · inotify 0.11.0 · serde 1.0 (derive) · bincode 2.0.1 (serde) · signal-hook 0.3 · chrono 0.4 (serde) · sysinfo 0.37.2 · serde_json 1.0 | 83 |
| `binprofiles` (maxmanager-profilesettings 1.0.0) | glob 0.3.1 (lock resolves 0.3.3) | 2 |
| `binutils` (maxmanager-utilityconf 1.0.0) | glob 0.3.1 (lock resolves 0.3.3) | 2 |
| `manager/src/main/rust` (maxmanager_native 0.1.0, cdylib) | jni 0.21.1 · ndarray 0.15 · sha2 0.10 · lazy_static 1.4 · serde 1.0 (derive) · serde_json 1.0 · zip 9 (default-features=false, deflate-flate2-zlib-rs) | 78 |

Lockfile-listed packages (name version; includes platform/transitive crates such as `windows-*`, `wasm-bindgen`, `js-sys`, which are lock completeness, **not** Android shipment):

- **thermalcore/Cargo.lock (83):** android_system_properties 0.1.5, autocfg 1.5.0, bincode 2.0.1, bincode_derive 2.0.1, bitflags 2.10.0, bumpalo 3.19.0, cc 1.2.43, cfg-if 1.0.4, cfg_aliases 0.2.1, chrono 0.4.42, core-foundation-sys 0.8.7, find-msvc-tools 0.1.4, futures-core 0.3.31, iana-time-zone 0.1.64, iana-time-zone-haiku 0.1.2, inotify 0.11.0, inotify-sys 0.1.5, itoa 1.0.15, js-sys 0.3.82, libc 0.2.177, log 0.4.28, memchr 2.7.6, mio 1.1.0, nix 0.30.1, ntapi 0.4.1, num-traits 0.2.19, objc2-core-foundation 0.3.2, objc2-io-kit 0.3.2, once_cell 1.21.3, pin-project-lite 0.2.16, proc-macro2 1.0.103, quote 1.0.41, rianixia-thermalcore 2.0.0, rustversion 1.0.22, ryu 1.0.20, serde 1.0.228, serde_core 1.0.228, serde_derive 1.0.228, serde_json 1.0.145, shlex 1.3.0, signal-hook 0.3.18, signal-hook-registry 1.4.6, socket2 0.6.1, syn 2.0.108, sysinfo 0.37.2, tokio 1.48.0, unicode-ident 1.0.26→1.0.22 (lock: 1.0.22), unty 0.0.4, virtue 0.0.18, wasi 0.11.1+wasi-snapshot-preview1, wasm-bindgen 0.2.105 (+macro/support/shared 0.2.105), winapi 0.3.9, winapi-* 0.4.0, windows 0.61.3, windows-collections 0.2.0, windows-core 0.61.2/0.62.2, windows-future 0.2.1, windows-implement 0.60.2, windows-interface 0.59.3, windows-link 0.2.1, windows-numerics 0.2.0, windows-result 0.3.4/0.4.1, windows-strings 0.4.2/0.5.1, windows-sys 0.60.2/0.61.2, windows-targets 0.53.5, windows-threading 0.1.0, windows_*_gnullvm/msvc 0.53.1.
- **binprofiles/Cargo.lock (2):** glob 0.3.3, maxmanager-profilesettings 1.0.0. **binutils/Cargo.lock (2):** glob 0.3.3, maxmanager-utilityconf 1.0.0.
- **manager/src/main/rust/Cargo.lock (78):** autocfg 1.5.1, bitflags 2.13.2, block-buffer 0.10.4, bumpalo 3.20.4, bytes 1.12.1, cesu8 1.1.0, cfg-if 1.0.5, cfg_aliases 0.2.2, combine 4.6.8, constant_time_eq 0.6.1, cpufeatures 0.2.17, crc32fast 1.5.2, crypto-common 0.1.7, digest 0.10.7, equivalent 1.0.2, flate2 1.1.10, generic-array 0.14.7, getrandom 0.4.3, hashbrown 0.17.1, indexmap 2.14.2, itoa 1.0.18, jni 0.21.1, jni-sys 0.3.1 + 0.4.1, jni-sys-macros 0.4.1, js-sys 0.3.107, lazy_static 1.5.0, libc 0.2.190, log 0.4.34, matrixmultiply 0.3.11, maxmanager_native 0.1.0, memchr 2.8.3, ndarray 0.15.6, nix 0.32.0, num-complex 0.4.6, num-integer 0.1.47, num-traits 0.2.19, proc-macro2 1.0.107, quote 1.0.47, r-efi 6.0.0, rawpointer 0.2.1, rustversion 1.0.23, same-file 1.0.6, serde 1.0.229, serde_core 1.0.229, serde_derive 1.0.229, serde_json 1.0.151, sha2 0.10.9, syn 2.0.119 + 3.0.6, thiserror 1.0.69, thiserror-impl 1.0.69, typed-path 0.13.0, typenum 1.20.1, unicode-ident 1.0.26, version_check 0.9.5, walkdir 2.5.0, wasm-bindgen 0.2.130 (+macro/support/shared 0.2.130), winapi-util 0.1.11, windows-link 0.2.1, windows-sys 0.45.0/0.61.2, windows-targets 0.42.2, windows_* 0.42.2, zeroize 1.9.2, zeroize_derive 1.5.0, zip 9.8.1, zlib-rs 0.6.8, zmij 1.0.23.

Manifest-recorded rationale (not independently verified): `manager/src/main/rust/Cargo.toml` comments record the `zip` floor/history (Dependabot: critical `GHSA-m665-v7pm-7grj` fixed in 9.0.5; lock resolves 9.8.1) and the `sha2` choice for package-integrity comparison; the same manifest sets `strip`, `panic="abort"`, `debug=false` for the shipped cdylib.

## Python, native vendored, and count cross-check

- Python (dev/test only, `.opencode` skill): `pytest>=8.0.0`, `pytest-cov>=4.1.0`, `pytest-mock>=3.12.0` (main requirements) and `pytest>=7.4.0` variant (`scripts/tests/requirements.txt`) — both reported as-found. No Python runtime dependencies declared (stdlib-only per file comment).
- Native/vendored: no package manager; `maxfx/jni/Android.mk` references vendored `third_party/libfmq` and copied `libbinder_ndk_cpp` headers (read comments) — licenses for vendored copies **unverified here**; see `THIRD_PARTY_NOTICES.md`.
- **Count cross-check (both numbers reported, neither asserted canonical):** manual parse = 48 catalog library aliases + hard-coded extras, and 165 Cargo.lock entries (83+2+2+78, incl. platform/transitive). The `license_audit.py` gate internally reported "41 Gradle deps · 121 Cargo boxes" — a different counting definition inside that gate (its own parsed dependency/box set). The delta is definitional (aliases vs resolved direct deps; lock entries vs gate boxes), not evidence of missing rows in either count.
- **Gaps:** Gradle transitive tree unverified (no resolution/build performed); BOM-managed Compose versions resolve via BOM 2025.10.01 and are not individually expanded; artifact-level SBOM (APK/`.so` contents) requires Syft + built artifacts — not produced. CVE status for every row above: **unverified** (no Trivy/Grype/OSV run; tools absent and not installed).
