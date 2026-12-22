package Cafeteria.seed;

import java.util.List;
import java.util.Map;

import Cafeteria.seed.DemoProfile.CouponSeed;
import Cafeteria.seed.DemoProfile.Gallery;
import Cafeteria.seed.DemoProfile.Space;
import Cafeteria.seed.DemoProfile.Stat;
import Cafeteria.seed.DemoSiteBuilder.Item;
import Cafeteria.seed.DemoSiteBuilder.Section;

final class DemoProfiles {

    static final DemoProfile TERRAZA = new DemoProfile(
            "la-terraza", "La Terraza", "terraza", "Bar & Cocina",
            "Est. 2012 · Coctelería de autor · Cocina de temporada",
            "Donde la noche\n*sabe mejor*",
            "Cocteles artesanales, platos de temporada y la mejor selección de destilados. "
                    + "Vive la experiencia y reserva tu mesa directo por WhatsApp.",
            "Una noche para disfrutar",
            "Tradición, *fuego*\ny buena compañía",
            "Desde 2012 servimos coctelería de autor y cocina de temporada en un espacio pensado "
                    + "para disfrutar sin prisa. Nuestro bar cuenta con más de 120 etiquetas de destilados, "
                    + "ingredientes locales y una carta que cambia con las estaciones.",
            "Coctelería de autor y cocina de temporada desde 2012.",
            "Av. de los Cerezos 42, Centro",
            "Martes – Jueves · 6 pm – 1 am\nViernes – Sábado · 6 pm – 3 am\nDomingo · 1 pm – 10 pm",
            List.of("Coctelería de autor", "Cocina de temporada", "Música en vivo", "Happy hour 2x1", "Reservas por WhatsApp"),
            List.of(new Stat("Años de historia", 14), new Stat("Destilados", 120), new Stat("Platos y cocteles", 35)),
            List.of(
                    new Space("Terraza exterior", "Aire libre, luz cálida y música en vivo los viernes.", "restaurant", true),
                    new Space("Salón interior", "Ambiente tranquilo para cenar y conversar.", "steak", true),
                    new Space("Barra", "Cocteles de autor preparados frente a ti.", "negroni", true),
                    new Space("Salón privado", "Hasta 20 personas. Ideal celebraciones y eventos.", null, true),
                    new Space("Happy hour", "Martes a jueves, 6 a 8 pm. 2x1 en cocteles de la casa.", null, false)),
            "restaurant", List.of("restaurant", "negroni", "steak"),
            List.of(new Gallery("restaurant", "Bar acogedor con luces cálidas"),
                    new Gallery("margarita", "Cóctel fresco preparado al momento"),
                    new Gallery("wings", "Botana de alitas para compartir")),
            DemoSiteBuilder.terrazaMenu(),
            Map.of(
                    "Cocteles", List.of("negroni", "margarita", "old-fashioned", "negroni", "margarita", "old-fashioned"),
                    "Destilados & Cervezas", List.of("old-fashioned", "negroni", "margarita", "old-fashioned", "beer", "restaurant"),
                    "Entrantes", List.of("tacos", "wings", "seafood", "tacos", "wings", "tacos"),
                    "Platos principales", List.of("steak", "seafood", "vegetariano", "burger", "seafood", "steak"),
                    "Postres", List.of("chocolate", "cheesecake", "cheesecake", "chocolate")),
            Map.of(
                    "Negroni de la Casa", List.of("Gin", "Vermut rojo", "Bitter artesanal"),
                    "Margarita de Mango & Tajín", List.of("Tequila reposado", "Mango", "Lima", "Tajín"),
                    "Old Fashioned Ahumado", List.of("Bourbon", "Bitters de cacao", "Humo de roble"),
                    "Espresso Martini", List.of("Vodka", "Licor de café", "Espresso"),
                    "Tacos de Arrachera (3 pzas)", List.of("Arrachera", "Tortilla de maíz", "Guacamole", "Cebolla curtida"),
                    "Burger La Terraza", List.of("Carne de res", "Queso cheddar", "Tocino", "Papas trufadas"),
                    "Risotto de Hongos", List.of("Arroz arborio", "Hongos", "Parmesano", "Aceite de trufa"),
                    "Volcán de Chocolate", List.of("Chocolate", "Helado de vainilla", "Frutos rojos")),
            List.of(
                    new CouponSeed("BIENVENIDA10", "DESCUENTO", "10% en tu primera visita", "Menciona este código al pedir la cuenta.", null, null, null, null, true),
                    new CouponSeed("HAPPY2X1", "DESCUENTO", "Happy hour 2x1 en cocteles", "Cocteles de la casa, hasta agotar la carta de happy hour.", "2345", "18:00", "21:00", null, false),
                    new CouponSeed("POSTRE", "REGALO", "Postre de cortesía", "Para mesas de 4 o más personas en cena de fin de semana.", "67", null, null, 50, false)));

