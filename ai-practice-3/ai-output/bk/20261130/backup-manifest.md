# Backup Manifest

- 作業日時: 2026-12-01 05:56:37
- 対象練習番号: ai-practice-3
- バックアップ目的: 生成作業前の既存spec/src/Stepファイル退避および生成後スナップショット保存

## before
- Step1.md
- Step2.md
- Step3.md
- Step4.md
- spec/（既存がある場合）
- src/（既存Androidプロジェクト）

## generated
- Step1.md
- Step2.md
- spec/
- src/

## 除外
- ai-output/history/ はバックアップ対象外
