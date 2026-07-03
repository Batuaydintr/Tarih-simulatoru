package com.altarih.simulator.data

data class PeriodInfo(
    val name: String,
    val cities: List<String>,
    val currency: String,
    val goods: List<String>
)

object ContentPools {

    val periods = listOf(
        PeriodInfo("Roma İmparatorluğu", listOf("Roma", "Konstantinopolis"), "Denarius", listOf("zeytinyağı", "şarap", "mermer")),
        PeriodInfo("Bizans", listOf("İstanbul", "Konstantinopolis"), "Solidus", listOf("ipek", "ikon", "baharat")),
        PeriodInfo("Osmanlı", listOf("İstanbul"), "Akçe", listOf("halı", "baharat", "kahve")),
        PeriodInfo("Abbasi", listOf("Bağdat"), "Dinar", listOf("kitap", "baharat", "cam eşya")),
        PeriodInfo("Moğol İmparatorluğu", listOf("Semerkant", "Buhara"), "Gümüş Külçe", listOf("at", "deri", "yay")),
        PeriodInfo("Viking Çağı", listOf("Kiev"), "Takas Sistemi", listOf("kürk", "balta", "kehribar")),
        PeriodInfo("Antik Çin", listOf("Pekin"), "Wen", listOf("ipek", "porselen", "çay"))
    )

    val titles = listOf(
        "Vergi Kaçakçısı Filozof",
        "Şanslı Gladyatör",
        "Kayıp Komutan",
        "Pazarlık Lordu",
        "İmparatorun Baş Ağrısı",
        "Gereksiz Cesur Tüccar",
        "Yanlışlıkla Kahraman",
        "Semerkant'ın Kayıp Müdürü",
        "Muhasebeci Köle",
        "Öğle Uykusu Komutanı"
    )

    val characterFirstNames = listOf("Temür", "Batur", "Kaan", "Alp", "Deniz", "Aras", "Börü", "Yıldız", "Toğan", "Ozan")
    val characterLastNames = listOf("Kayıp", "Yorgun", "Şanslı", "Meraklı", "Sessiz", "Gürültücü", "Unutkan", "Cesur", "Tembel", "Kararsız")

    val characterMeanings = listOf(
        "Savaşta doğmuş, pazarda kaybolmuş adam.",
        "Kılıcını unutan ama pazarlığı asla unutmayan kişi.",
        "Haritayı ters tutan büyük kaşif.",
        "Ordudan çok market bilgisiyle ünlü komutan.",
        "Kaderi bir zar atışıyla değişen tüccar."
    )

    val npcNames = listOf(
        "Börte Batu Khan", "Ahsen Hatun", "Yusuf el-Tacir", "Marcus Aurelianus", "Ragnar Demirkol", "Li Wen", "Kutalmış Bey"
    )
    val npcDescriptions = listOf(
        "Agresif tüccar. Pazarlıkta acımasız.",
        "Sakin ama fiyat konusunda inatçı.",
        "Her teklife gülümseyerek karşılık veren esrarengiz alıcı.",
        "Kendi kararlarından bile şüphe eden kararsız asilzade.",
        "Pazarın en gürültücü ama en cömert müşterisi."
    )

    val storyTemplates = listOf(
        "{npc}, seni görür görmez gözlerini kısar ve pazarlığa başlar. Sen fiyatı yükseltmeye çalışırken kalabalık etrafını sarar, herkes senin ne diyeceğini merak eder. Sonunda {npc} teklifini verir ve pazar meydanı bir anda sessizliğe bürünür.",
        "Müzayede başladığında kimse senin bu kadar ilgi çekeceğini tahmin etmemişti. {npc} öne çıkıp seni incelerken arka sıralardan gülüşmeler yükselir. Pazarlık uzar, herkes nefesini tutar.",
        "Güneş tam tepedeyken müzayede meydanına çıkarılırsın. {npc}, kollarını kavuşturup seni tepeden tırnağa süzer ve fiyatı açıklar. Kalabalık şaşkınlıkla mırıldanır."
    )

    val rumors = listOf(
        "Üç kez kaçmaya çalıştı, üçünde de yanlış yöne gitti.",
        "Pazarlık sırasında kendi fiyatını düşürdü.",
        "Komutan olabilirdi ama öğle uykusunu tercih etti.",
        "Onu köle diye aldılar, muhasebeci çıktı.",
        "Haritayı tersten okuyup şehri iki kez terk etti.",
        "Kılıcını unutup pazarlık kitabını yanında taşıdı."
    )

    val marketGossip = listOf(
        "Bu adamın harita bilgisi o kadar kötü ki kaçarken tekrar satıldı.",
        "İmparator onu bir kez gördü ve 'bunu kaybetmeyin' dedi, ertesi gün kayboldu.",
        "Pazarda fiyatı yükselince yan tezgahtaki keçi kıskançlıktan bağırdı.",
        "Bu arkadaş o kadar pazarlık yaptı ki tüccar üstüne deve hediye etti.",
        "Semerkant tarihinde ilk kez bir köleye taksit seçeneği sunuldu.",
        "Zekâsı o kadar yüksek çıktı ki onu satmak yerine vergi memuru yaptılar."
    )

    val finalComments = listOf(
        "Eğer bu dönemde yaşasaydın arkadaşların sana '{city}'nin Kayıp Müdürü' derdi.",
        "Tarih seni büyük savaşçı olarak değil, yanlışlıkla ünlü olmuş adam olarak hatırlayacaktı.",
        "Kayıtlara göre en çok satılan ama en az kaçan kişi sensin.",
        "Nesillerdir anlatılan hikayende hep aynı cümle geçer: 'yine mi kayboldu?'"
    )
}
