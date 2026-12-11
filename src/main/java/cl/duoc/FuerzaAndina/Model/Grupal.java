package cl.duoc.FuerzaAndina.Model;

public class Grupal extends Membrecia implements Agendable {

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

    public int getClasesPorSemana() {
        return clasesPorSemana;
    }

    public void setClasesPorSemana(int clasesPorSemana) {
        if (clasesPorSemana < CLASES_MINIMA || clasesPorSemana > CLASES_MAXIMA) {
            throw new IllegalArgumentException("La cantidad de clases debe ser entre 1 y 7");
        }
        this.clasesPorSemana = clasesPorSemana;
    }

    public String getDiciplina() {
        return Diciplina;
    }

    public void setDiciplina(String diciplina) {
        if (diciplina == null || diciplina.isBlank()) {
            throw new IllegalArgumentException("La diciplina no puede estar en blanco");
        }
        Diciplina = diciplina;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoMembresia() {
        double costo = COSTO_BASE;
        if (clasesPorSemana > 1) {
            costo = costo + (COSTO_BASE * clasesPorSemana);
            if (Diciplina == "Crossfit" || Diciplina == "crossfit" || Diciplina == "CROSSFIT") {
                costo += CARGO_POR_CROSSFIT;
            }
        }
        return 0;
    }

    @Override
    public int sesionesSemanales() {
        int sesionesSemanales = CLASES_MAXIMA - clasesPorSemana;
        return sesionesSemanales;
    }
}