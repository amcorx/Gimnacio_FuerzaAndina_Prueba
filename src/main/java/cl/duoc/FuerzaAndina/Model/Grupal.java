package cl.duoc.FuerzaAndina.Model;

public class Grupal extends Membrecia {

    public static final String TIPO = "Grupal";
    public static final int CLASES_MINIMA = 1;
    public static final int CLASES_MAXIMA = 7;
    public static final int COSTO_BASE = 15000;
    public static final int CARGO_POR_CLASE = 4000;
    public static final int CARGO_POR_CROSSFIT = 5000;

    private int clasesPorSemana;
    private String Diciplina;

    public Grupal(String sede, int meses, String diciplina, int clasesPorSemana) {
        super(sede, meses);
        Diciplina = diciplina;
        this.clasesPorSemana = clasesPorSemana;
    }

    public int getClasesPorSemana() {return clasesPorSemana;}

    public void setClasesPorSemana(int clasesPorSemana) {
        this.clasesPorSemana = clasesPorSemana;
    }

    public String getDiciplina() {return Diciplina;}

    public void setDiciplina(String diciplina) {
        Diciplina = diciplina;
    }

    @Override
    public String getTipo() {return TIPO;}

    @Override
    public double calcularCostoMembresia() {
        return 0;
    }
}
