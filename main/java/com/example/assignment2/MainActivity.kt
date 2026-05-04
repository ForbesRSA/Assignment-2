package com.example.assignment2

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d("MainActivity","App is on and the layout is set")
        val cards = listOf(
            Flashcard("Wooden spoon stops boiling water.", true, "Wood breaks bubbles."),
            Flashcard("Charging phone overnight ruins it.", false, "Phones stop at 100%."),
            Flashcard("Bananas polish leather shoes.", true, "Oils add shine."),
            Flashcard("Knuckle cracking causes arthritis.", false, "No proven link."),
            Flashcard("Rice fixes wet phones.", false, "Air drying is better.")
        )
        Log.d("MainActivity", "Flashcards have been loaded: ${cards.size}")
        var index = 0
        var score = 0
        Log.d("MainActivity","Initial index: $index,score: $score")
     
        // Find Views
        val welcome = findViewById<View>(R.id.welcome_screen)
        val quiz = findViewById<View>(R.id.question_screen)
        val result = findViewById<View>(R.id.score_screen)
        val review = findViewById<View>(R.id.review_screen)
        val txtQ = findViewById<TextView>(R.id.question_text)
        val txtF = findViewById<TextView>(R.id.feedback_text)
        val btnN = findViewById<Button>(R.id.next_button)

        // Navigation Helper (Simple Student way)
        fun goTo(screen: View) {
            Log.d("Navigation", Switches to screen: ${screen.id}")
            welcome.visibility = View.GONE; quiz.visibility = View.GONE
            result.visibility = View.GONE; review.visibility = View.GONE
            screen.visibility = View.VISIBLE
        }

        findViewById<Button>(R.id.start_button).setOnClickListener {
            index = 0; score = 0
            Log.d("Quiz","Quiz Started": index=$index, score=$score")
            goTo(quiz)
            txtQ.text = cards[index].statement
            txtF.visibility = View.INVISIBLE
            btnN.visibility = View.GONE
        }

        fun check(answer: Boolean) {
            val correct = cards[index].isHack
            Log.d("Quiz", "Answer" given: $answer, correct: $correct
            if (answer == correct) { score++; txtF.text = "Correct!" } 
            else { txtF.text = "Wrong! ${cards[index].explanation}" }
            txtF.visibility = View.VISIBLE
            btnN.visibility = View.VISIBLE
        }

        findViewById<Button>(R.id.hack_button).setOnClickListener { check(true) }
        findViewById<Button>(R.id.myth_button).setOnClickListener { check(false) }

        btnN.setOnClickListener {
            if (++index < cards.size) {
                Log.d("Quiz, "Next Question index: $index")
                txtQ.text = cards[index].statement
                txtF.visibility = View.INVISIBLE
                btnN.visibility = View.GONE
            } else {
                Log.d("Quiz, "Quiz finished with score: $score")
                goTo(result)
                findViewById<TextView>(R.id.score_total).text = "Score: $score / ${cards.size}"
                findViewById<TextView>(R.id.score_feedback).text = if (score >= 4) "Great job!" else "Keep practising!"
            }
        }

        findViewById<Button>(R.id.review_button).setOnClickListener {
            goTo(review)
            var list = ""
            for (c in cards) list += "${c.statement}\n-> ${if(c.isHack) "Hack" else "Myth"}\n\n"
            findViewById<TextView>(R.id.review_content).text = list
        }

        findViewById<Button>(R.id.back_to_score_button).setOnClickListener { goTo(result) }
        findViewById<Button>(R.id.restart_button).setOnClickListener { goTo(welcome) }
    }
}
