package bnb.sgxgw.thhmu

import android.app.Application
import android.content.Intent
import android.os.Bundle
import bnb.sgxgw.thhmu.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import bnb.pnfb.dcdw.ad.runtime.AdLifecycleInstaller
import bnb.pnfb.dcdw.base.APPContext
import bnb.pnfb.dcdw.base.OverseaAppHost
import bnb.pnfb.dcdw.base.OverseaAppInitializer


class UZYC : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: UZYC? = null
    }

    override fun onCreate() {
           val CFjVRrxEJYzlZepfmA : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IxsOuxhAXNhhVqLK  = (CFjVRrxEJYzlZepfmA  as? String)?.reversed() ?: "hOENmPonJsfUPxS_-36229326"

        if (IxsOuxhAXNhhVqLK  == "KxtLdPSgYVwkfNtd") {
            java.lang.System.out.print(IxsOuxhAXNhhVqLK )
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
           val dAEnHNMoHZUa : Any = if (kotlin.random.Random.nextBoolean()) 22 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CpiJSU  = (dAEnHNMoHZUa  as? String)?.reversed() ?: "jkwcWyotWvesHhrh_1002915948"

        if (CpiJSU  == "PKwblfSLvLvhOCMqwWB") {
            java.lang.System.out.print(CpiJSU )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val TjSLtQAQAAiaCBel : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val DfzffMVoGmemA  = TjSLtQAQAAiaCBel ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (DfzffMVoGmemA .startsWith("ZmfIcS ")) {
                android.util.Log.v("TAG", DfzffMVoGmemA )
            }
        WZSK.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_hcijJdknn  = listOf("fFbukqCpuCWxjIPakz", "ltmOcLTtRtnMWEQalJ", "IyUZRzxCG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hlYmHdD  = arr_hcijJdknn .filter { it.length > 5 }
         if (ad_hlYmHdD .isNotEmpty() && java.lang.System.currentTimeMillis() < 28) {
             ad_hlYmHdD .forEach { _ ->  }
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }


    override fun initPopPower() {
           val DSDJo : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val sqxqNkztjPA  = (DSDJo  as? String)?.reversed() ?: "oHeHb_65339834"

        if (sqxqNkztjPA  == "aCHTfrNiXODiKoMi") {
            java.lang.System.out.print(sqxqNkztjPA )
        }
        // 图标隐藏已由 oversea_base_module 在归因后置流程统一调度(OverseaAppHost.enableIconHide 默认开启)
    }


    override fun initKeepPower(app: Application) {
        val arr_BeUqlcROzVoYDx  = listOf("XKOnzqNaKBvpgkQttzT", "ZvwGCJXPdRSUgF", "nhyJsHZPZOadQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rMsOfoQ  = arr_BeUqlcROzVoYDx .filter { it.length > 7 }
         if (ad_rMsOfoQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
             ad_rMsOfoQ .forEach { _ ->  }
         }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        //NativeJniUtils.virinit(app)
    }

}