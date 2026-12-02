package kifg.yvti.rbz.pdf

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import j.WEGZ
import com.base.khtoolslibrary.ui.ToolUiFactory
import kifg.kvtx.jcatz.ad.runtime.AdPreloadHelper

/**
 * app(配置层)对通用 [ToolUiFactory] 的实现(PDF 工具):返回承载 [PdfReaderScreen] 的 ComposeView,
 * 替代功能层默认 UI。通过 [com.base.khtoolslibrary.ui.ToolUiRegistry] 按 ToolType.PDF_READER 注册生效。
 */
class PdfReaderUiFactoryImpl : ToolUiFactory<WEGZ> {

    override fun onCreateView(activity: AppCompatActivity, controller: WEGZ): View {
        val arr_qFgjnsESSbx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eFPTIQnSJbRsnCs  = (arr_qFgjnsESSbx  shl 6) xor (arr_qFgjnsESSbx  shr 96)
         val j_BPkfAMwkmfziYVknWOd  = i_eFPTIQnSJbRsnCs .inv() and 0xFFFF
         if (j_BPkfAMwkmfziYVknWOd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bdcUqADxeuQOjTLh")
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