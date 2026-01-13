package com.plcoding.switchlanguagekmp

import java.util.Locale

actual fun getDefaultLocale(): String {
    return Locale.getDefault().toString()
}