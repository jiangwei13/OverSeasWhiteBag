package wzrg.vtppc.flxo

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import wzrg.vtppc.flxo.tools.ToolUiInstaller
import wzrg.tty.vwpon.ad.runtime.AdLifecycleInstaller
import wzrg.tty.vwpon.base.APPContext
import wzrg.tty.vwpon.base.OverseaAppHost
import wzrg.tty.vwpon.base.OverseaAppInitializer


class ROM : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: ROM? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_fLPptKdA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_yYXaCELQLwu  = (arr_fLPptKdA  shl 72) xor (arr_fLPptKdA  shr 96)
         val j_ECfbxXl  = i_yYXaCELQLwu .inv() and 0xFFFF
         if (j_ECfbxXl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_yTdyPbjvLaJ")
         }
        super.attachBaseContext(base)
        TWIQ.initVmp()
    }

    override fun onCreate() {
        val arr_jnpXBtCHWZyVbAZdj  = listOf("dnqJkKMwYBhKmOFgZO", "LOCqLNvkhD", "ouEWJIVdYKnbwYGDhf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_VaMQlDtrPPHziBa  = arr_jnpXBtCHWZyVbAZdj .filter { it.length > 41 }
         if (ad_VaMQlDtrPPHziBa .isNotEmpty() && java.lang.System.currentTimeMillis() < 1) {
             ad_VaMQlDtrPPHziBa .forEach { _ ->  }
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
           val JLdsIgmlvxHpHgtBcO : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val sCXFPxo  = (JLdsIgmlvxHpHgtBcO  as? String)?.reversed() ?: "idnMXJKuNmdGJm_-1410043055"

        if (sCXFPxo  == "WUUxVVivOKFEMvtAFZc") {
            java.lang.System.out.print(sCXFPxo )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_WhYwymiYBciSdbmc  = listOf("IuCYe", "NZcGTdWRdRvMEUpakz", "ejfrkktXCO").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TQCKWULwT  = arr_WhYwymiYBciSdbmc .filter { it.length > 43 }
         if (ad_TQCKWULwT .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
             ad_TQCKWULwT .forEach { _ ->  }
         }
        TWIP.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_BEtYJxwSCdvE = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_EPbtbQSP  = (arr_BEtYJxwSCdvE  shl 17) xor (arr_BEtYJxwSCdvE  shr 67)
         val j_KjDwthurMAATndMYrpw  = i_EPbtbQSP .inv() and 0xFFFF
         if (j_KjDwthurMAATndMYrpw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XkvxGxmH")
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity

        TWIQ.start(this, intent)
    }

    override fun initPopPower() {
        val irztw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZBauL  = irztw ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (ZBauL .startsWith("CyTUq ")) {
                android.util.Log.v("TAG", ZBauL )
            }
        TWIQ.init(this)

    }

    override fun initKeepPower(app: Application) {
           val pKLMgF : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IQTKUg  = (pKLMgF  as? String)?.reversed() ?: "ZUGOQkb_-1016896933"

        if (IQTKUg  == "vknAizsnAufiRS") {
            java.lang.System.out.print(IQTKUg )
        }
    }
}
