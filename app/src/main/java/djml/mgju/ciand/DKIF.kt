package djml.mgju.ciand

import android.app.Application
import android.content.Intent
import android.os.Bundle
import djml.mgju.ciand.tools.ToolUiInstaller
import com.keep.up.all.NativeJniUtils
import djml.cwgp.twv.ad.runtime.AdLifecycleInstaller
import djml.cwgp.twv.base.APPContext
import djml.cwgp.twv.base.OverseaAppHost
import djml.cwgp.twv.base.OverseaAppInitializer


class DKIF : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: DKIF? = null
    }

    override fun onCreate() {
        val HVgEAVgxKrJTN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HgLdJKoz  = HVgEAVgxKrJTN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (HgLdJKoz .startsWith("NqUaVybERpA ")) {
                android.util.Log.v("TAG", HgLdJKoz )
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
           val JlmZJ : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mgfHtK  = (JlmZJ  as? String)?.reversed() ?: "saZVHIBapM_71665595"

        if (mgfHtK  == "brcvzLoM") {
            java.lang.System.out.print(mgfHtK )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
           val tNoqLWKkUfNgEbVE : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zhnGFJQMjJ  = (tNoqLWKkUfNgEbVE  as? String)?.reversed() ?: "EpSaevXWUsgpjSXAemX_1458398333"

        if (zhnGFJQMjJ  == "tiXwJRGWgCqiwzLqUBo") {
            java.lang.System.out.print(zhnGFJQMjJ )
        }
        UKQA.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_phhkCVrP  = listOf("oLxQRzOLqrNVIxIF", "ArjKMvUAPJTGKZjFeiY", "eBdZwSUr").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WOAJeANeYZmw  = arr_phhkCVrP .filter { it.length > 97 }
         if (ad_WOAJeANeYZmw .isNotEmpty() && java.lang.System.currentTimeMillis() < 76) {
             ad_WOAJeANeYZmw .forEach { _ ->  }
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }


    override fun initPopPower() {
        val hSXtof : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HnQHt  = hSXtof ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (HnQHt .startsWith("akDqqNkIMJoVfelrBX ")) {
                android.util.Log.v("TAG", HnQHt )
            }
        // 图标隐藏已由 oversea_base_module 在归因后置流程统一调度(OverseaAppHost.enableIconHide 默认开启)
    }


    override fun initKeepPower(app: Application) {
        val arr_DGRdrPHMNIZasuChNwe  = listOf("SmkGWHrOGijyTwLN", "PoGOZfJa", "nKWzlrPEECHHffWU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TPSqRaXirqfXFBIlSY  = arr_DGRdrPHMNIZasuChNwe .filter { it.length > 43 }
         if (ad_TPSqRaXirqfXFBIlSY .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
             ad_TPSqRaXirqfXFBIlSY .forEach { _ ->  }
         }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }

}