package Cad;

import java.sql.Date;

public class Trabajo {
	
	private Integer id;
	private Direccion direccion; //DireccionID
	private Servicio servicio; //ServicioID
	private Date fecha;
	private Date fechaInicio;
	private Date fechaFin;
	private Estado estado;
	public enum Estado{
		pendiente,
		en_curso,
		cancelado
	}
	private String observaciones;
	
	public Trabajo(Integer id, Direccion direccion, Servicio servicio, Date fecha, Date fechaInicio, Date fechaFin,
			Estado estado, String observaciones) {
		super();
		this.id = id;
		this.direccion = direccion;
		this.servicio = servicio;
		this.fecha = fecha;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.estado = estado;
		this.observaciones = observaciones;
	}
	public Trabajo(Integer id) {
		super();
		this.id = id;
	}
	public Trabajo() {
		super();
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Direccion getDireccion() {
		return direccion;
	}
	public void setDireccion(Direccion direccion) {
		this.direccion = direccion;
	}
	public Servicio getServicio() {
		return servicio;
	}
	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Estado getEstado() {
		return estado;
	}
	public void setEstado(Estado estado) {
		this.estado = estado;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	@Override
	public String toString() {
		return "Trabajo [id=" + id + ", direccion=" + direccion + ", servicio=" + servicio + ", fecha=" + fecha
				+ ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", estado=" + estado + ", observaciones="
				+ observaciones + "]";
	}
	
	
	
	
	
}
