package escoba.control;

import escoba.modelo.Baraja;
import escoba.modelo.Baza;
import escoba.modelo.Carta;
import escoba.modelo.Jugador;
import escoba.modelo.Mesa;
import escoba.modelo.Partida;
import escoba.vista.VistaConsola;

/*
 * Clase que actúa como controlador del juego de la Escoba.
 * Se encarga de coordinar la lógica de la partida, la interacción
 * entre el modelo y la vista, y el flujo del juego.
 *
 * Autores: Guillermo Becerril Marcos, Rubén Peña Pérez
 * Asignatura: Metodología de la Programación
 */
public class Controlador {

    private Partida partida;
    private VistaConsola vista;
    private Jugador ultimoJugadorConBaza;

    private static final int CARTAS_POR_JUGADOR = 3;
    private static final int CARTAS_INICIALES_MESA = 4;

    /*
     * Constructor del controlador.
     * Inicializa la partida y la vista asociada.
     *
     * @param partida partida que se va a controlar
     * @param vista vista encargada de la interacción con el usuario
     */
    public Controlador(Partida partida, VistaConsola vista) {
        this.partida = partida;
        this.vista = vista;
        this.ultimoJugadorConBaza = null;
    }

    /*
     * Ejecuta el desarrollo completo de la partida.
     * Controla el reparto de cartas, los turnos de los jugadores
     * y la finalización del juego mostrando el resultado final.
     */
    public void ejecutarPartida() {
        Baraja baraja = partida.obtenerBaraja();
        baraja.barajar();

        repartirCartasIniciales();

        int ronda = 0;
        Jugador[] jugadores = partida.obtenerJugadores();
        Mesa mesa = partida.obtenerMesa();

        while (!baraja.estaVacia() || hayCartasEnMano(jugadores)) {

            if (!hayCartasEnMano(jugadores)) {
                repartirCartas();
                ronda++;
            }

            for (Jugador jugador : jugadores) {
                if (!jugador.estaSinCartas()) {

                    vista.mostrarEstado(mesa, jugador, baraja, ronda);

                    Carta cartaJugada = vista.pedirCarta(jugador);
                    Carta[] cartasMesa = vista.pedirCartasMesa(mesa, cartaJugada);

                    procesarJugada(jugador, cartaJugada, cartasMesa);

                    if (cartasMesa.length > 0) {
                        ultimoJugadorConBaza = jugador;

                        if (mesa.estaVacia()) {
                            vista.anunciarEscoba(jugador.consultarNombre());
                        }
                    }
                }
            }
        }

        darCartasRestantes();
        vista.mostrarResultadoFinal(partida);
    }

    /*
     * Reparte las cartas iniciales de la partida.
     * Coloca las cartas iniciales en la mesa y reparte
     * las primeras cartas a los jugadores.
     */
    private void repartirCartasIniciales() {
        Baraja baraja = partida.obtenerBaraja();
        Mesa mesa = partida.obtenerMesa();

        for (int i = 0; i < CARTAS_INICIALES_MESA; i++) {
            mesa.ponerCarta(baraja.extraerCarta());
        }

        comprobarEscobaEnRepartoInicial();
        repartirCartas();
    }

    /*
     * Comprueba si las cartas iniciales de la mesa suman 15 puntos.
     * En ese caso, las cartas se asignan al primer jugador sin contar como escoba.
     */
    private void comprobarEscobaEnRepartoInicial() {
    	partida.cambiarTurno();
        Mesa mesa = partida.obtenerMesa();
        Carta[] cartas = mesa.consultarCartasEnMesa();

        int suma = 0;
        for (Carta c : cartas) {
            suma += c.puntuacion();
        }

        if (suma == Mesa.SUMA_PUNTOS_A_ALCANZAR) {
            Jugador jugador1 = partida.obtenerJugadorActual();

            Baza baza = new Baza();

            for (Carta c : cartas) {
                baza.agregarCarta(c);
                mesa.quitarCarta(c);
            }

            jugador1.agregarBaza(baza);
        }
    }


    /*
     * Reparte cartas a todos los jugadores.
     * Cada jugador recibe el número de cartas indicado
     * por la constante CARTAS_POR_JUGADOR.
     */
    private void repartirCartas() {
        Baraja baraja = partida.obtenerBaraja();
        Jugador[] jugadores = partida.obtenerJugadores();

        for (int i = 0; i < CARTAS_POR_JUGADOR; i++) {
            for (Jugador jugador : jugadores) {
                jugador.recibirCarta(baraja.extraerCarta());
            }
        }
    }

    /*
     * Procesa la jugada de un jugador.
     * Retira la carta jugada de la mano, comprueba si se realiza
     * una baza válida y gestiona la escoba si corresponde.
     *
     * @param jugador jugador que realiza la jugada
     * @param cartaJugada carta jugada por el jugador
     * @param cartasMesa cartas retiradas de la mesa
     */
    private void procesarJugada(Jugador jugador, Carta cartaJugada, Carta[] cartasMesa) {
        Mesa mesa = partida.obtenerMesa();
        jugador.jugarCarta(cartaJugada);

        if (cartasMesa.length > 0) {
            Baza baza = new Baza();
            baza.agregarCarta(cartaJugada);

            for (Carta c : cartasMesa) {
                mesa.quitarCarta(c);
                baza.agregarCarta(c);
            }

            if (mesa.estaVacia()) {
                baza.marcarEscoba();
            }

            jugador.agregarBaza(baza);

        } else {
            mesa.ponerCarta(cartaJugada);
        }
    }

    /*
     * Asigna las cartas restantes de la mesa al último jugador
     * que realizó una baza al finalizar la partida.
     */
    private void darCartasRestantes() {
        if (ultimoJugadorConBaza == null) {
            return;
        }

        Mesa mesa = partida.obtenerMesa();
        Carta[] cartas = mesa.consultarCartasEnMesa();

        if (cartas.length > 0) {
            Baza baza = new Baza();
            for (Carta c : cartas) {
                baza.agregarCarta(c);
                mesa.quitarCarta(c);
            }
            ultimoJugadorConBaza.agregarBaza(baza);
        }
    }

    /*
     * Comprueba si alguno de los jugadores todavía tiene cartas en la mano.
     *
     * @param jugadores conjunto de jugadores de la partida
     * @return true si al menos un jugador tiene cartas, false en caso contrario
     */
    private boolean hayCartasEnMano(Jugador[] jugadores) {
        for (Jugador jugador : jugadores) {
            if (!jugador.estaSinCartas()) {
                return true;
            }
        }
        return false;
    }
}
