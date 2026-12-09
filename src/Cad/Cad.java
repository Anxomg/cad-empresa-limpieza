package Cad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;

public class Cad {

	public Integer insertarCliente(Cliente cli) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into clientes values(SecuenciaCliente.nextval,?,?,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, cli.getNombre());
			ps.setString(2, cli.getNif());
			ps.setString(3, cli.getTelefono());
			ps.setString(4, cli.getEmail());
			ps.setString(5, cli.getTipoCliente().name());
			ps.setObject(6, cli.isActivo(), Types.BOOLEAN);

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	
	
	
	public Integer borrarCliente(Cliente cli) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from clientes where cliente_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, cli.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarClientes(Cliente cli) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update clientes set nombre = ?, nif = ?, telefono = ?, "
				+ "email = ?, tipo_cliente = ?, activo = ? where cliente_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, cli.getNombre());
			ps.setString(2, cli.getNif());
			ps.setString(3, cli.getTelefono());
			ps.setString(4, cli.getEmail());
			ps.setString(5, cli.getTipoCliente().name());
			ps.setObject(6, cli.isActivo(),Types.BOOLEAN);
			ps.setObject(7, cli.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}
	
	
	public Integer insertarContrato(Contrato contrato) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into contratos values(SecuenciaContrato.nextval,?,?,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, contrato.getCliente().getNombre());
			ps.setString(2, contrato.getServicio().getNombre());
			ps.setDate(3, contrato.getFecha());
			ps.setDate(4, contrato.getFechaInicio());
			ps.setDate(5, contrato.getFechaFin());
			ps.setBoolean(6, contrato.isEstado());

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarContrato(Contrato contrato) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from contratos where contrato_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, contrato.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarContrato(Contrato contrato) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update contratos set cliente = ?, servicio = ?, fecha = ?, "
				+ "fechaInicio = ?, fechaFin = ?, estado = ? where contrato_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, contrato.getCliente().getNombre());
			ps.setString(2, contrato.getServicio().getNombre());
			ps.setDate(3, contrato.getFecha());
			ps.setDate(4, contrato.getFechaInicio());
			ps.setDate(5, contrato.getFechaFin());
			ps.setBoolean(6, contrato.isEstado());
			ps.setObject(7, contrato.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}
	
	
	public Integer insertarDireccion(Direccion direccion) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into direcciones values(SecuenciaDireccion.nextval,?,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, direccion.getCliente().getNombre());
			ps.setString(2, direccion.getCalle());
			ps.setString(3, direccion.getCiudad());
			ps.setString(4, direccion.getCp());
			ps.setString(5, direccion.getObservaciones());
		

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarDireccion(Direccion direccion) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from direcciones where direccion_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, direccion.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarDireccion(Direccion direccion) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update direcciones set cliente = ?, calle = ?, ciudad = ?, "
				+ "cp = ?, observaciones = ? where direccion_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, direccion.getCliente().getNombre());
			ps.setString(2, direccion.getCalle());
			ps.setString(3, direccion.getCiudad());
			ps.setString(4, direccion.getCp());
			ps.setString(5, direccion.getObservaciones());
			ps.setObject(6, direccion.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer insertarEmpleado(Empleado empleado) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into empleados values(SecuenciaEmpleado.nextval,?,?,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, empleado.getNombre());
			ps.setString(2, empleado.getDni());
			ps.setString(3, empleado.getTelefono());
			ps.setString(4, empleado.getEmail());
			ps.setDate(5, empleado.getFechaAlta());
			ps.setBoolean(6, empleado.isActivo());

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarEmpleado(Empleado empleado) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from empleados where empleado_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, empleado.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarEmpleado(Empleado empleado) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update empleados set nombre = ?, dni = ?, telefono = ?, "
				+ "email = ?, fechaAlta = ?, activo = ? where empleado_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, empleado.getNombre());
			ps.setString(2, empleado.getDni());
			ps.setString(3, empleado.getTelefono());
			ps.setString(4, empleado.getEmail());
			ps.setDate(5, empleado.getFechaAlta());
			ps.setBoolean(6, empleado.isActivo());
			ps.setObject(7, empleado.getId(), Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}

	
	public Integer insertarFactura(Factura factura) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into facturas values(SecuenciaFactura.nextval,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, factura.getCliente().getNombre());
			ps.setDate(2, factura.getFecha());
			ps.setObject(3, factura.getTotal(), Types.INTEGER);
			ps.setBoolean(4, factura.getPagada());


			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarFactura(Factura factura) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from facturas where factura_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, factura.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarFactura(Factura factura) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update facturas set cliente = ?, fecha = ?, total = ?, "
				+ "pagada = ? where factura_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, factura.getCliente().getNombre());
			ps.setDate(2, factura.getFecha());
			ps.setObject(3, factura.getTotal(), Types.INTEGER);
			ps.setBoolean(4, factura.getPagada());
			ps.setObject(5, factura.getId(), Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer insertarServicio(Servicio servicio) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into servicios values(SecuenciaServicio.nextval,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, servicio.getNombre());
			ps.setString(2, servicio.getDescripcion());
			ps.setString(3, servicio.getPrecioHora());

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarServicio(Servicio servicio) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from servicios where servicio_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, servicio.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarServicio(Servicio servicio) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "UPDATE servicios SET nombre = ?, descripcion = ?, precio_hora = ? WHERE servicio_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, servicio.getNombre());
			ps.setString(2, servicio.getDescripcion());
			ps.setString(3, servicio.getPrecioHora());
			ps.setObject(4, servicio.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}

	public Integer insertarTrabajoEmpleado(Trabajo_empleado trabemple) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into trabajo_empleado values(?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, trabemple.getTrabajo().getId(),Types.INTEGER);
			ps.setObject(2, trabemple.getEmpleado().getId(),Types.INTEGER);
			ps.setObject(3, trabemple.getHoras(),Types.INTEGER);

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarTrabajoEmpleado(Trabajo_empleado trabemple) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from Trabajo_empleado where empleado_id = ? and trabajo_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, trabemple.getEmpleado().getId(),Types.INTEGER);
			ps.setObject(2, trabemple.getTrabajo().getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	
	  public Integer actualizarTrabajoEmpleado(Trabajo_empleado trabemple) throws
	  ExcepcionLimpieza {
	  
	  Integer numeroInsercion = 0;
	  
	  String sentencia = "UPDATE trabajo_empleado SET horas = ? WHERE trabajo_id = ? AND empleado_id = ?";
	  
	  try (Connection ct = ConectarBD.getConexion()) {
	  
	  PreparedStatement ps = ct.prepareStatement(sentencia); 
	  ps.setObject(1, trabemple.getHoras(),Types.INTEGER); 
	  ps.setObject(2, trabemple.getTrabajo().getId(),Types.INTEGER); 
	  ps.setObject(3, trabemple.getEmpleado().getId(),Types.INTEGER); 
	  
	  numeroInsercion = ps.executeUpdate();
	  
	  ps.close();
	  
	  } catch (SQLException e) { // TODO Auto-generated catch block
	  ExcepcionLimpieza ex = new ExcepcionLimpieza();
	  ex.setCodError(e.getErrorCode()); ex.setConsulta(sentencia);
	  ex.setMensajeBd(e.getMessage());
	  ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(),
	  e.getErrorCode())); throw ex;
	  
	  }
	  
	  return numeroInsercion; }
	 
	
	public Integer insertarTrabajo(Trabajo trabajo) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Insert into trabajo values(SecuenciaTrabajo.nextval,?,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, trabajo.getDireccion().getId(),Types.INTEGER);
			ps.setObject(2, trabajo.getServicio().getId(),Types.INTEGER);
			ps.setDate(4, trabajo.getFechaInicio());
			ps.setDate(5, trabajo.getFechaFin());
			ps.setString(6, trabajo.getEstado().name());

			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer borrarTrabajo(Trabajo trabajo) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Delete from trabajo where trabajo_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, trabajo.getId(),Types.INTEGER);
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));
			throw ex;

		}

		return numeroInsercion;
	}
	
	public Integer actualizarTrabajo(Trabajo trabajo) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update trabajo set direccion = ?, servicio = ?, fecha = ?,"
				+ "fecha_inicio = ?, fecha_fin = ?, estado = ? where trabajo_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setObject(1, trabajo.getDireccion().getId(),Types.INTEGER);
			ps.setObject(2, trabajo.getServicio(),Types.INTEGER);
			ps.setDate(4, trabajo.getFechaInicio());
			ps.setDate(5, trabajo.getFechaFin());
			ps.setString(6, trabajo.getEstado().name());
			ps.setObject(7, trabajo.getId(),Types.INTEGER);
			
			numeroInsercion = ps.executeUpdate();
			
			ps.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}

		return numeroInsercion;
	}
	
	public ArrayList<Cliente> seleccionarCliente() throws ExcepcionLimpieza {
		
		ArrayList<Cliente> clientes = new ArrayList<>();
		
		String sentencia = "select * from cliente";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Cliente cli;
			 while(rs.next()) {
				 cli = new Cliente();
				 cli.setId(rs.getInt("cliente_id"));
				 cli.setNombre(rs.getString("nombre"));
				 cli.setNif(rs.getString("nif"));
				 cli.setTelefono(rs.getString("telefono"));
				 cli.setEmail(rs.getString("email"));
				 cli.setActivo(rs.getBoolean("activo"));
				 cli.setTipoCliente(Cliente.TipoCliente.valueOf(rs.getString("tipo_cliente")));
				 
				 clientes.add(cli);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return clientes;
		
	}
	
	public ArrayList<Contrato> seleccionarContrato() throws ExcepcionLimpieza {
		
		ArrayList<Contrato> contratos = new ArrayList<>();
		
		String sentencia = "select * from contrato";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Cliente cli;
			 Contrato con;
			 Servicio servi;
			 while(rs.next()) {
				 con = new Contrato();
				 servi = new Servicio();
				 cli = new Cliente();
				 
				 servi.setId(rs.getInt("servicio_id"));
				 servi.setNombre(rs.getString("servicio_nombre"));
				 servi.setDescripcion(rs.getString("servicio_descripcion"));
				 servi.setPrecioHora(rs.getString("servicio_PrecioHora"));
				 

				 cli.setId(rs.getInt("cliente_id"));
				 cli.setNombre(rs.getString("cliente_nombre"));
				 cli.setNif(rs.getString("nif"));
				 cli.setTelefono(rs.getString("telefono"));
				 cli.setEmail(rs.getString("email"));
				 cli.setActivo(rs.getBoolean("activo"));
				 cli.setTipoCliente(Cliente.TipoCliente.valueOf(rs.getString("tipo_cliente")));
				 
				 
				 con.setId(rs.getInt("contrato_id"));
				 con.setCliente(cli);
				 con.setServicio(servi);
				 con.setFecha(rs.getDate("fecha"));
				 con.setFechaInicio(rs.getDate("fecha_inicio"));
				 con.setFechaFin(rs.getDate("fecha_fin"));
				 con.setEstado(rs.getBoolean("estado"));
				 
				 contratos.add(con);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return contratos;
		
	}
	
	
	public ArrayList<Direccion> seleccionarDireccion() throws ExcepcionLimpieza {
		
		ArrayList<Direccion> direcciones = new ArrayList<>();
		
		String sentencia =
			    "SELECT d.direccion_id, d.calle, d.ciudad, d.cp, d.observaciones, "
			  + "       c.cliente_id, c.nombre AS cliente_nombre, c.nif, c.telefono, "
			  + "       c.email, c.activo, c.tipo_cliente "
			  + "FROM direcciones d "
			  + "JOIN clientes c ON c.cliente_id = d.cliente_id";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Cliente cli;
			 Direccion dir;
			 
			 while(rs.next()) {
				 dir = new Direccion();
				 cli = new Cliente();
		 

				 cli.setId(rs.getInt("cliente_id"));
				 cli.setNombre(rs.getString("cliente_nombre"));
				 cli.setNif(rs.getString("nif"));
				 cli.setTelefono(rs.getString("telefono"));
				 cli.setEmail(rs.getString("email"));
				 cli.setActivo(rs.getBoolean("activo"));
				 cli.setTipoCliente(Cliente.TipoCliente.valueOf(rs.getString("tipo_cliente")));
				 
				 dir.setId(rs.getInt("direccion_id"));
				 dir.setCliente(cli);
				 dir.setCalle(rs.getString("calle"));
				 dir.setCiudad(rs.getString("ciudad"));
				 dir.setCp(rs.getString("cp"));
				 dir.setObservaciones(rs.getString("observaciones"));
				 
				 direcciones.add(dir);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return direcciones;
		
	}
	
	
	public ArrayList<Empleado> seleccionarEmpleado() throws ExcepcionLimpieza {
		
		ArrayList<Empleado> empleados = new ArrayList<>();
		
		String sentencia = "select * from empleado";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Empleado emple;
			 
			 while(rs.next()) {
				 
				 emple = new Empleado();
		 
				 emple.setId(rs.getInt("empleado_id"));
				 emple.setNombre(rs.getString("nombre"));
				 emple.setDni(rs.getString("dni"));
				 emple.setTelefono(rs.getString("telefono"));
				 emple.setEmail(rs.getString("email"));
				 emple.setFechaAlta(rs.getDate("fecha_alta"));
				 emple.setActivo(rs.getBoolean("activo"));
				 					 
				 empleados.add(emple);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return empleados;
		
	}
	
	public ArrayList<Factura> seleccionarFactura() throws ExcepcionLimpieza {
		
		ArrayList<Factura> facturas = new ArrayList<>();
		
		String sentencia =
			    "SELECT f.factura_id, f.fecha_emision AS fecha, f.total, f.pagada, "
			  + "       c.cliente_id, c.nombre, c.nif, c.telefono, "
			  + "       c.email, c.activo, c.tipo_cliente "
			  + "FROM facturas f "
			  + "JOIN clientes c ON c.cliente_id = f.cliente_id";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Factura fac;
			 Cliente cli;
			 
			 while(rs.next()) {
				 
				 fac = new Factura();
				 cli = new Cliente();

				 cli.setId(rs.getInt("cliente_id"));
				 cli.setNombre(rs.getString("nombre"));
				 cli.setNif(rs.getString("nif"));
				 cli.setTelefono(rs.getString("telefono"));
				 cli.setEmail(rs.getString("email"));
				 cli.setActivo(rs.getBoolean("activo"));
				 cli.setTipoCliente(Cliente.TipoCliente.valueOf(rs.getString("tipo_cliente"))); 	
				 					 
				 fac.setId(rs.getInt("factura_id"));
				 fac.setCliente(cli);
				 fac.setFecha(rs.getDate("fecha"));
				 fac.setTotal(rs.getInt("total"));
				 fac.setPagada(rs.getBoolean("pagada"));
				 
				 
				 facturas.add(fac);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return facturas;
		
	}
	
	public ArrayList<Servicio> seleccionarServicio() throws ExcepcionLimpieza {
		
		ArrayList<Servicio> servicios = new ArrayList<>();
		
		String sentencia =
			    "SELECT t.trabajo_id, t.fecha_inicio AS trabajo_fecha_inicio, "
			  + "       t.fecha_fin AS trabajo_fecha_fin, t.estado AS trabajo_estado, "
			  + "       d.direccion_id, d.calle AS direccion_calle, d.ciudad AS direccion_ciudad, "
			  + "       d.cp AS direccion_cp, d.observaciones AS direccion_observaciones, "
			  + "       c.cliente_id, c.nombre AS cliente_nombre, c.nif AS cliente_nif, "
			  + "       c.telefono AS cliente_telefono, c.email AS cliente_email, "
			  + "       c.activo AS cliente_activo, c.tipo_cliente AS cliente_tipo_cliente, "
			  + "       s.servicio_id, s.nombre AS servicio_nombre, "
			  + "       s.descripcion AS servicio_descripcion, s.precio_hora AS servicio_precio_hora "
			  + "FROM trabajos t "
			  + "JOIN direcciones d ON d.direccion_id = t.direccion_id "
			  + "JOIN clientes c ON c.cliente_id = d.cliente_id "
			  + "JOIN servicios s ON s.servicio_id = t.servicio_id";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Servicio ser;
			 
			 while(rs.next()) {
				 
				 ser = new Servicio();

		 
				 ser.setId(rs.getInt("servicio_id"));
				 ser.setNombre(rs.getString("nombre"));
				 ser.setDescripcion(rs.getString("descripcion"));
				 ser.setPrecioHora(rs.getString("precio_hora"));

				 servicios.add(ser);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return servicios;
		
	}
	
	public ArrayList<Trabajo_empleado> seleccionarTrabajoEmpleado() throws ExcepcionLimpieza {
		
		ArrayList<Trabajo_empleado> trabempleados = new ArrayList<>();
		
		String sentencia =
			    "SELECT te.horas, "
			  + "       t.trabajo_id, t.fecha_inicio AS trabajo_fecha_inicio, "
			  + "       t.fecha_fin AS trabajo_fecha_fin, t.estado AS trabajo_estado, "
			  + "       e.empleado_id, e.nombre AS empleado_nombre, e.dni AS empleado_dni, "
			  + "       e.telefono AS empleado_telefono, e.email AS empleado_email, "
			  + "       e.fecha_alta AS empleado_fecha_alta, e.activo AS empleado_activo, "
			  + "       d.direccion_id, d.calle AS direccion_calle, d.ciudad AS direccion_ciudad, "
			  + "       d.cp AS direccion_cp, d.observaciones AS direccion_observaciones, "
			  + "       c.cliente_id, c.nombre AS cliente_nombre, c.nif AS cliente_nif, "
			  + "       c.telefono AS cliente_telefono, c.email AS cliente_email, "
			  + "       c.activo AS cliente_activo, c.tipo_cliente AS cliente_tipo_cliente, "
			  + "       s.servicio_id, s.nombre AS servicio_nombre, "
			  + "       s.descripcion AS servicio_descripcion, s.precio_hora AS servicio_precio_hora "
			  + "FROM trabajo_empleado te "
			  + "JOIN trabajos t ON t.trabajo_id = te.trabajo_id "
			  + "JOIN empleados e ON e.empleado_id = te.empleado_id "
			  + "JOIN direcciones d ON d.direccion_id = t.direccion_id "
			  + "JOIN clientes c ON c.cliente_id = d.cliente_id "
			  + "JOIN servicios s ON s.servicio_id = t.servicio_id";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);
			 Trabajo_empleado trabemple;
			 Empleado emple;
			 Trabajo trab;
			 Direccion dir;
			 Servicio ser;
			 Cliente cli;
			 
			 while(rs.next()) {
				 
				 trabemple = new Trabajo_empleado();
				 emple = new Empleado();
				 trab = new Trabajo();
				 dir = new Direccion();
				 ser = new Servicio();
				 cli = new Cliente();
				 
				 cli.setId(rs.getInt("cliente_id"));
				 cli.setNombre(rs.getString("cliente_nombre"));
				 cli.setNif(rs.getString("cliente_nif"));
				 cli.setTelefono(rs.getString("cliente_telefono"));
				 cli.setEmail(rs.getString("cliente_email"));
				 cli.setActivo(rs.getBoolean("cliente_activo"));
				 cli.setTipoCliente(Cliente.TipoCliente.valueOf(rs.getString("cliente_tipo_cliente")));
				 
				 dir.setId(rs.getInt("direccion_id"));
				 dir.setCliente(cli);
				 dir.setCalle(rs.getString("direccion_calle"));
				 dir.setCiudad(rs.getString("direccion_ciudad"));
				 dir.setCp(rs.getString("direccion_cp"));
				 dir.setObservaciones(rs.getString("direccion_observaciones"));
				 
				 ser.setId(rs.getInt("servicio_id"));
				 ser.setNombre(rs.getString("servicio_nombre"));
				 ser.setDescripcion(rs.getString("servicio_descripcion"));
				 ser.setPrecioHora(rs.getString("servicio_precio_hora"));
				 
				 emple.setId(rs.getInt("empleado_id"));
				 emple.setNombre(rs.getString("empleado_nombre"));
				 emple.setDni(rs.getString("empleado_dni"));
				 emple.setTelefono(rs.getString("empleado_telefono"));
				 emple.setEmail(rs.getString("empleado_email"));
				 emple.setFechaAlta(rs.getDate("empleado_fecha_alta"));
				 emple.setActivo(rs.getBoolean("empleado_activo"));
				 
				 trab.setId(rs.getInt("trabajo_id"));
				 trab.setDireccion(dir);
				 trab.setServicio(ser);
				 trab.setFechaInicio(rs.getDate("trabajo_fecha_inicio"));
				 trab.setFechaFin(rs.getDate("trabajo_fecha_fin"));
				 trab.setEstado(Trabajo.Estado.valueOf(rs.getString("trabajo_estado")));
				 
				 trabemple.setEmpleado(emple);
				 trabemple.setTrabajo(trab);
				 trabemple.setHoras(rs.getInt("horas"));

				 trabempleados.add(trabemple);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return trabempleados;
		
	}
	
	public ArrayList<Trabajo> seleccionarTrabajo() throws ExcepcionLimpieza {
		
		ArrayList<Trabajo> trabajos = new ArrayList<>();
		
		String sentencia = "select * from trabajo";
		
		try (Connection ct = ConectarBD.getConexion()) {

			 Statement st = ct.createStatement();
			 ResultSet rs = st.executeQuery(sentencia);

			 Trabajo trab;
			 Direccion dir;
			 Servicio ser;
			 Cliente cli;
			 
			 while(rs.next()) {
				 
				 trab = new Trabajo();
				 dir = new Direccion();
				 ser = new Servicio();
				 cli = new Cliente();
				 
				 cli.setId(rs.getInt("cliente_id"));
				 cli.setNombre(rs.getString("cliente_nombre"));
				 cli.setNif(rs.getString("cliente_nif"));
				 cli.setTelefono(rs.getString("cliente_telefono"));
				 cli.setEmail(rs.getString("cliente_email"));
				 cli.setActivo(rs.getBoolean("cliente_activo"));
				 cli.setTipoCliente(Cliente.TipoCliente.valueOf(rs.getString("cliente_tipo_cliente")));
				 
				 dir.setId(rs.getInt("direccion_id"));
				 dir.setCliente(cli);
				 dir.setCalle(rs.getString("direccion_calle"));
				 dir.setCiudad(rs.getString("direccion_ciudad"));
				 dir.setCp(rs.getString("direccion_cp"));
				 dir.setObservaciones(rs.getString("direccion_observaciones"));
				 
				 ser.setId(rs.getInt("servicio_id"));
				 ser.setNombre(rs.getString("servicio_nombre"));
				 ser.setDescripcion(rs.getString("servicio_descripcion"));
				 ser.setPrecioHora(rs.getString("servicio_precio_hora"));
				 
				 trab.setId(rs.getInt("trabajo_id"));
				 trab.setDireccion(dir);
				 trab.setServicio(ser);
				 trab.setFechaInicio(rs.getDate("trabajo_fecha_inicio"));
				 trab.setFechaFin(rs.getDate("trabajo_fecha_fin"));
				 trab.setEstado(Trabajo.Estado.valueOf(rs.getString("trabajo_estado")));
				 

				 trabajos.add(trab);
				 
			 }
			 
			rs.close();
			st.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			ExcepcionLimpieza ex = new ExcepcionLimpieza();
			ex.setCodError(e.getErrorCode());
			ex.setConsulta(sentencia);
			ex.setMensajeBd(e.getMessage());
			ex.setMensajeUsuario(GestorErrores.analizarError(e.getMessage(), e.getErrorCode()));	
			throw ex;

		}
		
		
		return trabajos;
		
	}
	
}
