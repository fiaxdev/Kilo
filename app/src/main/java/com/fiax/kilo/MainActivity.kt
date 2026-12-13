package com.fiax.kilo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.fiax.kilo.core.designsystem.theme.KiloTheme
import com.fiax.kilo.feature.history.HistoryRoute
import com.fiax.kilo.feature.log.LogRoute
import com.fiax.kilo.feature.scan.ScanRoute
import com.fiax.kilo.feature.targets.TargetsRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KiloTheme {
                var selectedTab by remember { mutableIntStateOf(0) }
                val tabs = listOf("Log", "Scan", "History", "Targets")

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            tabs.forEachIndexed { index, label ->
                                NavigationBarItem(
                                    selected = selectedTab == index,
                                    onClick = { selectedTab = index },
                                    label = { Text(label) },
                                    icon = {}
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    val modifier = Modifier.padding(innerPadding)
                    when (selectedTab) {
                        0 -> LogRoute(modifier = modifier)
                        1 -> ScanRoute(modifier = modifier)
                        2 -> HistoryRoute(modifier = modifier)
                        3 -> TargetsRoute(modifier = modifier)
                    }
                }
            }
        }
    }
}
