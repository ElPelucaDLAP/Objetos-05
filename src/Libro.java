public class Libro extends Publicacion {
    private int numeroDeHojas;
    public Libro (String titulo,String autor, int numeroDeHojas){
        super(titulo,autor);
        this.numeroDeHojas=numeroDeHojas;
    }

    public int getNumeroDeHojas() {
        return numeroDeHojas;
    }

    public void setNumeroDeHojas(int numeroDeHojas) {
        this.numeroDeHojas = numeroDeHojas;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "numeroDeHojas=" + numeroDeHojas +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                '}';
    }
}
