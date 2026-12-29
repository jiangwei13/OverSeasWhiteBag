package slx.thd.mwytv

import slx.thd.mwytv.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class SJH : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_WhmwB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NqWiJM  = (arr_WhmwB  shl 90) xor (arr_WhmwB  shr 69)
         val j_kOcQJuOArmVLJEu  = i_NqWiJM .inv() and 0xFFFF
         if (j_kOcQJuOArmVLJEu  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_kmFlVkMmI")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}