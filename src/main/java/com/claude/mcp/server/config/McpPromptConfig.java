package com.claude.mcp.server.config;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class McpPromptConfig {

    @Bean
    public List<McpServerFeatures.SyncPromptSpecification>
    securityReviewPrompts() {

        var prompt = new McpSchema.Prompt(
                "security-review",
                "Reusable security review instructions for Java services",
                List.of(
                        new McpSchema.PromptArgument(
                                "serviceName",
                                "Name of the Java service to review",
                                true
                        )
                )
        );

        var specification =
                new McpServerFeatures.SyncPromptSpecification(
                        prompt,
                        (exchange, request) -> {

                            String serviceName =
                                    request.arguments().get("serviceName").toString();

                            String instructions = """
                                    Act as a senior Java security architect.

                                    Review the service: %s

                                    Focus on:
                                    1. Authentication vulnerabilities
                                    2. Authorization issues
                                    3. Input validation
                                    4. Sensitive data exposure
                                    5. Secure coding recommendations

                                    Explain issues and recommend fixes.
                                    Do not invent missing code details.
                                    """.formatted(serviceName);

                            return new McpSchema.GetPromptResult(
                                    "Java Security Review",
                                    List.of(
                                            new McpSchema.PromptMessage(
                                                    McpSchema.Role.USER,
                                                    new McpSchema.TextContent(
                                                            instructions
                                                    )
                                            )
                                    )
                            );
                        }
                );

        return List.of(specification);
    }
}