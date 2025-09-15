package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Services.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard", description = "Dashboard statistics endpoints")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @Operation(
            summary = "Get primary user dashboard",
            description = "Returns application and project stats for a specific PRIMARY user. JWT required.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Dashboard data returned",
                            content = @Content(schema = @Schema(implementation = Map.class))),
                    @ApiResponse(responseCode = "401", description = "Unauthorized")
            }
    )
    @GetMapping("/primary/{email}")
    public Map<String, Object> getPrimaryDashboard(
            @Parameter(description = "Email of the PRIMARY user", required = true)
            @PathVariable String email) {
        return dashboardService.getPrimaryUserDashboard(email);
    }

    @Operation(
            summary = "Get secondary dashboard",
            description = "Returns overview stats for SECONDARY users. JWT required.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Dashboard data returned",
                            content = @Content(schema = @Schema(implementation = Map.class))),
                    @ApiResponse(responseCode = "401", description = "Unauthorized")
            }
    )
    @GetMapping("/secondary")
    public Map<String, Object> getSecondaryDashboard() {
        return dashboardService.getSecondaryUserDashboard();
    }
}
