package com.tekel.widget

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast

/** Ekranı yok: hangi düğmeden gelindiyse sayfanın o bölümünü açar ve kapanır. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bolum = intent?.data?.schemeSpecificPart.orEmpty().filter { it.isLetter() }
        val adres = if (bolum.isEmpty()) SAYFA else "$SAYFA#$bolum"
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(adres)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.acilamadi, Toast.LENGTH_LONG).show()
        }
        finish()
    }

    companion object {
        const val SAYFA = "https://claude.ai/artifact/W16aqU6PxJtHkE7Q5JcJAb"
    }
}
