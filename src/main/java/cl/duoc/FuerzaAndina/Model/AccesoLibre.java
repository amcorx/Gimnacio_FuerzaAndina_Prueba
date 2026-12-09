package cl.duoc.FuerzaAndina.Model;

public class AccesoLibre extends Membrecia{
    public static final String TIPO = "Acceso libre";
    public static final double COSTO_BASE_COMPLETO = 25000;
    public static final double COSTO_BASE_VILLA = 18000;
    public static final double CARGO_CASILLERO = 3000;

    private boolean horario_completo;
    private boolean horario_villa;
    private boolean casillero;

    public AccesoLibre(String sede, int meses, boolean horario_completo, boolean horario_villa, boolean casillero) {
        super(sede, meses);
        setHorario_completo(horario_completo);
        setHorario_villa(horario_villa);
        setCasillero(casillero);
    }

    public boolean isHorario_completo() {return horario_completo;}

    public void setHorario_completo(boolean horario_completo) {this.horario_completo = horario_completo;}

    public boolean isHorario_villa() {return horario_villa;}

    public void setHorario_villa(boolean horario_villa) {this.horario_villa = horario_villa;}

    public boolean isCasillero() {return casillero;}

    public void setCasillero(boolean casillero) {this.casillero = casillero;}

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoMembresia() {
        double costo = 0;
        if (!horario_completo) {
            costo = COSTO_BASE_COMPLETO * getMeses();
                if (!casillero){
                costo += CARGO_CASILLERO;
                }
        } else if (!horario_villa) {
            costo = COSTO_BASE_VILLA * getMeses();
                if (!casillero){
                    costo += CARGO_CASILLERO;
                }
        }
        return costo;
    }
}
