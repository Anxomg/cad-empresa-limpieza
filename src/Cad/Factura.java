package Cad;

import java.sql.Date;

public class Factura {
	
	private Integer id;
	private Cliente cliente; //cliente
	private Date fecha;
	private Integer total;
	private Boolean pagada;

	
	
	public Factura() {
		super();
	}
	public Factura(Integer id, Cliente cliente, Date fecha, Integer total, Boolean pagada) {
		super();
		this.id = id;
		this.cliente = cliente;
		this.fecha = fecha;
		this.total = total;
		this.pagada = pagada;
	}
	public Factura(Integer id) {
		super();
		this.id = id;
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
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Integer getTotal() {
		return total;
	}
	public void setTotal(Integer total) {
		this.total = total;
	}
	
	public Boolean getPagada() {
		return pagada;
	}
	public void setPagada(Boolean pagada) {
		this.pagada = pagada;
	}
	@Override
	public String toString() {
		return "Factura [id=" + id + ", cliente=" + cliente + ", fecha=" + fecha + ", total=" + total + ", pagada="
				+ pagada + "]";
	}
	
	

}
