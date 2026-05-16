package Personajes;

/**
 * Interfaz que define las acciones que pueden realizar los sanadores.
 */
public interface Sanador {
    /**
     * Método para curar las heridas de otro humano.
     *
     * @param humano El humano a curar.
     */
    void curarHeridas(Humano humano);

    /**
     * Método para dar energía a otro humano.
     *
     * @param humano El humano a quien se le dará energía.
     */
    void darEnergia(Humano humano);
}
