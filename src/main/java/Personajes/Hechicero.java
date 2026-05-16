package Personajes;

/**
 * Clase final que representa a un Hechicero en el juego.
 */
public final class Hechicero extends Mago implements Sanador {
    private String elemento;

    /**
     * Constructor para la clase Hechicero.
     *
     * @param nombre  El nombre del hechicero.
     * @param salud   La salud inicial del hechicero.
     * @param energia La energía inicial del hechicero.
     * @param fuerza  La fuerza inicial del hechicero.
     * @param alimentacion La alimentación inicial del hechicero.
     * @param mana    El mana inicial del hechicero.
     * @param elemento El elemento del hechicero.
     */
    public Hechicero(String nombre, int salud, int energia, int fuerza, int alimentacion, int mana, String elemento) {
        super(nombre, salud, energia, fuerza, alimentacion, mana);
        this.elemento = elemento;
    }

    /**
     * Método para que el hechicero haga un conjuro.
     */
    public void hacerConjuro() {
        System.out.println(getIdentificacion() + " ha hecho un conjuro con su elemento " + elemento + ".");
    }

    /**
     * Método para que el hechicero dé fuerza a otro humano.
     *
     * @param humano   El humano a quien se le dará fuerza.
     * @param cantidad La cantidad de fuerza a dar.
     */
    public void darFuerza(Humano humano, int cantidad) {
        humano.setFuerza(humano.getFuerza() + cantidad);
        System.out.println(getIdentificacion() + " ha dado " + cantidad + " de fuerza a " + humano.getIdentificacion() + ".");
    }

    /**
     * Método para que el hechicero dé defensa a otro guerrero.
     *
     * @param guerrero El guerrero a quien se le dará defensa.
     * @param cantidad La cantidad de defensa a dar.
     */
    public void darDefensa(Guerrero guerrero, int cantidad) {
        guerrero.setDefensa(guerrero.getDefensa() + cantidad);
        System.out.println(getIdentificacion() + " ha dado " + cantidad + " de defensa a " + guerrero.getIdentificacion() + ".");
    }

    /**
     * Método para que el hechicero cure las heridas de otro humano.
     *
     * @param humano El humano a curar.
     */
    @Override
    public void curarHeridas(Humano humano) {
        humano.setSalud(100);
        System.out.println(getIdentificacion() + " ha curado las heridas de " + humano.getIdentificacion() + ".");
    }

    /**
     * Método para que el hechicero dé energía a otro humano.
     *
     * @param humano El humano a quien se le dará energía.
     */
    @Override
    public void darEnergia(Humano humano) {
        humano.setEnergia(100);
        System.out.println(getIdentificacion() + " ha dado energía a " + humano.getIdentificacion() + ".");
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }
}
