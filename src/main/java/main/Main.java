package main;

import Personajes.*;

public class Main {

    public static void main(String[] args) {
        Humano[] personajes = new Humano[8];
        personajes[0] = new Caballero("Arturo", 100, 100, 100, 100, 100, "Rocinante");
        personajes[1] = new Berserker("Conan", 100, 100, 100, 100, 100, 5);
        personajes[2] = new Hechicero("Merlín", 100, 100, 100, 100, 100, "Fuego");
        personajes[3] = new Clerigo("Tuck", 100, 100, 100, 100, 100, 100);
        personajes[4] = new Caballero("Lancelot", 100, 100, 100, 100, 100, "Babieca");
        personajes[5] = new Hechicero( "Gandalf", 100, 100, 100, 100, 100,  "Agua");
        personajes[6] = new Berserker( "Ragnar", 100, 100, 100, 100, 100, 3);
        personajes[7] = new Clerigo("Francis", 100, 100, 100, 100, 100, 70);

        System.out.println("--- Ejecución del método atacar() ---");
        for (Humano personaje : personajes) {
            personaje.atacar();
        }

        System.out.println("--- Ejecución del método curarHeridas() ---");

        for (Humano personaje : personajes) {
            if (personaje instanceof Sanador) {
                ((Sanador) personaje).curarHeridas(personajes[0]);
            }
        }
    }
}
