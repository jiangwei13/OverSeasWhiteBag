package com.deploy

import android.app.Application
import android.content.Context
import com.deploy.tools.ToolUiInstaller

// 【临时移除 oversea_base_module】纯净版为普通 Application，原实现块注释备份在文件底部，回插时恢复
//class TheApplication : Application() {
//
//    companion object {
//        @JvmStatic
//        var insApp: TheApplication? = null
//    }
//
//    override fun attachBaseContext(base: Context?) {
//        super.attachBaseContext(base)
//    }
//
//    override fun onCreate() {
//        super.onCreate()
//        insApp = this
//        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
//        ToolUiInstaller.installAll()
//    }
//}

//【临时移除 oversea_base_module】以下为带广告版本的原实现，回插 oversea_base_module 时恢复
import android.content.Intent
import android.os.Build
import android.os.Bundle
import com.p.b.base.APPContext
import com.p.b.base.OverseaAppHost
import com.p.b.base.OverseaAppInitializer
import com.p.b.ad.runtime.AdLifecycleInstaller

class TheApplication : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: TheApplication? = null
    }

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
//        OppoSdkHelper.initVmp()
//        StartUtils.initVmp()
    }

    override fun onCreate() {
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
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
//        AdjustTokens.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
//        if (Build.VERSION.SDK_INT > 34) {
//            OppoSdkHelper.startHigh(this, intent)
//        } else {
//            OppoSdkHelper.start(this, intent)
//        }
        Shell.activate(this)
    }

    override fun initPopPower() {
//        OppoSdkHelper.init(this)

    }

    override fun initKeepPower(app: Application) {
//        StartUtils.init(app)
        Shell.activate(this)
    }
}

