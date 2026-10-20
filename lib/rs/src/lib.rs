use jni::JNIEnv;
use jni::objects::{JFloatArray, JObject, ReleaseMode};
use jni::sys::jfloat;

#[unsafe(no_mangle)]
pub extern "system" fn Java_com_wsr_jni_sample_lib_NativeLib_sum(
    mut env: JNIEnv,
    _this: JObject,
    x: JFloatArray,
) -> jfloat {
    unsafe {
        env.get_array_elements(&x, ReleaseMode::NoCopyBack)
            .expect("failed to access source float[]")
    }
    .iter()
    .sum()
}
