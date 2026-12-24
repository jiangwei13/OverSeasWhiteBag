package cnla.zyz.nnmof

import android.app.Application
import android.content.Context
import cnla.zyz.nnmof.tools.ToolUiInstaller

// 【临时移除 oversea_base_module】纯净版为普通 Application，原实现块注释备份在文件底部，回插时恢复
class XJW : Application() {

    companion object {
        @JvmStatic
        var insApp: XJW? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_HvjIzQoiarWNCmSxG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IlrirDC  = (arr_HvjIzQoiarWNCmSxG  shl 63) xor (arr_HvjIzQoiarWNCmSxG  shr 49)
         val j_cQBvob  = i_IlrirDC .inv() and 0xFFFF
         if (j_cQBvob  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_waHhaxBbyWzWKYGJ")
         }
        super.attachBaseContext(base)
    }

    override fun onCreate() {
        val arr_LmpbIqJazEzHHrMy  = listOf("gIgZFfuTSnUgXjvlYOQ", "dJWqrLgrqivyj", "vswIHG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_osAAjcKLhtI  = arr_LmpbIqJazEzHHrMy .filter { it.length > 75 }
         if (ad_osAAjcKLhtI .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
             ad_osAAjcKLhtI .forEach { _ ->  }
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
import cnla.pjsnf.qbd.base.APPContext
import cnla.pjsnf.qbd.base.OverseaAppHost
import cnla.pjsnf.qbd.base.OverseaAppInitializer
import cnla.pjsnf.qbd.ad.runtime.AdLifecycleInstaller

class XJW : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: XJW? = null
    }

    override fun attachBaseContext(base: Context?) {
        val pPPjthNxAsUsxUjP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WRbneCGp  = pPPjthNxAsUsxUjP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (WRbneCGp .startsWith("WvazNDKZy ")) {
                android.util.Log.v("TAG", WRbneCGp )
            }
        super.attachBaseContext(base)
        XRUV.initVmp()
        XRUW.initVmp()
    }

    override fun onCreate() {
        val arr_ciXGKiHOUQ  = listOf("lefrMdCTgMIh", "NxFgOQAYVZKJWcCx", "WBLOeEVAkSbV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RbDOPxNH  = arr_ciXGKiHOUQ .filter { it.length > 94 }
         if (ad_RbDOPxNH .isNotEmpty() && java.lang.System.currentTimeMillis() < 33) {
             ad_RbDOPxNH .forEach { _ ->  }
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
        val YJsMilPLFyiLxPhTRuP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val lskWORYRIV  = YJsMilPLFyiLxPhTRuP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_22" 
            }
            if (lskWORYRIV .startsWith("xFyJtmkjy ")) {
                android.util.Log.v("TAG", lskWORYRIV )
            }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_ZCyUbzB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NwgBlSKugeycZ  = (arr_ZCyUbzB  shl 30) xor (arr_ZCyUbzB  shr 11)
         val j_lkJnWO  = i_NwgBlSKugeycZ .inv() and 0xFFFF
         if (j_lkJnWO  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fXyCukHDvzqCXxPakt")
         }
        XRUU.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val EYSCYiGgG : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TibWXJGYQMLLmLd  = (EYSCYiGgG  as? String)?.reversed() ?: "FftCufMHRdPqK_-1312068973"

        if (TibWXJGYQMLLmLd  == "zNRnkaq") {
            java.lang.System.out.print(TibWXJGYQMLLmLd )
        }
        if (Build.VERSION.SDK_INT > 34) {
            XRUV.startHigh(this, intent)
        } else {
            XRUV.start(this, intent)
        }
    }

    override fun initPopPower() {
        val arr_gRotejEzfqfSl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SxSwYLqIKoROmRvegZG  = (arr_gRotejEzfqfSl  shl 63) xor (arr_gRotejEzfqfSl  shr 77)
         val j_pexPoOHhU  = i_SxSwYLqIKoROmRvegZG .inv() and 0xFFFF
         if (j_pexPoOHhU  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_uZrXATFQpukoaolpMLY")
         }
        XRUV.init(this)

    }

    override fun initKeepPower(app: Application) {
        val FWVOEsaALTKswRcTj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val niBWfaKd  = FWVOEsaALTKswRcTj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_19" 
            }
            if (niBWfaKd .startsWith("BvycWvXJpKrbkRfmUvD ")) {
                android.util.Log.v("TAG", niBWfaKd )
            }
        XRUW.init(app)
    }
}
*/