package cl.duoc.FuerzaAndina.Model;

public class Personalizada extends Membrecia implements Agendable {

    public static final String TIPO = "Perzonalizada";
    public static final int SESIONES_MINIMAS = 4;
    public static final int SESIONES_MAXIMAS = 20;
    public static final int COSTO_BASE = 30000;
    public static final int CARGO_POR_SESION = 9000;

    private int sesiones;
    private String objetivo;

    public Personalizada(String sede, int meses, int sesiones, String objetivo) {
        super(sede, meses);
        setSesiones(sesiones);
        setObjetivo(objetivo);
    }

    public int getSesiones() {return sesiones;}

    public void setSesiones(int sesiones) {
        if (sesiones < SESIONES_MINIMAS || sesiones > SESIONES_MAXIMAS){
            throw new IllegalArgumentException("Las cantidad desesiones es entre 4 a 20 sesiones");
        }
        this.sesiones = sesiones;
    }

    public String getObjetivo() {return objetivo;}

    public void setObjetivo(String objetivo) {
        if (objetivo == null || objetivo.isBlank()){
            throw new IllegalArgumentException("El objetivo no puede ser nulo o vacio");
        }
        this.objetivo = objetivo;
    }

    @Override
    public String getTipo() {return TIPO;}

    @Override
    public double calcularCostoMembresia() {
        double costo = COSTO_BASE * getMeses();
        if (sesiones > 4){
            costo = costo + (CARGO_POR_SESION * sesiones);
        }
        return costo;
    }

    @Override
    public int sesionesSemanales() {
        int sesionesmensuales = SESIONES_MAXIMAS - sesiones;
        return sesionesmensuales;
    }
}
