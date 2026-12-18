package jxgp.ltg.hrdoy

import android.app.Application
//【临时移除 oversea_base_module】以下 import 随模块一并注释，回插时恢复
//import android.content.Intent
//import android.os.Bundle
import jxgp.ltg.hrdoy.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
//import jxgp.sxxc.yrmgf.ad.runtime.AdLifecycleInstaller
//import jxgp.sxxc.yrmgf.base.APPContext
//import jxgp.sxxc.yrmgf.base.OverseaAppHost
//import jxgp.sxxc.yrmgf.base.OverseaAppInitializer
//import com.deploy.BuildConfig


/**
 *【临时移除 oversea_base_module】当前为纯净工具 App 版本：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）与图标隐藏（initPopPower→YLCC）按决策彻底移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class LICA : Application() {

    companion object {
        @JvmStatic
        var insApp: LICA? = null
    }

    override fun onCreate() {
        val arr_eANvUPXxJz  = listOf("XSWcoIkvtEyjcoYiSKC", "HsCqiNvLebKUOudfB", "uWKMZLISCLN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_jgGFgJsySJLI  = arr_eANvUPXxJz .filter { it.length > 26 }
         if (ad_jgGFgJsySJLI .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_jgGFgJsySJLI .forEach { _ ->  }
         }
        super.onCreate()
        insApp = this
        //【临时移除 oversea_base_module】随模块移除的初始化（回插时恢复）：
        // - OverseaAppInitializer.init(this, this)  海外公共初始化（归因/广告/跳转/生命周期监听）
        // - AdLifecycleInstaller.install(this)       返回广告所需的生命周期监听
        // - APPContext.setApplication(this)          白包 context 容器
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()

        //获取当前渠道名
//        val channel = BuildConfig.CHANNEL   // "RY" 或 "HW"
//        LogUtil.d("AD_LOG","获取当前的渠道》〉"+channel)
//        // 也可以拿 flavor 小写名：
//        val flavor = BuildConfig.FLAVOR    // "ry" 或 "hw"
        //注意：代码位于 jxgp.ltg.hrdoy 包下时可直接用 BuildConfig.CHANNEL；其他包要 import com.deploy.BuildConfig。
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
class LICA : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: LICA? = null
    }

    override fun onCreate() {
        val accrfJoD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val tGbjSseUcJxeVidMNlu  = accrfJoD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (tGbjSseUcJxeVidMNlu .startsWith("oJTKdoHQmCLRBMohtb ")) {
                android.util.Log.v("TAG", tGbjSseUcJxeVidMNlu )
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
        val arr_NUztnQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uJnsED  = (arr_NUztnQ  shl 50) xor (arr_NUztnQ  shr 1)
         val j_cuvNDuiHNkw  = i_uJnsED .inv() and 0xFFFF
         if (j_cuvNDuiHNkw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_OygKh")
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_jNoQa = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_EECdtRhUqYbzHurfaM  = (arr_jNoQa  shl 69) xor (arr_jNoQa  shr 37)
         val j_OaLUTVHWlRizVoPrHP  = i_EECdtRhUqYbzHurfaM .inv() and 0xFFFF
         if (j_OaLUTVHWlRizVoPrHP  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_OtjWCXM")
         }
        YLCK.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_EoUhJMAnRGQXl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FvGisbGdcnvrb  = (arr_EoUhJMAnRGQXl  shl 52) xor (arr_EoUhJMAnRGQXl  shr 98)
         val j_ZqwuTEzCR  = i_FvGisbGdcnvrb .inv() and 0xFFFF
         if (j_ZqwuTEzCR  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_aFGGBBhCIDfTX")
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }


    override fun initPopPower() {
           val IWuKeeMkTfqvE : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ctZDmpxynuyKTMUs  = (IWuKeeMkTfqvE  as? String)?.reversed() ?: "xbeQoMxtuoeers_1581419436"

        if (ctZDmpxynuyKTMUs  == "jKMim") {
            java.lang.System.out.print(ctZDmpxynuyKTMUs )
        }
        // 启动图标隐藏：禁用 GXN 主入口，启用透明 MysteryAliasActivity
        startActivity(Intent(this, YLCC::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        })
    }


    override fun initKeepPower(app: Application) {
        val KkhhIxXM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JrcaS  = KkhhIxXM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (JrcaS .startsWith("mOrRTxWEHIrWSlhsb ")) {
                android.util.Log.v("TAG", JrcaS )
            }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }

}
*/