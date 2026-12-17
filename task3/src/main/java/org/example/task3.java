package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class task3 {

    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Передайте три пути к файлам.");
            return;
        }

        ObjectMapper mapper = new ObjectMapper();

        try {
            JsonNode valuesRoot = mapper.readTree(new File(args[0]));
            JsonNode testsRoot = mapper.readTree(new File(args[1]));

            if (valuesRoot == null || testsRoot == null) {
                throw new IllegalArgumentException("Пустой JSON-файл.");
            }

            JsonNode valuesArray = valuesRoot.get("values");
            JsonNode testsArray = testsRoot.get("tests");

            if (valuesArray == null || !valuesArray.isArray()
                    || testsArray == null || !testsArray.isArray()) {
                throw new IllegalArgumentException(
                        "Неправильная структура JSON."
                );
            }

            Map<String, JsonNode> valuesMap = new HashMap<>();

            for (JsonNode item : valuesArray) {

                JsonNode id = item.get("id");
                JsonNode value = item.get("value");

                if (id == null || value == null) {
                    throw new IllegalArgumentException(
                            "У записи отсутствует id или value."
                    );
                }

                String key = id.asText();

                if (valuesMap.putIfAbsent(key, value.deepCopy()) != null) {
                    throw new IllegalArgumentException(
                            "Повторяющийся id: " + key
                    );
                }
            }

            fillValues(testsArray, valuesMap);

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(args[2]), testsRoot);

            System.out.println("Отчёт успешно сформирован!");

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    static void fillValues(
            JsonNode node,
            Map<String, JsonNode> valuesMap
    ) {

        if (node instanceof ObjectNode) {

            ObjectNode object = (ObjectNode) node;

            JsonNode id = object.get("id");

            if (id != null && object.has("value")) {

                String key = id.asText();

                JsonNode value = valuesMap.get(key);

                if (value != null) {
                    object.set("value", value.deepCopy());
                }
            }

            for (JsonNode child : object) {
                fillValues(child, valuesMap);
            }

        } else if (node.isArray()) {

            for (JsonNode child : node) {
                fillValues(child, valuesMap);
            }
        }
    }
}

