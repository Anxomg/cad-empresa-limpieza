package Cad;

import java.sql.Date;

public class Empleado {
	
	private Integer id;
	private String nombre;
	private String dni;
	private String telefono;
	private String email;
	private Date fechaAlta;
	private boolean activo;
	public Empleado(Integer id, String nombre, String dni, String telefono, String email, Date fechaAlta,
			boolean activo) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.dni = dni;
		this.telefono = telefono;
		this.email = email;
		this.fechaAlta = fechaAlta;
		this.activo = activo;
	}
	public Empleado(Integer id) {
		super();
		this.id = id;
	}
	public Empleado() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Date getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	public boolean isActivo() {
		return activo;
	}
	public void setActivo(boolean activo) {
		this.activo = activo;
	}
	@Override
	public String toString() {
		return "Empleado [id=" + id + ", nombre=" + nombre + ", dni=" + dni + ", telefono=" + telefono + ", email="
				+ email + ", fechaAlta=" + fechaAlta + ", activo=" + activo + "]";
	}
	
	

}
