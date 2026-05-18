/*
 * Clase principal que configura el algoritmo genético y ejecuta la búsqueda
 * del perfume más apto según las familias olfativas preferidas.
 */
package AGPerfumes;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import org.jgap.Chromosome;
import org.jgap.Configuration;
import org.jgap.Gene;
import org.jgap.Genotype;
import org.jgap.IChromosome;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;

/**
 * @author Adaptado de Henry Paz
 */
public class TestPerfumeFitness {

    private Configuration conf;
    private PerfumeFitnessFunction fitnessFunction = null;

    public List<Perfume> perfumes = new ArrayList<>();
    public List<String> familiasDeseadas = new ArrayList<>();

    // Número máximo de generaciones que evolucionará el AG
    private static final int MAX_ALLOWED_EVOLUTIONS = 15;

    private Chromosome perfumeChromosome = null;

    /**
     * Inicializa el algoritmo genético.
     * @param familiasOlfativas Cadena con las familias olfativas separadas por espacio.
     *                          Ejemplo: "Floral Amaderado"
     */
    public void initialize(String familiasOlfativas) throws Exception {

        // Tokenizar las familias olfativas de entrada (equivalente a tipoPelicula)
        StringTokenizer st = new StringTokenizer(familiasOlfativas);
        while (st.hasMoreElements()) {
            familiasDeseadas.add(st.nextToken());
        }

        perfumes = cargarPerfumes();

        conf = new DefaultConfiguration();
        conf.setPopulationSize(10);

        fitnessFunction = new PerfumeFitnessFunction(perfumes, familiasDeseadas);
        conf.setFitnessFunction(fitnessFunction);

        // Cada cromosoma tiene UN gen (índice de perfume) → recomienda 1 perfume
        // Para recomendar más, agregar más genes (ver comentarios)
        Gene[] perfumeGenes = new Gene[1];
        perfumeGenes[0] = new IntegerGene(conf, 0, perfumes.size() - 1);
        perfumeGenes[0].setAllele(0);

        // Descomentar para recomendar 2 o 3 perfumes simultáneamente:
        // perfumeGenes[1] = new IntegerGene(conf, 0, perfumes.size() - 1);
        // perfumeGenes[1].setAllele(1);
        // perfumeGenes[2] = new IntegerGene(conf, 0, perfumes.size() - 1);
        // perfumeGenes[2].setAllele(2);

        perfumeChromosome = new Chromosome(conf, perfumeGenes);
        conf.setSampleChromosome(perfumeChromosome);
    }

