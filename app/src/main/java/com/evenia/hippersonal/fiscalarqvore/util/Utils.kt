package com.evenia.hippersonal.fiscalarqvore.util

import android.content.Context

/**
 * Resolve um nome de drawable para seu resource ID em runtime.
 * Exemplo: getDrawableId(context, "pic_1") retorna R.drawable.pic_1
 */
fun getDrawableId(context: Context, name: String): Int {
    return context.resources.getIdentifier(name, "drawable", context.packageName)
}
