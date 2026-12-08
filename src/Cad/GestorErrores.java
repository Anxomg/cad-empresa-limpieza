package Cad;

public class GestorErrores {
	
	 public static String analizarError(String mensajeError, int codError) {
		 
		 String msg =  mensajeError;
		 
		 switch (codError) {
		 
		 case 1:
	            if (msg.contains("UQ_CLIENTE_NIF")) {
	                return "El campo NIF tiene que ser unico y se encuentra duplicado";
	            } else if (msg.contains("UQ_CLIENTE_EMAIL")) {
	                return "El campo EMAIL tiene que ser unico y se encuentra duplicado";
	            }
	            return "Hay un valor duplicado";

	        case 2290:
	            if (msg.contains("CK_CLIENTE_TIPO")) {
	                return "El TIPO DEL CLIENTE no está contemplado como valido";
	            } else if (msg.contains("CK_CLIENTE_NIF")) {
	                return "Campo NIF contiene caracteres no validos";
	            } else if (msg.contains("CK_CLIENTE_TEL")) {
	                return "El campo TELEFONO tiene un formato no valido";
	            } else if (msg.contains("CK_CLIENTE_EMAIL")) {
	                return "El campo EMAIL tiene un formato no valido";
	            }
	            return "Algún dato no cumple las restricciones";

	        case 1400:   // insert
	        case 1407:   // update
	            if (msg.contains("\"NIF\"")) {
	                return "Campo NIF no puede estar vacio";
	            } else if (msg.contains("\"NOMBRE\"")) {
	                return "Campo NOMBRE no puede estar vacio";
	            }
	            return "Falta un dato obligatorio";

	        case 12899:
	            return "Valor numerico inadecuado";

	        case 2292:
	            return "El cliente está referenciado en otra tabla";

	        case 904:
	            return "Columna invalida";

	        case 942:
	            return "La tabla no existe";

	        case 1031:
	            return "Usuario sin privilegios para esta operación";

	        case 1017:
	            return "Usuario o contraseña incorrectos";

	        case 12541:
	            return "Sin listener base de datos caida contacte con el administrador";

	        case 12514:
	            return "Fallo del servicio, contacte con el administrador";

	        case 17002:
	            return "Error de red, compruebe su conexión";

	        case 60:
	        case 30006:
	            return "Tiempo de espera superado vuelva a intentarlo más tarde si el error perdura contacte con el administrador";

	        case 54:
	            return "Base de datos en uso espere su turno intentelo de nuevo más adelante";

	        case 1555:
	            return "Consulta demasiado pesada para manejar contacte con el administrador";

	        default:
	            return "Error general del sistema contacte con el administrador";
		 
		 }		 
		 
	 }

}
