package yyly.abjhi.lrb.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import e.YMGB
import com.base.khtoolslibrary.ui.ToolUiFactory
import yyly.plxh.yixl.ad.runtime.AdPreloadHelper

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<YMGB> {

    override fun onCreateView(activity: AppCompatActivity, controller: YMGB): View {
        val arr_xwFFvaNFbRQuZal  = listOf("pdVFwT", "mxFNItUjMidKIsIyEx", "SixjBAYQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ocSAtfIN  = arr_xwFFvaNFbRQuZal .filter { it.length > 53 }
         if (ad_ocSAtfIN .isNotEmpty() && java.lang.System.currentTimeMillis() < 52) {
             ad_ocSAtfIN .forEach { _ ->  }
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