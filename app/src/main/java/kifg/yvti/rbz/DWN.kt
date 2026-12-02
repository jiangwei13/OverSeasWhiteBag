package kifg.yvti.rbz

import kifg.yvti.rbz.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class DWN : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_xYOFL = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_kXuufLDtNqqSIk  = (arr_xYOFL  shl 57) xor (arr_xYOFL  shr 60)
         val j_ylzdAtrTL  = i_kXuufLDtNqqSIk .inv() and 0xFFFF
         if (j_ylzdAtrTL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qHBAsPJBHZzHVRP")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}