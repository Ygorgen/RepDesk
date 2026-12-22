
package com.repdesk.controller.docs;

import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.enums.ServiceOrderStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;

public interface ServiceOrderControllerDocs {

    @Operation(
            summary = "Create a ServiceOrder",
            description = "Creates a new service order and returns the persisted representation.",
            responses = {
                    @ApiResponse(
                            description = "Created",
                            responseCode = "201",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ServiceOrderDTO.class)
                            )
                    ),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Conflict", responseCode = "409", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<ServiceOrderDTO> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Service order payload to create",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ServiceOrderDTO.class))
            )
            @RequestBody ServiceOrderDTO serviceOrder);

    @Operation(
            summary = "Find all ServiceOrders",
            description = "Returns a paginated list of registered service orders.",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ServiceOrderDTO.class)
                            )
                    ),
                    @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<Page<ServiceOrderDTO>> findAllServices(
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    );

    @Operation(
            summary = "Find a specific ServiceOrder by id",
            description = "Returns a single service order matching the provided numeric ID.",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ServiceOrderDTO.class)
                            )
                    ),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<ServiceOrderDTO> findById(
            @Parameter(description = "Service order ID", example = "1", required = true)
            @PathVariable("id") Long id);

    @Operation(
            summary = "Find ServiceOrders by date",
            description = "Returns a paginated list of service orders created on the specified date (dd-MM-yyyy).",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ServiceOrderDTO.class)
                            )
                    ),
                    @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<Page<ServiceOrderDTO>> findOrderByDate(
            @Parameter(description = "Order date in dd-MM-yyyy format", example = "18-12-2026", required = true)
            @RequestParam
            @DateTimeFormat(pattern = "dd-MM-yyyy")
            LocalDate date,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    );

    @Operation(
            summary = "Find ServiceOrders by month",
            description = "Returns all service orders in the specified month and year (MM-yyyy).",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    array = @ArraySchema(schema = @Schema(implementation = ServiceOrderDTO.class))
                            )
                    ),
                    @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<Page<ServiceOrderDTO>> findOrderByMonth(
            @Parameter(description = "Month and year in MM-yyyy format", example = "12-2026", required = true)
            @RequestParam
            @DateTimeFormat(pattern = "MM-yyyy")
            YearMonth month,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    );

    @Operation(
            summary = "Find ServiceOrder by protocol",
            description = "Returns a single service order matching the provided protocol."
    )
    ResponseEntity<ServiceOrderDTO> findByProtocol(
            @Parameter(description = "Protocol identifier", example = "OS-2026-0001", required = true)
            @PathVariable String protocol);

    @Operation(
            summary = "Find ServiceOrders by status",
            description = "Returns a paginated list of service orders filtered by status.",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ServiceOrderDTO.class)
                            )
                    ),
                    @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<Page<ServiceOrderDTO>> findByStatus(
            @Parameter(description = "Service order status", example = "RECEIVED", required = true)
            @RequestParam ServiceOrderStatus status,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    );

    @Operation(
            summary = "Update a ServiceOrder",
            description = "Updates an existing service order and returns the updated representation.",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = ServiceOrderDTO.class)
                            )
                    ),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<ServiceOrderDTO> updateOrder(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated service order payload",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ServiceOrderDTO.class))
            )
            @RequestBody ServiceOrderDTO serviceOrder);

    @Operation(
            summary = "Delete a ServiceOrder by protocol",
            description = "Removes a service order identified by its protocol code.",
            responses = {
                    @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<Void> deleteOrder(
            @Parameter(description = "Protocol identifier", example = "OS-2026-0001", required = true)
            @PathVariable String protocol);
}
