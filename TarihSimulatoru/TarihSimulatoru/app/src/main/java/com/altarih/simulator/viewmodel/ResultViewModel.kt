package com.altarih.simulator.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.altarih.simulator.data.ResultGenerator
import com.altarih.simulator.model.HistoryResult
import com.altarih.simulator.model.SurveyAnswers

class ResultViewModel : ViewModel() {

    var generatedResult by mutableStateOf<HistoryResult?>(null)
        private set

    fun generate(answers: SurveyAnswers) {
        generatedResult = ResultGenerator.generate(answers)
    }
}
