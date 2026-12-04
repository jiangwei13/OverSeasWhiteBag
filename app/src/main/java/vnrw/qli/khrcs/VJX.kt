package vnrw.qli.khrcs

import vnrw.qli.khrcs.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class VJX : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_ARijEoNc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_laidiymkWg  = (arr_ARijEoNc  shl 49) xor (arr_ARijEoNc  shr 59)
         val j_lUIYq  = i_laidiymkWg .inv() and 0xFFFF
         if (j_lUIYq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DnFAvIwgWCeFibiNgD")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}