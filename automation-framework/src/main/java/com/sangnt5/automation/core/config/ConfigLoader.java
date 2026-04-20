package com.sangnt5.automation.core.config;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class ConfigLoader {

    public List<Map<String, Object>> loadTasks() {
        Yaml yaml = new Yaml();

        InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("application.yml");

        Map<String, Object> data = yaml.load(input);

        return (List<Map<String, Object>>) data.get("tasks");
    }
}