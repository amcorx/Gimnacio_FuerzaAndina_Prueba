package cl.duoc.FuerzaAndina.Model;

public class Socio {
    private String rut;
    private String nombreCompleto;
    private String correoElectronico;
    private int membrecias;

    public Socio(String rut, String nombreCompleto, String correoElectronico, int membrecias) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setCorreoElectronico(correoElectronico);
        setMembrecias(membrecias);
    }

    public String getRut() {return rut;}

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()){
            throw new IllegalArgumentException("el rut no puede estar vacio o ser nulo");
        }
        this.rut = rut;
    }

    public String getNombreCompleto() {return nombreCompleto;}

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()){
            throw new IllegalArgumentException("el nombre no puede estar vacio o ser nulo");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || correoElectronico.isBlank()){
            throw new IllegalArgumentException("el correo electronico no puede ser vacio o nulo");
        }
        this.correoElectronico = correoElectronico;
    }

    public int getMembrecias() {
        return membrecias;
    }

    public void setMembrecias(int membrecias) {
        if (membrecias < 0 || membrecias > 2){
            throw new IllegalArgumentException("los miembros solo pueden tener un maximo de 2 membrecias");
        }
        this.membrecias = membrecias;
    }
}
