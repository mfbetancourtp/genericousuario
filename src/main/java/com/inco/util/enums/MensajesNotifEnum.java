package com.inco.util.enums;

public enum MensajesNotifEnum {
	
	NOTIF_CREACION("Notificacion de caso","Su caso a sido creado y se encuentra pendiente de asignacion."),
	NOTIF_ASIGNACION("Notificacion de asignacion","Se le ha asignado un caso para su gestion, por favor ingresa a Identifica a tu bandeja de pendientes");
	
	
	private String asunto;
	private String mensaje;
	
	
	private MensajesNotifEnum(String asunto, String mensaje) {
		this.asunto = asunto;
		this.mensaje = mensaje;
	}

	public String getAsunto() {
		return asunto;
	}

	public String getMensaje() {
		return mensaje;
	}

}
