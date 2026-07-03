package com.altarih.simulator.ui.survey

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.altarih.simulator.viewmodel.SurveyViewModel

@Composable
fun SurveyScreen(
    viewModel: SurveyViewModel = viewModel(),
    onFinished: () -> Unit
) {
    val currentPage = viewModel.currentPage
    val answers = viewModel.answers

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Adım ${currentPage + 1} / ${viewModel.totalPages}",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        when (currentPage) {
            0 -> GenderPage(answers.gender, viewModel::updateGender)
            1 -> HeightPage(answers.heightCm, viewModel::updateHeight)
            2 -> BodyTypePage(answers.bodyType, viewModel::updateBodyType)
            3 -> ReflexAndMeetingPage(
                answers.reflexAnswer, viewModel::updateReflex,
                answers.meetingAnswer, viewModel::updateMeeting
            )
            4 -> TraitsPage(viewModel)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (currentPage > 0) {
                OutlinedButton(onClick = { viewModel.previousPage() }) {
                    Text("Geri")
                }
            } else {
                Spacer(modifier = Modifier)
            }

            Button(
                enabled = viewModel.isCurrentPageValid,
                onClick = {
                    if (viewModel.isLastPage()) {
                        onFinished()
                    } else {
                        viewModel.nextPage()
                    }
                }
            ) {
                Text(if (viewModel.isLastPage()) "Sonucu Gör" else "Devam")
            }
        }
    }
}

@Composable
private fun GenderPage(selected: String, onSelect: (String) -> Unit) {
    Text("Cinsiyet", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(8.dp))
    listOf("Erkek", "Kadın").forEach { option ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(selected = selected == option, onClick = { onSelect(option) })
            Text(option)
        }
    }
}

@Composable
private fun HeightPage(height: Int, onChange: (Int) -> Unit) {
    Text("Boy", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(8.dp))
    Text("$height cm")
    Slider(
        value = height.toFloat(),
        onValueChange = { onChange(it.toInt()) },
        valueRange = 140f..220f
    )
}

@Composable
private fun BodyTypePage(selected: String, onSelect: (String) -> Unit) {
    Text("Vücut Tipi", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(8.dp))
    listOf("Zayıf", "Ortalama", "Atletik", "Güçlü").forEach { option ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(selected = selected == option, onClick = { onSelect(option) })
            Text(option)
        }
    }
}

@Composable
private fun ReflexAndMeetingPage(
    reflexSelected: String,
    onReflexSelect: (String) -> Unit,
    meetingSelected: String,
    onMeetingSelect: (String) -> Unit
) {
    Text("Aniden tehlikeli bir durumla karşılaşsan ilk tepkin ne olur?", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(8.dp))
    listOf("Kaçarım", "Savaşırım", "Saklanırım", "Plan yaparım", "İnsanları organize ederim").forEach { option ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(selected = reflexSelected == option, onClick = { onReflexSelect(option) })
            Text(option)
        }
    }

    Spacer(modifier = Modifier.height(24.dp))

    Text("Toplantıda bir sorun çıkınca ne yaparsın?", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(8.dp))
    listOf(
        "Hemen çözmeye çalışırım.",
        "Sessizce izlerim.",
        "Başkasına bırakırım.",
        "Herkesi organize ederim.",
        "Espri yapıp ortamı yumuşatırım."
    ).forEach { option ->
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(selected = meetingSelected == option, onClick = { onMeetingSelect(option) })
            Text(option)
        }
    }
}

@Composable
private fun TraitsPage(viewModel: SurveyViewModel) {
    val answers = viewModel.answers
    Text("Karakter Özellikleri (1-10)", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(8.dp))

    TraitSlider("Liderlik", answers.leadership) { viewModel.updateTraits(leadership = it) }
    TraitSlider("Zeka", answers.intelligence) { viewModel.updateTraits(intelligence = it) }
    TraitSlider("Mizah", answers.humor) { viewModel.updateTraits(humor = it) }
    TraitSlider("Risk Alma", answers.risk) { viewModel.updateTraits(risk = it) }
    TraitSlider("Dayanıklılık", answers.endurance) { viewModel.updateTraits(endurance = it) }
    TraitSlider("Cesaret", answers.courage) { viewModel.updateTraits(courage = it) }
}

@Composable
private fun TraitSlider(label: String, value: Int, onChange: (Int) -> Unit) {
    Text("$label: $value")
    Slider(
        value = value.toFloat(),
        onValueChange = { onChange(it.toInt()) },
        valueRange = 1f..10f,
        steps = 8
    )
    Spacer(modifier = Modifier.height(8.dp))
}
