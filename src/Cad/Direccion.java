package Cad;

public class Direccion {
	
	
	private Integer id;
	private Cliente cliente;
	private String calle;
	private String ciudad;
	private String cp;
	private String observaciones;
	public Direccion(Integer id, Cliente cliente, String calle, String ciudad, String cp, String observaciones) {
		super();
		this.id = id;
		this.cliente = cliente;
		this.calle = calle;
		this.ciudad = ciudad;
		this.cp = cp;
		this.observaciones = observaciones;
	}
	public Direccion(Integer id) {
		super();
		this.id = id;
	}
	public Direccion() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	@Override
	public String toString() {
		return "Direccion [id=" + id + ", cliente=" + cliente + ", calle=" + calle + ", ciudad=" + ciudad + ", cp=" + cp
				+ ", observaciones=" + observaciones + "]";
	}
	
	

}
