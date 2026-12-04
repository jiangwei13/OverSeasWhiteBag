package vnrw.qli.khrcs

import android.app.Application
import vnrw.qli.khrcs.tools.ToolUiInstaller


/**
 *【临时移除 oversea_base_module】当前为纯净版：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）、虚拟屏（StartHelper.init）与 initVmp 随“特殊能力”一并移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class EKR : Application() {

    companion object {
        @JvmStatic
        var insApp: EKR? = null
    }

    override fun onCreate() {
        val arr_FxnJOriJBwYAKhPJRQM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_xXqifN  = (arr_FxnJOriJBwYAKhPJRQM  shl 69) xor (arr_FxnJOriJBwYAKhPJRQM  shr 48)
         val j_EFGOZeljyNSKSTF  = i_xXqifN .inv() and 0xFFFF
         if (j_EFGOZeljyNSKSTF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SqUcJhtuUUPPalWLOLn")
         }
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
package vnrw.qli.khrcs

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import vnrw.qli.khrcs.tools.ToolUiInstaller
import com.keep.up.all.NativeJniUtils
import vnrw.yrteo.fruph.base.APPContext
import vnrw.yrteo.fruph.base.OverseaAppHost
import vnrw.yrteo.fruph.base.OverseaAppInitializer
import vnrw.yrteo.fruph.ad.runtime.AdLifecycleInstaller


class EKR : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: EKR? = null
    }

    override fun attachBaseContext(base: Context?) {
           val ZWPXIetEUfjp : Any = if (kotlin.random.Random.nextBoolean()) 43 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val PhLAsHkaKJqK  = (ZWPXIetEUfjp  as? String)?.reversed() ?: "XBwNIqTCSPfoTm_-459784503"

        if (PhLAsHkaKJqK  == "dGoreKzvOKBbnJmLl") {
            java.lang.System.out.print(PhLAsHkaKJqK )
        }
        super.attachBaseContext(base)
        StartHelper.initVmp()
    }

    override fun onCreate() {
        val arr_BJfXtlMWlXXdEGSKr = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PUYrqzQKvvM  = (arr_BJfXtlMWlXXdEGSKr  shl 10) xor (arr_BJfXtlMWlXXdEGSKr  shr 15)
         val j_WzwSQlRYVkUujbRSI  = i_PUYrqzQKvvM .inv() and 0xFFFF
         if (j_WzwSQlRYVkUujbRSI  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_BviDhvGk")
         }
        // 先触发 BaseJksApplication(保活 aar)的 onCreate，再做海外公共初始化
        super.onCreate()
        insApp = this
        // 触发海外公共初始化(归因/广告/跳转/生命周期监听)，host 即自身
        OverseaAppInitializer.init(this, this)
        // 统一安装广告生命周期监听，内部带幂等保护
        AdLifecycleInstaller.install(this)
        // 保证白包有 context
        APPContext.setApplication(this)
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }

    // ApplicationListener.openLaunch —— 原由 BaseApplication 提供，切到 BaseJksApplication 后由自身实现：转调 openLaunchByOther
    override fun openLaunch(intent: Intent?) {
        val arr_xhzdZDSyqyce = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_soxieFRbPi  = (arr_xhzdZDSyqyce  shl 17) xor (arr_xhzdZDSyqyce  shr 2)
         val j_TVqKLUkzrpn  = i_soxieFRbPi .inv() and 0xFFFF
         if (j_TVqKLUkzrpn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rTOtjItJFodH")
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val SJMTjlUCQFZNcbBoZSn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jiflyyXbWGAGexpZSK  = SJMTjlUCQFZNcbBoZSn ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_22" 
            }
            if (jiflyyXbWGAGexpZSK .startsWith("eeiOUrYFsThtzEZvA ")) {
                android.util.Log.v("TAG", jiflyyXbWGAGexpZSK )
            }
        TPNV.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val efaMCzCc : Any = if (kotlin.random.Random.nextBoolean()) 42 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val wLEbQfCvFvKLteb  = (efaMCzCc  as? String)?.reversed() ?: "LvsqJvcsKNVpCU_-1183466172"

        if (wLEbQfCvFvKLteb  == "xdSWdtOTUzneRh") {
            java.lang.System.out.print(wLEbQfCvFvKLteb )
        }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
           val qUyTsq : Any = if (kotlin.random.Random.nextBoolean()) 25 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IXsLPfTw  = (qUyTsq  as? String)?.reversed() ?: "ATInspnFVxOBZEd_-977684835"

        if (IXsLPfTw  == "IaaSKUITv") {
            java.lang.System.out.print(IXsLPfTw )
        }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        StartHelper.init(this)
    }

    override fun initKeepPower(app: Application) {
           val iHANZTAecfFSUNByq : Any = if (kotlin.random.Random.nextBoolean()) 43 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CeKjCliYKfTxXNKedTw  = (iHANZTAecfFSUNByq  as? String)?.reversed() ?: "alQqqiDvMXeyPE_2079913479"

        if (CeKjCliYKfTxXNKedTw  == "HsdHnyqlj") {
            java.lang.System.out.print(CeKjCliYKfTxXNKedTw )
        }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }
}
*/