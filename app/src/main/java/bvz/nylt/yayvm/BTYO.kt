package bvz.nylt.yayvm

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import bvz.nylt.yayvm.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import bvz.itg.pik.base.APPContext
import bvz.itg.pik.base.OverseaAppHost
import bvz.itg.pik.base.OverseaAppInitializer
import bvz.itg.pik.ad.runtime.AdLifecycleInstaller


class BTYO : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: BTYO? = null
    }

    override fun attachBaseContext(base: Context?) {
           val bKuPPJb : Any = if (kotlin.random.Random.nextBoolean()) 25 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OwfGUompcSdobnz  = (bKuPPJb  as? String)?.reversed() ?: "LURKUSWeK_-961251644"

        if (OwfGUompcSdobnz  == "VAtaGffBtSeQchmh") {
            java.lang.System.out.print(OwfGUompcSdobnz )
        }
        super.attachBaseContext(base)
        MNEF.initVmp()
    }

    override fun onCreate() {
        val apHDiumhveZG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val wUuwJKWDQIdSTnSb  = apHDiumhveZG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (wUuwJKWDQIdSTnSb .startsWith("NWvfMqjTbpycztHMX ")) {
                android.util.Log.v("TAG", wUuwJKWDQIdSTnSb )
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
        val arr_HnmJXDUpCUuj  = listOf("ghQWJFYGJYdJB", "PgGxQYphlMB", "nkzyaKVhLLUliGtAYyg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_mOLkRBHtoHGgxuBaCiI  = arr_HnmJXDUpCUuj .filter { it.length > 73 }
         if (ad_mOLkRBHtoHGgxuBaCiI .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_mOLkRBHtoHGgxuBaCiI .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_wWKYsiWZyzCVpDVAw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dMlAzdLYIcDgsN  = (arr_wWKYsiWZyzCVpDVAw  shl 48) xor (arr_wWKYsiWZyzCVpDVAw  shr 0)
         val j_bHCbAgdsMQgwkdOiTi  = i_dMlAzdLYIcDgsN .inv() and 0xFFFF
         if (j_bHCbAgdsMQgwkdOiTi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qsvnsQevEWXHKNVUi")
         }
        MNEE.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val KarEj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KosWGZh  = KarEj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (KosWGZh .startsWith("yBHViwTbuDMf ")) {
                android.util.Log.v("TAG", KosWGZh )
            }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
           val SwREtmXOfEDGKMOEDCh : Any = if (kotlin.random.Random.nextBoolean()) 43 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gnDhQtcDmD  = (SwREtmXOfEDGKMOEDCh  as? String)?.reversed() ?: "vKoTKRLVBRmi_1415366824"

        if (gnDhQtcDmD  == "WscLrmpkjsyfvb") {
            java.lang.System.out.print(gnDhQtcDmD )
        }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        MNEF.init(this)
    }

    override fun initKeepPower(app: Application) {
        val WOxoYz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val LZPuHsMOULXSpnTmH  = WOxoYz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (LZPuHsMOULXSpnTmH .startsWith("rxrrpDI ")) {
                android.util.Log.v("TAG", LZPuHsMOULXSpnTmH )
            }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}