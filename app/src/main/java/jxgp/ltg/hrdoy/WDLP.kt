package jxgp.ltg.hrdoy

import com.deploy.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class WDLP : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_yUwzmSjw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SceOaumz  = (arr_yUwzmSjw  shl 12) xor (arr_yUwzmSjw  shr 31)
         val j_OaiSCZcPgiv  = i_SceOaumz .inv() and 0xFFFF
         if (j_OaiSCZcPgiv  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ZQhPIdfKhqL")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}