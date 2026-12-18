package com.claude.mcp.server.config;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
public class McpResourceConfig {

    @Bean
    public List<McpServerFeatures.SyncResourceSpecification>
    architectureResources() throws IOException {

        var file = new ClassPathResource(
                "mcp/authentication-architecture.txt"
        );

        String document = new String(
                file.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );

        var resource = new McpSchema.Resource(
                "architecture://authentication",
                "Authentication Architecture",
                "Authentication service architecture guidelines",
                "text/plain",
                null
        );

        var specification =
                new McpServerFeatures.SyncResourceSpecification(
                        resource,
                        (exchange, request) -> {

                            var contents =
                                    new McpSchema.TextResourceContents(
                                            request.uri(),
                                            "text/plain",
                                            document
                                    );

                            return new McpSchema.ReadResourceResult(
                                    List.of(contents)
                            );
                        }
                );

        return List.of(specification);
    }
}