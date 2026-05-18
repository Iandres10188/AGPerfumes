/*
 * Clase que representa un perfume con sus atributos principales.
 */
package AGPerfumes;

import java.util.List;

/**
 * @author Adaptado de Henry Paz
 */
public class Perfume {

    private String nombre;
    private List<String> familiaOlfativa;   // Equivalente a "genre" en películas
    private String intensidad;              // Equivalente a "rating" (EDT, EDP, Parfum…)
    private double puntuacion;             // Equivalente a "imdbRating"
    private String anio;                   // Año de lanzamiento

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<String> getFamiliaOlfativa() {
        return familiaOlfativa;
    }

    public void setFamiliaOlfativa(List<String> familiaOlfativa) {
        this.familiaOlfativa = familiaOlfativa;
    }

    public String getIntensidad() {
        return intensidad;
    }

    public void setIntensidad(String intensidad) {
        this.intensidad = intensidad;
    }

    public double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Perfume [Nombre=" + nombre
                + ", FamiliaOlfativa=" + familiaOlfativa
                + ", Intensidad=" + intensidad
                + ", Puntuacion=" + puntuacion
                + ", Año=" + anio + "]";
    }
}
