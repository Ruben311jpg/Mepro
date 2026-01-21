package escoba.modelo;

/* 
 * Autor: Guillermo Becerril Marcos y Rubén Peña Pérez
 * Asignatura: Metodología de la Programación
 * Clase que representa a un jugador en el juego de Escoba.
 */
public class Jugador {

    private final String nombre;
    private Carta[] mano;
    private Baza[] bazas;

    /*
     * Constructor del jugador.
     * @param nombre Nombre del jugador.
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new Carta[0];
        this.bazas = new Baza[0];
    }

    /*
     * Devuelve el nombre del jugador.
     * @return Nombre del jugador.
     */
    public String consultarNombre() {
        return nombre;
    }

    /* ---------- MANO ---------- */

    /*
     * Comprueba si el jugador no tiene cartas en la mano.
     * @return true si la mano está vacía, false en caso contrario.
     */
    public boolean estaSinCartas() {
        return mano.length == 0;
    }

    /*
     * Devuelve una copia de las cartas que tiene el jugador en la mano.
     * @return Arreglo de cartas de la mano.
     */
    public Carta[] consultarMano() {
        Carta[] copia = new Carta[mano.length];
        System.arraycopy(mano, 0, copia, 0, mano.length);
        return copia;
    }

    /*
     * Añade una carta a la mano del jugador.
     * @param carta Carta que se añadirá a la mano.
     */
    public void recibirCarta(Carta carta) {
        Carta[] nuevaMano = new Carta[mano.length + 1];
        System.arraycopy(mano, 0, nuevaMano, 0, mano.length);
        nuevaMano[mano.length] = carta;
        mano = nuevaMano;
    }

    /*
     * Juega una carta de la mano del jugador eliminándola de la misma.
     * @param carta Carta que se desea jugar.
     */
    public void jugarCarta(Carta carta) {
        int posicion = -1;
        for (int i = 0; i < mano.length && posicion == -1; i++) {
            if (mano[i].equals(carta)) {
                posicion = i;
            }
        }

        if (posicion != -1) {
            Carta[] nuevaMano = new Carta[mano.length - 1];
            System.arraycopy(mano, 0, nuevaMano, 0, posicion);
            System.arraycopy(mano, posicion + 1, nuevaMano, posicion, mano.length - posicion - 1);
            mano = nuevaMano;
        }
    }

    /* ---------- BAZAS ---------- */

    /*
     * Agrega una baza ganada por el jugador.
     * @param baza Baza que se añadirá al historial de bazas.
     */
    public void agregarBaza(Baza baza) {
        Baza[] nuevasBazas = new Baza[bazas.length + 1];
        System.arraycopy(bazas, 0, nuevasBazas, 0, bazas.length);
        nuevasBazas[bazas.length] = baza;
        bazas = nuevasBazas;
    }

    /*
     * Devuelve una copia profunda de las bazas del jugador.
     * @return Arreglo de bazas con copias de cada una.
     */
    public Baza[] consultarBazas() {
        Baza[] copia = new Baza[bazas.length];
        for (int i = 0; i < bazas.length; i++) {
            copia[i] = bazas[i].clonar(); // CLON PROFUNDO
        }
        return copia;
    }

    /* ---------- CONTADORES (SOLO BAZAS) ---------- */

    /*
     * Cuenta cuántas escobas ha logrado el jugador.
     * @return Número total de escobas.
     */
    public int consultarEscobas() {
        int total = 0;
        for (Baza b : bazas) {
            if (b.fueEscoba()) {
                total++;
            }
        }
        return total;
    }

    /*
     * Cuenta el total de cartas ganadas por el jugador en todas las bazas.
     * @return Número total de cartas.
     */
    public int contarCartas() {
        int total = 0;
        for (Baza b : bazas) {
            total += b.contarCartas();
        }
        return total;
    }

    /*
     * Cuenta cuántas cartas de oros tiene el jugador en sus bazas.
     * @return Número total de cartas de oros.
     */
    public int contarOros() {
        int total = 0;
        for (Baza b : bazas) {
            total += b.contarOros();
        }
        return total;
    }

    /*
     * Cuenta cuántos sietes tiene el jugador en sus bazas.
     * @return Número total de sietes.
     */
    public int contarSietes() {
        int total = 0;
        for (Baza b : bazas) {
            total += b.contarSietes();
        }
        return total;
    }

    /*
     * Comprueba si el jugador tiene el siete de oros entre sus bazas.
     * @return true si posee el siete de oros, false en caso contrario.
     */
    public boolean tieneSieteOros() {
        for (Baza b : bazas) {
            if (b.tieneSieteOros()) {
                return true;
            }
        }
        return false;
    }
}
