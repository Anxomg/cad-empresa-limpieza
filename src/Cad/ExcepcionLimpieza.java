package Cad;

public class ExcepcionLimpieza extends Exception{

	private Integer codError;
	private String mensajeUsuario;
	private String mensajeBd;
	private String consulta;
	public ExcepcionLimpieza(Integer codError, String mensajeUsuario, String mensajeBd, String consulta) {
		super();
		this.codError = codError;
		this.mensajeUsuario = mensajeUsuario;
		this.mensajeBd = mensajeBd;
		this.consulta = consulta;
	}
	public ExcepcionLimpieza() {
		super();
	}
	public Integer getCodError() {
		return codError;
	}
	public void setCodError(Integer codError) {
		this.codError = codError;
	}
	public String getMensajeUsuario() {
		return mensajeUsuario;
	}
	public void setMensajeUsuario(String mensajeUsuario) {
		this.mensajeUsuario = mensajeUsuario;
	}
	public String getMensajeBd() {
		return mensajeBd;
	}
	public void setMensajeBd(String mensajeBd) {
		this.mensajeBd = mensajeBd;
	}
	public String getConsulta() {
		return consulta;
	}
	public void setConsulta(String consulta) {
		this.consulta = consulta;
	}

	@Override
	public String toString() {
		return "CExcepcionLimpieza [codError=" + codError + ", mensajeUsuario=" + mensajeUsuario + ", mensajeBd="
				+ mensajeBd + ", consulta=" + consulta + "]";
	}
	
	
	
}
