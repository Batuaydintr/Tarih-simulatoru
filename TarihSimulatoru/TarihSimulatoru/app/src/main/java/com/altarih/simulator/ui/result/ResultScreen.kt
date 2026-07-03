package com.altarih.simulator.ui.result

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.altarih.simulator.model.SurveyAnswers
import com.altarih.simulator.viewmodel.ResultViewModel

@Composable
fun ResultScreen(
    answers: SurveyAnswers,
    viewModel: ResultViewModel = viewModel(),
    onRestart: () -> Unit
) {
    LaunchedEffect(Unit) {
        if (viewModel.generatedResult == null) {
            viewModel.generate(answers)
        }
    }

    val result = viewModel.generatedResult

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        if (result == null) {
            Text("Kaderin hesaplanıyor...", style = MaterialTheme.typography.titleMedium)
            return@Column
        }

        ResultCard {
            Text("Dönem: ${result.period}", style = MaterialTheme.typography.titleLarge)
            Text("Şehir: ${result.city}", style = MaterialTheme.typography.titleMedium)
        }

        ResultCard {
            Text(result.characterName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("\"${result.characterDescription}\"", fontStyle = FontStyle.Italic)
        }

        ResultCard {
            Text("Tarihi Unvan", style = MaterialTheme.typography.titleMedium)
            Text(result.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        ResultCard {
            Text("Fiyat", style = MaterialTheme.typography.titleMedium)
            Text("${result.priceAmount} ${result.currency}", style = MaterialTheme.typography.titleLarge)
            Text("≈ ${result.priceInTL} TL")
            Spacer(modifier = Modifier.height(4.dp))
            Text("Bu değerler tamamen simülasyon amaçlıdır.", style = MaterialTheme.typography.bodyMedium)
        }

        ResultCard {
            Text("Teklif Veren", style = MaterialTheme.typography.titleMedium)
            Text(result.npcName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(result.npcDescription)
        }

        ResultCard {
            Text("Kaçış ve Hayatta Kalma", style = MaterialTheme.typography.titleMedium)
            Text("Kaçış İhtimali: %${result.escapeChance}")
            Text("Hayatta Kalma: %${result.survivalChance}")
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "\"Kapıyı açık bulursan kaçarsın, kapalıysa yeni işine alışman gerekebilir.\"",
                fontStyle = FontStyle.Italic
            )
        }

        ResultCard {
            Text("Müzayede Hikayesi", style = MaterialTheme.typography.titleMedium)
            Text(result.story)
        }

        ResultCard {
            Text("Tarihte Hakkında Söylenenler", style = MaterialTheme.typography.titleMedium)
            Text("\"${result.rumor}\"", fontStyle = FontStyle.Italic)
        }

        ResultCard {
            Text("Pazar Dedikodusu", style = MaterialTheme.typography.titleMedium)
            Text("\"${result.marketGossip}\"", fontStyle = FontStyle.Italic)
        }

        ResultCard {
            Text("Tarihin Son Yorumu", style = MaterialTheme.typography.titleMedium)
            Text("\"${result.finalComment}\"", fontStyle = FontStyle.Italic, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onRestart,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tekrar Dene")
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ResultCard(content: @Composable Column.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            content()
        }
    }
}
