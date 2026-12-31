package yhcb.qjwbc.bmo.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import e.SDBN
import com.base.khtoolslibrary.ui.ToolUiFactory
import yhcb.cst.urcl.ad.runtime.AdPreloadHelper

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<SDBN> {

    override fun onCreateView(activity: AppCompatActivity, controller: SDBN): View {
        val arr_wobEkHIdTUoTFVJDIPP  = listOf("dAwSMRHWdOq", "VUJvFw", "PHUeAjOQEmvnvfS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_PdnafNeHXqdwE  = arr_wobEkHIdTUoTFVJDIPP .filter { it.length > 30 }
         if (ad_PdnafNeHXqdwE .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
             ad_PdnafNeHXqdwE .forEach { _ ->  }
         }
        // 主页创建后延迟预加载功能、返回、页面原生等广告场景
        AdPreloadHelper.preloadDelayed(activity)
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