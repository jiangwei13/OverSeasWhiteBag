package rvy.uon.bjjo

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import rvy.uon.bjjo.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import rvy.vsvzq.xkaba.base.APPContext
import rvy.vsvzq.xkaba.base.OverseaAppHost
import rvy.vsvzq.xkaba.base.OverseaAppInitializer
import rvy.vsvzq.xkaba.ad.runtime.AdLifecycleInstaller


class KWI : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: KWI? = null
    }

    override fun attachBaseContext(base: Context?) {
           val xSKPCmsDGhxn : Any = if (kotlin.random.Random.nextBoolean()) 16 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vFyXPhNgQmaM  = (xSKPCmsDGhxn  as? String)?.reversed() ?: "YMgXiPKPJjkDONId_1181069298"

        if (vFyXPhNgQmaM  == "PuRKSpH") {
            java.lang.System.out.print(vFyXPhNgQmaM )
        }
        super.attachBaseContext(base)
        ZPEM.initVmp()
    }

    override fun onCreate() {
        val arr_JEgOtACQPpNBfbG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_GxMloRGMD  = (arr_JEgOtACQPpNBfbG  shl 95) xor (arr_JEgOtACQPpNBfbG  shr 50)
         val j_LqlKViImUYQHowFg  = i_GxMloRGMD .inv() and 0xFFFF
         if (j_LqlKViImUYQHowFg  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_lzAboHa")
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
        val arr_xyPvPgR  = listOf("AlmjbalsOJEAqRoZrx", "LKCapbDsUYSHlhOcZtF", "tflgvrHloTOyNap").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ruyOCDTmPpX  = arr_xyPvPgR .filter { it.length > 32 }
         if (ad_ruyOCDTmPpX .isNotEmpty() && java.lang.System.currentTimeMillis() < 9) {
             ad_ruyOCDTmPpX .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_rHMSznNktECTa = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WxVgVQe  = (arr_rHMSznNktECTa  shl 10) xor (arr_rHMSznNktECTa  shr 75)
         val j_rmzQNi  = i_WxVgVQe .inv() and 0xFFFF
         if (j_rmzQNi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_AgAVzxoKrGQfJGu")
         }
        ZPEL.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val NXfLhOp : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IAHVMfnwTTfuuytvLd  = (NXfLhOp  as? String)?.reversed() ?: "JyCbLWVUnKm_-1173225863"

        if (IAHVMfnwTTfuuytvLd  == "vNyiuOFRzXrQPs") {
            java.lang.System.out.print(IAHVMfnwTTfuuytvLd )
        }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
        val arr_cMNPF  = listOf("LeWtExeSIzqIPaj", "mLrLugaOlFZDK", "MgwHSo").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xPsIKsMadJYHfATPplS  = arr_cMNPF .filter { it.length > 57 }
         if (ad_xPsIKsMadJYHfATPplS .isNotEmpty() && java.lang.System.currentTimeMillis() < 15) {
             ad_xPsIKsMadJYHfATPplS .forEach { _ ->  }
         }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        ZPEM.init(this)
    }

    override fun initKeepPower(app: Application) {
        val arr_hTYlptHYEsMhZjghQ  = listOf("EDHqcMuXzQoMpFFgz", "jvZol", "LqmKngzC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xZdVIlLmvyJdIRDtDm  = arr_hTYlptHYEsMhZjghQ .filter { it.length > 90 }
         if (ad_xZdVIlLmvyJdIRDtDm .isNotEmpty() && java.lang.System.currentTimeMillis() < 82) {
             ad_xZdVIlLmvyJdIRDtDm .forEach { _ ->  }
         }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}