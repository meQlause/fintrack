package com.meqlause.fintrack.feature.settings

import android.content.Context

internal fun readVersionName(context: Context): String =
    context.packageManager
        .getPackageInfo(context.packageName, 0)
        .versionName
        .orEmpty()
