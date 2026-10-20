#include "com_wsr_jni_sample_lib_NativeLib.h"

JNIEXPORT jfloat JNICALL Java_com_wsr_jni_sample_lib_NativeLib_sum
  (JNIEnv *env, jobject, jfloatArray x) {
    // 配列xの先頭ポインタを取得
    jfloat *x_ptr = env->GetFloatArrayElements(x, nullptr);
    jsize len = env->GetArrayLength(x);

    jfloat acc = 0;
    for (jsize i = 0; i < len; i++) {
        acc += x_ptr[i];
    }

    // C++側での参照を解放する
    env->ReleaseFloatArrayElements(x, x_ptr, JNI_ABORT);

    return acc;
}
