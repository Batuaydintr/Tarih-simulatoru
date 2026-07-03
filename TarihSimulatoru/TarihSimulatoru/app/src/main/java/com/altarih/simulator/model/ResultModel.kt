package com.altarih.simulator.model

data class HistoryResult(
    val period: String,
    val city: String,
    val characterName: String,
    val characterDescription: String,
    val title: String,
    val priceAmount: Int,
    val currency: String,
    val priceInTL: Int,
    val npcName: String,
    val npcDescription: String,
    val escapeChance: Int,
    val survivalChance: Int,
    val story: String,
    val rumor: String,
    val marketGossip: String,
    val finalComment: String
)

data class ScoreSet(
    val leadership: Int = 0,
    val intelligence: Int = 0,
    val humor: Int = 0,
    val risk: Int = 0,
    val aggression: Int = 0,
    val creativity: Int = 0,
    val social: Int = 0,
    val tradeSkill: Int = 0,
    val strength: Int = 0,
    val endurance: Int = 0,
    val health: Int = 0,
    val luck: Int = 0
)

data class SurveyAnswers(
    var gender: String = "",
    var heightCm: Int = 170,
    var bodyType: String = "",
    var reflexAnswer: String = "",
    var meetingAnswer: String = "",
    var leadership: Int = 5,
    var intelligence: Int = 5,
    var humor: Int = 5,
    var risk: Int = 5,
    var endurance: Int = 5,
    var courage: Int = 5
)
