package eig.rwnyi.ikjry

import android.app.Application
import eig.rwnyi.ikjry.tools.ToolUiInstaller


/**
 *【临时移除 oversea_base_module】当前为纯净版：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）、虚拟屏（StartHelper.init）与 initVmp 随“特殊能力”一并移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class NZIJ : Application() {

    companion object {
        @JvmStatic
        var insApp: NZIJ? = null
    }

    override fun onCreate() {
        val arr_HtxBo = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_snFXcCvlr  = (arr_HtxBo  shl 89) xor (arr_HtxBo  shr 18)
         val j_EpKDAfHwjTCVAjWJIx  = i_snFXcCvlr .inv() and 0xFFFF
         if (j_EpKDAfHwjTCVAjWJIx  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qXAArpOBpF")
         }
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
package eig.rwnyi.ikjry

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import eig.rwnyi.ikjry.tools.ToolUiInstaller
import com.keep.up.all.NativeJniUtils
import eig.eerlu.xkeu.base.APPContext
import eig.eerlu.xkeu.base.OverseaAppHost
import eig.eerlu.xkeu.base.OverseaAppInitializer
import eig.eerlu.xkeu.ad.runtime.AdLifecycleInstaller


class NZIJ : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: NZIJ? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_sIftRuGKETFapt  = listOf("fqwKbNohfzdDfKn", "kdWWDkWbXZey", "fuUSAXdYflkYCJvzZ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_tboSNWMU  = arr_sIftRuGKETFapt .filter { it.length > 76 }
         if (ad_tboSNWMU .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
             ad_tboSNWMU .forEach { _ ->  }
         }
        super.attachBaseContext(base)
        StartHelper.initVmp()
    }

    override fun onCreate() {
        val YHNjtHO : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HwNDjrrHhCHKuZif  = YHNjtHO ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_32" 
            }
            if (HwNDjrrHhCHKuZif .startsWith("prBLPEpyn ")) {
                android.util.Log.v("TAG", HwNDjrrHhCHKuZif )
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
        val tGEsmIsWnLwsaOybPj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val SkTIkAmdKHmdmrxoV  = tGEsmIsWnLwsaOybPj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (SkTIkAmdKHmdmrxoV .startsWith("wSWxUycvUKUMHz ")) {
                android.util.Log.v("TAG", SkTIkAmdKHmdmrxoV )
            }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val kLnXRwJlTDXfIl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GKLAVXeSeSQvNVuhgqT  = kLnXRwJlTDXfIl ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (GKLAVXeSeSQvNVuhgqT .startsWith("cjMQnsNRiorFjM ")) {
                android.util.Log.v("TAG", GKLAVXeSeSQvNVuhgqT )
            }
        UVGR.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val MjIxJHfw : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val yJLcsCsIv  = (MjIxJHfw  as? String)?.reversed() ?: "WGibMCDfKbVr_-1453420453"

        if (yJLcsCsIv  == "OJKledBVFAMr") {
            java.lang.System.out.print(yJLcsCsIv )
        }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
           val AsRMFRRWVUrPHtjGnZ : Any = if (kotlin.random.Random.nextBoolean()) 71 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WzACZGnAbMOewqPDvqP  = (AsRMFRRWVUrPHtjGnZ  as? String)?.reversed() ?: "vEJAskHvvJiqo_1029460016"

        if (WzACZGnAbMOewqPDvqP  == "BAwBNNJxoHgaMZRW") {
            java.lang.System.out.print(WzACZGnAbMOewqPDvqP )
        }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        StartHelper.init(this)
    }

    override fun initKeepPower(app: Application) {
        val mgDdkhWjnz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GqMIEglrJdiDbtLWXGW  = mgDdkhWjnz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (GqMIEglrJdiDbtLWXGW .startsWith("ArtVzb ")) {
                android.util.Log.v("TAG", GqMIEglrJdiDbtLWXGW )
            }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }
}
*/