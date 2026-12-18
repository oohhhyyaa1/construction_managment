package com.siteledger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import com.siteledger.data.AppDatabase
import com.siteledger.data.LedgerRepository
import com.siteledger.ui.SiteLedgerApp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = LedgerRepository(AppDatabase.get(this).ledgerDao())
        setContent {
            val dark = isSystemInDarkTheme()
            androidx.compose.runtime.SideEffect {
                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !dark
                    isAppearanceLightNavigationBars = !dark
                }
            }
            val darkColors = darkColorScheme(
                primary = Color(0xFF8EA2FF),
                onPrimary = Color(0xFF0B1033),
                primaryContainer = Color(0xFF1F2A55),
                onPrimaryContainer = Color(0xFFD6DEFF),
                secondary = Color(0xFF4ADE80),
                tertiary = Color(0xFFFBBF24),
                background = Color(0xFF111318),
                onBackground = Color(0xFFE6E8EF),
                surface = Color(0xFF1A1D24),
                onSurface = Color(0xFFE6E8EF),
                surfaceVariant = Color(0xFF262A33),
                onSurfaceVariant = Color(0xFFA3A8B5),
                outline = Color(0xFF343944),
                error = Color(0xFFFFB4AB)
            )
            val colors = if (dark) darkColors else lightColorScheme(
                primary = Color(0xFF4A6CF7),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFE3EEFD),
                onPrimaryContainer = Color(0xFF2E5CA6),
                secondary = Color(0xFF22C55E),
                tertiary = Color(0xFFF59E0B),
                background = Color.White,
                onBackground = Color(0xFF1A1D29),
                surface = Color(0xFFFFFFFF),
                onSurface = Color(0xFF1A1D29),
                surfaceVariant = Color(0xFFF1F2F6),
                onSurfaceVariant = Color(0xFF9397A3),
                outline = Color(0xFFE8EAF0),
                error = Color(0xFFBA1A1A)
            )
            MaterialTheme(
                colorScheme = colors,
                shapes = Shapes(
                    small = RoundedCornerShape(14.dp),
                    medium = RoundedCornerShape(22.dp),
                    large = RoundedCornerShape(30.dp)
                )
            ) { SiteLedgerApp(repository) }
        }
    }
}

