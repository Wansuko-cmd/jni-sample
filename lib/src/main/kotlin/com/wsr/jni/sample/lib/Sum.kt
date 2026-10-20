package com.wsr.jni.sample.lib

private val nativeLib = NativeLib()

fun sum(values: FloatArray): Float = nativeLib.sum(values)
