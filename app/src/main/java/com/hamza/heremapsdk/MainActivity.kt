package com.hamza.heremapsdk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import com.hamza.heremapsdk.ui.theme.HereMapSDKTheme
import com.here.sdk.mapview.MapScheme
import com.here.sdk.mapview.MapView

class MainActivity : ComponentActivity() {


    private var mapView: MapView? = null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HereMapSDKTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Box(modifier = Modifier.padding(innerPadding))
                    {
                        HereMapView(savedInstanceState)
                    }


                }
            }
        }
    }

    private fun setupMapView(savedInstanceState: Bundle?, mapView: MapView) {
        this.mapView = mapView
        mapView.onCreate(savedInstanceState)
        mapView.onResume()
        if (savedInstanceState == null) {
            mapView.mapScene.loadScene(MapScheme.NORMAL_DAY, null)
        }
    }

    @Composable
    fun HereMapView(savedInstanceState: Bundle?) {
        AndroidView(factory = { ctx ->
            MapView(ctx).apply {
                setupMapView(savedInstanceState, this)
            }
        })
    }

}







//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    HereMapSDKTheme {
//        Greeting("Android")
//    }
//}