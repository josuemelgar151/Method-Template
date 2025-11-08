package service;

public class LavadoRopaBlanca extends LavadoRopa {

    @Override
    protected void prepararRopa() {
        System.out.println("Separando la ropa blanca");
    }

    @Override
    protected void agregarDetergente() {
        System.out.println("Agregando detergente especial para ropa blanca");
    }

    @Override
    protected void lavarEnAgua() {
        System.out.println("Lavando con agua caliente");
    }

    @Override
    protected void secar() {
        System.out.println("Secando en secadora");
    }

    @Override
    protected void guardar() {
        System.out.println("Guardando ropa blanca limpia");
    }

    @Override
    public String toString() {
        return "LavadoRopaBlanca{" +
                "tipoRopa='" + tipoRopa + '\'' +
                '}';
    }
}