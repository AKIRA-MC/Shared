package fr.akiramc.shared.protocol.adapters;

import com.google.gson.*;

import java.lang.reflect.Type;

public class StringTypeAdapter implements JsonSerializer<String> {
    @Override
    public JsonElement serialize(String src, Type type, JsonSerializationContext jsonSerializationContext) {
        String escapedString = src.replace(";", ",");
        return new JsonPrimitive(escapedString);
    }
}
