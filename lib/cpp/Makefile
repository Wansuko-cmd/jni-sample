.PHONY: build clean

build:
	mkdir -p build
	$(CXX) -shared -fPIC \
        -I"$(JAVA_HOME)/include" \
        -I"$(JAVA_HOME)/include/linux" \
        "src/com_wsr_jni_sample_lib_NativeLib.cpp" \
        -o build/libjnisample.so

clean:
	rm -rf build
