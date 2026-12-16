package nlaz.deazs.klwzh

import nlaz.deazs.klwzh.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class PMY : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_GbiEpDhTzZdRbwKRRm = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dewwrztbLt  = (arr_GbiEpDhTzZdRbwKRRm  shl 87) xor (arr_GbiEpDhTzZdRbwKRRm  shr 39)
         val j_MyvJFqFtskKCO  = i_dewwrztbLt .inv() and 0xFFFF
         if (j_MyvJFqFtskKCO  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SChYjt")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}