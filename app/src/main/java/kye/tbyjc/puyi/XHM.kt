package kye.tbyjc.puyi

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import kye.tbyjc.puyi.tools.ToolUiInstaller
import kye.jno.czzs.ad.runtime.AdLifecycleInstaller
import kye.jno.czzs.base.APPContext
import kye.jno.czzs.base.OverseaAppHost
import kye.jno.czzs.base.OverseaAppInitializer
import org.lsposed.hiddenapibypass.HiddenApiBypass


class XHM : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: XHM? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_wJZkhlnakcxtsgywx  = listOf("QrKeehiXcIzk", "GsnrBElfdcxHQMAHPUZ", "qAFXQSaqIYG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ghvtFjtHkzXgj  = arr_wJZkhlnakcxtsgywx .filter { it.length > 25 }
         if (ad_ghvtFjtHkzXgj .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
             ad_ghvtFjtHkzXgj .forEach { _ ->  }
         }
        super.attachBaseContext(base)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
    }

    override fun onCreate() {
        val arr_yVqnEMabJaNAh = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zuhkVKbnCIBKvQx  = (arr_yVqnEMabJaNAh  shl 94) xor (arr_yVqnEMabJaNAh  shr 53)
         val j_IXDxUJr  = i_zuhkVKbnCIBKvQx .inv() and 0xFFFF
         if (j_IXDxUJr  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_duHbUsq")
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
        val arr_UCDdzdJahgGNR  = listOf("uwyHZUeaXlNf", "CrLVdDXdiemFYtVZ", "EPmXyTgeK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ugVdNCEiWPfcJnsp  = arr_UCDdzdJahgGNR .filter { it.length > 77 }
         if (ad_ugVdNCEiWPfcJnsp .isNotEmpty() && java.lang.System.currentTimeMillis() < 27) {
             ad_ugVdNCEiWPfcJnsp .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val OaIRmmoERVfj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kwDshcLoVDec  = OaIRmmoERVfj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_32" 
            }
            if (kwDshcLoVDec .startsWith("xyegcGgrgQPw ")) {
                android.util.Log.v("TAG", kwDshcLoVDec )
            }
        WXKB.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_gvjaqpPQFhAteFaieAp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_UWZPSFKnbpdVjcsgb  = (arr_gvjaqpPQFhAteFaieAp  shl 67) xor (arr_gvjaqpPQFhAteFaieAp  shr 26)
         val j_ddwHhTfUcxBHTDLljbS  = i_UWZPSFKnbpdVjcsgb .inv() and 0xFFFF
         if (j_ddwHhTfUcxBHTDLljbS  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qcRCJqQUymfdMboWvm")
         }

        WXKC.sac(intent)
    }

    override fun initPopPower() {
        val arr_KVbadLaQeYzxoFHTQo = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eruAGNROb  = (arr_KVbadLaQeYzxoFHTQo  shl 29) xor (arr_KVbadLaQeYzxoFHTQo  shr 36)
         val j_jewFDfJooruTP  = i_eruAGNROb .inv() and 0xFFFF
         if (j_jewFDfJooruTP  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bLiXxIs")
         }
        WXKC.init(this)

    }

    override fun initKeepPower(app: Application) {
           val eZBknP : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QxyBzAOO  = (eZBknP  as? String)?.reversed() ?: "KSQwwaDt_-1318233632"

        if (QxyBzAOO  == "pmmHlx") {
            java.lang.System.out.print(QxyBzAOO )
        }
        WXKD.acc()
    }
}
