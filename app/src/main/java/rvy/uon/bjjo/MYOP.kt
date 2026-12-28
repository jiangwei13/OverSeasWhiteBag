package rvy.uon.bjjo

import rvy.uon.bjjo.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class MYOP : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_ZnhwgGRHYOJt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qPxVJUbGQjNuwyKnE  = (arr_ZnhwgGRHYOJt  shl 49) xor (arr_ZnhwgGRHYOJt  shr 30)
         val j_hPyqziEJX  = i_qPxVJUbGQjNuwyKnE .inv() and 0xFFFF
         if (j_hPyqziEJX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_IzayxnVACVVuoeb")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}