package Personajes;

/**
 * Clase final que representa a un Berserker en el juego.
 */
public final class Berserker extends Guerrero {
    private int furia;

    /**
     * Constructor para la clase Berserker.
     *
     * @param nombre  El nombre del berserker.
     * @param salud   La salud inicial del berserker.
     * @param energia La energía inicial del berserker.
     * @param fuerza  La fuerza inicial del berserker.
     * @param alimentacion La alimentación inicial del berserker.
     * @param defensa La defensa inicial del berserker.
     * @param furia   La furia del berserker.
     */
    public Berserker(String nombre, int salud, int energia, int fuerza, int alimentacion, int defensa, int furia) {
        super(nombre, salud, energia, fuerza, alimentacion, defensa);
        this.furia = furia;
    }

    /**
     * Método para que el berserker ataque.
     */
    @Override
    public void atacar() {
        System.out.println(getIdentificacion() + " ha atacado con fuerza " + fuerza + " y furia " + furia + ".");
    }

    public int getFuria() {
        return furia;
    }

    public void setFuria(int furia) {
        this.furia = furia;
    }
}
