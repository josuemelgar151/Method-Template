package service;

public abstract class LavadoRopa {

    protected String tipoRopa;


    public final void lavar() {
        prepararRopa();
        agregarDetergente();
        lavarEnAgua();
        secar();
        guardar();
    }


    protected abstract void prepararRopa();

    protected abstract void agregarDetergente();

    protected abstract void lavarEnAgua();

    protected abstract void secar();

    protected abstract void guardar();


    public String getTipoRopa() {
        return tipoRopa;
    }

    public void setTipoRopa(String tipoRopa) {
        this.tipoRopa = tipoRopa;
    }


    @Override
    public String toString() {
        return "LavadoRopa{" +
                "tipoRopa='" + tipoRopa + '\'' +
                '}';
    }
}