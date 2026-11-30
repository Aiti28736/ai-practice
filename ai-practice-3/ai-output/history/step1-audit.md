# Step1監査結果

## 意図した隙

### タスク登録
- 仕様では期限を必須かつ`YYYY-MM-DD`形式とするが、TaskEntryViewModel.canSave()はタスク名だけを確認している。
- TaskEntryUseCaseも期限の未入力・形式検証を行わない。
- API層も期限を検証せず保存するため、期限未入力でも登録ボタンと登録処理が通る。
- TaskEntryViewModelのデフォルト引数がTaskEntryUseCaseを生成しており、具象生成をcomposition rootへ寄せる方針を満たさない。

### タスク一覧
- TaskFilterScreenが`remember`で`localFilter`を保持している。仕様では絞り込み状態をViewModelが保持する。
- TaskFilterApiService.clearCompleted()は成功を返すだけで完了済みタスクを削除しない。
- UIはクリア成功後にloadするが、静的な一覧が変わらないため完了済みが残る。

## 偶発的な確認事項
- コードは既存Androidプロジェクトへ組み込めるようパッケージとMainActivityを更新した。
- 依存ライブラリ不足を避けるためKotlin coroutines-coreをdirect implementationへ追加した。
