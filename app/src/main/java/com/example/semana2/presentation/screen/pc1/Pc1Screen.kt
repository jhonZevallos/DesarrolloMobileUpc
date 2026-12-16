package com.example.semana2.presentation.screen.pc1

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.semana2.R
import com.example.semana2.presentation.common.ElevatedCard
import com.example.semana2.presentation.common.SkillChip

@Composable
fun Pc1Screen() {
    val BgColor = Color(0xFF82B1FF)
    val PrimaryDarkColor = Color(0xFF020410)
    val PrimaryLightColor = Color(0xFF5A729A)
    val SurfaceColor = Color(0xFFC8F3F3)
    val OutlineColor = Color(0xFFDCDFE6)
    val TextSecondaryColor = Color(0xFF15171A)
    val StatusIndicatorColor = Color(0xFF10B981)
    val ChipBgColor = Color(0xFFF7F7FF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- 1. Header: Perfil ---
        Surface(
            modifier = Modifier.size(110.dp),
            shape = CircleShape,
            color = SurfaceColor,
            border = BorderStroke(3.dp, OutlineColor)
        ) {
            Image(
                painter = painterResource(id = R.drawable.imagen),
                contentDescription = "Foto de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(4.dp)
                    .clip(CircleShape)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Jhon Zevallos",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = PrimaryDarkColor
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = "Ingeniero de Sistemas",
            fontSize = 15.sp,
            color = PrimaryLightColor,
            fontWeight = FontWeight.Medium
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // --- 2. Estado---
        Surface(
            shape = RoundedCornerShape(50),
            color = ChipBgColor,
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp, horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(StatusIndicatorColor)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Full-time", fontSize = 13.sp, color = PrimaryDarkColor, fontWeight = FontWeight.SemiBold)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(StatusIndicatorColor)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Lima, Perú", fontSize = 13.sp, color = PrimaryDarkColor, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // --- 3. Botones de Acción ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryDarkColor),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Descargar CV", fontWeight = FontWeight.SemiBold)
            }
            
            OutlinedButton(
                onClick = { },
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryDarkColor),
                border = BorderStroke(1.dp, PrimaryDarkColor.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Contactar", color = PrimaryDarkColor, fontWeight = FontWeight.SemiBold)
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // --- 4. Perfil Profesional ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = "Perfil Profesional",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = PrimaryDarkColor
            )
            Text(
                text = "RESUMEN",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryLightColor,
                letterSpacing = 1.sp
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceColor),
            border = BorderStroke(1.dp, OutlineColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Ingeniero de Sistemas con sólida experiencia liderando la arquitectura e ingeniería de plataformas empresariales de alta concurrencia. Especializado en diseño de microservicios resilientes, computación en la nube (AWS) y transformación digital. Enfocado en alinear visión técnica con objetivos estratégicos de negocio, optimizando el rendimiento, la escalabilidad y promoviendo culturas de ingeniería de alto impacto.",
                fontSize = 14.sp,
                color = TextSecondaryColor,
                lineHeight = 22.sp,
                modifier = Modifier.padding(16.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // --- 5. Tarjetas de Información ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ElevatedCard(
                label = "Años de Exp.",
                value = "8+",
                modifier = Modifier.weight(1f)
            )
            ElevatedCard(
                label = "Proyectos",
                value = "25+",
                modifier = Modifier.weight(1f)
            )
            ElevatedCard(
                label = "Disponibilidad",
                value = "99.9%",
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // --- 6. Habilidades Técnicas ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = "Habilidades Técnicas",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = PrimaryDarkColor
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceColor),
            border = BorderStroke(1.dp, OutlineColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Code,
                        contentDescription = null,
                        tint = PrimaryDarkColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Lenguajes & Datos",
                        fontWeight = FontWeight.Bold,
                        color = PrimaryDarkColor,
                        fontSize = 15.sp
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SkillChip(text = "Kotlin", modifier = Modifier.weight(1f))
                    SkillChip(text = "Python", modifier = Modifier.weight(1f))
                    SkillChip(text = "TypeScript", modifier = Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SkillChip(text = "AWS", modifier = Modifier.weight(1f))
                    SkillChip(text = "Java", modifier = Modifier.weight(1f))
                    SkillChip(text = "C#", modifier = Modifier.weight(1f))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}
