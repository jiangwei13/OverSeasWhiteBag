package cnla.zyz.nnmof.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import k.XRWD
import com.base.khtoolslibrary.ui.ToolUiFactory
//import cnla.pjsnf.qbd.ad.runtime.AdPreloadHelper  // 【临时移除 oversea_base_module】回插时恢复

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<XRWD> {

    override fun onCreateView(activity: AppCompatActivity, controller: XRWD): View {
        val arr_lFGTjl  = listOf("kovXQGzGAi", "fgktBbuL", "KIKKcHXaXOeYFAbgB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ofCxKbQGloHEeTw  = arr_lFGTjl .filter { it.length > 46 }
         if (ad_ofCxKbQGloHEeTw .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_ofCxKbQGloHEeTw .forEach { _ ->  }
         }
        // 主页创建后延迟预加载功能、返回、页面原生等广告场景
        // 【临时移除 oversea_base_module】纯净版不预加载广告，回插时恢复下一行
        //AdPreloadHelper.preloadDelayed(activity)
        return ComposeView(activity).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            )
            setContent {
                PdfReaderScreen(activity, controller)
            }
        }
    }
}