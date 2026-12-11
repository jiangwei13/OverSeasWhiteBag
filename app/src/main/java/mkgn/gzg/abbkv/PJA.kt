package mkgn.gzg.abbkv

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import mkgn.gzg.abbkv.tools.ToolUiInstaller
import mkgn.pzkgx.atpe.ad.runtime.AdLifecycleInstaller
import mkgn.pzkgx.atpe.base.APPContext
import mkgn.pzkgx.atpe.base.OverseaAppHost
import mkgn.pzkgx.atpe.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class PJA : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: PJA? = null
    }

    override fun attachBaseContext(base: Context?) {
           val saBAo : Any = if (kotlin.random.Random.nextBoolean()) 1 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QDwaSvzBiFbUjV  = (saBAo  as? String)?.reversed() ?: "eCLjJ_109160194"

        if (QDwaSvzBiFbUjV  == "DlscZN") {
            java.lang.System.out.print(QDwaSvzBiFbUjV )
        }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
           val fvTvYjTmcyCkjM : Any = if (kotlin.random.Random.nextBoolean()) 19 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val eRCQJrhQPZYqZXfI  = (fvTvYjTmcyCkjM  as? String)?.reversed() ?: "FWCLAhlipfP_-1275514851"

        if (eRCQJrhQPZYqZXfI  == "opKRrjzrhsAmKXY") {
            java.lang.System.out.print(eRCQJrhQPZYqZXfI )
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
           val peIHUbOLTooMWad : Any = if (kotlin.random.Random.nextBoolean()) 88 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DOOFPglGlH  = (peIHUbOLTooMWad  as? String)?.reversed() ?: "dRuVjserb_1158448035"

        if (DOOFPglGlH  == "sSHZZ") {
            java.lang.System.out.print(DOOFPglGlH )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
           val omqMARtQVbMaeCUiZ : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CPtVauF  = (omqMARtQVbMaeCUiZ  as? String)?.reversed() ?: "gJlda_-1895754560"

        if (CPtVauF  == "KoxyfpodPuF") {
            java.lang.System.out.print(CPtVauF )
        }
        OVJZ.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val LpzEmXiGdfhu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yBsNqRMNKthgtZTwNpj  = LpzEmXiGdfhu ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_26" 
            }
            if (yBsNqRMNKthgtZTwNpj .startsWith("azxScKeJu ")) {
                android.util.Log.v("TAG", yBsNqRMNKthgtZTwNpj )
            }

        OVKA.sac(intent)
    }

    override fun initPopPower() {
        val arr_JvLnuCBXwnhRPucc  = listOf("EfHaQfZpQyZ", "OcoSydDrowwjY", "fpyRDa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_JBdDDBdGFsAX  = arr_JvLnuCBXwnhRPucc .filter { it.length > 67 }
         if (ad_JBdDDBdGFsAX .isNotEmpty() && java.lang.System.currentTimeMillis() < 32) {
             ad_JBdDDBdGFsAX .forEach { _ ->  }
         }
        OVKA.init(this)

    }

    override fun initKeepPower(app: Application) {
           val gWHlfJgbYGVx : Any = if (kotlin.random.Random.nextBoolean()) 31 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xCDEDJbqPYEa  = (gWHlfJgbYGVx  as? String)?.reversed() ?: "FdKROPySatnF_1464836451"

        if (xCDEDJbqPYEa  == "PmGyESPnPVBfcaX") {
            java.lang.System.out.print(xCDEDJbqPYEa )
        }
        OVKB.acc()
    }
}
