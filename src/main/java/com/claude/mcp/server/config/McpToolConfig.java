package com.claude.mcp.server.config;

import com.claude.mcp.server.service.JiraSearchService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpToolConfig {

    @Bean
    public ToolCallbackProvider toolCallbackProvider(
            JiraSearchService jiraSearchService) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(jiraSearchService)
                .build();
    }
}