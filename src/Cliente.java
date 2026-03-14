public class Cliente {

    private int id;
    private String documento;
    private String tipoDocumento;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;

    public Cliente(int id, String documento, String tipoDocumento, String nombres, String apellidos, String telefono, String correo) {
        this.id = id;
        this.documento = documento;
        this.tipoDocumento = tipoDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String obtenerResumen(){
        return nombres + " - " + correo;
    }

    public String getNombre(){
        return nombres+" "+apellidos;
    }
    
}
