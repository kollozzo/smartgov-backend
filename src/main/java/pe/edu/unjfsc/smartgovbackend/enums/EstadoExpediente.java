package pe.edu.unjfsc.smartgovbackend.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EstadoExpediente {
    PENDIENTE, EN_PROCESO, DERIVADO, FINALIZADO;

    @JsonCreator
    public static EstadoExpediente fromValue(String value) {
        if (value == null) return null;
        return valueOf(value.toUpperCase());
    }

    @JsonValue
    public String toValue() {
        return name();
    }
}
