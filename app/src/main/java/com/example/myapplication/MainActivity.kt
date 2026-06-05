package com.example.myapplication


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding
import net.objecthunter.exp4j.ExpressionBuilder


class MainActivity : AppCompatActivity() {
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            imgAc.setOnClickListener {
                tvinputText.text = ""
                tvOutput.text = ""
            }
            img0.setOnClickListener {
                tvinputText.append("0")
            }
            img1.setOnClickListener {
                tvinputText.append("1")
            }
            img2.setOnClickListener {
                tvinputText.append("2")
            }
            img3.setOnClickListener {
                tvinputText.append("3")
            }
            img4.setOnClickListener {
                tvinputText.append("4")
            }
            img5.setOnClickListener {
                tvinputText.append("5")
            }
            img6.setOnClickListener {
                tvinputText.append("6")
            }
            img7.setOnClickListener {
                tvinputText.append("7")
            }
            img8.setOnClickListener {
                tvinputText.append("8")
            }
            img9.setOnClickListener {
                tvinputText.append("9")
            }
            imgdot.setOnClickListener {
                tvinputText.append(" . ")
            }
            imgPlus.setOnClickListener {
                tvinputText.append(" + ")
            }
            imgMinus.setOnClickListener {
                tvinputText.append(" - ")
            }
            imgDivide.setOnClickListener {
                tvinputText.append(" / ")
            }
            imgOpen.setOnClickListener {
                tvinputText.append(" ( ")
            }
            imgClose.setOnClickListener {
                tvinputText.append(" ) ")
            }


            binding.imgEqual.setOnClickListener {
                val expresion = ExpressionBuilder(tvinputText.text.toString()).build()
                val result = expresion.evaluate()
                val longResult = result.toDouble()
                if (result == longResult.toDouble()) {
                    tvOutput.text = longResult.toString()
                } else {
                    tvOutput.text = result.toString()

                }
            }
        }
    }

}