    static final DemoProfile NOCTURNA = new DemoProfile(
            "demo-nocturna", "Salón Nocturno", "nocturna", "Coctelería de autor",
            "Abierto desde las 8 pm · Cocteles de autor · Música en vinilo",
            "Cocteles que\n*se beben despacio*",
            "Una barra a media luz, más de cien etiquetas y cocteles pensados uno por uno. "
                    + "Reserva tu mesa por WhatsApp y llega a la hora que la noche te pida.",
            "Barra abierta hasta las 3 am",
            "La noche es\nun *oficio*",
            "Nacimos como un salón de tragos clásicos y crecimos entre vinilos, hielo tallado y recetas que "
                    + "se afinan durante semanas. Cada coctel lleva destilados de pequeños productores y "
                    + "ingredientes que cambian con la temporada.",
            "Coctelería de autor, música en vinilo y noches sin prisa.",
            "Calle del Teatro 18, Ciudad Vieja",
            "Miércoles – Jueves · 8 pm – 2 am\nViernes – Sábado · 8 pm – 4 am",
            List.of("Coctelería de autor", "Hielo tallado a mano", "Música en vinilo", "Reservas por WhatsApp"),
            List.of(new Stat("Cocteles de autor", 32), new Stat("Etiquetas en barra", 140), new Stat("Años abiertos", 9)),
            List.of(
                    new Space("La barra", "Doce taburetes frente a quien prepara tu trago.", "negroni", true),
                    new Space("Salón del fondo", "Sillones, velas y la mejor acústica de la casa.", "restaurant", true),
                    new Space("Reservado", "Para grupos de hasta 12 personas con carta propia.", null, true)),
            "restaurant", List.of("restaurant", "old-fashioned", "negroni"),
            List.of(new Gallery("negroni", "Negroni con piel de naranja"),
                    new Gallery("old-fashioned", "Old fashioned servido con hielo tallado"),
                    new Gallery("restaurant", "La barra a media luz")),
            List.of(
                    new Section("Cocteles de autor", List.of(
                            new Item("Negroni Ahumado", "Gin, vermut rojo y bitter, con humo de roble.", "210", "Firma"),
                            new Item("Old Fashioned de Cacao", "Bourbon, bitters de cacao y piel de naranja.", "220", "Clásico"),
                            new Item("Margarita de Mango", "Tequila reposado, mango asado y lima.", "190", "De temporada"),
                            new Item("Sour de Maracuyá", "Pisco, maracuyá, limón y clara de huevo.", "185", null),
                            new Item("Espresso Martini", "Vodka, licor de café y espresso doble.", "190", "Post-cena"),
                            new Item("Mezcalita de Frutos Rojos", "Mezcal joven, frutos rojos y un toque de habanero.", "195", "Picante"))),
                    new Section("Para acompañar", List.of(
                            new Item("Tacos de Arrachera (3 pzas)", "Tortilla de maíz, guacamole y cebolla curtida.", "170", null),
                            new Item("Alitas de Miel y Chipotle", "Con aderezo ranch casero.", "180", "Favorito"),
                            new Item("Tabla de Quesos", "Selección de tres quesos, frutos secos y mermelada.", "240", "Para compartir"))),
                    new Section("Dulces", List.of(
                            new Item("Volcán de Chocolate", "Centro líquido y helado de vainilla.", "130", "Caliente"),
                            new Item("Cheesecake de Maracuyá", "Base de galleta y coulis natural.", "125", null)))),
            Map.of(
                    "Cocteles de autor", List.of("negroni", "old-fashioned", "margarita", "negroni", "old-fashioned", "margarita"),
                    "Para acompañar", List.of("tacos", "wings", "restaurant"),
                    "Dulces", List.of("chocolate", "cheesecake")),
            Map.of(
                    "Negroni Ahumado", List.of("Gin", "Vermut rojo", "Bitter artesanal", "Humo de roble"),
                    "Old Fashioned de Cacao", List.of("Bourbon", "Bitters de cacao", "Naranja"),
                    "Margarita de Mango", List.of("Tequila reposado", "Mango", "Lima")),
            List.of(
                    new CouponSeed("PRIMERA", "REGALO", "Primer trago de cortesía", "Para quienes nos visitan por primera vez.", null, null, null, null, true),
                    new CouponSeed("MIERCOLES", "DESCUENTO", "Miércoles de clásicos", "20% en negroni, old fashioned y manhattan.", "3", "20:00", "23:00", null, false)));

