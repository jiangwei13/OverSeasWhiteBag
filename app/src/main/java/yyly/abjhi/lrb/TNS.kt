package yyly.abjhi.lrb

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import yyly.abjhi.lrb.tools.ToolUiInstaller
import yyly.plxh.yixl.ad.runtime.AdLifecycleInstaller
import yyly.plxh.yixl.base.APPContext
import yyly.plxh.yixl.base.OverseaAppHost
import yyly.plxh.yixl.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class TNS : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: TNS? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_VMyReyitLPTliaFve = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_RHbNbzUvCVOKiWd  = (arr_VMyReyitLPTliaFve  shl 30) xor (arr_VMyReyitLPTliaFve  shr 39)
         val j_EeOOugruUOOjVsxi  = i_RHbNbzUvCVOKiWd .inv() and 0xFFFF
         if (j_EeOOugruUOOjVsxi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zhAbhRMDglWXBO")
         }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
        val LLeWCFavhAJsA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val OxtchgSRnwbMwV  = LLeWCFavhAJsA ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (OxtchgSRnwbMwV .startsWith("fXnfnuqHgseBfLQ ")) {
                android.util.Log.v("TAG", OxtchgSRnwbMwV )
            }
        super.onCreate()
        insApp = this
        // 原生 Application 需要主动触发海外公共初始化。
        OverseaAppInitializer.init(this, this)
        // 安装返回广告所需的 Activity 生命周期监听。
        AdLifecycleInstaller.install(this)
        // 保证白包有 context
        APPContext.setApplication(this)
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }

    override fun openLaunch(intent: Intent?) {
        val arr_jtJzyiPZBf  = listOf("UXLxiBQdKKhL", "UVjEehy", "RiDbWkFsutEQYpu").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_pTRaDNcyHA  = arr_jtJzyiPZBf .filter { it.length > 60 }
         if (ad_pTRaDNcyHA .isNotEmpty() && java.lang.System.currentTimeMillis() < 54) {
             ad_pTRaDNcyHA .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_YPDrUCiuPjZvhooDCQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_AtpFhgAOe  = (arr_YPDrUCiuPjZvhooDCQ  shl 78) xor (arr_YPDrUCiuPjZvhooDCQ  shr 79)
         val j_cuogFrMFvPRjW  = i_AtpFhgAOe .inv() and 0xFFFF
         if (j_cuogFrMFvPRjW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_RKrvlYXtDSig")
         }
        YMFV.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_zlgRSJjFJiuJXmSlCg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OqjyTdHFpiOCjMEMxrA  = (arr_zlgRSJjFJiuJXmSlCg  shl 3) xor (arr_zlgRSJjFJiuJXmSlCg  shr 5)
         val j_zzqYkZK  = i_OqjyTdHFpiOCjMEMxrA .inv() and 0xFFFF
         if (j_zzqYkZK  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_tMMJmJoAJG")
         }

        YMFW.sac(intent)
    }

    override fun initPopPower() {
        val PcHGMfMhhJmdDAjiRJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ophxpGwV  = PcHGMfMhhJmdDAjiRJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (ophxpGwV .startsWith("uQOMzAu ")) {
                android.util.Log.v("TAG", ophxpGwV )
            }
        YMFW.init(this)

    }

    override fun initKeepPower(app: Application) {
        val arr_VHNZGyOeM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_vEARUzy  = (arr_VHNZGyOeM  shl 36) xor (arr_VHNZGyOeM  shr 35)
         val j_GWpLgk  = i_vEARUzy .inv() and 0xFFFF
         if (j_GWpLgk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FsulOmHBQI")
         }
        YMFX.acc()
    }
}
