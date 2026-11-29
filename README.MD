<p align="center"><img src=".github/icon.png" alt="ClickHouse.Serializer.Repro icon" width="120"></p>

# ClickHouse.Serializer.Repro

Minimal reproduction project for the serialization done by the **ClickHouse Flink connector** (`flink-connector-clickhouse-1.17`, version 0.1.1).

## What it does

`Main` parses two JSON samples into a `TestClass` POJO (two `Nullable(String)` and two `String` fields, matching the `test_class` table described in a comment in `Main.java`), converts each with a custom `POJOConvertor` (`TestClassPOJOConvertor`) and writes the resulting bytes to `<name>.bin`. The convertor writes the columns with `Serialize.writeString` and `SerializerUtils.serializeData`. The `*_FLINK.bin` and `*_FROM_DB.bin` files in the repo appear to be the connector output and the bytes obtained from the database, kept for comparison. The repo does not state the exact bug being reproduced.

## Structure

- `src/main/java/com/flink/Main.java` – entry point
- `src/main/java/com/flink/TestClass.java` – POJO
- `src/main/java/com/flink/TestClassPOJOConvertor.java` – convertor under test
- `*_FLINK.bin`, `*_FROM_DB.bin` – sample binary outputs

## Tech stack

Java, Gradle (Kotlin DSL), ClickHouse Flink connector, Jackson 3 (`tools.jackson`), JUnit 5 (declared).

## Run

The `application` plugin is not applied in `build.gradle.kts`, so `./gradlew run` is not available; build with `./gradlew build` and launch `com.flink.Main` from an IDE.
