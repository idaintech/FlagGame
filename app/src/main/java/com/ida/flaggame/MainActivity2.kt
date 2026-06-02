package com.ida.flaggame

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ida.flaggame.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
   lateinit var bindingA: ActivityMain2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        bindingA = ActivityMain2Binding.inflate(layoutInflater)

        setContentView(bindingA.root)
        val final = intent.getIntExtra(MainActivity.SCORE, 0)
        val message = intent.getStringExtra(MainActivity.MESSAGE)
        bindingA.tvScore.text = "$final / ${message ?: "Umida"}"
    }
}