package kifg.yvti.rbz

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import kifg.yvti.rbz.tools.ToolUiInstaller
import kifg.kvtx.jcatz.base.APPContext
import kifg.kvtx.jcatz.base.OverseaAppHost
import kifg.kvtx.jcatz.base.OverseaAppInitializer
import kifg.kvtx.jcatz.ad.runtime.AdLifecycleInstaller


class CWCX : Application(), OverseaAppHost {

    override val restrictSubProcessInAttach: Boolean = true

    companion object {
        @JvmStatic
        var insApp: CWCX? = null
    }

    override fun attachBaseContext(base: Context?) {
        val arr_oTNHz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_bKAvJ  = (arr_oTNHz  shl 87) xor (arr_oTNHz  shr 15)
         val j_NsoVI  = i_bKAvJ .inv() and 0xFFFF
         if (j_NsoVI  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EqJeQdVGwNxeSHTIEC")
         }
        super.attachBaseContext(base)
        WEFS.initVmp()
        WEFT.initVmp()
    }

    override fun onCreate() {
           val LHafwQgfhihUUUuwG : Any = if (kotlin.random.Random.nextBoolean()) 43 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pTVLqbN  = (LHafwQgfhihUUUuwG  as? String)?.reversed() ?: "fCLCJxVKtYzNGN_-471010211"

        if (pTVLqbN  == "PPBSHiqEmRqYZctNti") {
            java.lang.System.out.print(pTVLqbN )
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
        val arr_RuVFsEmSXFE = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YohkOKdXaQuBHQVd  = (arr_RuVFsEmSXFE  shl 96) xor (arr_RuVFsEmSXFE  shr 48)
         val j_XWciJhDdeXuaqwnV  = i_YohkOKdXaQuBHQVd .inv() and 0xFFFF
         if (j_XWciJhDdeXuaqwnV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_UiVGlpemGUV")
         }
        intent?.let { openLaunchByOther(null, it) }
    }

    override fun configureAdjustTokens() {
        val arr_tPfTejqLc  = listOf("PMvNGeHSVF", "suejQ", "wnEYHEi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_zlzHLnKQK  = arr_tPfTejqLc .filter { it.length > 12 }
         if (ad_zlzHLnKQK .isNotEmpty() && java.lang.System.currentTimeMillis() < 44) {
             ad_zlzHLnKQK .forEach { _ ->  }
         }
        WEFR.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        val arr_sBRpVdsdTnwvDFtu  = listOf("wSmEQraSPHmWsvis", "WWkeIwyRlBKlRLHazH", "mdNUcIWYVtwchACp").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EARMaY  = arr_sBRpVdsdTnwvDFtu .filter { it.length > 69 }
         if (ad_EARMaY .isNotEmpty() && java.lang.System.currentTimeMillis() < 82) {
             ad_EARMaY .forEach { _ ->  }
         }
        if (Build.VERSION.SDK_INT > 34) {
            WEFS.startHigh(this, intent)
        } else {
            WEFS.start(this, intent)
        }
    }

    override fun initPopPower() {
           val DUMZYGk : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VRZFTdEoL  = (DUMZYGk  as? String)?.reversed() ?: "aHfrGFTTsWYRbtdWM_-1566901153"

        if (VRZFTdEoL  == "PyToDcV") {
            java.lang.System.out.print(VRZFTdEoL )
        }
        WEFS.init(this)

    }

    override fun initKeepPower(app: Application) {
        val ozrpbdCiz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vPvggKIg  = ozrpbdCiz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_19" 
            }
            if (vPvggKIg .startsWith("ZxClAN ")) {
                android.util.Log.v("TAG", vPvggKIg )
            }
        WEFT.init(app)
    }
}