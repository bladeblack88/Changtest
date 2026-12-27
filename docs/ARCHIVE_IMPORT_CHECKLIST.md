# Archive Import and Recovery Checklist

Last repository inspection: 2026-12-27

Repository: `bladeblack88/Changtest`, branch `main`.

## Verified repository baseline

The repository root currently contains these APK-derived files:

- `AndroidManifest.xml` — 20,388 bytes
- `classes.dex` — 6,073,624 bytes
- `resources.arsc` — 598,328 bytes

The Android application scaffold and media-port documentation are also present. The root listing does **not** show the complete extracted APK resource tree (for example, the previously inventoried `res/` and `assets/` directories are not present as a full imported set).

## Previously observed archive inventory (historical; must be revalidated)

A previous successful extraction of an archive named `112.rar` was recorded as:

- 731 archive entries including directories
- 692 files
- 137,457,825 total uncompressed bytes
- Resource families included XML, PNG, OGG, WebP, HTML, JSON, fonts, native libraries and ONNX files

This is historical session information, not verification of the currently attached archive. Before importing, compare the current archive's file list and sizes against this baseline. Do not claim a complete import until every file is accounted for.

## Required import procedure

1. Confirm the current `112.rar` attachment is accessible and record its size and SHA-256.
2. Extract into a clean staging directory without flattening the original directory structure.
3. Produce a sorted manifest containing each relative path, byte size and SHA-256.
4. Classify files into Android resources, media assets, documentation, executable/native components and excluded vehicle/voice components.
5. Preserve source notices and license files. Do not silently discard attribution or license text.
6. Import the permitted media-app source resources into the repository in batches that fit GitHub limits. Keep a copy of the complete manifest in `docs/archive-manifest.sha256` (or an equivalent clearly named file).
7. Verify the committed tree against the manifest: file count, total bytes, missing paths, unexpected paths and hashes.
8. Keep excluded voice-assistant, vehicle-control, CAN, climate, fuel and MAX integration components out of the Changtest app build.
9. Record the import commit SHA and verification results here.

## Build status

GitHub Actions run #52158217998 completed successfully on 2026-12-27 for commit `49403170ac122e16c5e43c2864cafd3850b62f0c`. All steps passed, including **Build debug APK** and **Upload debug APK**. The uploaded artifact is `Changtest-debug` (artifact ID `17995012529`, 6,293,362 bytes; SHA-256 `aa2e08b19e83d6395f186fd2c8952e4efedbe265d8fb515d71fd31cf3e232acd`). This build predates the subsequent addition of `StreamPlayerActivity.kt`; a fresh build is required to verify that addition.

Latest workflow: https://github.com/bladeblack88/Changtest/actions/runs/52159249653

Latest release: https://github.com/bladeblack88/Changtest/releases/tag/latest

Direct APK: https://github.com/bladeblack88/Changtest/releases/download/latest/app-debug.apk

Earlier baseline workflow: https://github.com/bladeblack88/Changtest/actions/runs/52158217998

## Current status

- [ ] Current archive re-opened and fingerprinted
- [ ] Full archive extracted
- [ ] Full manifest generated
- [ ] License and attribution files reviewed
- [ ] Allowed source assets imported
- [x] Android CI build passed after StreamPlayerActivity addition (run `52159249653`, commit `ba92b4ef0a1f8817425816b371f17a10dbff2be9`)
- [x] Debug APK artifact uploaded by GitHub Actions (artifact ID `17995748050`, 6,295,627 bytes)
- [x] Latest debug APK published as GitHub Release asset: https://github.com/bladeblack88/Changtest/releases/download/latest/app-debug.apk
- [ ] StreamPlayerActivity connected to a real media catalog and tested with verified stream URLs
- [ ] Repository tree and hashes verified

Do not mark any item complete without a successful, observable result.
