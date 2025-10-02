package com.example.cyclecast.core.provider

import android.content.Context
import com.example.cyclecast.domain.provider.ResourceProvider

class AndroidResourceProvider(
    private val context: Context
) : ResourceProvider {

    override fun getString(resId: Int, vararg args: Any): String = context.getString(resId, *args)
}