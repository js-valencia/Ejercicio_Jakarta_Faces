package edu.unl.cc.proyect.domain;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
@Named("registroBean")
@RequestScoped

public class RegistroBean {

    @NotBlank(message = "El nombre es obligatorio.")
    private String nombre;

    @Email(message = "Ingrese un correo electrónico válido.")
    @NotBlank(message = "El correo es obligatorio.")
    private String correo;

    private String mensajeExito;

    public String registrar() {
        // Aquí iría la lógica de negocio (persistencia, etc.)
        mensajeExito = "Usuario " + nombre + " registrado correctamente.";
        return null; // permanece en la misma vista (re-render parcial)
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getMensajeExito() { return mensajeExito; }
}
