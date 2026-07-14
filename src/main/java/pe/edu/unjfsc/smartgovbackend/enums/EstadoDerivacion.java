package pe.edu.unjfsc.smartgovbackend.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EstadoDerivacion {
    PENDIENTE, RECIBIDO, RECHAZADO, DERIVADO, ARCHIVADO;

    @JsonCreator
    public static EstadoDerivacion fromValue(String value) {
        if (value == null) return null;
        return valueOf(value.toUpperCase());
    }

    @JsonValue
    public String toValue() {
        return name();
    }
}
