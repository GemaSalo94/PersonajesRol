package Personajes;

/**
 * Clase abstracta que representa a un Mago en el juego.
 */
public abstract class Mago extends Humano {
    protected int mana;

    /**
     * Constructor para la clase Mago.
     *
     * @param nombre  El nombre del mago.
     * @param salud   La salud inicial del mago.
     * @param energia La energía inicial del mago.
     * @param fuerza  La fuerza inicial del mago.
     * @param alimentacion La alimentación inicial del mago.
     * @param mana    El mana inicial del mago.
     */
    public Mago(String nombre, int salud, int energia, int fuerza, int alimentacion, int mana) {
        super(nombre, salud, energia, fuerza, alimentacion);
        this.mana = mana;
    }

    /**
     * Método para que el mago ataque.
     */
    @Override
    public void atacar() {
        System.out.println(getIdentificacion() + " ha atacado con fuerza " + fuerza + " y mana " + mana + ".");
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
}
