/*
 * Punto de entrada del agente recomendador de perfumes.
 * Cambia la cadena en initialize() para buscar por familia olfativa.
 *
 * Familias disponibles:
 *   Floral | Amaderado | Oriental | Cítrico | Acuático | Aromático
 *
 * Puedes combinar varias separadas por espacio, por ejemplo:
 *   "Floral Amaderado"  →  busca perfumes que sean Florales Y/O Amaderados
 */
package AGPerfumes;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Adaptado de Henry Paz
 */
public class EjemploAGPerfumes {

    public static void main(String[] args) {
        try {
            TestPerfumeFitness test = new TestPerfumeFitness();

            // Cambia "Amaderado" por cualquier familia olfativa del catálogo
            // o combínalas: "Floral Amaderado", "Cítrico Acuático", etc.
            test.initialize("Amaderado");

            test.testSeleccionarMejorPerfume();

        } catch (Exception ex) {
            Logger.getLogger(EjemploAGPerfumes.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
