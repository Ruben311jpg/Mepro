package escoba.modelo;

import java.util.Arrays;
import java.util.Objects;

/* 
 * Autor: Guillermo Becerril Marcos y Rubén Peña Pérez
 * Asignatura: Metodología de la Programación
 * Clase que representa una baza ganada por un jugador en el juego de Escoba.
 */
public class Baza {

    private Carta[] cartas;
    private boolean escoba;

    /*
     * Constructor por defecto.
     * Inicializa la baza sin cartas y sin escoba.
     */
    public Baza() {
        cartas = new Carta[0];
        escoba = false;
    }

    /*
     * Agrega una carta a la baza.
     * @param carta La carta que se añadirá a la baza.
     */
    public void agregarCarta(Carta carta) {
        Carta[] nuevas = new Carta[cartas.length + 1];
        System.arraycopy(cartas, 0, nuevas, 0, cartas.length);
        nuevas[cartas.length] = carta;
        cartas = nuevas;
    }

    /*
     * Devuelve una copia del arreglo de cartas de la baza.
     * @return Un arreglo de cartas que contiene todas las cartas de la baza.
     */
    public Carta[] consultarCartas() {
        Carta[] copia = new Carta[cartas.length];
        System.arraycopy(cartas, 0, copia, 0, cartas.length);
        return copia;
    }

    /*
     * Devuelve el número total de cartas en la baza.
     * @return Cantidad de cartas en la baza.
     */
    public int contarCartas() {
        return cartas.length;
    }

    /*
     * Cuenta cuántas cartas de oros hay en la baza.
     * @return Número de cartas de oros.
     */
    public int contarOros() {
        int total = 0;
        for (Carta c : cartas) {
            if (c.palo() == Palo.OROS) {
                total++;
            }
        }
        return total;
    }

    /*
     * Cuenta cuántos sietes hay en la baza.
     * @return Número de cartas con puntuación 7.
     */
    public int contarSietes() {
        int total = 0;
        for (Carta c : cartas) {
            if (c.puntuacion() == 7) {
                total++;
            }
        }
        return total;
    }

    /*
     * Verifica si la baza contiene el siete de oros.
     * @return true si la baza tiene el siete de oros, false en caso contrario.
     */
    public boolean tieneSieteOros() {
        for (Carta c : cartas) {
            if (c.puntuacion() == 7 && c.palo() == Palo.OROS) {
                return true;
            }
        }
        return false;
    }

    /*
     * Marca la baza como escoba.
     */
    public void marcarEscoba() {
        escoba = true;
    }

    /*
     * Indica si la baza fue una escoba.
     * @return true si la baza fue escoba, false en caso contrario.
     */
    public boolean fueEscoba() {
        return escoba;
    }

    /* ---------- CLON PROFUNDO ---------- */

    /*
     * Realiza una copia profunda de la baza.
     * @return Una nueva instancia de Baza con las mismas cartas y estado de escoba.
     */
    public Baza clonar() {
        Baza copia = new Baza();
        copia.escoba = this.escoba;

        Carta[] cartasCopia = new Carta[this.cartas.length];
        System.arraycopy(this.cartas, 0, cartasCopia, 0, this.cartas.length);
        copia.cartas = cartasCopia;

        return copia;
    }

    /* ---------- equals & hashCode ---------- */

    /*
     * Compara si dos bazas son iguales.
     * @param obj Objeto a comparar.
     * @return true si ambos objetos son instancias de Baza con las mismas cartas y estado de escoba.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Baza))
            return false;
        Baza other = (Baza) obj;
        return escoba == other.escoba && Arrays.equals(cartas, other.cartas);
    }

    /*
     * Genera un código hash para la baza.
     * @return Código hash basado en las cartas y el estado de escoba.
     */
    @Override
    public int hashCode() {
        return Objects.hash(escoba, Arrays.hashCode(cartas));
    }

    /*
     * Devuelve una representación en cadena de la baza.
     * @return Cadena que indica la cantidad de cartas y si fue escoba.
     */
    @Override
    public String toString() {
        return "Baza [cartas=" + cartas.length + ", escoba=" + escoba + "]";
    }
}
