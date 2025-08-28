package com.kafka.flink.mapper;

import com.kafka.flink.model.UserEvent;
import com.kafka.flink.utils.JsonUtils;
import org.apache.flink.api.common.functions.MapFunction;

public class FlinkMapper implements MapFunction<String, String> {

    public String map(String value) {
        try {
            UserEvent userEvent = JsonUtils.fromJson(value, UserEvent.class);
            userEvent.setAction("Processed by Flink");
            return JsonUtils.toJson(userEvent);
        } catch (Exception e) {
            return JsonUtils.toJson(new UserEvent());
        }
    }
}