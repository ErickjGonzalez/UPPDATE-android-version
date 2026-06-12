package com.example.uppdate.data

// Utils.kt
import android.app.Activity
import android.content.Intent
import android.view.View
import android.widget.ImageButton
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.R

fun setupBottomNav(activity: Activity) {
    val rootView = activity.findViewById<View>(R.id.bottom_nav)
    val home = rootView.findViewById<ImageButton>(R.id.nav_home)
    val book = rootView.findViewById<ImageButton>(R.id.nav_book)

    home.setOnClickListener {
        if (activity !is MainActivity) {
            activity.startActivity(Intent(activity, MainActivity::class.java))
            activity.finish()
        }
    }

    book.setOnClickListener {
        if (activity !is CarrerasActivity) {
            activity.startActivity(Intent(activity, CarrerasActivity::class.java))
            activity.finish()
        }
    }
}
