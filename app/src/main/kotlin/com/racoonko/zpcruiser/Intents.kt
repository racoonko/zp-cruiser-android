package com.racoonko.zpcruiser

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.racoonko.zpcruiser.data.BeachInfo

fun dialNumber(context: Context, number: String) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
    startSafely(context, intent, "Na tomto zariadení sa nedá otvoriť vytáčanie.")
}

fun openDirections(context: Context) {
    val uri = Uri.parse("google.navigation:q=${BeachInfo.LATITUDE},${BeachInfo.LONGITUDE}")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    } else {
        openMapPin(context)
    }
}

fun openMapPin(context: Context) {
    val geo = Uri.parse("geo:${BeachInfo.LATITUDE},${BeachInfo.LONGITUDE}?q=${BeachInfo.LATITUDE},${BeachInfo.LONGITUDE}(Zlaté Piesky)")
    val geoIntent = Intent(Intent.ACTION_VIEW, geo)
    if (geoIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(geoIntent)
    } else {
        openWeb(context, BeachInfo.MAPS_URL)
    }
}

fun openWeb(context: Context, url: String) {
    startSafely(
        context,
        Intent(Intent.ACTION_VIEW, Uri.parse(url)),
        "Odkaz sa nepodarilo otvoriť.",
    )
}

fun shareBeachLocation(context: Context) {
    val text = buildString {
        append("Zlaté Piesky, ")
        append(BeachInfo.ADDRESS)
        append(". Mapa: ")
        append(BeachInfo.MAPS_URL)
    }
    val send = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Zlaté Piesky")
        putExtra(Intent.EXTRA_TEXT, text)
    }
    startSafely(
        context,
        Intent.createChooser(send, "Zdieľať polohu areálu"),
        "Zdieľanie nie je na tomto zariadení dostupné.",
    )
}

private fun startSafely(context: Context, intent: Intent, errorMessage: String) {
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
    }
}
