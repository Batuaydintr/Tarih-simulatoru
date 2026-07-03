package com.altarih.simulator.data

import com.altarih.simulator.model.HistoryResult
import com.altarih.simulator.model.ScoreSet
import com.altarih.simulator.model.SurveyAnswers
import kotlin.random.Random

object ResultGenerator {

    fun buildScores(answers: SurveyAnswers): ScoreSet {
        val aggression = when (answers.reflexAnswer) {
            "Savaşırım" -> 8
            "Kaçarım" -> 2
            else -> 4
        }
        val social = when (answers.meetingAnswer) {
            "Herkesi organize ederim." -> 8
            "Espri yapıp ortamı yumuşatırım." -> 7
            "Sessizce izlerim." -> 3
            else -> 5
        }
        val tradeSkill = (answers.intelligence + answers.humor) / 2
        val strength = when (answers.bodyType) {
            "Güçlü" -> 9
            "Atletik" -> 7
            "Ortalama" -> 5
            else -> 3
        }
        return ScoreSet(
            leadership = answers.leadership,
            intelligence = answers.intelligence,
            humor = answers.humor,
            risk = answers.risk,
            aggression = aggression,
            creativity = (answers.humor + answers.intelligence) / 2,
            social = social,
            tradeSkill = tradeSkill,
            strength = strength,
            endurance = answers.endurance,
            health = (strength + answers.endurance) / 2,
            luck = Random.nextInt(1, 11)
        )
    }

    /**
     * Dönem eşleştirmesi: %70 cevap bazlı (skor uyumu), %30 rastgele.
     */
    fun pickPeriod(scores: ScoreSet): PeriodInfo {
        val weighted = ContentPools.periods.map { period ->
            val affinity = when (period.name) {
                "Roma İmparatorluğu" -> scores.leadership + scores.aggression
                "Bizans" -> scores.intelligence + scores.tradeSkill
                "Osmanlı" -> scores.social + scores.leadership
                "Abbasi" -> scores.intelligence + scores.creativity
                "Moğol İmparatorluğu" -> scores.aggression + scores.endurance
                "Viking Çağı" -> scores.strength + scores.risk
                "Antik Çin" -> scores.intelligence + scores.tradeSkill
                else -> 0
            }
            period to affinity
        }
        val useRandom = Random.nextInt(100) < 30
        return if (useRandom) {
            ContentPools.periods.random()
        } else {
            weighted.maxByOrNull { it.second }?.first ?: ContentPools.periods.random()
        }
    }

    fun generate(answers: SurveyAnswers): HistoryResult {
        val scores = buildScores(answers)
        val period = pickPeriod(scores)
        val city = period.cities.random()

        val characterName = "${ContentPools.characterFirstNames.random()} ${ContentPools.characterLastNames.random()}"
        val characterDescription = ContentPools.characterMeanings.random()
        val title = ContentPools.titles.random()

        val basePrice = 10 + scores.leadership + scores.intelligence + scores.tradeSkill + scores.luck
        val priceInTL = basePrice * Random.nextInt(150, 400)

        val npcIndex = Random.nextInt(ContentPools.npcNames.size)
        val npcName = ContentPools.npcNames[npcIndex]
        val npcDescription = ContentPools.npcDescriptions.random()

        val escapeChance = (30 + scores.risk * 4 + scores.luck * 2).coerceIn(5, 95)
        val survivalChance = (40 + scores.endurance * 4 + scores.health * 2).coerceIn(5, 95)

        val story = ContentPools.storyTemplates.random().replace("{npc}", npcName)
        val rumor = ContentPools.rumors.random()
        val gossip = ContentPools.marketGossip.random()
        val finalComment = ContentPools.finalComments.random().replace("{city}", city)

        return HistoryResult(
            period = period.name,
            city = city,
            characterName = characterName,
            characterDescription = characterDescription,
            title = title,
            priceAmount = basePrice,
            currency = period.currency,
            priceInTL = priceInTL,
            npcName = npcName,
            npcDescription = npcDescription,
            escapeChance = escapeChance,
            survivalChance = survivalChance,
            story = story,
            rumor = rumor,
            marketGossip = gossip,
            finalComment = finalComment
        )
    }
}
