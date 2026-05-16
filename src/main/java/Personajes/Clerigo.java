package Personajes;

/**
 * Clase final que representa a un Clérigo en el juego.
 */
public final class Clerigo extends Mago implements Sanador {
    private int fe;

    /**
     * Constructor para la clase Clérigo.
     *
     * @param nombre  El nombre del clérigo.
     * @param salud   La salud inicial del clérigo.
     * @param energia La energía inicial del clérigo.
     * @param fuerza  La fuerza inicial del clérigo.
     * @param alimentacion La alimentación inicial del clérigo.
     * @param mana    El mana inicial del clérigo.
     * @param fe      La fe del clérigo.
     */
    public Clerigo(String nombre, int salud, int energia, int fuerza, int alimentacion, int mana, int fe) {
        super(nombre, salud, energia, fuerza, alimentacion, mana);
        this.fe = fe;
    }

    /**
     * Método para que el clérigo haga un conjuro.
     */
    public void hacerConjuro() {
        System.out.println(getIdentificacion() + " ha hecho un conjuro con su fe " + fe + ".");
    }

    /**
     * Método para que el clérigo cure las heridas de otro humano.
     *
     * @param humano El humano a curar.
     */
    @Override
    public void curarHeridas(Humano humano) {
        humano.setSalud(100);
        System.out.println(getIdentificacion() + " ha curado las heridas de " + humano.getIdentificacion() + ".");
    }

    /**
     * Método para que el clérigo dé energía a otro humano.
     *
     * @param humano El humano a quien se le dará energía.
     */
    @Override
    public void darEnergia(Humano humano) {
        humano.setEnergia(100);
        System.out.println(getIdentificacion() + " ha dado energía a " + humano.getIdentificacion() + ".");
    }

    public int getFe() {
        return fe;
    }

    public void setFe(int fe) {
        this.fe = fe;
    }
}
