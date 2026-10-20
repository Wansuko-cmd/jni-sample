# jni-sample

Kotlin/JVMからJNIを使ってネイティブコード（C++ / Rust）を呼び出すサンプルです。

## 構成

```
.
├── lib/                 JNIでネイティブコードを呼び出すライブラリ
│   ├── src/main/kotlin/ Kotlin側（external関数の定義・共有ライブラリの読み込み）
│   └── rs/              Rust側（共有ライブラリの実装）
└── sample/              libを呼び出すmain関数
```

- `lib/rs`を`cargo build`すると`libjnisample.so`が生成されます
- `libjnisample.so`はGradleによって`lib`のresourceに含まれます
- 実行時はresourceから一時ファイルに書き出したうえで`System.load`で読み込みます

## 段階ごとのコード

記事の流れに合わせて、動作する状態のコミットを段階ごとに示しています。
`git checkout <コミット>`でその時点のコードを確認できます。

| 段階 | 内容 | コミット | 動作確認 |
|:--|:--|:--|:--|
| C++版 | Javaでnativeメソッドを定義し、C++で実装 | `054f7dd` | [workflow](https://github.com/Wansuko-cmd/jni-sample/actions/runs/39454301752) |
| Kotlin版 | JavaのコードをKotlinに書き換え | `579c2db` | [workflow](https://github.com/Wansuko-cmd/jni-sample/actions/runs/39455228168) |
| Rust版 | 共有ライブラリの生成をRustに置き換え | `eb27b09` | [workflow](https://github.com/Wansuko-cmd/jni-sample/actions/runs/39458784577) |

C++版・Kotlin版を実行する場合は、`cargo build`の代わりに`make -C lib/cpp`で共有ライブラリをビルドしてください（g++とmakeが必要です）。
