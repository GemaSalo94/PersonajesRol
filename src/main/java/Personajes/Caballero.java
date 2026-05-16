package Personajes;

/**
 * Clase final que representa a un Caballero en el juego.
 */
public final class Caballero extends Guerrero implements Sanador {
    private String montura;

    /**
     * Constructor para la clase Caballero.
     *
     * @param nombre  El nombre del caballero.
     * @param salud   La salud inicial del caballero.
     * @param energia La energía inicial del caballero.
     * @param fuerza  La fuerza inicial del caballero.
     * @param alimentacion La alimentación inicial del caballero.
     * @param defensa La defensa inicial del caballero.
     * @param montura La montura del caballero.
     */
    public Caballero(String nombre, int salud, int energia, int fuerza, int alimentacion, int defensa, String montura) {
        super(nombre, salud, energia, fuerza, alimentacion, defensa);
        this.montura = montura;
    }

    /**
     * Método para que el caballero ataque.
     */
    @Override
    public void atacar() {
        System.out.println(getIdentificacion() + " ha atacado con fuerza " + fuerza + " y montura " + montura + ".");
    }

    /**
     * Método para que el caballero cure las heridas de otro humano.
     *
     * @param humano El humano a curar.
     */
    @Override
    public void curarHeridas(Humano humano) {
        humano.setSalud(100);
        System.out.println(getIdentificacion() + " ha curado las heridas de " + humano.getIdentificacion() + ".");
    }

    /**
     * Método para que el caballero dé energía a otro humano.
     *
     * @param humano El humano a quien se le dará energía.
     */
    @Override
    public void darEnergia(Humano humano) {
        humano.setEnergia(100);
        System.out.println(getIdentificacion() + " ha dado energía a " + humano.getIdentificacion() + ".");
    }

    public String getMontura() {
        return montura;
    }

    public void setMontura(String montura) {
        this.montura = montura;
    }
}
