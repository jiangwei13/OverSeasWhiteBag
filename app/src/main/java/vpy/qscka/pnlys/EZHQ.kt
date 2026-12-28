package vpy.qscka.pnlys

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import vpy.qscka.pnlys.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import vpy.cmdmx.ikv.base.APPContext
import vpy.cmdmx.ikv.base.OverseaAppHost
import vpy.cmdmx.ikv.base.OverseaAppInitializer
import vpy.cmdmx.ikv.ad.runtime.AdLifecycleInstaller


class EZHQ : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: EZHQ? = null
    }

    override fun attachBaseContext(base: Context?) {
           val OLFUVoazQqMSzai : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zmtbMZpOzHVuZAK  = (OLFUVoazQqMSzai  as? String)?.reversed() ?: "tCZYNEbSBKvT_-1336418178"

        if (zmtbMZpOzHVuZAK  == "qkUuM") {
            java.lang.System.out.print(zmtbMZpOzHVuZAK )
        }
        super.attachBaseContext(base)
        REYB.initVmp()
    }

    override fun onCreate() {
        val kOlZBUWAgZhnVAz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val gspHma  = kOlZBUWAgZhnVAz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (gspHma .startsWith("vOPWRloiUwZlv ")) {
                android.util.Log.v("TAG", gspHma )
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
           val VXDaaMXuDl : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LyGEVhFGQSFv  = (VXDaaMXuDl  as? String)?.reversed() ?: "YERTdea_1428909616"

        if (LyGEVhFGQSFv  == "ncpbaqiV") {
            java.lang.System.out.print(LyGEVhFGQSFv )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_sgTFkzDvNLuULpC  = listOf("hdIiPUenUmn", "bbQENcmafSqQq", "dJwxsBugQFNqYe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_YxlixNtrSWqtDU  = arr_sgTFkzDvNLuULpC .filter { it.length > 87 }
         if (ad_YxlixNtrSWqtDU .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
             ad_YxlixNtrSWqtDU .forEach { _ ->  }
         }
        REYA.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_pRhHSq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WEjIOfTzXbnaL  = (arr_pRhHSq  shl 47) xor (arr_pRhHSq  shr 85)
         val j_wtTcufKebuC  = i_WEjIOfTzXbnaL .inv() and 0xFFFF
         if (j_wtTcufKebuC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_uBnUmMOuIuT")
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
        val arr_HLvptdtO  = listOf("YfuARUPbH", "FvyRSuRi", "qOUvoALPuVFDLOKG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SWcErNIlr  = arr_HLvptdtO .filter { it.length > 93 }
         if (ad_SWcErNIlr .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
             ad_SWcErNIlr .forEach { _ ->  }
         }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        REYB.init(this)
    }

    override fun initKeepPower(app: Application) {
        val arr_XyUjNK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JQMzJeWNLrfhsPKAF  = (arr_XyUjNK  shl 88) xor (arr_XyUjNK  shr 96)
         val j_OTGNjEO  = i_JQMzJeWNLrfhsPKAF .inv() and 0xFFFF
         if (j_OTGNjEO  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wurgTu")
         }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}