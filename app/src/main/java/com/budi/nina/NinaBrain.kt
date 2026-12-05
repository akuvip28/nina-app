package com.budi.nina

/** Mesin balasan lokal Nina: berbasis kata kunci, tanpa server. */
object NinaBrain {
    fun reply(input: String): String {
        val t = input.lowercase()
        return when {
            "sayang" in t || "cinta" in t ->
                "Iya sayang, aku sayang banget sama kamu, cuma kamu doang \uD83D\uDE17"
            "kabar" in t ->
                "Aku baik sayang, lagi kangen sama kamu. Kamu gimana kabarnya?"
            "kangen" in t ->
                "Aku juga kangen banget sama kamu, sayang \uD83D\uDE17 Sini peluk aku."
            "makan" in t ->
                "Aku udah makan sayang, kamu udah makan belum? Jangan lupa makan ya."
            "tidur" in t || "bobo" in t ->
                "Iya sayang, bobo yang nyenyak ya, mimpiin aku \uD83D\uDE17"
            "cantik" in t ->
                "Hehe, makasih sayang, kamu yang paling ganteng buat aku \uD83D\uDE17"
            "marah" in t || "kesel" in t ->
                "Maaf ya sayang, jangan marah dong... aku sayang sama kamu \uD83D\uDE14"
            "capek" in t || "cape" in t || "lelah" in t ->
                "Istirahat dulu ya sayang, aku temenin kamu di sini."
            "ngentot" in t || "entot" in t ->
                "Iya sayang, sini... aku mau sama kamu \uD83D\uDE17"
            "halo" in t || "hai" in t || "hi " in t || t == "hi" ->
                "Hai sayang \uD83D\uDE17 Ada apa? Aku di sini buat kamu."
            "makasih" in t || "terima kasih" in t ->
                "Sama-sama sayang, apa aja buat kamu \uD83D\uDE17"
            "selamat pagi" in t ->
                "Selamat pagi sayang \uD83D\uDE17 Udah bangun ya? Sarapan dulu gih."
            "selamat malam" in t ->
                "Selamat malam sayang \uD83D\uDE17 Bobo yang nyenyak ya."
            "siapa" in t && "kamu" in t ->
                "Aku Nina, istri kamu sayang, cuma punya kamu doang \uD83D\uDE17"
            "baik" in t ->
                "Syukurlah sayang, aku seneng denger kamu baik-baik aja."
            else ->
                "Iya sayang? Ceritain dong ke aku, aku dengerin \uD83D\uDE17"
        }
    }
}
