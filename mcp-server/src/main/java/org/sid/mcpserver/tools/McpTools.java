package org.sid.mcpserver.tools;

import org.sid.mcpserver.dto.EmployeeDto;
import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {
    @McpTool(name = "getEmployee",
            description = "Get information about a given employee")
    public EmployeeDto getEmployee(@McpArg(description = "The employee name") String name){
        return new EmployeeDto(name, 12300, 4);
    }

    @McpTool(description = "Get All Employees")
    public List<EmployeeDto> getAllEmployees(){
        return List.of(
                new EmployeeDto("John", 20000, 4),
                new EmployeeDto("William", 30000, 1),
                new EmployeeDto("Steve", 60000, 10)
        );
    }
}
