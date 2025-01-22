package com.inco.util.enums;

public enum MensajesErrorEnum {
	MSG_ERR_PROCESO_EXISTENTE("Ya existe un proceso en curso para el aspirante."),
	MSG_ERR_USUARIO_EXISTENTE("Ya existe un usuario con la misma informacion."),
	MSG_ERR_SIN_SERVICIOS_CONF("El cliente no tiene servicios en el producto configurado."),
	MSG_ERR_SIN_PERMISOS_CONF("El perfil no tiene permisos configurados."),
	MSG_ERR_ID_INVALIDO("Id del proceso no puede estar vacio"),
	MSG_ERR_NO_REGISTRO_ASOCIADO("No se encontró registro asociado a la petición"),
	MSG_ERR_REST_CLIENT("Error de comunicacion con el servicio externo");
	
	private String mensaje;

	MensajesErrorEnum(String string) {
		this.mensaje=string;
	}

	public String getMensaje() {
		return mensaje;
	}


}
