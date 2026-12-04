package co.boleteriacentral.boleteria_api.dto;

import java.util.Map;

public record ErrorResponse(int status, String mensaje, Map<String, String> campos) {
}
