package es.csic.urici.articulosportal;

import es.csic.urici.articulosportal.model.Articulo;
import es.csic.urici.articulosportal.repository.ArticuloRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(ArticuloRepository repo) {
        return args -> {

            guardarSiNoExiste(repo,
                    "10.1000/pancreas-2024",
                    "Estudio sobre cáncer de páncreas",
                    "García, J.; Pérez, M.",
                    "Trabajo sobre biomarcadores y análisis clínico aplicado al estudio del cáncer de páncreas.",
                    """
                    Introducción:
                    Este trabajo analiza distintos biomarcadores asociados al diagnóstico temprano del cáncer de páncreas
                    y su relación con variables clínicas obtenidas en cohortes de pacientes.

                    Metodología:
                    Se aplicaron técnicas de análisis estadístico y comparación entre grupos para evaluar diferencias
                    significativas en la expresión de marcadores seleccionados.

                    Resultados:
                    Los resultados preliminares sugieren utilidad diagnóstica en determinados perfiles moleculares
                    y abren la puerta a nuevas líneas de investigación traslacional.
                    """,
                    2024,
                    "articulo",
                    "CNB",
                    true
            );

            guardarSiNoExiste(repo,
                    "10.1000/ia-bibliotecas-2023",
                    "Aplicaciones de la IA en bibliotecas digitales",
                    "Ruiz, A.; López, L.",
                    "Revisión sobre técnicas de inteligencia artificial aplicadas a repositorios y sistemas de información científica.",
                    """
                    Introducción:
                    El artículo revisa el uso de técnicas de inteligencia artificial en bibliotecas digitales,
                    especialmente en procesos de clasificación, recomendación y enriquecimiento de metadatos.

                    Metodología:
                    Se comparan distintos enfoques de aprendizaje automático empleados en plataformas documentales
                    y repositorios académicos.

                    Resultados:
                    Se concluye que la IA puede mejorar la recuperación de información, la organización temática
                    y la experiencia de búsqueda de los usuarios en entornos científicos.
                    """,
                    2023,
                    "articulo",
                    "URICI",
                    true
            );

            guardarSiNoExiste(repo,
                    "10.1000/digital-csic-2022",
                    "Repositorio institucional DIGITAL.CSIC: buenas prácticas",
                    "Santos, P.",
                    "Capítulo sobre preservación digital, metadatos y visibilidad científica en el repositorio institucional.",
                    """
                    Introducción:
                    Este capítulo presenta un conjunto de buenas prácticas para la gestión de repositorios institucionales,
                    con especial atención a la normalización de metadatos y la preservación digital.

                    Metodología:
                    Se describen flujos de trabajo aplicados en DIGITAL.CSIC para la ingestión, validación
                    y difusión de publicaciones científicas.

                    Resultados:
                    La experiencia muestra que la calidad de metadatos y las políticas de acceso abierto
                    incrementan la visibilidad y reutilización de la producción científica.
                    """,
                    2022,
                    "capitulo",
                    "URICI",
                    true
            );

            guardarSiNoExiste(repo,
                    "10.1000/ia-cerebro-2025",
                    "Aplicaciones de la IA en el estudio del cerebro",
                    "Santos, P.",
                    "Trabajo orientado al uso de modelos de IA para análisis de señales y apoyo a investigación biomédica.",
                    """
                    Introducción:
                    El trabajo explora el uso de modelos de inteligencia artificial para el análisis de señales cerebrales
                    y datos biomédicos procedentes de experimentación neurocientífica.

                    Metodología:
                    Se emplean modelos de clasificación y patrones de reconocimiento para identificar correlaciones
                    entre señales complejas y determinados eventos experimentales.

                    Resultados:
                    Los hallazgos sugieren que estas técnicas pueden servir como apoyo a la interpretación de datos
                    en investigación básica y aplicada en neurociencia.
                    """,
                    2025,
                    "capitulo",
                    "Cajal",
                    false
            );
        };
    }

    private void guardarSiNoExiste(ArticuloRepository repo,
                                   String doi,
                                   String titulo,
                                   String autores,
                                   String resumen,
                                   String textoCompleto,
                                   Integer anio,
                                   String tipoDocumento,
                                   String centroCSIC,
                                   Boolean accesoAbierto) {
        if (!repo.existsByDoi(doi)) {
            repo.save(new Articulo(
                    doi,
                    titulo,
                    autores,
                    resumen,
                    textoCompleto,
                    anio,
                    tipoDocumento,
                    centroCSIC,
                    accesoAbierto
            ));
        }
    }
}
