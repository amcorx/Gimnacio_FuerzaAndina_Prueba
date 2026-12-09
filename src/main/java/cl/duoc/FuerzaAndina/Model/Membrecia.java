package cl.duoc.FuerzaAndina.Model;

public abstract class Membrecia {
    private int id;
    private int meses;
    private String sede;

    public static final int MESES_MINIMOS = 1;
    public static final int MESES_MAXIMOS = 12;

    protected Membrecia(String sede, int meses) {
        setSede(sede);
        setMeses(meses);
    }

    public int getId() {return id;}

    public void setId(int id) {
        if (id < 0){
            throw new IllegalArgumentException("el identificador no puede ser negativo");
        }
        this.id = id;
    }

    public int getMeses() {return meses;}

    public void setMeses(int meses) {
        if (meses < MESES_MINIMOS || meses > MESES_MAXIMOS){
            throw new IllegalArgumentException("la cantidad de meses en membresias son entre 1 y 12 meses");
        }
        this.meses = meses;
    }

    public String getSede() {return sede;}

    public void setSede(String sede) {
        if ((sede == null) || sede.isBlank()) {
            throw new IllegalArgumentException("La sede no puede estar vacia");
        }
        this.sede = sede;
    }

    public abstract String getTipo();

    public abstract double calcularCostoMembresia();

}
