package Personajes;

/**
 * Clase abstracta que representa a un Guerrero en el juego.
 */
public abstract class Guerrero extends Humano {
    protected int defensa;

    /**
     * Constructor para la clase Guerrero.
     *
     * @param nombre  El nombre del guerrero.
     * @param salud   La salud inicial del guerrero.
     * @param energia La energía inicial del guerrero.
     * @param fuerza  La fuerza inicial del guerrero.
     * @param alimentacion La alimentación inicial del guerrero.
     * @param defensa La defensa inicial del guerrero.
     */
    public Guerrero(String nombre, int salud, int energia, int fuerza, int alimentacion, int defensa) {
        super(nombre, salud, energia, fuerza, alimentacion);
        this.defensa = defensa;
    }

    /**
     * Método para que el guerrero bloquee un ataque.
     */
    public void bloquear() {
        System.out.println(getIdentificacion() + " ha bloqueado un ataque.");
    }

    /**
     * Método para que el guerrero aumente su fuerza.
     *
     * @param cantidad La cantidad en que se aumentará la fuerza.
     */
    public void aumentaFuerza(int cantidad) {
        this.fuerza += cantidad;
        System.out.println(getIdentificacion() + " ha aumentado su fuerza en " + cantidad + ".");
    }

    /**
     * Método para que el guerrero aumente su defensa.
     *
     * @param cantidad La cantidad en que se aumentará la defensa.
     */
    public void aumentaDefensa(int cantidad) {
        this.defensa += cantidad;
        System.out.println(getIdentificacion() + " ha aumentado su defensa en " + cantidad + ".");
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }
}
