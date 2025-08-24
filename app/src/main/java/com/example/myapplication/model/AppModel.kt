package com.example.myapplication.model

import android.util.Log

class AppModel {

    fun run() {
        Log.d("mytag", "AppModel run: ${this.javaClass.simpleName}")
    }

}