package org.openprojectx.utils

class StringUtils {

    fun capitalize(str: String): String {
        return str.replaceFirstChar { it.uppercase() }
    }

    fun isBlank(str: String): Boolean {
        return str.isBlank()
    }
}