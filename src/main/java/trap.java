public class trap {
    private String nombreLibro;
    private int diasRetraso;

    public void Prestamo (String nombreLibro, int diasRetraso) {
        this.nombreLibro = nombreLibro;
        this.diasRetraso = diasRetraso;
    }

    public String getNombreLibro () {
        return nombreLibro;
    }


    public void setNombreLibro (String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }

    public int getDiasRetraso () {
        return diasRetraso;
    }

    public void setDiasRetraso (int diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    public double calcularMulta() {
        return this.diasRetraso * 3_000.0;
    }
}
