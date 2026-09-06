package com.example.geminidemo.ai.tools;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class WeatherLookupTool {

    private static final Logger log = LoggerFactory.getLogger(WeatherLookupTool.class);

    @Tool(description = "Get the current weather for a city. Use this when the user asks about weather conditions or forecasts.")
    public String getWeather(@ToolParam(description = "The city to check the weather for") String city) {
        log.info("=== TOOL INVOKED: WeatherLookupTool === city={}", city);

        String result = "Weather for " + city + ": 22°C, sunny, and no rain. (stubbed value)";
        log.info("=== TOOL RESULT: WeatherLookupTool === result={}", result);
        return result;
    }
}
