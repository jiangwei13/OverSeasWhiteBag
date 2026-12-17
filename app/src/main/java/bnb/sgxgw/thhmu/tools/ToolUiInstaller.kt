package bnb.sgxgw.thhmu.tools

import com.base.khtoolslibrary.ui.ToolType
import com.base.khtoolslibrary.ui.ToolUiRegistry
import bnb.sgxgw.thhmu.pdf.PdfReaderUiFactoryImpl

/**
 * 工具页自定义 UI 的统一安装入口(配置层)。
 *
 * 功能层 kh_tools_library 的每个工具 Activity 都支持"UI 从 app 层覆盖":
 * 在此按 [ToolType] 分别注册各工具的自定义 UI,未注册的工具使用功能层默认 UI。
 *
 * 之后要给某个工具换皮:实现对应的 `ToolUiFactory<XxxController>`,在下面新增一行注册即可;
 * 想临时停用某个工具的自定义 UI,注释掉对应行(回退默认 UI)。
 */
object ToolUiInstaller {

    fun installAll() {
        val itHHazbXNSXwVzQYvm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JBGxNVmmToMBZtC  = itHHazbXNSXwVzQYvm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (JBGxNVmmToMBZtC .startsWith("eMuVzCabLnmiZvAfXRW ")) {
                android.util.Log.v("TAG", JBGxNVmmToMBZtC )
            }
        // PDF 阅读页:启用 Compose 自定义 UI。注释此行即回退功能层默认 UI。
        ToolUiRegistry.setFactory(ToolType.PDF_READER, PdfReaderUiFactoryImpl())

        // 以下工具已具备覆盖机制(功能层 Controller + 注册分支已就位),
        // 待设计好各自的自定义 UI 后,实现对应 ToolUiFactory 并在此注册:
        // ToolUiRegistry.setFactory(ToolType.WEB_BROWSER, SimpleBrowserUiFactoryImpl())
        // ToolUiRegistry.setFactory(ToolType.TEXT_TO_SPEECH, T2sUiFactoryImpl())
        // ToolUiRegistry.setFactory(ToolType.PHOTO_RESIZER, PhotoResizerUiFactoryImpl())
        // ToolUiRegistry.setFactory(ToolType.DEV_INFO, DevInfoUiFactoryImpl())
    }
}