    static final DemoProfile FRESCA = new DemoProfile(
            "demo-fresca", "Café Brisa", "fresca", "Café & Brunch",
            "Café de especialidad · Brunch todo el día · Jugos naturales",
            "Mañanas que\n*saben a brunch*",
            "Café de especialidad, jugos recién exprimidos y platos coloridos para compartir. "
                    + "Reserva tu mesa por WhatsApp y ven a quedarte un rato largo.",
            "Brunch hasta las 4 pm",
            "Hecho con *buena onda*\ny mejor café",
            "Tostamos en pequeños lotes, exprimimos a la orden y cocinamos con frutas y verduras del día. "
                    + "Un lugar luminoso para trabajar con la laptop, desayunar con amigos o alargar la sobremesa.",
            "Café de especialidad, brunch y jugos naturales todos los días.",
            "Av. del Parque 220, Pocitos",
            "Lunes – Viernes · 8 am – 7 pm\nSábado – Domingo · 9 am – 6 pm",
            List.of("Café de especialidad", "Brunch todo el día", "Jugos naturales", "Opciones veganas", "Reservas por WhatsApp"),
            List.of(new Stat("Cafés de origen", 12), new Stat("Platos de brunch", 18), new Stat("Años de buena onda", 6)),
            List.of(
                    new Space("Patio con plantas", "Mesas al sol y sombra de parra para el brunch.", "margarita", true),
                    new Space("Salón luminoso", "Ventanales, enchufes y wifi rápido para trabajar.", "restaurant", true),
                    new Space("Barra de café", "Mira cómo se prepara tu filtrado o tu flat white.", "cheesecake", true),
                    new Space("Mesa comunal", "Para sumarte a conversar con quien llegue.", null, true)),
            "restaurant", List.of("margarita", "restaurant", "cheesecake"),
            List.of(new Gallery("margarita", "Jugo verde recién hecho"),
                    new Gallery("cheesecake", "Cheesecake de maracuyá"),
                    new Gallery("vegetariano", "Bowl vegetariano del día")),
            List.of(
                    new Section("Cafés y jugos", List.of(
                            new Item("Flat White", "Doble espresso de origen con leche texturizada.", "130", "Favorito"),
                            new Item("Filtrado de Origen", "Método V60, café del mes.", "140", "Del mes"),
                            new Item("Jugo Verde", "Manzana, apio, espinaca, limón y jengibre.", "150", "Vegano"),
                            new Item("Limonada de Menta", "Limón exprimido, menta y soda.", "110", null),
                            new Item("Cold Brew", "Infusión en frío de 18 horas con hielo.", "135", null),
                            new Item("Chai Latte", "Especias tostadas y leche vaporizada.", "125", null))),
                    new Section("Brunch", List.of(
                            new Item("Tostada de Palta y Huevo", "Pan de masa madre, palta, huevo poché y semillas.", "230", "Favorito"),
                            new Item("Bowl Vegetariano", "Quinoa, vegetales asados, hummus y tahini.", "260", "Vegano"),
                            new Item("Waffles de la Casa", "Con frutas de estación y miel de abeja.", "240", "Dulce"),
                            new Item("Tacos de Desayuno", "Huevos revueltos, frijoles y salsa de la casa.", "220", null))),
                    new Section("Dulces", List.of(
                            new Item("Cheesecake de Maracuyá", "Base de galleta y coulis natural.", "125", null),
                            new Item("Brownie de Chocolate", "Con nueces y helado de vainilla.", "120", "Caliente")))),
            Map.of(
                    "Cafés y jugos", List.of("margarita", "margarita", "vegetariano", "margarita", "old-fashioned", "chocolate"),
                    "Brunch", List.of("vegetariano", "vegetariano", "cheesecake", "tacos"),
                    "Dulces", List.of("cheesecake", "chocolate")),
            Map.of(
                    "Jugo Verde", List.of("Manzana", "Apio", "Espinaca", "Limón", "Jengibre"),
                    "Bowl Vegetariano", List.of("Quinoa", "Vegetales asados", "Hummus", "Tahini")),
            List.of(
                    new CouponSeed("BRISA10", "DESCUENTO", "10% en tu primer brunch", "Menciona este código al pedir.", null, null, null, null, true),
                    new CouponSeed("CAFE2X1", "DESCUENTO", "2x1 en cafés de la tarde", "Lunes a jueves, de 4 a 6 pm.", "1234", "16:00", "18:00", null, false),
                    new CouponSeed("JUGO", "REGALO", "Jugo de cortesía", "Con tu segundo brunch de la semana.", null, null, null, 40, false)));

