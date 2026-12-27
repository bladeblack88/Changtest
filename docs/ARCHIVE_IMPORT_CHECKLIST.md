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

## Build status observed during this inspection

The latest visible GitHub Actions run (`Android debug build`, run #15) failed during **Set up Android SDK**. The SDK package installation and Gradle build steps were skipped. Therefore this run did not produce or verify a debug APK. Fix the CI setup failure and rerun the workflow after the source import.

## Current status

- [ ] Current archive re-opened and fingerprinted
- [ ] Full archive extracted
- [ ] Full manifest generated
- [ ] License and attribution files reviewed
- [ ] Allowed source assets imported
- [ ] Repository tree and hashes verified
- [ ] Android CI build passed
- [ ] Debug APK artifact downloaded and checked

Do not mark any item complete without a successful, observable result.
