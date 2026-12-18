# Parin-OCR

Persian & English offline OCR for Android.

**Developer:** پَرین مشعلچیان (Parin Mashalchian)  
**License:** GNU General Public License v3.0  
**Copyright:** © 2027 Parin Mashalchian

## Planned features
- Offline Persian and English text recognition
- Image import and camera capture
- Editable OCR result with copy, select-all, and share actions
- Persian RTL and English LTR support
- Swiss Design-inspired interface
- Local settings and optional processing history

## OCR architecture
- Persian: Ketab OCR (iw4p/ketab-ocr), subject to integration and on-device compatibility testing.
- English: PaddleOCR PP-OCRv5 mobile recognition, subject to ONNX export/runtime validation.
- Image preprocessing and text-line detection are required; recognition models alone do not constitute a complete OCR pipeline.

## Build status
The repository is being initialized. A distributable APK will be published only after the Android app and its offline OCR models are implemented and a GitHub Actions build succeeds.

## Third-party notices
Third-party model weights and dependencies retain their respective licenses. Verify and include all required notices before redistribution.
