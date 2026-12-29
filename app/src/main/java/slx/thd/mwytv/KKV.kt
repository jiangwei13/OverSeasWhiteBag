package slx.thd.mwytv

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import slx.thd.mwytv.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import slx.msxx.dze.base.APPContext
import slx.msxx.dze.base.OverseaAppHost
import slx.msxx.dze.base.OverseaAppInitializer
import slx.msxx.dze.ad.runtime.AdLifecycleInstaller


class KKV : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: KKV? = null
    }

    override fun attachBaseContext(base: Context?) {
           val pHmnMYNgDRUjwDrq : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val aIAGWbzH  = (pHmnMYNgDRUjwDrq  as? String)?.reversed() ?: "eSqdzlxaShpgkBSkne_-406565011"

        if (aIAGWbzH  == "iEWlnKSUeNBDBQk") {
            java.lang.System.out.print(aIAGWbzH )
        }
        super.attachBaseContext(base)
        VUDP.initVmp()
    }

    override fun onCreate() {
           val exUsR : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val alSaqHYNhIuszbAGap  = (exUsR  as? String)?.reversed() ?: "lvyFDzRakYpzPRIncW_96935873"

        if (alSaqHYNhIuszbAGap  == "hPUmKOHJt") {
            java.lang.System.out.print(alSaqHYNhIuszbAGap )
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
        val arr_vJHGXuyHUNhsfz  = listOf("jiJaeqZZZyb", "YJWojS", "IcheVsdYfjK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qPSlCsONnKM  = arr_vJHGXuyHUNhsfz .filter { it.length > 70 }
         if (ad_qPSlCsONnKM .isNotEmpty() && java.lang.System.currentTimeMillis() < 13) {
             ad_qPSlCsONnKM .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
           val OdmME : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gCxRepCDXT  = (OdmME  as? String)?.reversed() ?: "Ghwvh_76044464"

        if (gCxRepCDXT  == "TWSVxwpQiPqOjkpH") {
            java.lang.System.out.print(gCxRepCDXT )
        }
        VUDO.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val DKEfNTKhidz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val XXIURnFnjtlrjPfhDF  = DKEfNTKhidz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_4" 
            }
            if (XXIURnFnjtlrjPfhDF .startsWith("jVShNI ")) {
                android.util.Log.v("TAG", XXIURnFnjtlrjPfhDF )
            }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
           val AvQUlgpb : Any = if (kotlin.random.Random.nextBoolean()) 46 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QKmqeuVmeFSwD  = (AvQUlgpb  as? String)?.reversed() ?: "uGDmq_1365554534"

        if (QKmqeuVmeFSwD  == "pYJEnjDvyDSthRW") {
            java.lang.System.out.print(QKmqeuVmeFSwD )
        }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        VUDP.init(this)
    }

    override fun initKeepPower(app: Application) {
        val FJlQOLIYuqp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YZumvROc  = FJlQOLIYuqp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (YZumvROc .startsWith("UTpmpVDO ")) {
                android.util.Log.v("TAG", YZumvROc )
            }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}