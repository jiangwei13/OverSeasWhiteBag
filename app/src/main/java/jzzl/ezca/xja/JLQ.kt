package jzzl.ezca.xja

import jzzl.ezca.xja.R


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class JLQ : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_SYudVMaSztyDOl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nnklAMvqqXzhIaqdzyV  = (arr_SYudVMaSztyDOl  shl 96) xor (arr_SYudVMaSztyDOl  shr 98)
         val j_hHmTRuIjHWrd  = i_nnklAMvqqXzhIaqdzyV .inv() and 0xFFFF
         if (j_hHmTRuIjHWrd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_yRDqfrXJHoCyAt")
         }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}