    /**
     * Carga el catálogo de perfumes.
     * Equivalente a loadMovies() del original.
     * Familias olfativas usadas: Floral, Amaderado, Oriental, Cítrico, Acuático, Aromático
     */
    private List<Perfume> cargarPerfumes() {
        List<Perfume> lista = new ArrayList<>();

        // --- Perfume 1 ---
        Perfume p1 = new Perfume();
        p1.setNombre("Chanel N°5");
        p1.setPuntuacion(9.5);
        p1.setIntensidad("EDP");
        p1.setAnio("1921");
        List<String> f1 = new ArrayList<>();
        f1.add("Floral");
        f1.add("Amaderado");
        p1.setFamiliaOlfativa(f1);

        // --- Perfume 2 ---
        Perfume p2 = new Perfume();
        p2.setNombre("Dior Sauvage");
        p2.setPuntuacion(9.2);
        p2.setIntensidad("EDT");
        p2.setAnio("2015");
        List<String> f2 = new ArrayList<>();
        f2.add("Aromático");
        f2.add("Amaderado");
        p2.setFamiliaOlfativa(f2);

        // --- Perfume 3 ---
        Perfume p3 = new Perfume();
        p3.setNombre("Acqua di Gio");
        p3.setPuntuacion(8.8);
        p3.setIntensidad("EDT");
        p3.setAnio("1996");
        List<String> f3 = new ArrayList<>();
        f3.add("Acuático");
        f3.add("Cítrico");
        p3.setFamiliaOlfativa(f3);

        // --- Perfume 4 ---
        Perfume p4 = new Perfume();
        p4.setNombre("Black Opium - YSL");
        p4.setPuntuacion(8.5);
        p4.setIntensidad("EDP");
        p4.setAnio("2014");
        List<String> f4 = new ArrayList<>();
        f4.add("Oriental");
        f4.add("Floral");
        p4.setFamiliaOlfativa(f4);

        // --- Perfume 5 ---
        Perfume p5 = new Perfume();
        p5.setNombre("Light Blue - Dolce & Gabbana");
        p5.setPuntuacion(8.0);
        p5.setIntensidad("EDT");
        p5.setAnio("2001");
        List<String> f5 = new ArrayList<>();
        f5.add("Cítrico");
        f5.add("Acuático");
        f5.add("Floral");
        p5.setFamiliaOlfativa(f5);

        // --- Perfume 6 ---
        Perfume p6 = new Perfume();
        p6.setNombre("Santal 33 - Le Labo");
        p6.setPuntuacion(9.0);
        p6.setIntensidad("EDP");
        p6.setAnio("2011");
        List<String> f6 = new ArrayList<>();
        f6.add("Amaderado");
        f6.add("Aromático");
        p6.setFamiliaOlfativa(f6);

        // --- Perfume 7 ---
        Perfume p7 = new Perfume();
        p7.setNombre("Miss Dior");
        p7.setPuntuacion(8.7);
        p7.setIntensidad("EDP");
        p7.setAnio("1947");
        List<String> f7 = new ArrayList<>();
        f7.add("Floral");
        p7.setFamiliaOlfativa(f7);

        // --- Perfume 8 ---
        Perfume p8 = new Perfume();
        p8.setNombre("Bleu de Chanel");
        p8.setPuntuacion(9.1);
        p8.setIntensidad("EDP");
        p8.setAnio("2010");
        List<String> f8 = new ArrayList<>();
        f8.add("Amaderado");
        f8.add("Aromático");
        f8.add("Cítrico");
        p8.setFamiliaOlfativa(f8);

        // --- Perfume 9 ---
        Perfume p9 = new Perfume();
        p9.setNombre("Flowerbomb - Viktor & Rolf");
        p9.setPuntuacion(8.3);
        p9.setIntensidad("EDP");
        p9.setAnio("2005");
        List<String> f9 = new ArrayList<>();
        f9.add("Floral");
        f9.add("Oriental");
        p9.setFamiliaOlfativa(f9);

        // --- Perfume 10 ---
        Perfume p10 = new Perfume();
        p10.setNombre("Bvlgari Aqva");
        p10.setPuntuacion(7.8);
        p10.setIntensidad("EDT");
        p10.setAnio("2005");
        List<String> f10 = new ArrayList<>();
        f10.add("Acuático");
        f10.add("Aromático");
        p10.setFamiliaOlfativa(f10);

        // --- Perfume 11 ---
        Perfume p11 = new Perfume();
        p11.setNombre("Aventus - Creed");
        p11.setPuntuacion(9.8);
        p11.setIntensidad("EDP");
        p11.setAnio("2010");
        List<String> f11 = new ArrayList<>();
        f11.add("Amaderado");
        f11.add("Aromático");
        f11.add("Cítrico");
        p11.setFamiliaOlfativa(f11);

        // --- Perfume 12 ---
        Perfume p12 = new Perfume();
        p12.setNombre("J'adore - Dior");
        p12.setPuntuacion(8.6);
        p12.setIntensidad("EDP");
        p12.setAnio("1999");
        List<String> f12 = new ArrayList<>();
        f12.add("Floral");
        f12.add("Amaderado");
        p12.setFamiliaOlfativa(f12);

        // --- Perfume 13 ---
        Perfume p13 = new Perfume();
        p13.setNombre("Opium - YSL");
        p13.setPuntuacion(8.4);
        p13.setIntensidad("EDP");
        p13.setAnio("1977");
        List<String> f13 = new ArrayList<>();
        f13.add("Oriental");
        f13.add("Amaderado");
        p13.setFamiliaOlfativa(f13);

        // --- Perfume 14 ---
        Perfume p14 = new Perfume();
        p14.setNombre("CK One - Calvin Klein");
        p14.setPuntuacion(7.5);
        p14.setIntensidad("EDT");
        p14.setAnio("1994");
        List<String> f14 = new ArrayList<>();
        f14.add("Cítrico");
        f14.add("Aromático");
        p14.setFamiliaOlfativa(f14);

        // --- Perfume 15 ---
        Perfume p15 = new Perfume();
        p15.setNombre("Eternity - Calvin Klein");
        p15.setPuntuacion(7.2);
        p15.setIntensidad("EDT");
        p15.setAnio("1988");
        List<String> f15 = new ArrayList<>();
        f15.add("Floral");
        f15.add("Acuático");
        p15.setFamiliaOlfativa(f15);

        lista.add(p1);   // Chanel N°5
        lista.add(p2);   // Dior Sauvage
        lista.add(p3);   // Acqua di Gio
        lista.add(p4);   // Black Opium
        lista.add(p5);   // Light Blue
        lista.add(p6);   // Santal 33
        lista.add(p7);   // Miss Dior
        lista.add(p8);   // Bleu de Chanel
        lista.add(p9);   // Flowerbomb
        lista.add(p10);  // Bvlgari Aqva
        lista.add(p11);  // Aventus
        lista.add(p12);  // J'adore
        lista.add(p13);  // Opium
        lista.add(p14);  // CK One
        lista.add(p15);  // Eternity

        return lista;
    }

    /**
     * Ejecuta el algoritmo genético y selecciona el perfume más apto.
     * Equivalente a testSelectFittestMovies() del original.
     */
    public void testSeleccionarMejorPerfume() throws Exception {

        Genotype population = Genotype.randomInitialGenotype(conf);
        IChromosome mejorSolucion = perfumeChromosome;

        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve(10);
            IChromosome candidato = population.getFittestChromosome();

            if (candidato.getFitnessValue() > mejorSolucion.getFitnessValue()) {
                mejorSolucion = candidato;
            }
        }

        imprimirSolucion(mejorSolucion, perfumes);
    }

    /**
     * Imprime la solución final por consola.
     * Equivalente a printSolution() del original.
     */
    public void imprimirSolucion(IChromosome solucion, List<Perfume> perfumes) {
        System.out.println("==========================================================");
        System.out.println("PERFUME RECOMENDADO POR EL ALGORITMO GENÉTICO");
        System.out.println("Valor del Fitness: " + solucion.getFitnessValue());
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < solucion.size(); i++) {
            int index = (Integer) solucion.getGene(i).getAllele();
            Perfume perfume = perfumes.get(index);
            System.out.println(perfume.toString());
        }

        System.out.println("==========================================================");
    }
}
