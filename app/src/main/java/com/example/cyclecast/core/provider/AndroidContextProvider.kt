package com.example.cyclecast.core.provider

import android.content.Context
import com.example.cyclecast.domain.provider.ContextProvider

class AndroidContextProvider(
    override val appContext: Context
) : ContextProvider