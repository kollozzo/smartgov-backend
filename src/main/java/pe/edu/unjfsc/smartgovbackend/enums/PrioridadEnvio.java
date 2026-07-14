package pe.edu.unjfsc.smartgovbackend.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PrioridadEnvio {
    ALTA, MEDIA, BAJA;

    @JsonCreator
    public static PrioridadEnvio fromValue(String value) {
        if (value == null) return null;
        return valueOf(value.toUpperCase());
    }

    @JsonValue
    public String toValue() {
        return name();
    }
}
