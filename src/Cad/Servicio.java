package Cad;

public class Servicio {
	
	private Integer id;
	private String nombre;
	private String descripcion;
	private String precioHora;
	public Servicio(Integer id, String nombre, String descripcion, String precioHora) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precioHora = precioHora;
	}
	public Servicio(Integer id) {
		super();
		this.id = id;
	}
	public Servicio() {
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
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getPrecioHora() {
		return precioHora;
	}
	public void setPrecioHora(String precioHora) {
		this.precioHora = precioHora;
	}
	@Override
	public String toString() {
		return "Servicio [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", precioHora="
				+ precioHora + "]";
	}
	
	

}
