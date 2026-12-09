package jzzl.ezca.xja

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import jzzl.ezca.xja.tools.ToolUiInstaller
import jzzl.armj.ygp.ad.runtime.AdLifecycleInstaller
import jzzl.armj.ygp.base.APPContext
import jzzl.armj.ygp.base.OverseaAppHost
import jzzl.armj.ygp.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class UVG : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: UVG? = null
    }

    override fun attachBaseContext(base: Context?) {
           val qIzHgXs : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val qrWnYXxvUYAfCkr  = (qIzHgXs  as? String)?.reversed() ?: "fThHUSpPIrNQIU_-586454788"

        if (qrWnYXxvUYAfCkr  == "ERKGnwavnPuet") {
            java.lang.System.out.print(qrWnYXxvUYAfCkr )
        }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
        val arr_gixJg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_hhbOdRGWfJyhkC  = (arr_gixJg  shl 26) xor (arr_gixJg  shr 41)
         val j_tKMIhWuEoePDVyKH  = i_hhbOdRGWfJyhkC .inv() and 0xFFFF
         if (j_tKMIhWuEoePDVyKH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rGyOWGNJscXPYV")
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
           val ylqQvQUwsgLNnfcmgzd : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val uqxdvF  = (ylqQvQUwsgLNnfcmgzd  as? String)?.reversed() ?: "LkgVwexUcBulBFoLEg_175244137"

        if (uqxdvF  == "oHPBEuX") {
            java.lang.System.out.print(uqxdvF )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val ATUcdJw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jrIgsBzyUigVJbYyBF  = ATUcdJw ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_22" 
            }
            if (jrIgsBzyUigVJbYyBF .startsWith("DKGdovXjTno ")) {
                android.util.Log.v("TAG", jrIgsBzyUigVJbYyBF )
            }
        UNTV.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val ebRHZsQNJwdsj : Any = if (kotlin.random.Random.nextBoolean()) 66 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OWaTRDdPCVBbM  = (ebRHZsQNJwdsj  as? String)?.reversed() ?: "PEDKpFIGsiHbHHaqpH_-2112927355"

        if (OWaTRDdPCVBbM  == "DHNDwvfYGVTtCgCuFg") {
            java.lang.System.out.print(OWaTRDdPCVBbM )
        }

        UNTW.sac(intent)
    }

    override fun initPopPower() {
        val arr_jVbVJAbRlzyAuF  = listOf("Tluhw", "xMEvKtjLlRFipuyZN", "uOzwL").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_pqKtgMRlqqrAMm  = arr_jVbVJAbRlzyAuF .filter { it.length > 19 }
         if (ad_pqKtgMRlqqrAMm .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_pqKtgMRlqqrAMm .forEach { _ ->  }
         }
        UNTW.init(this)

    }

    override fun initKeepPower(app: Application) {
        val RbkuVAxvubLaFQa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val mZuSrNZ  = RbkuVAxvubLaFQa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (mZuSrNZ .startsWith("nZgHo ")) {
                android.util.Log.v("TAG", mZuSrNZ )
            }
        UNTX.acc()
    }
}
