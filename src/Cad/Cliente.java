package Cad;

public class Cliente {


	private Integer id;
	private String nombre;
	private String nif;
	private String telefono;
	private String email;
	private TipoCliente tipoCliente;
	private boolean activo;
	public enum TipoCliente{
		particular,
		empresa,
		activo
	}
	
	public Cliente(Integer id, String nombre, String nif, String telefono, String email, TipoCliente tipoCliente, boolean activo) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.nif = nif;
		this.telefono = telefono;
		this.email = email;
		this.tipoCliente = tipoCliente;
		this.activo = activo;
	}
	public Cliente(Integer id) {
		super();
		this.id = id;
	}
	public Cliente() {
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
	public String getNif() {
		return nif;
	}
	public void setNif(String nif) {
		this.nif = nif;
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
	
	public TipoCliente getTipoCliente() {
		return tipoCliente;
	}
	public void setTipoCliente(TipoCliente tipoCliente) {
		this.tipoCliente = tipoCliente;
	}
	public boolean isActivo() {
		return activo;
	}
	public void setActivo(boolean activo) {
		this.activo = activo;
	}
	@Override
	public String toString() {
		return "Cliente [id=" + id + ", nombre=" + nombre + ", nif=" + nif + ", telefono=" + telefono + ", email="
				+ email + ", tipoCliente=" + tipoCliente + ", activo=" + activo + "]";
	}
	
	
	
	
	


}
