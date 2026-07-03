package com.altarih.simulator.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.altarih.simulator.model.SurveyAnswers

class SurveyViewModel : ViewModel() {

    var currentPage by mutableStateOf(0)
        private set

    val totalPages = 5

    var answers by mutableStateOf(SurveyAnswers())
        private set

    val isCurrentPageValid: Boolean
        get() = when (currentPage) {
            0 -> answers.gender.isNotEmpty()
            1 -> true // slider always has a value
            2 -> answers.bodyType.isNotEmpty()
            3 -> answers.reflexAnswer.isNotEmpty() && answers.meetingAnswer.isNotEmpty()
            4 -> true // sliders always have a value
            else -> false
        }

    fun updateGender(value: String) {
        answers = answers.copy(gender = value)
    }

    fun updateHeight(value: Int) {
        answers = answers.copy(heightCm = value)
    }

    fun updateBodyType(value: String) {
        answers = answers.copy(bodyType = value)
    }

    fun updateReflex(value: String) {
        answers = answers.copy(reflexAnswer = value)
    }

    fun updateMeeting(value: String) {
        answers = answers.copy(meetingAnswer = value)
    }

    fun updateTraits(
        leadership: Int = answers.leadership,
        intelligence: Int = answers.intelligence,
        humor: Int = answers.humor,
        risk: Int = answers.risk,
        endurance: Int = answers.endurance,
        courage: Int = answers.courage
    ) {
        answers = answers.copy(
            leadership = leadership,
            intelligence = intelligence,
            humor = humor,
            risk = risk,
            endurance = endurance,
            courage = courage
        )
    }

    fun nextPage() {
        if (isCurrentPageValid && currentPage < totalPages - 1) {
            currentPage++
        }
    }

    fun previousPage() {
        if (currentPage > 0) currentPage--
    }

    fun isLastPage(): Boolean = currentPage == totalPages - 1
}
