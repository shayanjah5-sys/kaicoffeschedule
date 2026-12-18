package org.example.project.ui.kai

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object KaiPortalConfig {
    const val showKaiCoffeeEntry: Boolean = true
}

enum class AppEntryDestination {
    ENTRY_PORTAL,
    KAI_COFFEE_FRONTEND,
    SKAJ_ORIGINAL_APP
}

object KaiColors {
    val Olive = Color(0xFF43533F)
    val Cream = Color(0xFFF4EFE6)
    val CreamBorder = Color(0xFFD4C8B4)
    val Espresso = Color(0xFF3B2B20)
    val EspressoSoft = Color(0xFF634E3F)
}

@Composable
fun KaiEntryPortalScreen(
    onEnterKaiCoffee: () -> Unit,
    onEnterSkajApp: () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Box(
            modifier = Modifier.fillMaxSize().background(KaiColors.Olive).padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 440.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = KaiColors.Cream),
                border = BorderStroke(1.5.dp, KaiColors.CreamBorder)
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("&", fontSize = 52.sp, fontWeight = FontWeight.Black, color = KaiColors.Espresso)
                    Text("انتخاب سامانه ورود", fontSize = 20.sp, fontWeight = FontWeight.Black, color = KaiColors.Espresso)
                    Text("لطفاً محیط کاربری مورد نظر خود را انتخاب کنید:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = KaiColors.EspressoSoft, textAlign = TextAlign.Center)

                    Button(
                        onClick = onEnterKaiCoffee,
                        modifier = Modifier.fillMaxWidth().height(62.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = KaiColors.Olive, contentColor = KaiColors.Cream)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("ورود به کافه کای (&)", fontSize = 15.sp, fontWeight = FontWeight.Black)
                            Text("KAI COFFEE CO. • YOUR COMFORT ZONE", fontSize = 9.sp, letterSpacing = 1.5.sp)
                        }
                    }

                    OutlinedButton(
                        onClick = onEnterSkajApp,
                        modifier = Modifier.fillMaxWidth().height(62.dp),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(2.dp, KaiColors.Espresso),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = KaiColors.Espresso)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("ورود به نرم‌افزار اسکج", fontSize = 15.sp, fontWeight = FontWeight.Black)
                            Text("SKAJ SCHEDULING SYSTEM", fontSize = 9.sp, letterSpacing = 1.5.sp, color = KaiColors.EspressoSoft)
                        }
                    }
                }
            }
        }
    }
}
