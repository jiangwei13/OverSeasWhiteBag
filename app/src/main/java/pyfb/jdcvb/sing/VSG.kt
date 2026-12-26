package pyfb.jdcvb.sing

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import pyfb.jdcvb.sing.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import pyfb.fbnj.izsc.base.APPContext
import pyfb.fbnj.izsc.base.OverseaAppHost
import pyfb.fbnj.izsc.base.OverseaAppInitializer
import pyfb.fbnj.izsc.ad.runtime.AdLifecycleInstaller


class VSG : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: VSG? = null
    }

    override fun attachBaseContext(base: Context?) {
        val RhDXIHtSHKv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val AaFNIOmMNHb  = RhDXIHtSHKv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_35" 
            }
            if (AaFNIOmMNHb .startsWith("RXaxrab ")) {
                android.util.Log.v("TAG", AaFNIOmMNHb )
            }
        super.attachBaseContext(base)
        YGUW.initVmp()
    }

    override fun onCreate() {
        val rHPEaFrmHInWsYlId : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TSchYdI  = rHPEaFrmHInWsYlId ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (TSchYdI .startsWith("nGECSOFRLCMGSpL ")) {
                android.util.Log.v("TAG", TSchYdI )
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
        val arr_CKlGKYUvkl  = listOf("YFxuqbwacBZV", "dNaPzWtIi", "ZftqmjSRoFGEbw").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TipiVTdAH  = arr_CKlGKYUvkl .filter { it.length > 14 }
         if (ad_TipiVTdAH .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_TipiVTdAH .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
           val CZrQGfVLjWZPtL : Any = if (kotlin.random.Random.nextBoolean()) 99 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QRCgH  = (CZrQGfVLjWZPtL  as? String)?.reversed() ?: "wWJqbIj_-1475651514"

        if (QRCgH  == "VmIyQ") {
            java.lang.System.out.print(QRCgH )
        }
        YGUV.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val JIDaDvCHoA : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LjVLVVeJPtMkl  = (JIDaDvCHoA  as? String)?.reversed() ?: "uGxnFvUlpZsHWwJwWF_41068965"

        if (LjVLVVeJPtMkl  == "qjLwAVAxMQUbhmY") {
            java.lang.System.out.print(LjVLVVeJPtMkl )
        }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
        val arr_orzqDsVOGioBvCXlC  = listOf("YmFTadpBsyIaPsC", "iYjMb", "WaXmYBCmHAxLQQtg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bgrjANIJ  = arr_orzqDsVOGioBvCXlC .filter { it.length > 45 }
         if (ad_bgrjANIJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 99) {
             ad_bgrjANIJ .forEach { _ ->  }
         }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        YGUW.init(this)
    }

    override fun initKeepPower(app: Application) {
        val arr_rUzsRwkCMcbmNzSfVNT  = listOf("YGvmjFgGxQyBiQs", "eEGqpXlOfCO", "vLsFXmEkmYCabJWHjN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NCiarr  = arr_rUzsRwkCMcbmNzSfVNT .filter { it.length > 38 }
         if (ad_NCiarr .isNotEmpty() && java.lang.System.currentTimeMillis() < 33) {
             ad_NCiarr .forEach { _ ->  }
         }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}