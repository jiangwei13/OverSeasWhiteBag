package vpy.qscka.pnlys

import vpy.qscka.pnlys.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class XQN : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_kDHKzHaKR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_bsKIPd  = (arr_kDHKzHaKR  shl 93) xor (arr_kDHKzHaKR  shr 86)
         val j_OsBpEhYBlmMv  = i_bsKIPd .inv() and 0xFFFF
         if (j_OsBpEhYBlmMv  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_lsyri")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}