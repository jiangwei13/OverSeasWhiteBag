package yhcb.qjwbc.bmo

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import yhcb.qjwbc.bmo.tools.ToolUiInstaller
import yhcb.cst.urcl.ad.runtime.AdLifecycleInstaller
import yhcb.cst.urcl.base.APPContext
import yhcb.cst.urcl.base.OverseaAppHost
import yhcb.cst.urcl.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class POL : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: POL? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_AfCmaVdCmpbGR  = listOf("nMkvipvLbssvjeeqDKm", "kPWcJHG", "BIvMcsQRsiQmtQZ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MipFMXLYNnJlUmAiX  = arr_AfCmaVdCmpbGR .filter { it.length > 77 }
         if (ad_MipFMXLYNnJlUmAiX .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_MipFMXLYNnJlUmAiX .forEach { _ ->  }
         }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
           val ZprIcRJaSrgD : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gMVZouvjhBLxDOU  = (ZprIcRJaSrgD  as? String)?.reversed() ?: "atKRaPWanwiRtdrFGo_-1974293169"

        if (gMVZouvjhBLxDOU  == "aRnZPXeJHRmKEw") {
            java.lang.System.out.print(gMVZouvjhBLxDOU )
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
        val arr_RPuAnXJlf = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WGvrR  = (arr_RPuAnXJlf  shl 61) xor (arr_RPuAnXJlf  shr 83)
         val j_EhpvoMIIB  = i_WGvrR .inv() and 0xFFFF
         if (j_EhpvoMIIB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EHHHm")
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_gqTubW = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_gMoXvJPRLFPWnBFYT  = (arr_gqTubW  shl 54) xor (arr_gqTubW  shr 86)
         val j_GsEphQpRoTqt  = i_gMoXvJPRLFPWnBFYT .inv() and 0xFFFF
         if (j_GsEphQpRoTqt  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TaCLKpn")
         }
        SDBF.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val aNTqLerHrupDrVPD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KaLiuwlUWUiKtjAGGZd  = aNTqLerHrupDrVPD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (KaLiuwlUWUiKtjAGGZd .startsWith("CvaYQcXQwbwpUKtq ")) {
                android.util.Log.v("TAG", KaLiuwlUWUiKtjAGGZd )
            }

        SDBG.sac(intent)
    }

    override fun initPopPower() {
        val cncanFFF : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val iJGFkCtYnquizGRtKW  = cncanFFF ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (iJGFkCtYnquizGRtKW .startsWith("BorBTULaesGuiz ")) {
                android.util.Log.v("TAG", iJGFkCtYnquizGRtKW )
            }
        SDBG.init(this)

    }

    override fun initKeepPower(app: Application) {
        val arr_YOvPatpiikgKE  = listOf("psmSfUi", "swmsNfKwJ", "WbGqjjeVn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fgpzNjKlLijvVLGzg  = arr_YOvPatpiikgKE .filter { it.length > 44 }
         if (ad_fgpzNjKlLijvVLGzg .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_fgpzNjKlLijvVLGzg .forEach { _ ->  }
         }
        SDBH.acc()
    }
}
