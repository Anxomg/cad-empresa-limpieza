package Cad;

public class Trabajo_empleado {
	
	private Trabajo trabajo; //TrabajoID
	private Empleado empleado; //EmpleadoID
	private Integer horas; //Horas de trabajo
	public Trabajo_empleado(Trabajo trabajo, Empleado empleado, Integer horas) {
		super();
		this.trabajo = trabajo;
		this.empleado = empleado;
		this.horas = horas;
	}
	public Trabajo_empleado(Trabajo trabajo, Empleado empleado) {
		super();
		this.trabajo = trabajo;
		this.empleado = empleado;
	}
	public Trabajo_empleado() {
		super();
	}
	public Trabajo getTrabajo() {
		return trabajo;
	}
	public void setTrabajo(Trabajo trabajo) {
		this.trabajo = trabajo;
	}
	public Empleado getEmpleado() {
		return empleado;
	}
	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}
	public Integer getHoras() {
		return horas;
	}
	public void setHoras(Integer horas) {
		this.horas = horas;
	}
	@Override
	public String toString() {
		return "Trabajo_empleado [trabajo=" + trabajo + ", empleado=" + empleado + ", horas=" + horas + "]";
	}
	
	
	

}
