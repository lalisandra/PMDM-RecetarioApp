package com.example.recetarioapp.model

import com.example.recetarioapp.model.entities.Dificultad
import com.example.recetarioapp.model.entities.Receta

/**
 * Datos de ejemplo que se cargan la primera vez que se crea la base de datos.
 * Cada receta va acompañada de sus pasos (List<String>), igual que los envía el formulario.
 */
object DatosPrecarga {

    val recetas: List<Pair<Receta, List<String>>> = listOf(

        Receta(
            nombre = "Pasta Carbonara",
            tiempo = 25,
            dificultad = Dificultad.MEDIA,
            descripcion = "La clásica receta italiana elaborada con huevo, queso parmesano, panceta y pimienta negra. Cremosa y llena de sabor."
        ) to listOf(
            "Pon a hervir abundante agua con sal y cuece la pasta el tiempo que indique el paquete.",
            "Mientras tanto, corta la panceta en tiras y dórala en una sartén sin aceite hasta que quede crujiente.",
            "En un bol, bate los huevos con el parmesano rallado y abundante pimienta negra.",
            "Escurre la pasta reservando un vaso del agua de cocción y échala en la sartén con la panceta, fuera del fuego.",
            "Añade la mezcla de huevo y remueve rápido, incorporando un poco del agua reservada hasta que la salsa quede cremosa.",
            "Sirve enseguida con más parmesano y pimienta por encima."
        ),

        Receta(
            nombre = "Ensalada César",
            tiempo = 15,
            dificultad = Dificultad.FACIL,
            descripcion = "Lechuga romana, pollo a la plancha, picatostes y queso parmesano acompañados de la tradicional salsa César."
        ) to listOf(
            "Salpimienta la pechuga de pollo y hazla a la plancha unos 5 minutos por cada lado. Déjala reposar y córtala en tiras.",
            "Lava la lechuga romana, sécala bien y trocéala con las manos.",
            "Corta el pan en dados y tuéstalo en una sartén con un poco de aceite hasta que esté dorado.",
            "Monta la ensalada con la lechuga, el pollo y los picatostes.",
            "Aliña con la salsa César y termina con lascas de parmesano."
        ),

        Receta(
            nombre = "Lasaña de Carne",
            tiempo = 90,
            dificultad = Dificultad.DIFICIL,
            descripcion = "Capas de pasta fresca rellenas de carne picada, salsa de tomate y bechamel, gratinadas con abundante queso."
        ) to listOf(
            "Pica la cebolla, la zanahoria y el ajo y sofríelos en una cazuela con aceite a fuego medio.",
            "Añade la carne picada, salpimienta y cocina hasta que pierda el color rosado.",
            "Incorpora el tomate triturado y deja cocer la salsa a fuego lento unos 20 minutos.",
            "Prepara la bechamel: derrite la mantequilla, tuesta la harina un minuto y añade la leche poco a poco sin dejar de remover hasta que espese.",
            "Precalienta el horno a 200 °C. En una fuente, alterna capas de pasta, carne y bechamel, terminando con bechamel.",
            "Cubre con queso rallado y hornea 30 minutos, hasta que la superficie esté gratinada.",
            "Deja reposar 10 minutos antes de cortar."
        ),

        Receta(
            nombre = "Tortilla de Patatas",
            tiempo = 40,
            dificultad = Dificultad.MEDIA,
            descripcion = "Uno de los platos más representativos de la cocina española, preparado con patatas, huevos y cebolla opcional."
        ) to listOf(
            "Pela las patatas y córtalas en láminas finas. Si usas cebolla, córtala en juliana.",
            "Fríe las patatas (y la cebolla) en abundante aceite a fuego medio unos 20 minutos, hasta que estén tiernas sin dorarse.",
            "Escúrrelas bien y mézclalas con los huevos batidos y una pizca de sal. Deja reposar 5 minutos.",
            "Calienta una sartén con un poco de aceite, vierte la mezcla y cuaja a fuego medio unos 3 minutos.",
            "Dale la vuelta con ayuda de un plato y cuaja el otro lado al gusto."
        ),

        Receta(
            nombre = "Salmón al Horno con Verduras",
            tiempo = 35,
            dificultad = Dificultad.FACIL,
            descripcion = "Lomo de salmón horneado acompañado de calabacín, zanahoria y cebolla, aliñado con aceite de oliva y hierbas aromáticas."
        ) to listOf(
            "Precalienta el horno a 200 °C.",
            "Corta el calabacín, la zanahoria y la cebolla en trozos medianos y colócalos en una bandeja.",
            "Aliña las verduras con aceite de oliva, sal y hierbas aromáticas, y hornéalas 15 minutos.",
            "Coloca los lomos de salmón sobre las verduras, salpimienta y añade un chorrito de aceite.",
            "Hornea 12-15 minutos más, hasta que el salmón esté hecho pero jugoso."
        )
    )
}

