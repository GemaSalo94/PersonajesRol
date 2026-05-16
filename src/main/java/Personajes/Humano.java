package Personajes;

/**
 * Clase abstracta que representa a un Humano en el juego.
 */
public abstract class Humano {
    private static int contadorId = 1;
    protected int id;
    protected String nombre;
    protected int salud;
    protected int energia;
    protected int fuerza;
    protected int alimentacion;

    /**
     * Constructor para la clase Humano.
     *
     * @param nombre El nombre del humano.
     * @param salud  La salud inicial del humano.
     * @param energia La energía inicial del humano.
     * @param fuerza  La fuerza inicial del humano.
     * @param alimentacion La alimentación inicial del humano.
     */
    public Humano(String nombre, int salud, int energia, int fuerza, int alimentacion) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.salud = salud;
        this.energia = energia;
        this.fuerza = fuerza;
        this.alimentacion = alimentacion;
    }

    /**
     * Método para que el humano coma y recupere la alimentación.
     */
    public void comer() {
        this.alimentacion = 100;
        System.out.println(getIdentificacion() + " ha comido y recuperado la alimentación.");
    }

    /**
     * Método para que el humano duerma y recupere la energía.
     */
    public void dormir() {
        this.energia = 100;
        System.out.println(getIdentificacion() + " ha dormido y recuperado la energía.");
    }

    /**
     * Método abstracto para que el humano ataque.
     */
    public abstract void atacar();

    /**
     * Método para que el humano se cure y recupere la salud.
     */
    public void curar() {
        this.salud = 100;
        System.out.println(getIdentificacion() + " se ha curado y recuperado la salud.");
    }

    /**
     * Método para obtener la identificación del humano.
     *
     * @return La identificación del humano.
     */
    public String getIdentificacion() {
        return this.getClass().getSimpleName() + " Id:" + this.id + " nombre:" + this.nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSalud() {
        return salud;
    }

    public void setSalud(int salud) {
        this.salud = salud;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getAlimentacion() {
        return alimentacion;
    }

    public void setAlimentacion(int alimentacion) {
        this.alimentacion = alimentacion;
    }
}
