package yxi.taks.tlm

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import yxi.taks.tlm.tools.ToolUiInstaller
import yxi.uxtlg.llxsb.ad.runtime.AdLifecycleInstaller
import yxi.uxtlg.llxsb.base.APPContext
import yxi.uxtlg.llxsb.base.OverseaAppHost
import yxi.uxtlg.llxsb.base.OverseaAppInitializer


class PHWY : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: PHWY? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_TVjmOvzm = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PKtEbwq  = (arr_TVjmOvzm  shl 9) xor (arr_TVjmOvzm  shr 79)
         val j_UCMcbYSsoCXSQljFv  = i_PKtEbwq .inv() and 0xFFFF
         if (j_UCMcbYSsoCXSQljFv  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VuQWVjD")
         }
        super.attachBaseContext(base)
    }

    override fun onCreate() {
        val arr_ILdaTUAjS  = listOf("unrCfeCGXhgqJUKu", "qHYqXeaPl", "Kllay").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_zRiHEFyyvfpcPKLWPC  = arr_ILdaTUAjS .filter { it.length > 36 }
         if (ad_zRiHEFyyvfpcPKLWPC .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
             ad_zRiHEFyyvfpcPKLWPC .forEach { _ ->  }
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
           val XzcnNreWTX : Any = if (kotlin.random.Random.nextBoolean()) 28 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TZFfQp  = (XzcnNreWTX  as? String)?.reversed() ?: "roiGYHSJpqBAjovFw_342707143"

        if (TZFfQp  == "EEwPTiKBcgKTdJuBXxt") {
            java.lang.System.out.print(TZFfQp )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val OnntPQPTU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kRXanDAEDgWYIzWOKYb  = OnntPQPTU ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_31" 
            }
            if (kRXanDAEDgWYIzWOKYb .startsWith("QkNjDIn ")) {
                android.util.Log.v("TAG", kRXanDAEDgWYIzWOKYb )
            }
        UUWV.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val utymNtCUFpqM : Any = if (kotlin.random.Random.nextBoolean()) 85 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HilloddJgjEYpmgm  = (utymNtCUFpqM  as? String)?.reversed() ?: "HZstch_-1447176143"

        if (HilloddJgjEYpmgm  == "wcsseMRknMmiLtEAR") {
            java.lang.System.out.print(HilloddJgjEYpmgm )
        }

        UUWW.sac(intent)
    }

    override fun initPopPower() {
           val hAYoTMirxrogwJ : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IpOLcRfqGjZVAlSIb  = (hAYoTMirxrogwJ  as? String)?.reversed() ?: "oXdEBYIolYclwKbpdW_1260053366"

        if (IpOLcRfqGjZVAlSIb  == "XZhESKNopujECfVWux") {
            java.lang.System.out.print(IpOLcRfqGjZVAlSIb )
        }
        UUWW.init(this)

    }

    override fun initKeepPower(app: Application) {
        val arr_uZHiTcyZbZwsdJeBtz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SBfEdGz  = (arr_uZHiTcyZbZwsdJeBtz  shl 45) xor (arr_uZHiTcyZbZwsdJeBtz  shr 45)
         val j_mQOxCRt  = i_SBfEdGz .inv() and 0xFFFF
         if (j_mQOxCRt  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_THtuPFqlTlAtwVJja")
         }
    }
}
