# Security Audit — MaxManager (local, read-only)

Date (UTC): 2026-12-12. Companion documents: `TOOLS_AND_AUDIT_RESULTS.md` (tool versions, exact commands, classifications) and `SBOM.md` (dependency inventory). This audit modified no source code, installed nothing, and ran no local Android build/test (AGENTS.md §0.10 reserves those to GitHub Actions, whose conclusions were not read here — no Actions pass/fail is claimed). Working-tree note: the tree was dirty at audit start (HEAD `08713eb2`, 30 entries); an external commit `1628b219` appeared mid-audit and the tree was clean before these reports were written. This audit authored none of those changes. Matched secret values were never printed in any log, report, or transcript — classes, locations, and lengths only.

## Scope actually examined

- Rust crates `thermalcore`, `binprofiles`, `binutils`, `manager/src/main/rust` (host-target Clippy + one `cargo check` corroboration).
- Native C sample from `archdaemon/jni` (3 files syntax-checked, 2 clang-tidy-analyzed with `-Iarchdaemon/jni/include -std=c23`).
- Shell scripts: syntax only (`bash -n`, 26 tracked `.sh`). Python tools: parse only (`ast.parse`, 121 tracked `.py`).
- Tracked text files: custom redacted secret-pattern sweep (5954 files, 8 regex classes) — **not** Gitleaks.
- Repo structural/security-adjacent gates: `license_audit.py`, `hardening_guard.py`, `provenance_guard.py`, `jni_symbols.py`, plus `kt_balance`, `code_health`, `i18n_coverage`, `design_tokens` (all exit 0; scopes in `TOOLS_AND_AUDIT_RESULTS.md` §3).
- Dependency manifests for inventory (`SBOM.md`). **No CVE database was queried.**

## Confirmed security-relevant observations

