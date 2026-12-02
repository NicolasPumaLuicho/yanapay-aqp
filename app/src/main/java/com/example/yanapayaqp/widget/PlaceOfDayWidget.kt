package com.example.yanapayaqp.widget

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ExperimentalGlanceApi
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.action.actionParametersOf
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.example.yanapayaqp.MainActivity
import com.example.yanapayaqp.R
import com.example.yanapayaqp.data.Lang
import com.example.yanapayaqp.data.Place
import com.example.yanapayaqp.data.Places
import com.example.yanapayaqp.data.UserPrefs
import com.example.yanapayaqp.ui.components.categoryColor
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

private val OnPhoto = ColorProvider(Color.White)
private val OnPhotoMuted = ColorProvider(Color.White.copy(alpha = 0.88f))
private val Sol = ColorProvider(Color(0xFFF2C14E))

@OptIn(ExperimentalGlanceApi::class)
class PlaceOfDayWidget : GlanceAppWidget() {

    override val previewSizeMode = SizeMode.Responsive(setOf(DpSize(320.dp, 160.dp)))

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val state = loadWidgetState(context)
        provideContent { WidgetCard(state) }
    }

    override suspend fun providePreview(context: Context, widgetCategory: Int) {
        val state = loadWidgetState(context)
        provideContent { WidgetCard(state) }
    }
}

private data class WidgetState(
    val place: Place,
    val lang: Lang,
    val localized: Context,
    val bitmap: Bitmap?,
    val openIntent: Intent
)

private suspend fun loadWidgetState(context: Context): WidgetState {
    val place = Places.placeOfDay()
    val lang = runCatching { UserPrefs.language(context).first() }
        .getOrDefault(Lang.fromTag(context.resources.configuration.locales[0].language))
    val localized = context.createConfigurationContext(
        Configuration(context.resources.configuration).apply {
            setLocale(Locale.forLanguageTag(lang.tag))
        }
    )
    val bitmap = withContext(Dispatchers.IO) {
        runCatching { decodeSampled(context, place.photo, 720) }.getOrNull()
    }
    val openIntent = Intent(context, MainActivity::class.java)
        .putExtra(MainActivity.EXTRA_PLACE_ID, place.id)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return WidgetState(place, lang, localized, bitmap, openIntent)
}

@Composable
private fun WidgetCard(state: WidgetState) {
    val height = LocalSize.current.height
    val compact = height > 0.dp && height < 140.dp

    Box(
        modifier = GlanceModifier
            .fillMaxSize()
            .cornerRadius(24.dp)
            .clickable(actionStartActivity(state.openIntent, actionParametersOf())),
        contentAlignment = Alignment.BottomStart
    ) {
        if (state.bitmap != null) {
            Image(
                provider = ImageProvider(state.bitmap),
                contentDescription = null,
                modifier = GlanceModifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(ColorProvider(Color.Black.copy(alpha = 0.42f)))
        ) {}
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = state.localized.getString(R.string.widget_title).uppercase(),
                style = TextStyle(
                    color = Sol,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 1
            )
            Spacer(GlanceModifier.height(2.dp))
            Text(
                text = state.place.name[state.lang],
                style = TextStyle(
                    color = OnPhoto,
                    fontSize = if (compact) 20.sp else 24.sp,
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 1
            )
            if (!compact) {
                Spacer(GlanceModifier.height(2.dp))
                Text(
                    text = state.place.tagline[state.lang],
                    style = TextStyle(
                        color = OnPhotoMuted,
                        fontSize = 12.sp
                    ),
                    maxLines = 2
                )
            }
            Spacer(GlanceModifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = state.localized.getString(state.place.category.labelRes),
                    style = TextStyle(
                        color = OnPhoto,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = GlanceModifier
                        .background(ColorProvider(categoryColor(state.place.category)))
                        .cornerRadius(50.dp)
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                    maxLines = 1
                )
                Spacer(GlanceModifier.width(8.dp))
                Text(
                    text = state.localized.getString(R.string.common_minutes, state.place.durationMin),
                    style = TextStyle(
                        color = OnPhotoMuted,
                        fontSize = 10.sp
                    ),
                    maxLines = 1
                )
            }
            Spacer(GlanceModifier.height(2.dp))
            Text(
                text = "Yanapay AQP · Arequipa",
                style = TextStyle(
                    color = ColorProvider(Color.White.copy(alpha = 0.7f)),
                    fontSize = 9.sp
                ),
                maxLines = 1
            )
        }
    }
}

private fun decodeSampled(context: Context, assetPath: String, targetWidth: Int): Bitmap? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    context.assets.open(assetPath).use { BitmapFactory.decodeStream(it, null, bounds) }
    var sample = 1
    while (bounds.outWidth / sample > targetWidth * 2) sample *= 2
    val options = BitmapFactory.Options().apply { inSampleSize = sample }
    return context.assets.open(assetPath).use { BitmapFactory.decodeStream(it, null, options) }
}
