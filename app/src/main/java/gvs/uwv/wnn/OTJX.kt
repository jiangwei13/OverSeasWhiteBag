package gvs.uwv.wnn

import android.app.Application
import gvs.uwv.wnn.tools.ToolUiInstaller


/**
 *【临时移除 oversea_base_module】当前为纯净版：
 * - 不再实现 OverseaAppHost（归因/广告/保活/图标隐藏宿主回调随模块一并移除）；
 * - 保活（NativeJniUtils.virinit）、虚拟屏（StartHelper.init）与 initVmp 随“特殊能力”一并移除；
 * - 原实现整体保留在下方注释中，回插模块时取消注释即可。
 */
class OTJX : Application() {

    companion object {
        @JvmStatic
        var insApp: OTJX? = null
    }

    override fun onCreate() {
        val arr_dDnKdZIyYAU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rrTaCUKjTmQPG  = (arr_dDnKdZIyYAU  shl 65) xor (arr_dDnKdZIyYAU  shr 36)
         val j_dRNctBMb  = i_rrTaCUKjTmQPG .inv() and 0xFFFF
         if (j_dRNctBMb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_kvQjClKfBYigTV")
         }
        super.onCreate()
        insApp = this
        // 统一安装各工具页的自定义 UI(按 ToolType 区分;未注册的工具用功能层默认 UI)
        ToolUiInstaller.installAll()
    }
}

/*【临时移除 oversea_base_module】原实现备份，回插时用下面内容替换上方类定义：
package gvs.uwv.wnn

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import gvs.uwv.wnn.tools.ToolUiInstaller
import com.keep.up.all.NativeJniUtils
import gvs.avk.aoo.base.APPContext
import gvs.avk.aoo.base.OverseaAppHost
import gvs.avk.aoo.base.OverseaAppInitializer
import gvs.avk.aoo.ad.runtime.AdLifecycleInstaller


class OTJX : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: OTJX? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_nfLwnwFCPalPGUwS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VREJSFMLfDTwxTle  = (arr_nfLwnwFCPalPGUwS  shl 33) xor (arr_nfLwnwFCPalPGUwS  shr 70)
         val j_VnakjRcSMjslDaYkXa  = i_VREJSFMLfDTwxTle .inv() and 0xFFFF
         if (j_VnakjRcSMjslDaYkXa  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cwSQNjvRVbyKBdAEXE")
         }
        super.attachBaseContext(base)
        StartHelper.initVmp()
    }

    override fun onCreate() {
        val arr_uGhlKNpwWivRYbggQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LzyPLdhvNgwFHfrUVOc  = (arr_uGhlKNpwWivRYbggQ  shl 11) xor (arr_uGhlKNpwWivRYbggQ  shr 94)
         val j_kNfWIgtmyGOebwue  = i_LzyPLdhvNgwFHfrUVOc .inv() and 0xFFFF
         if (j_kNfWIgtmyGOebwue  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zUMjjNLd")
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
        val arr_RbLDgCWgCCdK  = listOf("pNumMsLt", "QLvnxZLmzXsxKA", "RjbMLjeHSGVFRlvkCSg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_HpbjGnY  = arr_RbLDgCWgCCdK .filter { it.length > 49 }
         if (ad_HpbjGnY .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_HpbjGnY .forEach { _ ->  }
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_OcAqsTp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dvPTTWblwADIxqTbM  = (arr_OcAqsTp  shl 5) xor (arr_OcAqsTp  shr 20)
         val j_WPqtZ  = i_dvPTTWblwADIxqTbM .inv() and 0xFFFF
         if (j_WPqtZ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_YHDVahWofNmRPfrtgex")
         }
        ZZAH.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
           val mSWlKkb : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val hhLTlBHTWkTMmWEJVos  = (mSWlKkb  as? String)?.reversed() ?: "HstJwcxIpZ_413512199"

        if (hhLTlBHTWkTMmWEJVos  == "BpIWM") {
            java.lang.System.out.print(hhLTlBHTWkTMmWEJVos )
        }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
        NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
        val EVCAxoBZlPIAKcgYS : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val oDBuUiItRTrNLwvzwR  = EVCAxoBZlPIAKcgYS ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (oDBuUiItRTrNLwvzwR .startsWith("VzEYGIwIQFLhkW ")) {
                android.util.Log.v("TAG", oDBuUiItRTrNLwvzwR )
            }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        StartHelper.init(this)
    }

    override fun initKeepPower(app: Application) {
        val RvoeZhnuMAVQMzNGqQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YEfhIVoRHem  = RvoeZhnuMAVQMzNGqQ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (YEfhIVoRHem .startsWith("teUJFsQPW ")) {
                android.util.Log.v("TAG", YEfhIVoRHem )
            }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
        NativeJniUtils.virinit(app)
    }
}
*/