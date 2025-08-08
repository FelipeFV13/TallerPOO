public class Persona {

    private String id;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;

    public Persona(String id, String nombre, String apellido, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
    }

    public String nombreCompleto(){
        return nombre+" "+apellido;
    }
}
