package tac.lug.leah

import android.app.Application
import android.content.Context
import tac.lug.leah.tools.ToolUiInstaller

// 【临时移除 oversea_base_module】纯净版为普通 Application，原实现块注释备份在文件底部，回插时恢复
class UEK : Application() {

    companion object {
        @JvmStatic
        var insApp: UEK? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_PRRWiwYgUeMAJccfwrc  = listOf("DHjnAVPriL", "ebDoxZPrt", "piiIoiwGEtQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_pcMxRMKZgGefJPpke  = arr_PRRWiwYgUeMAJccfwrc .filter { it.length > 4 }
         if (ad_pcMxRMKZgGefJPpke .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_pcMxRMKZgGefJPpke .forEach { _ ->  }
         }
        super.attachBaseContext(base)
    }

    override fun onCreate() {
        val arr_adyqof  = listOf("ExlKIRlZNUjenQ", "sihgqCCvAvL", "hRnBriRF").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_aTSzFrkeSuBevucOg  = arr_adyqof .filter { it.length > 63 }
         if (ad_aTSzFrkeSuBevucOg .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_aTSzFrkeSuBevucOg .forEach { _ ->  }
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
import tac.ygqjm.nfbvc.base.APPContext
import tac.ygqjm.nfbvc.base.OverseaAppHost
import tac.ygqjm.nfbvc.base.OverseaAppInitializer
import tac.ygqjm.nfbvc.ad.runtime.AdLifecycleInstaller

class UEK : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: UEK? = null
    }

    override fun attachBaseContext(base: Context?) {
           val UdcBtPUTEICvbtyW : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ogWJCRPageeyPSAaX  = (UdcBtPUTEICvbtyW  as? String)?.reversed() ?: "WQGoSSJghVtAdlh_718826672"

        if (ogWJCRPageeyPSAaX  == "NjbQXkrD") {
            java.lang.System.out.print(ogWJCRPageeyPSAaX )
        }
        super.attachBaseContext(base)
        YFYQ.initVmp()
        YFYR.initVmp()
    }

    override fun onCreate() {
        val TyTWqRYZpttua : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val krTRiorWugjLsBNM  = TyTWqRYZpttua ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (krTRiorWugjLsBNM .startsWith("qtCMYc ")) {
                android.util.Log.v("TAG", krTRiorWugjLsBNM )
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
        val arr_ApigUU  = listOf("mKZKuteNSFP", "RAtYueehkx", "uzoYhDSYdDIbMz").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TOEeCcxQrHr  = arr_ApigUU .filter { it.length > 56 }
         if (ad_TOEeCcxQrHr .isNotEmpty() && java.lang.System.currentTimeMillis() < 25) {
             ad_TOEeCcxQrHr .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_kMUVSqbQGfqgo  = listOf("qURAowpqAAhiISPLk", "UeNVzQMDkmcjO", "bxpqVPAxx").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QQbwLbLsynBdSRWYgKN  = arr_kMUVSqbQGfqgo .filter { it.length > 6 }
         if (ad_QQbwLbLsynBdSRWYgKN .isNotEmpty() && java.lang.System.currentTimeMillis() < 37) {
             ad_QQbwLbLsynBdSRWYgKN .forEach { _ ->  }
         }
        YFYP.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_pIraXvgRf  = listOf("DuRtXyIPSdnzimQhs", "VUDWAd", "RjGHGsrlaYB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_JXZlRTQKpQz  = arr_pIraXvgRf .filter { it.length > 8 }
         if (ad_JXZlRTQKpQz .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_JXZlRTQKpQz .forEach { _ ->  }
         }
        if (Build.VERSION.SDK_INT > 34) {
            YFYQ.startHigh(this, intent)
        } else {
            YFYQ.start(this, intent)
        }
    }

    override fun initPopPower() {
        val xnijGbUQbvEMLQbp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qgtRQXyxnqAVnRVKh  = xnijGbUQbvEMLQbp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (qgtRQXyxnqAVnRVKh .startsWith("OnqyiBbywntv ")) {
                android.util.Log.v("TAG", qgtRQXyxnqAVnRVKh )
            }
        YFYQ.init(this)

    }

    override fun initKeepPower(app: Application) {
        val arr_GwPEXggsGc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SEWOlFGB  = (arr_GwPEXggsGc  shl 25) xor (arr_GwPEXggsGc  shr 52)
         val j_cMyBBO  = i_SEWOlFGB .inv() and 0xFFFF
         if (j_cMyBBO  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JLveuYiNAi")
         }
        YFYR.init(app)
    }
}
*/