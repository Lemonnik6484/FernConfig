package dev.lemonnik.fern_config.utils;

import java.util.List;

public record StringArray(List<String> values) {
    public StringArray(List<String> values) {
        this.values = values;
    }

    public String[] toArray() {
        return values.toArray(new String[0]);
    }
}