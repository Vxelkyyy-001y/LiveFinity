plugins {
    id("com.android.application") version "8.10.1" apply false
    id("org.jetbrains.kotlin.android") version "2.1.20" apply false
    // Chaquopy 17.0.0 is used because its plugin marker is confirmed on Maven Central.
    // It supports Python 3.14 and Android Gradle Plugin 8.10.1.
    id("com.chaquo.python") version "17.0.0" apply false
}
