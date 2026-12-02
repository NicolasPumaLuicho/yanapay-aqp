package com.example.yanapayaqp.data

data class PhotoCredit(
    val subject: String,
    val author: String,
    val license: String
)

object Credits {
    val photos: List<PhotoCredit> = listOf(
        PhotoCredit("Plaza de Armas", "Wikimedia Commons", "CC BY-SA 2.5 es"),
        PhotoCredit("Catedral de Arequipa", "Ricardo66", "CC BY-SA 3.0"),
        PhotoCredit("Monasterio de Santa Catalina", "Wikimedia Commons", "CC BY-SA 2.5 es"),
        PhotoCredit("Iglesia de la Compañía", "Unukorno", "CC BY 3.0"),
        PhotoCredit("Museo Santuarios Andinos", "Pitxiquin", "CC BY-SA 4.0"),
        PhotoCredit("Mirador de Yanahuara", "arqueo malena", "CC BY-SA 3.0"),
        PhotoCredit("Carmen Alto", "Raymond Ostertag", "CC BY-SA 3.0"),
        PhotoCredit("Barrio de San Lázaro", "Jomiconros", "CC BY-SA 4.0"),
        PhotoCredit("Molino de Sabandía", "Sjoerd van Wijk", "Public domain"),
        PhotoCredit("Volcán Misti", "Edubucher", "CC BY-SA 3.0"),
        PhotoCredit("Cañón del Colca", "Wikimedia Commons", "CC BY-SA 2.5 es"),
        PhotoCredit("Cantera de Sillar", "Rojinegro81", "CC BY-SA 3.0"),
        PhotoCredit("Picantería arequipeña", "Dtarazona", "Public domain"),
        PhotoCredit("Andenes de Paucarpata", "SeveroFlores", "CC BY-SA 4.0")
    )
}
