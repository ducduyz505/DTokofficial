package app.morphe.patches.tiktok.core

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.fingerprint.MethodFingerprint
import app.morphe.patcher.patch.BytecodeContext
import app.morphe.patcher.patch.BytecodePatch
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.annotation.CompatiblePackage
import app.morphe.patcher.patch.annotation.Patch

// 1. Fingerprint cho quảng cáo và tải video
object FeedAdCheckFingerprint : MethodFingerprint(
    returnType = "Z",
    strings = listOf("is_ads")
)

object DisableDownloadFingerprint : MethodFingerprint(
    returnType = "Z",
    strings = listOf("disable_download", "prevent_download")
)

object WatermarkFlagFingerprint : MethodFingerprint(
    returnType = "Z",
    strings = listOf("watermark", "need_watermark")
)

// 2. Patch 1: Chặn quảng cáo luồng feed
@Patch(
    name = "DTok Hide Feed Ads",
    description = "Ẩn quảng cáo trong luồng feed TikTok",
    compatiblePackages = [CompatiblePackage("com.zhiliaoapp.musically")]
)
@Suppress("unused")
object HideFeedAdsPatch : BytecodePatch(
    setOf(FeedAdCheckFingerprint)
) {
    override fun execute(context: BytecodeContext) {
        val method = FeedAdCheckFingerprint.result?.mutableMethod
            ?: throw PatchException("Không khớp được FeedAdCheckFingerprint.")

        method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}

// 3. Patch 2: Mở khóa tải video và tắt watermark
@Patch(
    name = "DTok Download Video No Watermark",
    description = "Mở khóa tải video bị chặn và tắt gắn watermark khi lưu",
    compatiblePackages = [CompatiblePackage("com.zhiliaoapp.musically")]
)
@Suppress("unused")
object DownloadVideoNoWatermarkPatch : BytecodePatch(
    setOf(DisableDownloadFingerprint, WatermarkFlagFingerprint)
) {
    override fun execute(context: BytecodeContext) {
        val disableDownload = DisableDownloadFingerprint.result?.mutableMethod
            ?: throw PatchException("Không khớp được DisableDownloadFingerprint.")
        disableDownload.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )

        val watermark = WatermarkFlagFingerprint.result?.mutableMethod
            ?: throw PatchException("Không khớp được WatermarkFlagFingerprint.")
        watermark.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return v0
            """
        )
    }
}