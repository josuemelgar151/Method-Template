package service;

public class LavadoRopaColor extends LavadoRopa {

    @Override
    protected void prepararRopa() {
        System.out.println("Separando ropa de color");
    }

    @Override
    protected void agregarDetergente() {
        System.out.println("Usando detergente para colores");
    }

    @Override
    protected void lavarEnAgua() {
        System.out.println("Lavando con agua fría para evitar desteñido");
    }

    @Override
    protected void secar() {
        System.out.println("Secando al aire libre");
    }

    @Override
    protected void guardar() {
        System.out.println("Guardando ropa de color limpia");
    }

    @Override
    public String toString() {
        return "LavadoRopaColor{" +
                "tipoRopa='" + tipoRopa + '\'' +
                '}';
    }
}