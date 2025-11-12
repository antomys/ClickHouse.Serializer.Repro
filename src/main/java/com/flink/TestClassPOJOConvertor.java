package com.flink;

import com.clickhouse.client.api.data_formats.internal.SerializerUtils;
import com.clickhouse.data.ClickHouseColumn;
import com.clickhouse.data.ClickHouseDataType;
import com.clickhouse.utils.Serialize;
import org.apache.flink.connector.clickhouse.convertor.POJOConvertor;

import java.io.IOException;
import java.io.OutputStream;

public final class TestClassPOJOConvertor extends POJOConvertor<TestClass> {

    @Override
    public void instrument(OutputStream out, TestClass input) throws IOException {
        Serialize.writeString(
                out,
                input.getStr1Nullable(),
                false,
                true,
                ClickHouseDataType.String,
                false,
                "str1Nullable");

        Serialize.writeString(
                out,
                input.getStr1NotNullable(),
                false,
                false,
                ClickHouseDataType.String,
                false,
                "str1NotNullable");

        SerializerUtils.serializeData(
                out,
                input.getStr2Nullable(),
                ClickHouseColumn.of("str2Nullable", ClickHouseDataType.String, true));

        SerializerUtils.serializeData(
                out,
                input.getStr2NotNullable(),
                ClickHouseColumn.of("str2NotNullable", ClickHouseDataType.String, false));
    }
}
