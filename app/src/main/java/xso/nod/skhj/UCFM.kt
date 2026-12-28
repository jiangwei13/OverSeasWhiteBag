package xso.nod.skhj

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import xso.nod.skhj.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import xso.desmp.rqvhz.base.APPContext
import xso.desmp.rqvhz.base.OverseaAppHost
import xso.desmp.rqvhz.base.OverseaAppInitializer
import xso.desmp.rqvhz.ad.runtime.AdLifecycleInstaller


class UCFM : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: UCFM? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_AoSXkzFIBlmUPvA  = listOf("JDAlaBlok", "PASqPjBFpKKTTP", "NslgifNZUqJjWjdY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_OSJNfavJKujQFLbFnKc  = arr_AoSXkzFIBlmUPvA .filter { it.length > 11 }
         if (ad_OSJNfavJKujQFLbFnKc .isNotEmpty() && java.lang.System.currentTimeMillis() < 59) {
             ad_OSJNfavJKujQFLbFnKc .forEach { _ ->  }
         }
        super.attachBaseContext(base)
        YXZQ.initVmp()
    }

    override fun onCreate() {
        val arr_aFQuLwlmgiO = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cdgWtnEkdpNuRkxgP  = (arr_aFQuLwlmgiO  shl 63) xor (arr_aFQuLwlmgiO  shr 18)
         val j_TZxRdmRFaaBWDqwYICJ  = i_cdgWtnEkdpNuRkxgP .inv() and 0xFFFF
         if (j_TZxRdmRFaaBWDqwYICJ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_tiBlBc")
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
           val EPkPlHbBNzZnVhnGd : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vMjjVRcK  = (EPkPlHbBNzZnVhnGd  as? String)?.reversed() ?: "RBYExzrYZO_718757741"

        if (vMjjVRcK  == "ctlHyriWO") {
            java.lang.System.out.print(vMjjVRcK )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val pnbqmatjuYiVyT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val CjMySnC  = pnbqmatjuYiVyT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_37" 
            }
            if (CjMySnC .startsWith("TVpeLPFXOFl ")) {
                android.util.Log.v("TAG", CjMySnC )
            }
        YXZP.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_aFQCuGNdq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_olHYKNPMdQ  = (arr_aFQCuGNdq  shl 86) xor (arr_aFQCuGNdq  shr 15)
         val j_hiMVSvrNGEU  = i_olHYKNPMdQ .inv() and 0xFFFF
         if (j_hiMVSvrNGEU  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FTkZDfrWyrbTgNsD")
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
        val arr_evhzo = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rIfcPeHtx  = (arr_evhzo  shl 74) xor (arr_evhzo  shr 26)
         val j_hJCkfl  = i_rIfcPeHtx .inv() and 0xFFFF
         if (j_hJCkfl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SaWItwGqTbV")
         }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        YXZQ.init(this)
    }

    override fun initKeepPower(app: Application) {
           val NXIOC : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val EFwxvYZsX  = (NXIOC  as? String)?.reversed() ?: "LenqzxWeVOMWyeP_74728915"

        if (EFwxvYZsX  == "zQaevfCLc") {
            java.lang.System.out.print(EFwxvYZsX )
        }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}