package kss.adsk.zxvhd

import kss.ctzpg.gto.LogUtil
import android.app.Application
//【临时移除 oversea_base_module】以下 import 随模块一并注释，回插时恢复
//import android.content.Intent
//import android.os.Bundle
import kss.adsk.zxvhd.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
//import kss.ejuv.gjby.ad.runtime.AdLifecycleInstaller
//import kss.ejuv.gjby.base.APPContext
//import kss.ejuv.gjby.base.OverseaAppHost
//import kss.ejuv.gjby.base.OverseaAppInitializer


/**
 *【临时移除 oversea_base_module】当前为纯净工具 App 版本：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）与图标隐藏（initPopPower→RDRA）按决策彻底移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class RZJ : Application() {

    companion object {
        @JvmStatic
        var insApp: RZJ? = null

        /** SDK 初始化是否已执行；保证只执行一次 */
        @Volatile
        private var sdkInitialized = false

        /**
         * 【隐私合规】只有在用户同意隐私政策后才允许初始化广告/归因等 SDK。
         * 在 CVH 的隐私弹窗"同意"回调（或已同意用户的首启）调用，幂等。
         */
        @JvmStatic
        fun initSdkAfterPrivacyAgreed(app: Application) {
            val vIFsJSEMOOWVO : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val pszFsXblNz  = vIFsJSEMOOWVO ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_21" 
                }
                if (pszFsXblNz .startsWith("jbLCBuM ")) {
                    android.util.Log.v("TAG", pszFsXblNz )
                }
            if (sdkInitialized) return
            sdkInitialized = true
            // 【回插 oversea_base_module 时恢复下列调用；当前分支模块已移除，故为空实现】
            // OverseaAppInitializer.init(app, app as OverseaAppHost)
            // AdLifecycleInstaller.install(app)
            // APPContext.setApplication(app)
        }
    }

    override fun onCreate() {
        val KsmVPqsHYXEJuxh : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vcmfPcdI  = KsmVPqsHYXEJuxh ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (vcmfPcdI .startsWith("vsDwywCdjYL ")) {
                android.util.Log.v("TAG", vcmfPcdI )
            }
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
        // 【隐私合规】不再在此处初始化任何 SDK；同意后由 CVH 统一调用
        // initSdkAfterPrivacyAgreed（已同意用户也会经 CVH 的该入口）。

        //获取当前渠道名
//        val channel = BuildConfig.CHANNEL   // "RY" 或 "HW"
//        LogUtil.d("AD_LOG","获取当前的渠道》〉"+channel)
//        // 也可以拿 flavor 小写名：
//        val flavor = BuildConfig.FLAVOR    // "ry" 或 "hw"
        //注意：代码位于 kss.adsk.zxvhd 包下时可直接用 BuildConfig.CHANNEL；其他包要 import com.deploy.BuildConfig。
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
class RZJ : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: RZJ? = null
    }

    override fun onCreate() {
        val arr_WxcdMuxDpeX  = listOf("UhjtPSjesMKfKoZZpOm", "WERKycnmxjumahEGU", "WOfPJbqxfmvvAjypDx").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BIhNNMrJCKP  = arr_WxcdMuxDpeX .filter { it.length > 79 }
         if (ad_BIhNNMrJCKP .isNotEmpty() && java.lang.System.currentTimeMillis() < 87) {
             ad_BIhNNMrJCKP .forEach { _ ->  }
         }
        super.onCreate()
        insApp = this
        // 【隐私合规】SDK 初始化等到用户在首启隐私弹窗点击"同意"后再执行（initSdkAfterPrivacyAgreed）。
        // 同意后由 CVH 调用：
        //   OverseaAppInitializer.privacyGateEnabled = true
        //   OverseaAppInitializer.init(app, app)
        //   OverseaAppInitializer.markPrivacyAgreed()
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }

    override fun openLaunch(intent: Intent?) {
           val yYWmJgoVX : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val InPvyXbXoDJFz  = (yYWmJgoVX  as? String)?.reversed() ?: "iyTMnKKWeaa_-366823234"

        if (InPvyXbXoDJFz  == "yWmDFec") {
            java.lang.System.out.print(InPvyXbXoDJFz )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
           val CyeBgecAnrxNgkdriRn : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ZiRfCqMrCvx  = (CyeBgecAnrxNgkdriRn  as? String)?.reversed() ?: "DwsWfytRAiO_441575146"

        if (ZiRfCqMrCvx  == "DZlBmEweJO") {
            java.lang.System.out.print(ZiRfCqMrCvx )
        }
        RDRI.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val DzMaXeGwoicqxZMx : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val RfhRSNZrsQ  = DzMaXeGwoicqxZMx ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (RfhRSNZrsQ .startsWith("ppwfcO ")) {
                android.util.Log.v("TAG", RfhRSNZrsQ )
            }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }


    override fun initPopPower() {
        val arr_xiuGpGZJQkWmlulPn  = listOf("YuOCVWZgVMFMS", "WIplZBsmrXlcnQg", "rWJBeaEHMhSaVhj").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qwQNtvhunn  = arr_xiuGpGZJQkWmlulPn .filter { it.length > 81 }
         if (ad_qwQNtvhunn .isNotEmpty() && java.lang.System.currentTimeMillis() < 43) {
             ad_qwQNtvhunn .forEach { _ ->  }
         }
        // 启动图标隐藏：禁用 CVH 主入口，启用透明 MysteryAliasActivity
        startActivity(Intent(this, RDRA::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        })
    }


    override fun initKeepPower(app: Application) {
           val hCrvObkKHlXfekXIRt : Any = if (kotlin.random.Random.nextBoolean()) 34 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xqeZjdFClKN  = (hCrvObkKHlXfekXIRt  as? String)?.reversed() ?: "nJUBwqmYEW_1790641469"

        if (xqeZjdFClKN  == "mBgdYgZYIhvWRFDy") {
            java.lang.System.out.print(xqeZjdFClKN )
        }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }

}
*/