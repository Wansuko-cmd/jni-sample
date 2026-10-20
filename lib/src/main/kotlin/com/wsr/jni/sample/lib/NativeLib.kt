package com.wsr.jni.sample.lib

import java.nio.file.Files
import java.nio.file.StandardCopyOption

private const val LIB_NAME = "libjnisample"

class NativeLib {
    external fun sum(a: FloatArray): Float

    companion object {
        init {
            // jarファイル内に保存したsoファイルを一時ファイルに書き出し
            val lib = Files
                .createTempFile(LIB_NAME, ".so")
                .also { tmp ->
                    NativeLib::class.java
                        .getResourceAsStream("/$LIB_NAME.so")!!
                        .use { Files.copy(it, tmp, StandardCopyOption.REPLACE_EXISTING) }
                }

            // 一時ファイルに書き出したsoファイルを読み込み
            System.load(lib.toAbsolutePath().toString())
        }
    }
}