1. **Hard-coded secret material in ported code (owner action).** `redlab/apps/gamespace/src/ported/java/cn/nubia/gamelauncher/util/HTTPUtils.java:19` declares `public static final String SECRET = "[REDACTED]"` (length 20, value withheld). Read context (lines 1–45, redacted): the file is marked `/* loaded from: classes2.dex */`, sits in ported RedLab code, and also declares an adjacent `SECURITY_KEY` constant (not length-measured, never printed) used by `getDigestSign(...)`. Whether either value is live, still accepted by any server, or owned by this project **cannot be determined from the tree** — classified unverified-potential, requiring owner verification/rotation-or-removal. No other hard-coded credential was confirmed: the remaining 10 sweep hits are placeholders, threading-example false positives (`Task.Run` in CSVs), or test-fixture keys in local-server unit tests (see `TOOLS_AND_AUDIT_RESULTS.md` §4).
2. **Unsafe FFI surface is small and documented-poorly, not shown exploitable.** `thermalcore/src/android_ffi.rs` declares `__system_property_get` via `unsafe extern "C"` on Android and provides a host stub returning 0/default (read lines 55–95). The one confirmed issue is documentation-grade: the host stub lacks a `# Safety` section (F-03). No unsafe-block misuse was confirmed from the lines read; a full unsafe audit was **not** performed.
3. **JNI contract layer-1 measured; layer-2 unverified.** `jni_symbols.py --assert` exit 0 reports 23 Kotlin/native declarations with 0 missing/0 orphan declarations, but 0 binaries were present to read, and the gate itself states layer-2 (actual `.so` symbols per ABI) is unverified in this environment. The shipped `zip 9.8.1` / `sha2 0.10.9` usage in `manager/src/main/rust` was inventoried in `SBOM.md`; the crate manifest records the SHA-256 package-integrity design intent. No cryptographic misuse was confirmed or ruled out by this audit's scope.
4. **Release-hardening and licensing gates pass within their scopes.** `hardening_guard.py` exit 0 (obfuscation/shrink/repackaging/keep-rules as recorded by the gate over `manager/app/build.gradle.kts`, ProGuard rules, manifest, build workflow, Rust manifest, gradle properties); `license_audit.py` exit 0 over 6098 tracked files (0 GPL-derived, 0 unknown-license components by the gate's definitions; gate-internal counts 41 Gradle deps / 121 Cargo boxes — see `SBOM.md` for the definition difference vs manual counts); `provenance_guard.py` exit 0 (6098 files, 0 reference paths/fingerprints). These are gate-scope results, not a substitute for dependency CVE scanning.

## Non-defect warnings and a proven false positive

- **Logic/robustness (not security defects):** binutils Clippy `never_loop` compile-under-Clippy failure (`binutils/src/utils/mod.rs:288`; `cargo check` exit 0 — existence-probe idiom, low severity) and thermalcore identical-branch dead guard (`learning.rs:125`). Both are correctness smells the owner may fix; neither was shown to be a vulnerability, and this audit edited nothing.
- **Clang-tidy ArrayBound at `AppLoader.c:108` is a false positive.** Correlated source: `malloc(size + 1)` (line 94), length-checked `fread` (101), `size > 0` guard (88) — `buf[size] = '\0'` is in-bounds.
- **Clang-tidy `fprintf` insecureAPI warnings** (`Main.c:26`, `:82`) are generic hardening warnings; read sites use fixed formats / `%s` to stderr. No buffer defect was confirmed from the lines read.
- Remaining Clippy output is style-class warnings (collapsible `if`, `Default` suggestions, test `vec!`/constant asserts) — enumerated in `TOOLS_AND_AUDIT_RESULTS.md`, none treated as a security finding.

## Negative results (with their exact limits)

- Secret-pattern sweep: 0 hits for private-key-block, AWS, GitHub-token, Slack-token, Google-API-key, and Bearer-literal classes **under the 8 regexes used**, over tracked text <1 MB. This is not a Gitleaks run; unknown formats, high-entropy strings, git history, and untracked files were not covered.
- `bash -n` 26/26 and `ast.parse` 121/121 pass syntax/parse only. ShellCheck-rule and Ruff-rule violations are **unverified** (tools absent; `.shellcheckrc` files exist at `.github/scripts/` and `mainfiles/`).
- Native clang sample (3 syntax PASS with correct include path; 2 tidy runs exit 0 after correlation) covers host headers only — the full tree (64 `.c`, 5 `.cpp`) under the real NDK (`-std=c23 -Werror -pedantic-errors -flto` per `archdaemon/jni/Android.mk`) is **unverified**. No NDK is installed here (`~/android-sdk` has `platforms/android-36`, no `ndk/`; `ANDROID_HOME` unset), and no `compile_commands.json` exists.

## Unverified — explicitly not assessed

Dependency CVEs (no Trivy/Grype/OSV this session — absent tools, correctly not claimed); Kotlin/Java/XML compilation, unit tests, R8 and APK output (no local build per AGENTS §0.10; GitHub Actions conclusions not read); JNI layer-2 binary symbols; AndroidManifest permissions/behavior beyond gate scopes; SELinux, boot, sysfs-write and device behavior on hardware; Semgrep/CodeQL rule coverage (absent, no workflow wiring — grep of `.github/workflows/` for all requested scanner names returned 0 hits); per-component licenses beyond the GPL gate's scope; runtime behavior of F-01/F-02.

## Recommendations (not performed — this audit is read-only)

1. Owner: verify whether the RedLab `HTTPUtils` `SECRET`/`SECURITY_KEY` values are live; rotate if so, otherwise remove or document. Re-run a real Gitleaks (working tree + history) once available.
2. Owner (code, separate change): resolve the binutils `never_loop` (e.g. `.next().is_some()`), the thermalcore identical-branch intent, and the missing `# Safety` docs.
3. CI (where installs are sanctioned, per the AGENTS §0.10 Actions model): wire Gitleaks, Semgrep, ShellCheck, Ruff, a CVE scanner (Trivy/Grype), Syft for artifact SBOMs, and CodeQL; run full-tree clang-tidy with `compile_commands.json` under the NDK; run `jni_symbols.py --require-binaries` where `.so` files exist. None of these is wired today (measured 0 workflow hits).

## Verification status

Measured this session: 8/8 repo gates exit 0; Clippy over 4 crates (1 lint-error, 70 style warnings total per logs); `cargo check` binutils exit 0; clang syntax 3/3 sampled PASS; clang-tidy 2 sampled files exit 0 with correlated results above; `bash -n` 26/26; `ast.parse` 121/121; secret sweep 5954 files / 11 hits / 0 high-signal classes. Everything in "Unverified" above remains unverified. Companion details and exact commands: `TOOLS_AND_AUDIT_RESULTS.md`; inventory: `SBOM.md`.
