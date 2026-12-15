package app.template.patches.tiktok

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.patch
import app.morphe.patcher.string

private val TIKTOK_COMPATIBILITY = Compatibility(
    name = "TikTok",
    packageName = "com.zhiliaoapp.musically",
    apkFileType = ApkFileType.APK,
    appIconColor = 0x000000,
    targets = listOf(
        AppTarget(version = "48.1.3", isExperimental = true),
        AppTarget(version = null, isExperimental = true)
    )
)

internal object FeedAdCheckFingerprint : Fingerprint(
    returnType = "Z",
    filters = listOf(
        string("is_ads")
    )
)

internal object DisableDownloadFingerprint : Fingerprint(
    filters = listOf(
        string("disable_download")
    )
)

internal object WatermarkFlagFingerprint : Fingerprint(
    filters = listOf(
        string("need_watermark")
    )
)

@Suppress("unused")
val hideFeedAdsPatch = patch(
    name = "DTok Hide Feed Ads",
    description = "Ẩn quảng cáo trong luồng feed TikTok.",
    default = true
) {
    compatibleWith(TIKTOK_COMPATIBILITY)

    execute {
        FeedAdCheckFingerprint.methodOrNull?.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

@Suppress("unused")
val downloadVideoNoWatermarkPatch = patch(
    name = "DTok Download Video No Watermark",
    description = "Mở khóa tải video và tắt gắn watermark khi lưu.",
    default = true
) {
    compatibleWith(TIKTOK_COMPATIBILITY)

    execute {
        DisableDownloadFingerprint.methodOrNull?.let { method ->
            if (method.returnType == "Z") {
                method.addInstructions(
                    0,
                    """
                        const/4 v0, 0x0
                        return v0
                    """
                )
            }
        }

        WatermarkFlagFingerprint.methodOrNull?.let { method ->
            if (method.returnType == "Z") {
                method.addInstructions(
                    0,
                    """
                        const/4 v0, 0x0
                        return v0
                    """
                )
            }
        }
    }
}
