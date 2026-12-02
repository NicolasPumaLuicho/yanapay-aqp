package com.example.yanapayaqp.data

import java.text.Normalizer
import java.time.LocalDate
import java.time.ZoneId
import java.util.Locale

object Places {

    private val FREE = LText("Gratis", "Free", "Mana qullqiyoq", "Inaki")

    val all: List<Place> = listOf(
        Place(
            id = "plaza_armas",
            category = Category.HISTORIA,
            lat = -16.39889, lon = -71.53694,
            photo = "fotos/plaza_armas.jpg",
            durationMin = 30,
            price = FREE,
            bestTime = LText("Atardecer y noche", "Sunset and night", "Ch'isiyay", "Jayp'u"),
            name = LText("Plaza de Armas", "Plaza de Armas", "Plaza de Armas", "Plaza de Armas"),
            tagline = LText(
                "El corazón donde nació Arequipa",
                "The heart where Arequipa was born",
                "Arequipa paqarisqan sunqu",
                "Arequipa yurïwipa chuyma"
            ),
            description = LText(
                "Rodeada por los portales y la catedral, la plaza es el punto de partida de casi todo paseo arequipeño. De noche, las palmeras y la iluminación sobre el sillar cambian por completo su cara.",
                "Ringed by arcades and the cathedral, the square is where almost every Arequipa walk begins. At night, the palms and the lights on the sillar stone completely change its face.",
                "Portalkuna, catedralwan muyuriq. Tutaqa k'anchaq palmerakuna sillar rumipi rikukurqan.",
                "Portalnaka, catedralampi muyuriqi. Arumax qhana palmeranakax sillar qalan uñt'asi."
            ),
            history = LText(
                "Fundada en 1541 sobre la plaza principal inca, vio pasar terremotos, proclamas y ferias. La fuente central es del siglo XIX y los portales se reconstruyeron tras el sismo de 1868.",
                "Founded in 1541 over the Inca main square, it has seen earthquakes, proclamations and fairs. The central fountain dates from the 19th century and the arcades were rebuilt after the 1868 quake.",
                "1541 watapi sayarichisqa. Chaymanta pacha allpa kuyuykunata, raymikunata qhawarqan.",
                "1541 marana sayt'ayata. Ukatpach qullunak axsarañanakampi, phistanakampi uñjata."
            ),
            tip = LText(
                "El atardecer con el Misti de fondo es la foto obligada; los domingos hay menos gente por la mañana.",
                "Sunset with the Misti in the background is the must-take photo; Sunday mornings are quieter.",
                "Inti chinkaykun Mistiwan kuska fotota hurquy; domingokunaqa mana achka runayuqchu.",
                "Inti jayp'uñax Misti qullumpi fotu apsuñataki; tuminkunax jani walja jaqinikiti."
            )
        ),
        Place(
            id = "catedral",
            category = Category.HISTORIA,
            lat = -16.3981, lon = -71.5369,
            photo = "fotos/catedral.jpg",
            durationMin = 45,
            price = LText("S/ 10 (museo)", "S/ 10 (museum)", "S/ 10 (museo)", "S/ 10 (museo)"),
            bestTime = LText("Mañana", "Morning", "Paqarin", "Alwa"),
            name = LText("Catedral de Arequipa", "Arequipa Cathedral", "Arequipa Catedral", "Arequipa Catedral"),
            tagline = LText(
                "La catedral que se levantó dos veces",
                "The cathedral that rose twice",
                "Iskay kuti sayarichisqa catedral",
                "Paya kuti sayt'ayata catedral"
            ),
            description = LText(
                "Su fachada de sillar ocupa todo el lado norte de la plaza y de noche se ilumina como un escenario. Dentro funciona un museo con arte sacro, platería y una biblioteca antigua.",
                "Its sillar facade fills the whole north side of the square and glows like a stage at night. Inside there is a museum of sacred art, silverwork and an old library.",
                "Sillar rumi fachadanta tuta k'anchan. Ukhupi museo, qullqi ruwasqakuna, ñawpaq liwrukuna kanmi.",
                "Sillar qala fachadapax aruma qhananxi. Manqhipanx museo, qullqi luratanaka, nayra liwrunaka utji."
            ),
            history = LText(
                "La primera versión se terminó en 1656 y el terremoto de 1868 la dejó en ruinas; la actual se concluyó en 1898. Del campanario se vigilan los volcanes y la ciudad blanca.",
                "The first version was finished in 1656 and the 1868 earthquake left it in ruins; the current one was completed in 1898. From the bell tower you can watch the volcanoes and the white city.",
                "Ñawpaq catedralqa 1656 watapi tukurqa; 1868 allpa kuyuyqa ch'usaqyachirqa. Kunanqa 1898 watapi tukusqa.",
                "Nayra catedralax 1656 marana tukuyata; 1868 qullun axsaräwix q'aratäyi. Jichhäx 1898 marana tukuyata."
            ),
            tip = LText(
                "Entra temprano para evitar colas y sube al campanario si está abierto: la vista de la plaza es única.",
                "Go early to avoid lines and climb the bell tower if it is open: the view of the square is unique.",
                "Sapaq qallariypi yaykuy, chaymanta campanarioman siqay. Plaza qhawayqa sapallanmi.",
                "Alwa qalltawi yayt'am, ukat campanarioru mistum. Plaza uñjañax sapakirakiwa."
            )
        ),
        Place(
            id = "santa_catalina",
            category = Category.HISTORIA,
            lat = -16.3953, lon = -71.5366,
            photo = "fotos/santa_catalina.jpg",
            durationMin = 90,
            price = LText("S/ 50", "S/ 50", "S/ 50", "S/ 50"),
            bestTime = LText("Mañana", "Morning", "Paqarin", "Alwa"),
            name = LText("Monasterio de Santa Catalina", "Santa Catalina Monastery", "Santa Catalina Monjas Wasi", "Santa Catalina Monjas Uta"),
            tagline = LText(
                "Una ciudad dentro de la ciudad",
                "A city within the city",
                "Llaqtap ukhu llaqtan",
                "Marka manqhi marka"
            ),
            description = LText(
                "Un convento de clausura de 20 000 m² que hoy se recorre como un pueblo: calles pintadas de azul y rojo, plazas, cocinas de leña y celdas convertidas en museo. Abrió al público en 1970.",
                "A 20,000 m² cloistered convent you now walk like a village: streets painted blue and red, small squares, wood-fire kitchens and cells turned into a museum. It opened to the public in 1970.",
                "20 000 m² monjaskunapa llaqtan hina purinapaq. Anqaskuna, puka callekuna, museo. 1970 watapi kichasqa.",
                "20 000 m² monjanakana markapjama sarnaqaña. Lurasïwinaka, wila calle, museo. 1970 marana jist'ara."
            ),
            history = LText(
                "Fundado en 1579 por María de Guzmán como convento para monjas dominicas de familias acomodadas. Los sismos obligaron a reconstrucciones constantes y el terremoto de 1868 lo golpeó con fuerza.",
                "Founded in 1579 by María de Guzmán as a convent for Dominican nuns from well-off families. Earthquakes forced constant rebuilding and the 1868 quake hit it hard.",
                "1579 watapi María de Guzmánpa kamachisqan. Allpa kuyuykuna wasikunata waqllichirqan.",
                "1579 marana María de Guzmánan kamachitapa. Qullun axsarañanakax utanaka t'aqhayäna."
            ),
            tip = LText(
                "Lleva calzado cómodo y camina sin prisa; el mirador de la calle Sevilla es el rincón más fotografiado.",
                "Wear comfortable shoes and take your time; the viewpoint on Calle Sevilla is the most photographed corner.",
                "Sumpa sapatu churakuy. Sevilla calle qhawanapin astawan fotota hurqukunkuna.",
                "Suma sapatu churaqam. Sevilla callen uñjañapanx juk'amp fotu apsuña."
            )
        ),
        Place(
            id = "compania",
            category = Category.HISTORIA,
            lat = -16.3987, lon = -71.5366,
            photo = "fotos/compania.jpg",
            durationMin = 45,
            price = LText("S/ 15", "S/ 15", "S/ 15", "S/ 15"),
            bestTime = LText("Tarde", "Afternoon", "Sukha", "Jayp'u"),
            name = LText("Iglesia de la Compañía", "La Compañía Church", "Compañía Inlisya", "Compañía Inklisha"),
            tagline = LText(
                "Barroco mestizo tallado en sillar",
                "Mestizo baroque carved in sillar",
                "Sillar rumipi rusasqa barroco mestizo",
                "Sillar qalan lurata barroco mestizo"
            ),
            description = LText(
                "Considerada la mejor muestra del barroco mestizo arequipeño: flores y soles tallados en la fachada, un claustro con naranjos y una capilla interior cubierta de murales. Desde la azotea se domina la plaza.",
                "Considered the finest sample of Arequipa's mestizo baroque: flowers and suns carved on the facade, a cloister with orange trees and an inner chapel covered in murals. The roof gives you the whole square.",
                "Arequipa barroco mestizopa sumaq rikch'aynin. Fachadapi t'ika, inti tallasqa. Claustro naranja sach'ayuq.",
                "Arequipa barroco mestizona suma uñnaqapa. Fachadana t'ula, inti lurata. Claustronx naranja aliña utji."
            ),
            history = LText(
                "Los jesuitas se instalaron en 1578 y reconstruyeron el templo tras el sismo de 1660. La ornamentación incluye motivos indígenas, como el sol y la flora andina, algo insólito para la época.",
                "The Jesuits settled in 1578 and rebuilt the temple after the 1660 quake. The ornamentation includes indigenous motifs such as the sun and Andean flora, unusual for that time.",
                "Jesuitakuna 1578 watapi hamurqan. 1660 allpa kuyuypi wasita musuqmanta ruwarqan.",
                "Jesuitanakax 1578 marana purïna. 1660 axsarañana uta wasitat lurata."
            ),
            tip = LText(
                "No te quedes solo en la fachada: entra al claustro y sube a la azotea para ver la plaza desde arriba.",
                "Don't stop at the facade: go into the cloister and up to the roof to see the square from above.",
                "Fachadallapichu sayaychu: claustroman yaykuy, azoteaman siqay.",
                "Fachadallanx jani sayt'am: claustroru yayt'am, azotearu mistum."
            )
        ),
        Place(
            id = "museo_andino",
            category = Category.MUSEOS,
            lat = -16.3993, lon = -71.5374,
            photo = "fotos/museo_andino.jpg",
            durationMin = 60,
            price = LText("S/ 25", "S/ 25", "S/ 25", "S/ 25"),
            bestTime = LText("Mañana", "Morning", "Paqarin", "Alwa"),
            name = LText("Museo Santuarios Andinos", "Andean Sanctuaries Museum", "Andino Santuario Museo", "Andino Santuario Museo"),
            tagline = LText(
                "La momia Juanita y los secretos del Ampato",
                "The Juanita mummy and the secrets of Ampato",
                "Juanita mama Ampato urqupa willakuynin",
                "Juanita mama Ampato qulluna willaküpa"
            ),
            description = LText(
                "El museo de la Universidad Católica de Santa María conserva a Juanita, la niña sacrificada en el volcán Ampato hace unos 500 años. La visita es guiada y termina con el silencio de la sala de las momias.",
                "The Universidad Católica de Santa María museum keeps Juanita, a girl sacrificed on Ampato volcano about 500 years ago. Visits are guided and end in the silence of the mummy room.",
                "Santa María yachay wasipa museonpi Juanita mama waqaychasqa, 500 wata ñawpaq Ampato urqupi wañuchisqa.",
                "Santa María yatiqaña utana museonx Juanita mama imata, 500 mara nayra Ampato qulluna jiwayata."
            ),
            history = LText(
                "Juanita fue hallada en 1995 a 6 312 msnm por un equipo de montañistas. Su cuerpo se conservó congelado y hoy es uno de los hallazgos andinos mejor estudiados.",
                "Juanita was found in 1995 at 6,312 m by a team of mountaineers. Her body was preserved frozen and is now one of the best-studied Andean finds.",
                "1995 watapi 6 312 metros pachapi tarisqa. Chiriwan waqaychasqa karqan.",
                "1995 marana 6 312 metros pachana jikxatata. Thayampi imata."
            ),
            tip = LText(
                "Los cupos son por horario y limitados; llega antes de las 4 p.m. y deja la mochila en el casillero.",
                "Slots are timed and limited; arrive before 4 p.m. and leave your backpack in the locker.",
                "Pachakuna pisi. 4 p.m. ñawpaq chayamuy, mochilata waqaychay.",
                "Pachanakax juk'a. 4 p.m. nayraqata purim, mochil imam."
            )
        ),
        Place(
            id = "yanahuara",
            category = Category.MIRADORES,
            lat = -16.3927, lon = -71.5469,
            photo = "fotos/yanahuara.jpg",
            durationMin = 30,
            price = FREE,
            bestTime = LText("Atardecer", "Sunset", "Inti chinkay", "Inti jayp'uña"),
            name = LText("Mirador de Yanahuara", "Yanahuara Viewpoint", "Yanahuara Qhawana", "Yanahuara Uñjaña"),
            tagline = LText(
                "Los arcos con vista al Misti",
                "The arches facing the Misti",
                "Misti qhaway arkokuna",
                "Misti uñjaña arkunaka"
            ),
            description = LText(
                "Los arcos de sillar del siglo XIX enmarcan la ciudad blanca y el volcán como una postal. Al lado queda la iglesia del barrio, con un portal tallado que mezcla soles y flores.",
                "The 19th-century sillar arches frame the white city and the volcano like a postcard. Next door is the neighborhood church, with a carved portal mixing suns and flowers.",
                "19 siglopi ruwasqa sillar arkokuna llaqtata, Mistiwan qhawachin. Qayllanpi inlisyapas kanmi.",
                "19 siglo lurata sillar arkunakax marka, Misti uñjayi. Jak'axan inlisha utjaskakiwa."
            ),
            history = LText(
                "El barrio se llenó de huertos y molinos desde el siglo XVI. Los arcos se construyeron en el siglo XIX y llevan versos tallados; con los años se volvieron el mirador más famoso de Arequipa.",
                "The district was full of orchards and mills from the 16th century. The arches were built in the 19th century with carved verses and became Arequipa's most famous viewpoint.",
                "Siglo XVI pachapi huertokuna, molinokuna karqan. Siglo XIXpi arkokuna ruwakurqan.",
                "Siglo XVI pachanx huertanakax, molinonakax utjatayna. Siglo XIX arkunakax lurata."
            ),
            tip = LText(
                "Ve unos 30 minutos antes del atardecer y lleva gorra: hay menos sombra de la que parece.",
                "Go about 30 minutes before sunset and bring a cap: there is less shade than it looks.",
                "Inti chinkay ñawpaq 30 minutopi riy, gorrata apay. Mana achka llant'uyuqchu.",
                "Inti jayp'uñat 30 minutu nayraqata sam, gorra apam. Jani walja chhijllankiti."
            )
        ),
        Place(
            id = "carmen_alto",
            category = Category.NATURALEZA,
            lat = -16.3917, lon = -71.5609,
            photo = "fotos/carmen_alto.jpg",
            durationMin = 40,
            price = FREE,
            bestTime = LText("Tarde", "Afternoon", "Sukha", "Jayp'u"),
            name = LText("Carmen Alto", "Carmen Alto", "Carmen Alto", "Carmen Alto"),
            tagline = LText(
                "La campiña verde a los pies del volcán",
                "Green farmland at the foot of the volcano",
                "Urqu chakinpi q'umir chakra",
                "Qullu kayun q'umir yapu"
            ),
            description = LText(
                "Un distrito rural con andenerías, chacras y caminos de tierra desde donde se ve toda la campiña. Es el paseo clásico para salir del centro sin alejarse demasiado.",
                "A rural district of terraces, fields and dirt roads where the whole farmland opens up below. It is the classic short trip out of the center.",
                "Chakrakuna, andenkuna, ñankuna. Llaqta campiñata qhawanapaq allin kitin.",
                "Yapunaka, andinanaka, thakhinaka. Marka campiña uñjañataki suma chiqa."
            ),
            history = LText(
                "Fue tierra agrícola desde antes de los incas; todavía se cultivan papas, maíz y alfalfa en terrazas heredadas de generación en generación.",
                "It was farmland since before the Incas; potatoes, corn and alfalfa are still grown on terraces passed down through generations.",
                "Inkakunapacha chakra karqan. Kunanpas papa, sara, alfalfa andenkuna tarpusqam.",
                "Inkanakan pachapach chakra tayna. Jichhapis papa, tunqu, alfalfa andinanakan yapucha."
            ),
            tip = LText(
                "Prueba el pastel de choclo o la chicha en una picantería del camino; el sol de la tarde pega fuerte.",
                "Try corn pie or chicha at a roadside picantería; the afternoon sun is strong.",
                "Ñanpina picanteriata qhawaspa pastel de choclota, chichata malliy.",
                "Thakhina picantería uñjasax pastel de choclo, chicha manq'am."
            )
        ),
        Place(
            id = "san_lazaro",
            category = Category.HISTORIA,
            lat = -16.3944, lon = -71.5394,
            photo = "fotos/san_lazaro.jpg",
            durationMin = 45,
            price = FREE,
            bestTime = LText("Atardecer", "Sunset", "Inti chinkay", "Inti jayp'uña"),
            name = LText("Barrio de San Lázaro", "San Lázaro District", "San Lázaro Barrio", "San Lázaro Barrio"),
            tagline = LText(
                "El barrio más antiguo, entre callejones",
                "The oldest district, among narrow alleys",
                "Ñawpaq barrio, k'ikllu ñankuna",
                "Nayra barrio, q'iwsa thakhinaka"
            ),
            description = LText(
                "Calles de piedra, muros de sillar y geranios en las ventanas. San Lázaro conserva la escala de la Arequipa antigua y se recorre en menos de una hora, despacio.",
                "Cobbled streets, sillar walls and geraniums in the windows. San Lázaro keeps the scale of old Arequipa and can be walked in under an hour, slowly.",
                "Rumi ñankuna, sillar perqakuna, geranio t'ikakuna. Arequipa ñawpaq rikch'aynin waqaychasqa.",
                "Qala thakhinaka, sillar pirqanaka, geranio panqaranaka. Arequipa nayra uñnaqapa imata."
            ),
            history = LText(
                "Nació hacia 1538, cuando los primeros vecinos se asentaron al borde de la ciudad recién fundada. La iglesia de San Lázaro y sus casas de una planta son testigos del trazado original.",
                "It arose around 1538, when the first neighbors settled at the edge of the newly founded city. San Lázaro church and its one-story houses witness the original layout.",
                "1538 watapi ñawpaq runakuna kaypi tiyaykurqan. San Lázaro inlisyawan wasikunan ñawpaq ñanta rikuchin.",
                "1538 maran nayra jaqinakax aka chiqaru utt'añapxäna. San Lázaro inlishampi utanakampi nayra thakhi uñacht'ayi."
            ),
            tip = LText(
                "Es un barrio residencial: habla bajo y pide permiso antes de fotografiar puertas; sube por la calle San Lázaro hasta el mirador.",
                "It is a residential neighborhood: keep your voice down and ask before photographing doors; walk up Calle San Lázaro to the viewpoint.",
                "Tiyakuq barriomi: llamp'u parlay, punkukunata foto ñawpaq tapuy. San Lázaro calleta siqay.",
                "Utt'añ barriowa: llamp'u parläm, punkunaka fotuñataki jiskt'am. San Lázaro calle mistum."
            )
        ),
        Place(
            id = "sabandia",
            category = Category.HISTORIA,
            lat = -16.4482, lon = -71.5033,
            photo = "fotos/sabandia.jpg",
            durationMin = 60,
            price = LText("S/ 10", "S/ 10", "S/ 10", "S/ 10"),
            bestTime = LText("Mañana", "Morning", "Paqarin", "Alwa"),
            name = LText("Molino de Sabandía", "Sabandía Mill", "Sabandía Molino", "Sabandía Molino"),
            tagline = LText(
                "El molino de 1621 que todavía muele",
                "The 1621 mill that still grinds",
                "1621 watapi molino, kunanpas millurun",
                "1621 marana molino, jichhapis milluri"
            ),
            description = LText(
                "Un molino colonial de agua entre acequias, jardines y arcos de sillar. Se puede ver el mecanismo original de madera y piedra, además de animales de granja alrededor.",
                "A colonial water mill among irrigation channels, gardens and sillar arches. You can see the original wood-and-stone mechanism, plus farm animals around.",
                "Colonial molino yakupi, jardinkunapi. Q'iru, rumi mecanismota qhawawaqmi.",
                "Colonial molino umana, jardinnakana. Q'iru, qala mecanismo uñjasma."
            ),
            history = LText(
                "Construido en 1621 para moler el trigo de la campiña, quedó en ruinas tras varios sismos y fue restaurado en 1973. Hoy es uno de los paseos familiares clásicos.",
                "Built in 1621 to grind the valley's wheat, it fell into ruins after several earthquakes and was restored in 1973. Today it is a classic family outing.",
                "1621 watapi trigota millunapaq ruwasqa. Allpa kuyuykunapi waqllisqa, 1973 watapi allichasqa.",
                "1621 marana trigo milluñataki lurata. Qullun axsarañanakana t'aqhayata, 1973 marana askichata."
            ),
            tip = LText(
                "Combínalo con la Casa del Fundador en el mismo paseo; cierra el precio del taxi antes de subir.",
                "Combine it with Casa del Fundador on the same trip; agree the taxi fare before getting in.",
                "Casa del Fundadorwan kuska qhawakuy. Taxipi chaninta ñawpaq rimay.",
                "Casa del Fundadorampi mayampi uñakipam. Taxina chanipa nayraqata parlam."
            )
        ),
        Place(
            id = "misti",
            category = Category.AVENTURA,
            lat = -16.2942, lon = -71.4092,
            photo = "fotos/misti.jpg",
            durationMin = 720,
            price = LText("Tour S/ 250", "Tour S/ 250", "Tour S/ 250", "Tour S/ 250"),
            bestTime = LText("Amanecer", "Dawn", "Paqariy", "Qhantati"),
            name = LText("Volcán Misti", "Misti Volcano", "Misti urqu", "Misti qullu"),
            tagline = LText(
                "5 822 m de reto sobre la ciudad",
                "5,822 m of challenge above the city",
                "5 822 m sasachakuy llaqta patanpi",
                "5 822 m ch'amäwi marka patxana"
            ),
            description = LText(
                "El volcán que vigila Arequipa se sube en dos días con guía: campamento en el arenal, noche muy fría y amanecer con el cráter humeante a los pies. Es exigente pero no técnico.",
                "The volcano watching over Arequipa is climbed in two days with a guide: camp in the sand, a very cold night and a sunrise with the steaming crater below. Demanding but not technical.",
                "Iskay p'unchawpi Misti urquman siqayku. Tuta chiri, paqariypi cráter qhawayku.",
                "Paya uruna Misti qulluru mistuyapxäna. Ch'amaka aru, qhantatina cráter uñjapxäna."
            ),
            history = LText(
                "Fue una montaña sagrada (apu) para los incas, que dejaron ofrendas en sus faldas. Sigue activo: sus últimas fumarolas importantes se registraron en 1985.",
                "It was a sacred mountain (apu) for the Incas, who left offerings on its slopes. It is still active: its last major fumaroles were recorded in 1985.",
                "Inkakuna Misti urquta apu nirqan, ofrendakunata saqirqan. 1985 watapi wapsi lluqsimurqan.",
                "Inkanakax Misti qulluru apu säpxäna, ofrendanaka imapxäna. 1985 marana wapsi mistutayna."
            ),
            tip = LText(
                "Aclimátate dos o tres días y sube solo con agencia autorizada; en el campamento la noche baja varios grados bajo cero.",
                "Acclimatize for two or three days and climb only with an authorized agency; at camp the night drops several degrees below zero.",
                "Iskay, kimsa p'unchaw allichakuy. Autorizasqa agenciawanlla siqay.",
                "Paya, kimsa uru askichasïm. Autorizasa agenciampiki mistum."
            )
        ),
        Place(
            id = "colca",
            category = Category.NATURALEZA,
            lat = -15.6125, lon = -71.7403,
            photo = "fotos/colca.jpg",
            durationMin = 300,
            price = LText("S/ 70", "S/ 70", "S/ 70", "S/ 70"),
            bestTime = LText("Amanecer", "Dawn", "Paqariy", "Qhantati"),
            name = LText("Cañón del Colca", "Colca Canyon", "Colca wayq'u", "Colca q'awa"),
            tagline = LText(
                "El vuelo del cóndor sobre el cañón",
                "The condor's flight over the canyon",
                "Kunturpa phawaynin wayq'upi",
                "Kunturiphawa q'awana"
            ),
            description = LText(
                "Uno de los cañones más profundos del planeta, a tres horas de Arequipa. En la Cruz del Cóndor los cóndores planean muy cerca del mirador, sobre todo entre las 8 y las 10 de la mañana.",
                "One of the deepest canyons on the planet, three hours from Arequipa. At Cruz del Cóndor the condors glide very close to the viewpoint, especially between 8 and 10 a.m.",
                "Pachantinpi astawan ukhu wayq'ukunamanta. Cruz del Cóndorpi kunturkuna qayllapi phawan, 8–10 a.m.",
                "Aka pachana juk'amp manqhi q'awanakata. Cruz del Cóndorana kunturinakax jak'ana phawasi, 8–10 a.m."
            ),
            history = LText(
                "El valle fue fértil desde antes de los incas, con andenes y pueblos como Yanque y Chivay. Los viajeros del siglo XIX ya describían la profundidad del cañón y sus aguas termales.",
                "The valley was fertile since before the Incas, with terraces and villages such as Yanque and Chivay. 19th-century travelers already described the canyon's depth and hot springs.",
                "Ñawpaq pachamanta valle chakra karqan, Yanque, Chivay llaqtakunawan. Siglo XIX purikuqkuna willarqan.",
                "Nayra pachat valle yaputayna, Yanque, Chivay markanakampi. Siglo XIX saraqirinakax qillqapxäna."
            ),
            tip = LText(
                "Sal de Arequipa a las 3 de la mañana para llegar antes del vuelo de los cóndores; lleva abrigo y protector solar.",
                "Leave Arequipa at 3 a.m. to arrive before the condors fly; bring a jacket and sunscreen.",
                "3 a.m. Arequipamanta lluqsiy, kunturkuna phaway ñawpaq chayanapaq.",
                "3 a.m. Arequipat mistum, kunturinaka phawañanayraq puriñataki."
            )
        ),
        Place(
            id = "sillar",
            category = Category.HISTORIA,
            lat = -16.3784, lon = -71.6002,
            photo = "fotos/sillar.jpg",
            durationMin = 45,
            price = LText("S/ 5", "S/ 5", "S/ 5", "S/ 5"),
            bestTime = LText("Mañana", "Morning", "Paqarin", "Alwa"),
            name = LText("Cantera de Sillar", "Sillar Quarry", "Sillar rumi hurquy", "Sillar qala apsuña"),
            tagline = LText(
                "Donde nace la piedra blanca",
                "Where the white stone is born",
                "Yuraq rumi paqarimuynin",
                "Qhana qala yurïwipa"
            ),
            description = LText(
                "En la quebrada de Añashuayco se extrae el sillar con el que está hecha la ciudad. Los canteros explican el corte, el tallado y los bloques gigantes que todavía se sacan a mano.",
                "In the Añashuayco ravine they extract the sillar that the city is built from. Quarrymen explain the cutting, carving and giant blocks still pulled out by hand.",
                "Añashuayco wayq'upi sillar rumi hurquku. Rumi apaqkuna imayna kuchunankuta yachachin.",
                "Añashuayco q'awana sillar qala apsupxäna. Qala apsirinakax kunjams khuchuñsa yatichapxi."
            ),
            history = LText(
                "Las canteras se trabajan desde el siglo XVII. Ese sillar volcánico blanco dio forma al centro histórico, declarado Patrimonio Mundial por la UNESCO en el año 2000.",
                "The quarries have been worked since the 17th century. That white volcanic stone shaped the historic center, declared a UNESCO World Heritage Site in 2000.",
                "Siglo XVII pachamanta rumi hurquku. Sillarwanmi centro histórico ruwasqa, UNESCO 2000 watapi riqsisqa.",
                "Siglo XVII pachat qala apsupxi. Sillarampi centros históricos lurata, UNESCO 2000 marana uñt'ata."
            ),
            tip = LText(
                "Contrata un guía del distrito y lleva lentes de sol: el reflejo del sillar encandila al mediodía.",
                "Hire a local guide and bring sunglasses: the sillar glare is blinding at noon.",
                "Distritomanta pusaqta apay, lentes de sol churakuy. Sillarqa chawpi p'unchawpi achikyachin.",
                "Distritut pusir apam, lentes de sol churaqam. Sillarax chika uruna qhanasaki."
            )
        ),
        Place(
            id = "picanteria",
            category = Category.GASTRONOMIA,
            lat = -16.3970, lon = -71.5430,
            photo = "fotos/picanteria.jpg",
            durationMin = 60,
            price = LText("S/ 30", "S/ 30", "S/ 30", "S/ 30"),
            bestTime = LText("Almuerzo", "Lunch", "Mikhuy pacha", "Manq'a pacha"),
            name = LText("Picantería arequipeña", "Arequipa Picantería", "Arequipa mikhuna wasi", "Arequipa manq'aña uta"),
            tagline = LText(
                "Rocoto relleno y chupe de camarones",
                "Stuffed rocoto and shrimp chupe",
                "Rocoto relleno, camarones chupe",
                "Rocoto relleno, camarón chupe"
            ),
            description = LText(
                "Las picanterías son casas de almuerzo con cocina a leña, ollas enormes y chicha de jora. Cada día tiene su plato: rocoto relleno, adobo, chupe de camarones o cuy chactado.",
                "Picanterías are lunch houses with wood-fire cooking, huge pots and chicha de jora. Each day has its dish: stuffed rocoto, adobo, shrimp chupe or cuy chactado.",
                "Picanteríakunaqa nina wasi mikhuna wasikuna. Sapa p'unchaw huk mikhuy: rocoto relleno, adobo, chupe.",
                "Picanteríanakax nina uta manq'aña utanaka. Sapa urux maya manq'a: rocoto relleno, adobo, chupe."
            ),
            history = LText(
                "Nacieron en el siglo XIX en los barrios de la ciudad y las cocineras (picanteras) transmitieron las recetas de forma oral. Muchas siguen funcionando en la misma casa familiar.",
                "They appeared in the 19th century in the city's neighborhoods and the cooks (picanteras) passed recipes down orally. Many still run in the same family house.",
                "Siglo XIX pachapi barriokunapi qallarirqan. Picanterakuna mikhuyta simillapi willarqan.",
                "Siglo XIX barriónakana qalltapxäna. Picanteranakax manq'aña arumpiki yatiyapxäna."
            ),
            tip = LText(
                "Ve al mediodía, no de noche; pide una porción para compartir y prueba la malta o el anís.",
                "Go at midday, not at night; order a portion to share and try the malta or anise.",
                "Chawpi p'unchawpi riy, manataq tutachu. Huk porciónta rakinapaq mañakuy.",
                "Chika uruna sam, jan arumax. Maya porcióna jaljañataki mayim."
            )
        ),
        Place(
            id = "andenes",
            category = Category.NATURALEZA,
            lat = -16.4314, lon = -71.5040,
            photo = "fotos/andenes.jpg",
            durationMin = 45,
            price = FREE,
            bestTime = LText("Tarde", "Afternoon", "Sukha", "Jayp'u"),
            name = LText("Andenes de Paucarpata", "Paucarpata Terraces", "Paucarpata andenkuna", "Paucarpata andinanaka"),
            tagline = LText(
                "Escalinatas verdes hechas antes de los incas",
                "Green stairways built before the Incas",
                "Inka ñawpaq ruwasqa q'umir escalerakuna",
                "Inka nayraqata lurata q'umir escaleranaka"
            ),
            description = LText(
                "Terrazas agrícolas prehispánicas que todavía se cultivan y bajan la ladera como una escalera verde. Desde el borde alto se ve la campiña completa y el Misti al fondo.",
                "Pre-Hispanic farming terraces still cultivated, stepping down the hillside like a green staircase. From the upper edge you see the whole farmland and the Misti beyond.",
                "Ñawpaq andenkuna kunanpas tarpusqam. Patanmanta campiñata, Mistiwan qhawayku.",
                "Nayra andinanakax jichhapis yapucha. Patxat campiña, Misti uñjapxi."
            ),
            history = LText(
                "Fueron construidas por pueblos anteriores a los incas para ganar suelo agrícola en la ladera. Viajeros del siglo XIX las describieron como uno de los paisajes más bellos del valle.",
                "They were built by peoples before the Incas to gain farmland on the slope. 19th-century travelers described them as one of the valley's most beautiful landscapes.",
                "Inka ñawpaq runakuna chakra suyuta ruwarqan. Siglo XIX purikuqkuna sumaq paisajeta nirqan.",
                "Inka nayraqata jaqinakax yapu suyu luräna. Siglo XIX saraqirinakax suma uñnaqa säpxäna."
            ),
            tip = LText(
                "Camina por el borde alto para ver las terrazas completas y no pises los cultivos.",
                "Walk along the upper edge for the full view and do not step on the crops.",
                "Pata patanta puriy, llapan andenkuna qhawaspa. Chakrata ama saruykuchu.",
                "Pata patana saram, taqi andinanaka uñjasax. Yapuru jani sarunta."
            )
        )
    )

    private val byId: Map<String, Place> = all.associateBy { it.id }

    fun find(id: String?): Place? = id?.let { byId[it] }

    fun ofCategory(category: Category?): List<Place> =
        if (category == null) all else all.filter { it.category == category }

    fun ofIDs(ids: List<String>): List<Place> = ids.mapNotNull { byId[it] }

    fun placeOfDay(date: LocalDate = LocalDate.now(ZoneId.of("America/Lima"))): Place =
        all[(date.toEpochDay().mod(all.size.toLong())).toInt()]

    private fun normalize(text: String): String =
        Normalizer.normalize(text.lowercase(Locale.ROOT), Normalizer.Form.NFD)
            .replace(Regex("\\p{M}+"), "")

    fun search(query: String, lang: Lang): List<Place> {
        val q = normalize(query.trim())
        if (q.isEmpty()) return emptyList()
        return all.filter { place ->
            val haystack = buildList {
                addAll(place.name.all())
                addAll(place.tagline.all())
                add(place.description[lang])
                add(place.description.es)
            }
            haystack.any { normalize(it).contains(q) }
        }
    }

    fun totalMinutes(places: List<Place>): Int = places.sumOf { it.durationMin }
}
