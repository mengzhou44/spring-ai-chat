package com.example.geminidemo.ai.tools;

import java.util.Map;

public interface ChatTool {
    String name();

    String description();

    String execute(Map<String, Object> arguments);
}
