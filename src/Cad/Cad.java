package Cad;

import java.lang.classfile.Signature.TypeVarSig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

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
	
	public Integer actualzarClientes(Cliente cli) throws ExcepcionLimpieza {

		Integer numeroInsercion = 0;

		String sentencia = "Update from clientes set nombre = ?, nif = ?, telefono = ?, "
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

		String sentencia = "Insert into contrato values(SecuenciaContrato.nextval,?,?,?,?,?,?)";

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

		String sentencia = "Delete from contrato where contrato_id = ?";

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

		String sentencia = "Update from contrato set cliente = ?, servicio = ?, fecha = ?, "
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

		String sentencia = "Insert into direccion values(SecuenciaDireccion.nextval,?,?,?,?,?)";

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

		String sentencia = "Delete from direccion where direccion_id = ?";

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

		String sentencia = "Update from direccion set cliente = ?, calle = ?, ciudad = ?, "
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

		String sentencia = "Insert into empleado values(SecuenciaEmpleado.nextval,?,?,?,?,?,?)";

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

		String sentencia = "Delete from empleado where empleado_id = ?";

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

		String sentencia = "Update from empleado set nombre = ?, dni = ?, telefono = ?, "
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

		String sentencia = "Insert into factura values(SecuenciaFactura.nextval,?,?,?,?)";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, factura.getCliente().getNombre());
			ps.setDate(2, factura.getFecha());
			ps.setObject(3, factura.getTotal(), Types.INTEGER);
			ps.setString(4, factura.getPagada().name());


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

		String sentencia = "Delete from factura where factura_id = ?";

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

		String sentencia = "Update from factura set cliente = ?, fecha = ?, total = ?, "
				+ "pagada = ? where factura_id = ?";

		try (Connection ct = ConectarBD.getConexion()) {

			PreparedStatement ps = ct.prepareStatement(sentencia);
			ps.setString(1, factura.getCliente().getNombre());
			ps.setDate(2, factura.getFecha());
			ps.setObject(3, factura.getTotal(), Types.INTEGER);
			ps.setString(4, factura.getPagada().name());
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
}
