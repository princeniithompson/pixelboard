# AI STUDIO FIDELITY BLUEPRINT — PixelBoard

This repository is pre-optimized for **Google AI Studio** (< 900 files, zero dropped assets, AI-Studio Gradle 9.3.1 + AGP 9.1.1 + SDK 36 + `debugConfig` signing).

## CRITICAL REBUILD RULES (READ FIRST)
1. **DO NOT invent placeholder graphics or audio when real assets exist!**
   - Load the **exact real images, sprites, backgrounds, UI buttons, fonts, and sound effects** already extracted in `app/src/main/assets/` and `app/src/main/res/`.
   - Check `docs/ASSET_AND_MEDIA_MAP.md` for every image's **exact pixel dimensions (`WxH`)**, audio filename, font, and stage/level data file.
2. **Preserve visual style & feel faithfully:**
   - Match the original app's layout structure, colors (`app/src/main/res/values/colors.xml`), strings (`app/src/main/res/values/strings.xml`), decoded layouts (`docs/original_AndroidManifest.xml`), and exact media assets.
3. **Read the decompiled code before coding:**
   - On-device decompiled Java is in `reference_src/`.
   - If GitHub Actions Cloud JADX has finished running, full PC-grade JADX Java is also in `reference_jadx/`.
4. **Keep the Android Gradle build working:**
   - Replace `app/src/main/java/com/akshaykadam/pixelboard/MainActivity.kt` with the full app implementation.
   - Keep `signingConfigs { create("debugConfig") ... }` pointing to `${rootDir}/debug.keystore`.

## APP & ENGINE SUMMARY
- **App Name:** PixelBoard
- **Package:** `com.akshaykadam.pixelboard` (v18.6.3.1002251336-release-arm64-v8a, code 176071768)
- **Detected Runtime:** Android + Native C/C++ libraries (17 `.so` files)
- **Extracted Audio Files:** 4
- **Extracted Unique Images / Sprites:** 126 (removed 311 duplicate density copies)
- **Extracted Level / Config Data Files:** 137
- **Decompiled App Classes:** 160 (100% exported, 0 obfuscated symbols renamed)
- **Deobfuscated Resource Paths:** 593

## NATIVE LIBRARIES DETECTED
- lib/arm64-v8a/libandroidx.graphics.path.so (10 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libdictation_jni.so (4.0 MB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libexpressive_concepts_model_less_predictor_jni_native.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libfilterframework_jni.so (68 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libgrammar-checker_jni.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libgraphics-core.so (237 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libimage_processing_util_jni.so (31 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libintegrated_shared_object.so (32.4 MB)
- lib/arm64-v8a/libjni_signalinitializer.so (52 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libnative_crash_handler_jni.so (52 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libogg_opus_encoder.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libscam_partition.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libscam_partitioner.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libscam_scorer.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libsurface_util_jni.so (4 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libtenoranimation_jni.so (6.0 MB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libtensorflow_jni.so (33.9 MB)

