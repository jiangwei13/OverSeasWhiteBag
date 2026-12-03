package muzi.runvt.ykvk

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import muzi.runvt.ykvk.tools.ToolUiInstaller
import muzi.lfqno.hkj.ad.runtime.AdLifecycleInstaller
import muzi.lfqno.hkj.base.APPContext
import muzi.lfqno.hkj.base.OverseaAppHost
import muzi.lfqno.hkj.base.OverseaAppInitializer


class AODC : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: AODC? = null
    }

    override fun attachBaseContext(base: Context?) {
        val XTknvokLDl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val UYswcEAoqulJb  = XTknvokLDl ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_49" 
            }
            if (UYswcEAoqulJb .startsWith("UqKUOkTYqzwpc ")) {
                android.util.Log.v("TAG", UYswcEAoqulJb )
            }
        super.attachBaseContext(base)
        RUNV.initVmp()
    }

    override fun onCreate() {
        val arr_laimyyCgflVY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dSzTYIvrGRnqC  = (arr_laimyyCgflVY  shl 8) xor (arr_laimyyCgflVY  shr 84)
         val j_bIFsVcGqxOgoLj  = i_dSzTYIvrGRnqC .inv() and 0xFFFF
         if (j_bIFsVcGqxOgoLj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_trobZehSiUfXE")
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
        val arr_rWiQTYInJhrX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VpSrvagOKCimtFJHqni  = (arr_rWiQTYInJhrX  shl 19) xor (arr_rWiQTYInJhrX  shr 73)
         val j_FSYKEMOBgVfpWfB  = i_VpSrvagOKCimtFJHqni .inv() and 0xFFFF
         if (j_FSYKEMOBgVfpWfB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_pilXFpsJR")
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_nAmmHUTrLdDUUlq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_iQwijokoeVcoIpjn  = (arr_nAmmHUTrLdDUUlq  shl 14) xor (arr_nAmmHUTrLdDUUlq  shr 94)
         val j_HFkohCNaLkAxYLBhdl  = i_iQwijokoeVcoIpjn .inv() and 0xFFFF
         if (j_HFkohCNaLkAxYLBhdl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wiCgWlF")
         }
        RUNU.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val ffsanRUlMQWM : Any = if (kotlin.random.Random.nextBoolean()) 77 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rVqEJDPMOS  = (ffsanRUlMQWM  as? String)?.reversed() ?: "ZyKZtwIbAgWZQqRc_2054509155"

        if (rVqEJDPMOS  == "evXcxc") {
            java.lang.System.out.print(rVqEJDPMOS )
        }

        RUNW.sac(intent)
    }

    override fun initPopPower() {
        val CnjcTMYXbmuNY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GexLYvolopPKF  = CnjcTMYXbmuNY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (GexLYvolopPKF .startsWith("LmTDYurvb ")) {
                android.util.Log.v("TAG", GexLYvolopPKF )
            }
        RUNW.init(this)

    }

    override fun initKeepPower(app: Application) {
           val JlVNJhfIjhGKHTT : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val NWgpPouyTxKBwsTCD  = (JlVNJhfIjhGKHTT  as? String)?.reversed() ?: "XnVnZDYSudryGmP_1382432107"

        if (NWgpPouyTxKBwsTCD  == "TyRit") {
            java.lang.System.out.print(NWgpPouyTxKBwsTCD )
        }
        // 保活为正式 aar，仅作为调用代码，不可用
        RUNV.init(app)
    }
}
