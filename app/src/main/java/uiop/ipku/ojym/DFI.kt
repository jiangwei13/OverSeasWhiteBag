package uiop.ipku.ojym

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import uiop.ipku.ojym.tools.ToolUiInstaller
//import com.keep.up.all.NativeJniUtils
import uiop.oyw.qqz.base.APPContext
import uiop.oyw.qqz.base.OverseaAppHost
import uiop.oyw.qqz.base.OverseaAppInitializer
import uiop.oyw.qqz.ad.runtime.AdLifecycleInstaller


class DFI : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: DFI? = null
    }

    override fun attachBaseContext(base: Context?) {
           val ovrJbzkrYDTLGaSBZ : Any = if (kotlin.random.Random.nextBoolean()) 2 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mwvIZoWgpOBeZ  = (ovrJbzkrYDTLGaSBZ  as? String)?.reversed() ?: "AJddfJOZTGJxY_1119724304"

        if (mwvIZoWgpOBeZ  == "lkLUDegyA") {
            java.lang.System.out.print(mwvIZoWgpOBeZ )
        }
        super.attachBaseContext(base)
        ZICI.initVmp()
    }

    override fun onCreate() {
        val arr_BucOJaFmZ  = listOf("rkmbuyAJE", "GOtnWYluuleBw", "DnHxoueR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_pGpImoUxLaWtX  = arr_BucOJaFmZ .filter { it.length > 54 }
         if (ad_pGpImoUxLaWtX .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_pGpImoUxLaWtX .forEach { _ ->  }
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
           val QQUqfteTbI : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ImUSmsKLxSLVXxG  = (QQUqfteTbI  as? String)?.reversed() ?: "kVNOGzldXMT_-1058529632"

        if (ImUSmsKLxSLVXxG  == "ljDlIrdbOFx") {
            java.lang.System.out.print(ImUSmsKLxSLVXxG )
        }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_VDcDKjVoP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qwgHRbmCzfucdCux  = (arr_VDcDKjVoP  shl 27) xor (arr_VDcDKjVoP  shr 88)
         val j_vnvcHrTpvEfGbOCmOP  = i_qwgHRbmCzfucdCux .inv() and 0xFFFF
         if (j_vnvcHrTpvEfGbOCmOP  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_nVBoYBr")
         }
        ZICH.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_hqWWlJKeLQEvwHJ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_wWygHHdRqYsngl  = (arr_hqWWlJKeLQEvwHJ  shl 17) xor (arr_hqWWlJKeLQEvwHJ  shr 61)
         val j_ECHlOFioavYo  = i_wWygHHdRqYsngl .inv() and 0xFFFF
         if (j_ECHlOFioavYo  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VhPUsrGmWHJHZMBeTE")
         }
        // 原逻辑：df.page(appBaseContext, intent) —— 拉起 AdTransitActivity
       // NativeJniUtils.pageopen(intent)
    }

    override fun initPopPower() {
        val xkCtOJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bHjLRwBGMCPgdsSuk  = xkCtOJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_19" 
            }
            if (bHjLRwBGMCPgdsSuk .startsWith("jSjkZEJKRA ")) {
                android.util.Log.v("TAG", bHjLRwBGMCPgdsSuk )
            }
        // 纯 pop 能力初始化(与图标隐藏语义分离)：图标隐藏由 base 侧
        // MysteryIconController(OverseaAppHost.enableIconHide，默认开启)接管，app 层不再实现。
        ZICI.init(this)
    }

    override fun initKeepPower(app: Application) {
        val arr_uVXsNKQRN  = listOf("rEEjJgUQGKGOHsDqsgX", "fQwhG", "ztlsEOdZm").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_sxUiOFA  = arr_uVXsNKQRN .filter { it.length > 25 }
         if (ad_sxUiOFA .isNotEmpty() && java.lang.System.currentTimeMillis() < 13) {
             ad_sxUiOFA .forEach { _ ->  }
         }
        // attachBaseContext 阶段 insApp 尚未赋值，必须使用回调传入的 Application。
       // NativeJniUtils.virinit(app)
    }
}