    static final DemoProfile EDITORIAL = new DemoProfile(
            "demo-editorial", "Bistró Ámbar", "editorial", "Cocina de producto",
            "Cocina de mercado · Menú de temporada · Carta de vinos",
            "Cocina de mercado,\n*servida con calma*",
            "Un menú corto que cambia con el mercado, vinos de bodegas pequeñas y una cocina abierta. "
                    + "Reserva tu mesa por WhatsApp y cuéntanos si celebras algo.",
            "Menú de temporada",
            "Producto, fuego y\n*tiempo para conversar*",
            "Cocinamos lo que el mercado ofrece cada semana: verduras de huertas cercanas, pescado del día y "
                    + "carnes madurando en casa. La carta es corta a propósito: preferimos hacer poco y hacerlo bien.",
            "Cocina de mercado y vinos de bodegas pequeñas.",
            "Calle del Mercado 7, Barrio Sur",
            "Martes – Sábado · 12 pm – 4 pm y 8 pm – 12 am\nDomingo · 12 pm – 5 pm",
            List.of("Cocina de mercado", "Menú de temporada", "Vinos de autor", "Reservas por WhatsApp"),
            List.of(new Stat("Productores locales", 22), new Stat("Etiquetas de vino", 64), new Stat("Años en el barrio", 11)),
            List.of(
                    new Space("Salón principal", "Mesas de madera y cocina abierta al fondo.", "steak", true),
                    new Space("Patio interior", "Para cenar bajo la parra en las noches templadas.", "restaurant", true),
                    new Space("Barra del chef", "Seis lugares frente a las brasas.", "seafood", true),
                    new Space("Bodega", "Mesa larga entre botellas para grupos de hasta 10.", null, true)),
            "steak", List.of("steak", "seafood", "restaurant"),
            List.of(new Gallery("seafood", "Pescado del día con vegetales asados"),
                    new Gallery("steak", "Corte madurado a las brasas"),
                    new Gallery("vegetariano", "Plato vegetal de temporada")),
            List.of(
                    new Section("Para empezar", List.of(
                            new Item("Carpaccio de Pescado", "Cítricos, alcaparras y aceite de oliva verde.", "190", "Fresco"),
                            new Item("Croquetas de Jamón", "Con alioli de limón asado.", "145", null),
                            new Item("Ensalada de Estación", "Hojas, frutas asadas y queso fresco.", "160", "Vegetariano"))),
                    new Section("Principales", List.of(
                            new Item("Corte de la Semana", "Madurado en casa, papas rústicas y mantequilla de hierbas.", "480", "A las brasas"),
                            new Item("Pescado del Día", "Con vegetales asados y emulsión de hierbas.", "390", "Del mar"),
                            new Item("Risotto de Hongos", "Arborio, hongos de estación y parmesano.", "320", "Vegetariano"),
                            new Item("Cordero Lento", "Ocho horas de cocción, puré de apio nabo.", "430", "Fin de semana"))),
                    new Section("Postres", List.of(
                            new Item("Crème Brûlée de Café", "Azúcar quemada y galleta de almendra.", "120", "Clásico"),
                            new Item("Cheesecake de Maracuyá", "Base de galleta y coulis natural.", "125", null)))),
            Map.of(
                    "Para empezar", List.of("seafood", "tacos", "vegetariano"),
                    "Principales", List.of("steak", "seafood", "vegetariano", "steak"),
                    "Postres", List.of("chocolate", "cheesecake")),
            Map.of(
                    "Corte de la Semana", List.of("Res madurada", "Papas rústicas", "Mantequilla de hierbas"),
                    "Risotto de Hongos", List.of("Arroz arborio", "Hongos", "Parmesano")),
            List.of(
                    new CouponSeed("AMBAR", "REGALO", "Copa de bienvenida", "Una copa de la casa al sentarte.", null, null, null, null, true),
                    new CouponSeed("ALMUERZO", "DESCUENTO", "Menú de almuerzo", "Entrada, principal y postre a precio cerrado.", "2345", "12:00", "15:00", null, false)));

    static final List<DemoProfile> ALL = List.of(TERRAZA, NOCTURNA, FRESCA, EDITORIAL);

    private DemoProfiles() {}
}
