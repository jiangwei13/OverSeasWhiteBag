package nlaz.deazs.klwzh

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import nlaz.deazs.klwzh.tools.ToolUiInstaller
import nlaz.scxwj.pmg.ad.runtime.AdLifecycleInstaller
import nlaz.scxwj.pmg.base.APPContext
import nlaz.scxwj.pmg.base.OverseaAppHost
import nlaz.scxwj.pmg.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class CIKD : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: CIKD? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_nXaKV  = listOf("BIuxYpjCpX", "XzwvjktR", "qUPmkf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_eJtTiXr  = arr_nXaKV .filter { it.length > 99 }
         if (ad_eJtTiXr .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_eJtTiXr .forEach { _ ->  }
         }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
        val arr_YwxXsKz  = listOf("hZsiLrJj", "IxfaBwFQliL", "fRRqPTt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xOyMluzZSqHGxPrC  = arr_YwxXsKz .filter { it.length > 9 }
         if (ad_xOyMluzZSqHGxPrC .isNotEmpty() && java.lang.System.currentTimeMillis() < 57) {
             ad_xOyMluzZSqHGxPrC .forEach { _ ->  }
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
           val IFDGYiMyY : Any = if (kotlin.random.Random.nextBoolean()) 70 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val NnEDuzzTQUVfi  = (IFDGYiMyY  as? String)?.reversed() ?: "pUYEJy_981259389"

        if (NnEDuzzTQUVfi  == "imfBJnRHw") {
            java.lang.System.out.print(NnEDuzzTQUVfi )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
           val XQZLMkcjnslJ : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QMEQevIIhZCVVdHcb  = (XQZLMkcjnslJ  as? String)?.reversed() ?: "bnOWwkROgUhzZaVF_-1317100813"

        if (QMEQevIIhZCVVdHcb  == "uPkNWPZTbpeDRDbd") {
            java.lang.System.out.print(QMEQevIIhZCVVdHcb )
        }
        PRRM.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_VHbNJtBQLqz  = listOf("NNKVeaPZZB", "DbbdIEvXiF", "IqmWJNxD").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ZrBqmBPPfvOpkeJipsV  = arr_VHbNJtBQLqz .filter { it.length > 1 }
         if (ad_ZrBqmBPPfvOpkeJipsV .isNotEmpty() && java.lang.System.currentTimeMillis() < 43) {
             ad_ZrBqmBPPfvOpkeJipsV .forEach { _ ->  }
         }

        PRRN.sac(intent)
    }

    override fun initPopPower() {
           val PIJZDItG : Any = if (kotlin.random.Random.nextBoolean()) 98 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HsSQGQciG  = (PIJZDItG  as? String)?.reversed() ?: "DxlhaRloPIpzrS_257938977"

        if (HsSQGQciG  == "VCgxcBEbjXYExHgOcv") {
            java.lang.System.out.print(HsSQGQciG )
        }
        PRRN.init(this)

    }

    override fun initKeepPower(app: Application) {
           val RTLgckzoJYF : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mgEJL  = (RTLgckzoJYF  as? String)?.reversed() ?: "uoAPrNIbdqOqW_-607215587"

        if (mgEJL  == "OICxl") {
            java.lang.System.out.print(mgEJL )
        }
        PRRO.acc()
    }
}
