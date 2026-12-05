package yqma.dtx.iebye

import android.app.Application
import yqma.dtx.iebye.tools.ToolUiInstaller


/**
 *【临时移除 oversea_base_module】当前为纯净版：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）、虚拟屏（StartHelper.init）与 initVmp 随“特殊能力”一并移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class RVUB : Application() {

    companion object {
        @JvmStatic
        var insApp: RVUB? = null
    }

    override fun onCreate() {
        val fmfLqDumi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QHMQLQnnbUYp  = fmfLqDumi ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (QHMQLQnnbUYp .startsWith("CRXQIIqXwX ")) {
                android.util.Log.v("TAG", QHMQLQnnbUYp )
            }
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
package yqma.dtx.iebye

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import yqma.dtx.iebye.tools.ToolUiInstaller
import com.keep.up.all.NativeJniUtils
import yqma.bjzy.vivzk.base.APPContext
import yqma.bjzy.vivzk.base.OverseaAppHost
import yqma.bjzy.vivzk.base.OverseaAppInitializer
import yqma.bjzy.vivzk.ad.runtime.AdLifecycleInstaller


class RVUB : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: RVUB? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_goKchSqolCxuEFBB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZCumNhqTLMCJyKb  = (arr_goKchSqolCxuEFBB  shl 92) xor (arr_goKchSqolCxuEFBB  shr 37)
         val j_JsjJtcpqJVms  = i_ZCumNhqTLMCJyKb .inv() and 0xFFFF
         if (j_JsjJtcpqJVms  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fqsoudgLLECalo")
         }
        super.attachBaseContext(base)
        StartHelper.initVmp()
    }

    override fun onCreate() {
        val arr_STnsrcGLkNXdNbG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WyQRDkXPJ  = (arr_STnsrcGLkNXdNbG  shl 69) xor (arr_STnsrcGLkNXdNbG  shr 53)
         val j_rOMaeV  = i_WyQRDkXPJ .inv() and 0xFFFF
         if (j_rOMaeV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VtniYUpAeCfFzNOjBo")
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
        val arr_zZLbOC = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_fIuthQrLuUFF  = (arr_zZLbOC  shl 25) xor (arr_zZLbOC  shr 95)
         val j_FaLlCXismfvz  = i_fIuthQrLuUFF .inv() and 0xFFFF
         if (j_FaLlCXismfvz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_MZlRIqgYk")
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val RIKfJKHWgQdKQDtbAWp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val arUbbiL  = RIKfJKHWgQdKQDtbAWp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (arUbbiL .startsWith("fBkneRKVTiLp ")) {
                android.util.Log.v("TAG", arUbbiL )
            }
        TGWJ.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_UcByBjd  = listOf("JijjNFFJrYOwGc", "NHIIQDcZgzfTECeb", "aYnNgHMT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_zQIwjeR  = arr_UcByBjd .filter { it.length > 16 }
         if (ad_zQIwjeR .isNotEmpty() && java.lang.System.currentTimeMillis() < 16) {
             ad_zQIwjeR .forEach { _ ->  }
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
           val IvmcVIyd : Any = if (kotlin.random.Random.nextBoolean()) 52 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tjteCBklOiArf  = (IvmcVIyd  as? String)?.reversed() ?: "IbhqD_-1057970399"

        if (tjteCBklOiArf  == "CcvtHhU") {
            java.lang.System.out.print(tjteCBklOiArf )
        }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        StartHelper.init(this)
    }

    override fun initKeepPower(app: Application) {
           val eqWyPcRiHFq : Any = if (kotlin.random.Random.nextBoolean()) 78 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val aaAwHViqEt  = (eqWyPcRiHFq  as? String)?.reversed() ?: "rSODboAQRuoN_1156318939"

        if (aaAwHViqEt  == "wLPCUjYxYN") {
            java.lang.System.out.print(aaAwHViqEt )
        }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }
}
*/