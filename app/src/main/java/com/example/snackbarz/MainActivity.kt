package com.example.snackbarz

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar


class MainActivity : AppCompatActivity() {
    private val CLICK_COUNT_KEY = "click_count"
    private var clickCount = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        loadClickCount()
    }

    fun standart(view: View) {
        val snackbar = Snackbar.make(view, "Hello Android", Snackbar.LENGTH_LONG)


        snackbar.show()
    }
    fun nestandart(view: View) {

        clickCount++
        saveClickCount()


        val snackbar = Snackbar.make(view, "Вы нажали на кнопку $clickCount раз", Snackbar.LENGTH_LONG)
        snackbar.show()
    }
    fun withbutton(view: View)
    {
        val snackbar = Snackbar.make(view, "Hello Android", Snackbar.LENGTH_LONG)

        snackbar.setAction("Next...", object : View.OnClickListener {
            override fun onClick(v: View?) {
                val toast =
                    Toast.makeText(getApplicationContext(), "Next clicked!", Toast.LENGTH_LONG)
                toast.show()
            }
        })
        snackbar.show()
    }
    private fun saveClickCount() {
        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putInt(CLICK_COUNT_KEY, clickCount)
        editor.apply()
    }


    private fun loadClickCount() {
        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        clickCount = sharedPref.getInt(CLICK_COUNT_KEY, 0)
    }
}