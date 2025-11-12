package com.flink;


import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Main {
    private static final String STANDARD_TEST_JSON = "{\"str1Nullable\":null,\"str1NotNullable\":\"value-1\",\"str2Nullable\":\"optional-value\",\"str2NotNullable\":\"value-2\"}";
    private static final String ALL_NON_NULL = "{\"str1Nullable\":\"nullable-present\",\"str1NotNullable\":\"not-null-1\",\"str2Nullable\":\"nullable-present\",\"str2NotNullable\":\"not-null-2\"}";

    public static void main(String[] args) throws IOException {

//        CREATE TABLE test_class (
//                `str1Nullable` Nullable(String),
//                `str1NotNullable` String,
//
//                `str2Nullable` Nullable(String),
//                `str2NotNullable` String
//        )
//        ENGINE = MergeTree
//        ORDER BY str1NotNullable;

        var mapper =
                JsonMapper.builder()
                        .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true) // ← Ignore case
                        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                        .build();

        extracted(mapper, STANDARD_TEST_JSON, "STANDARD_TEST_JSON");
        extracted(mapper, ALL_NON_NULL, "ALL_NON_NULL");

        return;
    }

    private static void extracted(JsonMapper mapper, String json, String name) throws IOException {
        var dirEv = mapper.readValue(json, TestClass.class);

        var serializer = new TestClassPOJOConvertor();
        var res = serializer.convert(dirEv);

        Files.write(Path.of(name+".bin"), res);
    }
}