package com.claude.mcp.server.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.security.access.prepost.PreAuthorize;

@Service
public class JiraSearchService {

    @Tool(
            name = "search_jira_issue",
            description = "Search internal Jira issues by issue key"
    )
    @PreAuthorize("hasRole('DEVELOPER') or hasRole('ADMIN')")
    public String searchJiraIssue(
            @ToolParam(description = "Jira issue key, such as ENG-101")
            String issueKey) {

        if (issueKey == null || !issueKey.matches("ENG-\\d+")) {
            throw new IllegalArgumentException("Invalid Jira issue key");
        }

        return switch (issueKey) {
            case "ENG-101" -> """
                    Issue: ENG-101
                    Title: Authentication vulnerability
                    Status: IN PROGRESS
                    Priority: HIGH
                    """;

            case "ENG-102" -> """
                    Issue: ENG-102
                    Title: Improve API performance
                    Status: OPEN
                    Priority: MEDIUM
                    """;

            default -> "No Jira issue found for: " + issueKey;
        };
    }
}