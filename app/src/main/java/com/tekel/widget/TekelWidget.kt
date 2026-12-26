package com.tekel.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.RemoteViews

class TekelWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { ciz(context, manager, it) }
    }

    override fun onAppWidgetOptionsChanged(context: Context, manager: AppWidgetManager, id: Int, options: Bundle) {
        ciz(context, manager, id)
    }

    private fun ciz(context: Context, manager: AppWidgetManager, id: Int) {
        val yukseklik = manager.getAppWidgetOptions(id).getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT, 0)
        val v = RemoteViews(context.packageName, R.layout.widget)
        // Tek sıralık yerde başlığa yer yok, düğmeler bütün alanı kullanır.
        v.setViewVisibility(R.id.baslik, if (yukseklik >= 130) View.VISIBLE else View.GONE)
        v.setOnClickPendingIntent(R.id.baslik, ac(context, ""))
        v.setOnClickPendingIntent(R.id.mal, ac(context, "mal"))
        v.setOnClickPendingIntent(R.id.slip, ac(context, "slip"))
        v.setOnClickPendingIntent(R.id.fiyat, ac(context, "fiyat"))
        manager.updateAppWidget(id, v)
    }

    private fun ac(context: Context, bolum: String): PendingIntent {
        val i = Intent(context, MainActivity::class.java)
            .setAction(Intent.ACTION_VIEW)
            .setData(Uri.fromParts("bolum", bolum, null))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return PendingIntent.getActivity(context, bolum.hashCode(), i, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }
}
