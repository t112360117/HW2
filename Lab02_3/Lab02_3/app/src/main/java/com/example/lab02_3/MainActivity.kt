package com.example.lab02_3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity




class MainActivity : AppCompatActivity() {

    private lateinit var ed_name: EditText
    private lateinit var tv_text: TextView
    private lateinit var tv_name: TextView
    private lateinit var tv_winner: TextView
    private lateinit var tv_mmora: TextView
    private lateinit var tv_cmora: TextView
    private lateinit var btn_scissor: RadioButton
    private lateinit var btn_stone: RadioButton
    private lateinit var btn_paper: RadioButton
    private lateinit var btn_mora: Button
    enum class Mora(val displayName: String) {
        SCISSOR("剪刀"),
        STONE("石頭"),
        PAPER("布")
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        fun playerWins(player: Mora, computer: Mora): Boolean {
            return (player == Mora.SCISSOR && computer == Mora.PAPER) ||
                    (player == Mora.STONE && computer == Mora.SCISSOR) ||
                    (player == Mora.PAPER && computer == Mora.STONE)
        }

        fun computerWins(player: Mora, computer: Mora): Boolean {
            return (computer == Mora.SCISSOR && player == Mora.PAPER) ||
                    (computer == Mora.STONE && player == Mora.SCISSOR) ||
                    (computer == Mora.PAPER && player == Mora.STONE)
        }

            ed_name = findViewById(R.id.ed_name)
            tv_text = findViewById(R.id.tv_text)
            tv_name = findViewById(R.id.tv_name)
            tv_winner = findViewById(R.id.tv_winner)
            tv_mmora = findViewById(R.id.tv_mmora)
            tv_cmora = findViewById(R.id.tv_cmora)
            btn_scissor = findViewById(R.id.btn_scissor)
            btn_stone = findViewById(R.id.btn_stone)
            btn_paper = findViewById(R.id.btn_paper)
            btn_mora = findViewById(R.id.button2)



            btn_mora.setOnClickListener {
                val name = ed_name.text.toString()
                if (ed_name.text.isNullOrEmpty()) {
                    tv_text.text = "請輸入玩家姓名"
                } else {
                    tv_name.text = "名字\n${ed_name.text}"

                   val myChoice = when {
                        btn_scissor.isChecked ->  Mora.SCISSOR
                        btn_stone.isChecked ->  Mora.STONE
                        else ->  Mora.PAPER
                    }
                    tv_mmora.text = "我方出拳\n${myChoice.displayName }"

                    val computerChoice = Mora.values().random()
                    tv_cmora.text = "電腦出拳\n${computerChoice.displayName}"


                    val winner = when {
                        playerWins(myChoice, computerChoice) -> name
                        computerWins(myChoice, computerChoice) -> "電腦"
                        else -> "平手"
                    }

                    tv_winner.text = "勝利者\n $winner"
                    tv_text.text = when (winner) {
                        name -> "恭喜您獲勝了!!!"
                        "電腦" -> "可惜，電腦獲勝了!"
                        else -> "平局，請再試一次!"
                    }
               }
            }
    }
}