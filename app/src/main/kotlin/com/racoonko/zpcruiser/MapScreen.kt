package com.racoonko.zpcruiser

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.racoonko.zpcruiser.data.BeachInfo
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker as OsmMarker

@Composable
fun MapScreen() {
    val context = LocalContext.current
    val useGoogleMaps = BuildConfig.HAS_MAPS_API_KEY
    val online = remember { hasInternet(context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Zlaté Piesky", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Prírodné jazero a rekreačný areál, ${BeachInfo.ADDRESS}.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            when {
                useGoogleMaps && online -> "Mapa používa Google Maps. Značka označuje areál Zlaté Piesky."
                online -> "Mapa používa OpenStreetMap. Google Maps kľúč nie je nastavený, preto sa zobrazuje otvorená mapa."
                else -> "Bez pripojenia sa zobrazuje orientačná mapa jazera Zlaté Piesky. Navigáciu spustíte nižšie."
            },
            style = MaterialTheme.typography.bodyMedium,
        )

        when {
            useGoogleMaps && online -> GoogleBeachMap(modifier = Modifier.fillMaxWidth().height(360.dp))
            online -> OsmBeachMap(modifier = Modifier.fillMaxWidth().height(360.dp))
            else -> IllustratedBeachMap(modifier = Modifier.fillMaxWidth().height(360.dp))
        }

        InfoCard(title = "Miesto") {
            Text(BeachInfo.placeDescription)
            Text("Súradnice: ${BeachInfo.LATITUDE}, ${BeachInfo.LONGITUDE}")
        }

        Button(
            onClick = { openDirections(context) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Spustiť navigáciu")
        }
        OutlinedButton(
            onClick = { openMapPin(context) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Otvoriť v mapovej aplikácii")
        }
        OutlinedButton(
            onClick = { shareBeachLocation(context) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Zdieľať polohu areálu")
        }
    }
}

@Composable
private fun GoogleBeachMap(modifier: Modifier = Modifier) {
    val target = LatLng(BeachInfo.LATITUDE, BeachInfo.LONGITUDE)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(target, 15f)
    }
    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState,
    ) {
        Marker(
            state = MarkerState(position = target),
            title = "Zlaté Piesky",
            snippet = "Jazero a rekreačný areál v Bratislave",
        )
    }
}

@Composable
private fun OsmBeachMap(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val mapView = remember {
        Configuration.getInstance().load(context, context.getSharedPreferences("osmdroid", Context.MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = context.packageName
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(15.0)
            controller.setCenter(GeoPoint(BeachInfo.LATITUDE, BeachInfo.LONGITUDE))
            val marker = OsmMarker(this)
            marker.position = GeoPoint(BeachInfo.LATITUDE, BeachInfo.LONGITUDE)
            marker.title = "Zlaté Piesky"
            marker.snippet = "Jazero a rekreačný areál v Bratislave"
            marker.setAnchor(OsmMarker.ANCHOR_CENTER, OsmMarker.ANCHOR_BOTTOM)
            overlays.add(marker)
        }
    }

    DisposableEffect(mapView) {
        mapView.onResume()
        onDispose {
            mapView.onPause()
            mapView.onDetach()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { mapView },
    )
}

private fun hasInternet(context: Context): Boolean {
    val manager = context.getSystemService(ConnectivityManager::class.java) ?: return false
    val network = manager.activeNetwork ?: return false
    val capabilities = manager.getNetworkCapabilities(network) ?: return false
    return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}
