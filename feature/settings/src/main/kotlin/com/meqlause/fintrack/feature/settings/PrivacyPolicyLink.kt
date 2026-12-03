package com.meqlause.fintrack.feature.settings

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

private const val POLICY_HOST = "github.com"
private const val POLICY_PATH = "/meQlause/fintrack/blob/main/docs/play-store/privacy-policy.md"

internal fun openPrivacyPolicy(context: Context) {
    val policy =
        Uri
            .Builder()
            .scheme("https")
            .authority(POLICY_HOST)
            .path(POLICY_PATH)
            .build()
    val intent = Intent(Intent.ACTION_VIEW, policy).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, R.string.about_no_browser, Toast.LENGTH_SHORT).show()
    }
}
