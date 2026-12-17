package djml.mgju.ciand.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import e.UKQF
import com.base.khtoolslibrary.ui.ToolUiFactory
import djml.cwgp.twv.ad.runtime.AdPreloadHelper

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<UKQF> {

    override fun onCreateView(activity: AppCompatActivity, controller: UKQF): View {
        val arr_IkaRZARO  = listOf("IIjZbsw", "ZPmgDpdzIT", "oxoqWCUdZLLu").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_nRxeG  = arr_IkaRZARO .filter { it.length > 22 }
         if (ad_nRxeG .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
             ad_nRxeG .forEach { _ ->  }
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