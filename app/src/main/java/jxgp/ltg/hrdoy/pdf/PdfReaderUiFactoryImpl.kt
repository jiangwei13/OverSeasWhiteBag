package jxgp.ltg.hrdoy.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import e.YLCP
import com.base.khtoolslibrary.ui.ToolUiFactory
//【临时移除 oversea_base_module】广告预加载 import 随模块注释，回插时恢复
//import jxgp.sxxc.yrmgf.ad.runtime.AdPreloadHelper

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<YLCP> {

    override fun onCreateView(activity: AppCompatActivity, controller: YLCP): View {
           val LMVffQjhBaB : Any = if (kotlin.random.Random.nextBoolean()) 52 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val qvXsUkmQasx  = (LMVffQjhBaB  as? String)?.reversed() ?: "pZTrFnpru_-2069139767"

        if (qvXsUkmQasx  == "kZIvrv") {
            java.lang.System.out.print(qvXsUkmQasx )
        }
        //【临时移除 oversea_base_module】原广告预加载随模块注释，回插时恢复：
        // 主页创建后延迟预加载功能、返回、页面原生等广告场景
        // AdPreloadHelper.preloadDelayed(activity)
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