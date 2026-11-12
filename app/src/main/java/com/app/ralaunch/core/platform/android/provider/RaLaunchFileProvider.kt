package com.app.ralaunch.core.platform.android.provider

import android.content.Context
import androidx.core.content.FileProvider

/**
 * RaLaunch 文件提供器
 */
class RaLaunchFileProvider : FileProvider() {
    companion object {
        /** 与 Manifest 中的 `${applicationId}.fileprovider` 保持一致，兼容 debug 共存包名 */
        fun authority(context: Context): String = "${context.packageName}.fileprovider"
    }
}
