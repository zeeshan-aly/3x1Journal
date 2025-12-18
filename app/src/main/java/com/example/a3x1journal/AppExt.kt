package com.example.a3x1journal

import android.app.Fragment
import android.content.Context
import android.view.View
import android.widget.Toast

fun View.show(){
    this.visibility = View.VISIBLE
}

fun View.hide(){
    this.visibility = View.GONE
}

fun requireContext(): Context {
    return requireContext()
}

fun Fragment.showToast(message:String, duration:Int = Toast.LENGTH_SHORT) {
    Toast.makeText(requireContext(), message, duration).show()
}

fun Fragment.showLongToast(message:String) {
    showToast(message, Toast.LENGTH_LONG)
}