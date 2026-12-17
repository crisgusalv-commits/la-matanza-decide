package ar.com.lamatanza.dto;
import jakarta.validation.constraints.NotNull;
public record CrearRespuestaRequest(@NotNull Long localidadId,@NotNull Long candidatoId){}
