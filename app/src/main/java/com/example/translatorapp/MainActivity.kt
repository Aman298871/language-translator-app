package com.example.translatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    private lateinit var translator: Translator
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
       val inputEditText= findViewById<EditText>(R.id.inputEditText)
        val translatebtn = findViewById<Button>(R.id.translatebtn)
        val outputText = findViewById<TextView>(R.id.outputText)
// Create an English-German translator:
        val options = TranslatorOptions.Builder()
            .setSourceLanguage(TranslateLanguage.ENGLISH)
            .setTargetLanguage(TranslateLanguage.HINDI)
            .build()
         translator = Translation.getClient(options)
        var conditions = DownloadConditions.Builder()
            .requireWifi()
            .build()
        translator.downloadModelIfNeeded(conditions)
            .addOnSuccessListener {
                translatebtn.setOnClickListener {
                    val englishTextfromedt = inputEditText.text.toString()
                    if (englishTextfromedt.isEmpty() && englishTextfromedt != TranslateLanguage.ENGLISH) {
                        Toast.makeText(
                            this,
                            "Please Enter Some Text in English to Translate",
                            Toast.LENGTH_LONG
                        ).show()

                    } else {
                        translatelan(englishTextfromedt, outputText)
                    }
                }
            }
            .addOnFailureListener { exception ->
                outputText.text= "Model Download failed "
            }
    }
    private fun translatelan(inputText:String,outputTextView: TextView){
        translator.translate(inputText)
            .addOnSuccessListener { translatedText ->
                outputTextView.text=translatedText
            }
            .addOnFailureListener { exception ->
               outputTextView.text="Translation Failed"
            }

    }
    override fun onDestroy(){
        super.onDestroy()
        translator.close()
    }
}