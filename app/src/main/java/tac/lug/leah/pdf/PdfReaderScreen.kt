package tac.lug.leah.pdf

import android.content.Intent
// 【临时移除 oversea_base_module】纯净版无信息流广告位，回插时恢复下面四行 import
//import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import k.YFZY
import g.YFYF
import com.fangda.R
//import tac.ygqjm.nfbvc.ad.runtime.AdScenes
//import tac.ygqjm.nfbvc.ad.runtime.AdShowHelper
import d.YFXD
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * PDF 阅读页的 app 层自定义 UI(覆盖功能层默认 UI),按 todo1 设计稿实现:
 * 顶部红色标题栏 + 中部页面列表 + 底部深色 "PICK PDF" 按钮。
 *
 * 仅通过 [YFZY] 与功能层交互,不持有任何 PDF 业务逻辑。
 */
@Composable
fun PdfReaderScreen(activity: AppCompatActivity, controller: YFZY) {
    val SoCdhbxVvV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val aLOzQUlKXEOyX  = SoCdhbxVvV ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_4" 
        }
        if (aLOzQUlKXEOyX .startsWith("WLjEJZR ")) {
            android.util.Log.v("TAG", aLOzQUlKXEOyX )
        }
    // 监听功能层页数变化并驱动列表刷新
    var pageCount by remember { mutableStateOf(controller.getPageCount()) }
    LaunchedEffect(Unit) {
        controller.setOnPagesChangedListener {
            pageCount = controller.getPageCount()
        }
    }

    // PdfRenderer 非线程安全,所有页面渲染经此 Mutex 串行执行
    val renderLock = remember { Mutex() }

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        // 顶部标题栏:红色背景 #FF6363,叠加状态栏高度
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFF6363))
                .statusBarsPadding()
                .height(88.dp),
            contentAlignment = Alignment.Center,
        ) {
            // 左侧同步图标:点击跳转作品集传输页 YFXD
            Image(
                painter = painterResource(id = R.mipmap.ic_tongbu),
                contentDescription = "同步",
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 20.dp)
                    .size(30.dp)
                    .clickable {
                        activity.startActivity(
                            Intent(activity, YFXD::class.java))
                    },
            )
            // 右侧"图片转PDF"图标:点击跳转图片转PDF功能页
            // pic_toolslibrary 经 aar 打进 APK 但 app 未直接依赖其源码,无法编译期引用类,
            // 故用 setClassName + String 全名启动
            Image(
                painter = painterResource(id = R.mipmap.picturnpdf),
                contentDescription = "Convert images to PDF",
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 20.dp)
                    .size(30.dp)
                    .clickable {
                        val it = Intent(activity, YFYF::class.java)
                        activity.startActivity(it)
                    },
            )
            Text(
                text = "PDF Reader",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
            )
        }

        LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
            items((0 until pageCount).toList()) { index ->
                PdfPageItem(controller = controller, index = index, renderLock = renderLock)
            }
        }

        // 【临时移除 oversea_base_module】纯净版无信息流广告位，回插时恢复下面的 AndroidView 代码块
        /* 主页信息流广告：放在内容区与底部功能按钮之间
        AndroidView(
            factory = { context ->
                FrameLayout(context).also { container ->
                    AdShowHelper.showNative(activity, container, AdScenes.PAGE)
                }
            },
            // 不预留固定高度：场景关闭或无填充时保持收起，广告渲染后按内容高度展开
            modifier = Modifier.fillMaxWidth(),
        )
        */

        // 底部:深色圆角 "PICK PDF" 按钮 #1E1E1E
        Button(
            onClick = {
                // 【临时移除 oversea_base_module】纯净版无 in_function 广告，回插时恢复下面两行
                // in_function 可灵活配置广告类型，统一交给基础模块选择并展示
                //AdShowHelper.showFunctionAd(activity)
                controller.pickPdf()
            },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E1E)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .navigationBarsPadding()
                .height(48.dp),
        ) {
            Text(
                text = "PICK PDF",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

@Composable
private fun PdfPageItem(controller: YFZY, index: Int, renderLock: Mutex) {
    val arr_cxadbEsZGNbTfyBXc = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_bwLgDkR  = (arr_cxadbEsZGNbTfyBXc  shl 38) xor (arr_cxadbEsZGNbTfyBXc  shr 83)
     val j_RfnrnJzbVWMW  = i_bwLgDkR .inv() and 0xFFFF
     if (j_RfnrnJzbVWMW  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_aLJCHymlMNjB")
     }
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, index, controller) {
        value = withContext(Dispatchers.IO) {
            renderLock.withLock { controller.renderPage(index) }
        }
    }
    bitmap?.let {
        Image(
            bitmap = it.asImageBitmap(),
            contentDescription = "PDF page ${index + 1}",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth().padding(8.dp),
        )
    }
}