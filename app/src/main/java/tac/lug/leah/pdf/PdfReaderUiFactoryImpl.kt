package tac.lug.leah.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import k.YFZY
import com.base.khtoolslibrary.ui.ToolUiFactory
//import tac.ygqjm.nfbvc.ad.runtime.AdPreloadHelper  // 【临时移除 oversea_base_module】回插时恢复

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<YFZY> {

    override fun onCreateView(activity: AppCompatActivity, controller: YFZY): View {
        val arr_YsqYfIUqRlA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_kBPvnIETprWvkz  = (arr_YsqYfIUqRlA  shl 62) xor (arr_YsqYfIUqRlA  shr 23)
         val j_sQdHvejGHR  = i_kBPvnIETprWvkz .inv() and 0xFFFF
         if (j_sQdHvejGHR  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KRFZtJDwGmqcVtYnZO")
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