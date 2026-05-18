/*
 * Función de aptitud (fitness) para el recomendador de perfumes.
 * Evalúa cada cromosoma según la familia olfativa preferida y la puntuación del perfume.
 */
package AGPerfumes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jgap.FitnessFunction;
import org.jgap.IChromosome;
import org.jgap.impl.IntegerGene;

/**
 * @author Adaptado de Henry Paz
 */
public class PerfumeFitnessFunction extends FitnessFunction {

    // Equivalentes a "movies" y "genres" del original
    private List<Perfume> perfumes = new ArrayList<>();
    private List<String> familiasDeseadas = new ArrayList<>();

    public PerfumeFitnessFunction(List<Perfume> perfumes, List<String> familiasDeseadas) {
        this.perfumes = perfumes;
        this.familiasDeseadas = familiasDeseadas;
    }

    /**
     * Evalúa un cromosoma.
     * Un cromosoma contiene índices que apuntan a perfumes dentro de la lista.
     * El puntaje combina:
     *   - La puntuación base del perfume (equivalente a imdbRating)
     *   - Cuántas familias olfativas coinciden con las preferidas por el usuario
     * Si hay duplicados o ninguna familia coincide → solución inválida (×0)
     */
    @Override
    protected double evaluate(IChromosome chromosome) {
        double score = 0;
        List<Integer> vistos = new ArrayList<>();   // Para detectar duplicados
        int solucionValida = 1;                     // Equivalente a "badSolution"

        for (int i = 0; i < chromosome.size(); i++) {
            int index = (Integer) chromosome.getGene(i).getAllele();

            // Penalizar si el mismo perfume aparece más de una vez
            if (vistos.contains(index)) {
                solucionValida = 0;
            } else {
                vistos.add(index);
            }

            Perfume perfume = perfumes.get(index);

            // Calcular cuántas familias olfativas coinciden
            double familiaScore = getFamiliaScore(perfume);

            // Si no coincide con ninguna familia deseada → solución inválida
            if (familiaScore == 0) {
                solucionValida = 0;
            }

            // El puntaje total suma la puntuación del perfume y el match de familias
            score = (score + perfume.getPuntuacion()) + familiaScore;
        }

        return score * solucionValida;
    }

    /**
     * Cuenta cuántas de las familias olfativas preferidas tiene el perfume.
     * Equivalente a getGenreScore() del original.
     */
    private double getFamiliaScore(Perfume perfume) {
        double familiaScore = 0;
        Iterator<String> it = familiasDeseadas.iterator();

        while (it.hasNext()) {
            String familia = it.next();
            if (perfume.getFamiliaOlfativa().contains(familia)) {
                familiaScore++;
            }
        }

        return familiaScore;
    }
}
