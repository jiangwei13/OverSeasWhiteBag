package eih.jjn.anvv

import android.app.Application
import android.content.Context
import eih.jjn.anvv.tools.ToolUiInstaller

// 【临时移除 oversea_base_module】纯净版为普通 Application，原实现块注释备份在文件底部，回插时恢复
class FXJ : Application() {

    companion object {
        @JvmStatic
        var insApp: FXJ? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_aaVMukIBZPQIqpwM  = listOf("pSkyNqTKZOVUjqiOna", "jfPsxTZFBno", "wQFOZBttPqUAaYPfne").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_wRydwBBsEotK  = arr_aaVMukIBZPQIqpwM .filter { it.length > 70 }
         if (ad_wRydwBBsEotK .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_wRydwBBsEotK .forEach { _ ->  }
         }
        super.attachBaseContext(base)
    }

    override fun onCreate() {
        val SatSwSDqEMESVsYwnY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val XIUqGfsOPGpdNqAYp  = SatSwSDqEMESVsYwnY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (XIUqGfsOPGpdNqAYp .startsWith("fhJVOnNY ")) {
                android.util.Log.v("TAG", XIUqGfsOPGpdNqAYp )
            }
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }
}

/* 【临时移除 oversea_base_module】以下为带广告版本的原实现，回插 oversea_base_module 时恢复
import android.content.Intent
import android.os.Build
import android.os.Bundle
import eih.uiqui.iug.base.APPContext
import eih.uiqui.iug.base.OverseaAppHost
import eih.uiqui.iug.base.OverseaAppInitializer
import eih.uiqui.iug.ad.runtime.AdLifecycleInstaller

class FXJ : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: FXJ? = null
    }

    override fun attachBaseContext(base: Context?) {
           val fsJbImMGkkKIsj : Any = if (kotlin.random.Random.nextBoolean()) 80 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zjxiZbvjbIdeZyA  = (fsJbImMGkkKIsj  as? String)?.reversed() ?: "QPAKLWchyxhnULCB_-848853608"

        if (zjxiZbvjbIdeZyA  == "ZBNrvqyFG") {
            java.lang.System.out.print(zjxiZbvjbIdeZyA )
        }
        super.attachBaseContext(base)
        UTAG.initVmp()
        UTAH.initVmp()
    }

    override fun onCreate() {
        val IzgPwNfUgCodNMEYfo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KfPAwxMXmdBZV  = IzgPwNfUgCodNMEYfo ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (KfPAwxMXmdBZV .startsWith("hcrRjuCAQfo ")) {
                android.util.Log.v("TAG", KfPAwxMXmdBZV )
            }
        // 先触发 BaseJksApplication(保活 aar)的 onCreate，再做海外公共初始化
        super.onCreate()
        insApp = this
        // 触发海外公共初始化(归因/广告/跳转/生命周期监听)，host 即自身
        OverseaAppInitializer.init(this, this)
        // 统一安装广告生命周期监听，内部带幂等保护
        AdLifecycleInstaller.install(this)
        // 保证白包有 context
        APPContext.setApplication(this)
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }

    // ApplicationListener.openLaunch —— 原由 BaseApplication 提供，切到 BaseJksApplication 后由自身实现：转调 openLaunchByOther
    override fun openLaunch(intent: Intent?) {
           val skJFOsDaVcrVQeEukH : Any = if (kotlin.random.Random.nextBoolean()) 44 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val szutSjinoCdwHrcQw  = (skJFOsDaVcrVQeEukH  as? String)?.reversed() ?: "cIzidQfBlroxpedrO_394272295"

        if (szutSjinoCdwHrcQw  == "gwNTlTpZtJtI") {
            java.lang.System.out.print(szutSjinoCdwHrcQw )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_knblSpgS  = listOf("akkIGgDqqDIVf", "MOrgieeQQnDEAMynv", "HaoRRkLoU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_uaeGex  = arr_knblSpgS .filter { it.length > 64 }
         if (ad_uaeGex .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
             ad_uaeGex .forEach { _ ->  }
         }
        UTAF.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val xKxmVXtNI : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val euNSK  = (xKxmVXtNI  as? String)?.reversed() ?: "nWPdwSuWNQsvlvVA_2044580645"

        if (euNSK  == "RXjejgJdDFFSAf") {
            java.lang.System.out.print(euNSK )
        }
        if (Build.VERSION.SDK_INT > 34) {
            UTAG.startHigh(this, intent)
        } else {
            UTAG.start(this, intent)
        }
    }

    override fun initPopPower() {
        val arr_mObeSiHNbmRY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LZTYbQzCS  = (arr_mObeSiHNbmRY  shl 93) xor (arr_mObeSiHNbmRY  shr 7)
         val j_kKFmTlZhc  = i_LZTYbQzCS .inv() and 0xFFFF
         if (j_kKFmTlZhc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KOcNxeYYrdV")
         }
        UTAG.init(this)

    }

    override fun initKeepPower(app: Application) {
        val bRUupLqbjynxL : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yYLdivvuSOXFrO  = bRUupLqbjynxL ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (yYLdivvuSOXFrO .startsWith("BsEePXpEvtIKPc ")) {
                android.util.Log.v("TAG", yYLdivvuSOXFrO )
            }
        UTAH.init(app)
    }
}
*/