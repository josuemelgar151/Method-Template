package service;

public class LavadoRopaDelicada extends LavadoRopa {

    @Override
    protected void prepararRopa() {
        System.out.println("Seleccionando prendas delicadas");
    }

    @Override
    protected void agregarDetergente() {
        System.out.println("Usando jabón neutro");
    }

    @Override
    protected void lavarEnAgua() {
        System.out.println("Lavando a mano suavemente");
    }

    @Override
    protected void secar() {
        System.out.println("Secando a la sombra");
    }

    @Override
    protected void guardar() {
        System.out.println("Guardando prendas delicadas limpias");
    }

    @Override
    public String toString() {
        return "LavadoRopaDelicada{" +
                "tipoRopa='" + tipoRopa + '\'' +
                '}';
    }
}