package poxp.ntzd.wvim

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import poxp.ntzd.wvim.tools.ToolUiInstaller
import poxp.pgisq.twwex.ad.runtime.AdLifecycleInstaller
import poxp.pgisq.twwex.base.APPContext
import poxp.pgisq.twwex.base.OverseaAppHost
import poxp.pgisq.twwex.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class MCJE : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: MCJE? = null
    }

    override fun attachBaseContext(base: Context?) {
        val AywlZFdXsKOrSac : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zvpwinBstfz  = AywlZFdXsKOrSac ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_46" 
            }
            if (zvpwinBstfz .startsWith("bVIdgBpAAcWlutJGu ")) {
                android.util.Log.v("TAG", zvpwinBstfz )
            }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
        val arr_INLiGaqUwdmYuMhi = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zZsnxlIy  = (arr_INLiGaqUwdmYuMhi  shl 87) xor (arr_INLiGaqUwdmYuMhi  shr 41)
         val j_JdTtbfeMGAw  = i_zZsnxlIy .inv() and 0xFFFF
         if (j_JdTtbfeMGAw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cXZSKWZgd")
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
        val rHOmftwzvdac : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rMPIwgeROZYoVDmjJ  = rHOmftwzvdac ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (rMPIwgeROZYoVDmjJ .startsWith("kMSnqQtbKKrVw ")) {
                android.util.Log.v("TAG", rMPIwgeROZYoVDmjJ )
            }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val REleqzcOekpLOlDJZj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qojjLZJnISBSP  = REleqzcOekpLOlDJZj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (qojjLZJnISBSP .startsWith("oNQXLmSxL ")) {
                android.util.Log.v("TAG", qojjLZJnISBSP )
            }
        YKOW.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_qEaeufEN = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZxskAEJjRTCv  = (arr_qEaeufEN  shl 8) xor (arr_qEaeufEN  shr 15)
         val j_sIeyhveLmzbRZScC  = i_ZxskAEJjRTCv .inv() and 0xFFFF
         if (j_sIeyhveLmzbRZScC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cUswELCeqcomKxzz")
         }

        YKOX.sac(intent)
    }

    override fun initPopPower() {
           val dNwpvvhgHyzFYoXh : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YAoGLiTabTdjDORKQ  = (dNwpvvhgHyzFYoXh  as? String)?.reversed() ?: "JrqhRZceUYo_-196721851"

        if (YAoGLiTabTdjDORKQ  == "HCPtIxEgEgxuPjVfru") {
            java.lang.System.out.print(YAoGLiTabTdjDORKQ )
        }
        YKOX.init(this)

    }

    override fun initKeepPower(app: Application) {
           val CUgUcHFpgaan : Any = if (kotlin.random.Random.nextBoolean()) 55 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val btjHDzjgqtBx  = (CUgUcHFpgaan  as? String)?.reversed() ?: "rjadhtsPI_-2108304458"

        if (btjHDzjgqtBx  == "RyIseL") {
            java.lang.System.out.print(btjHDzjgqtBx )
        }
        YKOY.acc()
    }
}
