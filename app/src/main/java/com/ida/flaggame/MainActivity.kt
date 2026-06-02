package com.ida.flaggame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ida.flaggame.databinding.ActivityMainBinding
//Meta    Reimbaeva
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var questionIndex = 0
    private var score = 0
    private lateinit var questions: List<Question>
    private lateinit var optionsTv: List<TextView>

    companion object {
        val SCORE = "score"
        val MESSAGE = "message"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        questions = questionsGenerator()


        binding.apply {
            optionsTv = listOf(
                tvOption1,
                tvOption2,
                tvOption3,
                tvOption4)
            //val k: List<String> = listOf()
       }
        sorawlardiKorsetiw()
    }

    fun sorawlardiKorsetiw(){
        /*{"Uzbekistan", R.drawable.img,
        ["A", "B", "C", "Uzbekistan"] } */
        val soraw = questions[questionIndex]
        binding.apply {
            ivTest.setImageResource(soraw.flag)
            optionsTv.forEachIndexed { index, textView ->
                textView.text = soraw.options[index]

                textView.setOnClickListener {
                    juwaptiTekseriwshi(soraw,
                        soraw.options[index])
                }
            }
        }
    }

    fun juwaptiTekseriwshi(soraw: Question,
                           saylanganJuwap: String){
        if(saylanganJuwap == soraw.country){
            score++
        }
        if(questionIndex < 4){
            questionIndex++
            sorawlardiKorsetiw()
        } else {
            val intent = Intent(this,
                MainActivity2::class.java)
            intent.putExtra(SCORE, score)
            intent.putExtra(MESSAGE, "Salem")
            startActivity(intent)
            finish()
        }



    }


    fun questionsGenerator(): List<Question>{
        val questions = mutableListOf<Question>() //empty
        //val q = MutableList(100){}
        //add remove
            /*Question("Uzbekistan",
                R.drawable.img_3,
                listOf()),*/

        val flags = listOf(
            R.drawable.img,
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3,
            R.drawable.img_4)
        val countries = listOf(
            "Japan",
            "South Korea",
            "China",
            "Uzbekistan",
            "Karakalpakstan"
        )

        while(questions.size < 5){
            val randomIndex =
                (0 ..< countries.size).random()
            val country = countries[randomIndex]
            val optionsSet = mutableSetOf(country)
            while(optionsSet.size < 4){
                val wrongCountry = countries.random()
                optionsSet.add(wrongCountry)
            }
            val options = optionsSet.shuffled()

            val question = Question(
                country, flags[randomIndex], options
            ) //List<String>

            questions.add(question)

        }


        //local database - kop mugdarda
        // shared preferences - az mugdarda
        //hard code
       return questions
    }


}

//val image = findViewById<ImageView>(R.id.iv_test)
//binding = xml mn kotlin filedi birlestiredi