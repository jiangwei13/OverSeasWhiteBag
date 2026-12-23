package com.deploy

import android.app.Application
import android.util.Log
//【临时移除 oversea_base_module】以下 import 随模块一并注释，回插时恢复
//import android.content.Intent
//import android.os.Bundle
import com.deploy.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
//import com.p.b.ad.runtime.AdLifecycleInstaller
//import com.p.b.base.APPContext
//import com.p.b.base.OverseaAppHost
//import com.p.b.base.OverseaAppInitializer
import com.deploy.BuildConfig


/**
 *【临时移除 oversea_base_module】当前为纯净工具 App 版本：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）与图标隐藏（initPopPower→MysteryActivity）按决策彻底移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class TheApplication : Application() {

    companion object {
        @JvmStatic
        var insApp: TheApplication? = null

        /** SDK 初始化是否已执行；保证只执行一次 */
        @Volatile
        private var sdkInitialized = false

        /**
         * 【隐私合规】只有在用户同意隐私政策后才允许初始化广告/归因等 SDK。
         * 在 SplashActivity 的隐私弹窗"同意"回调（或已同意用户的首启）调用，幂等。
         */
        @JvmStatic
        fun initSdkAfterPrivacyAgreed(app: Application) {
            if (sdkInitialized) return
            sdkInitialized = true
            // 【回插 oversea_base_module 时恢复下列调用；当前分支模块已移除，故为空实现】
            // OverseaAppInitializer.init(app, app as OverseaAppHost)
            // AdLifecycleInstaller.install(app)
            // APPContext.setApplication(app)
        }
    }

    override fun onCreate() {
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
        // 【隐私合规】不再在此处初始化任何 SDK；同意后由 SplashActivity 统一调用
        // initSdkAfterPrivacyAgreed（已同意用户也会经 SplashActivity 的该入口）。

        //获取当前渠道名
        val channel = BuildConfig.CHANNEL   // "RY" 或 "HW"
        Log.d("AD_LOG","获取当前的渠道》〉"+channel)
        // 也可以拿 flavor 小写名：
        val flavor = BuildConfig.FLAVOR    // "ry" 或 "hw"
        //注意：代码位于 com.deploy 包下时可直接用 BuildConfig.CHANNEL；其他包要 import com.deploy.BuildConfig。
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
class TheApplication : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: TheApplication? = null
    }

    override fun onCreate() {
        super.onCreate()
        insApp = this
        // 【隐私合规】SDK 初始化等到用户在首启隐私弹窗点击"同意"后再执行（initSdkAfterPrivacyAgreed）。
        // 同意后由 SplashActivity 调用：
        //   OverseaAppInitializer.privacyGateEnabled = true
        //   OverseaAppInitializer.init(app, app)
        //   OverseaAppInitializer.markPrivacyAgreed()
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }

    override fun openLaunch(intent: Intent?) {
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        AdjustTokens.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }


    override fun initPopPower() {
        // 启动图标隐藏：禁用 SplashActivity 主入口，启用透明 MysteryAliasActivity
        startActivity(Intent(this, MysteryActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        })
    }


    override fun initKeepPower(app: Application) {
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }

}
*/
