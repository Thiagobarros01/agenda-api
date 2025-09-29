package thiagosbarros.com.agendaapi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import thiagosbarros.com.agendaapi.enums.Priority;
import thiagosbarros.com.agendaapi.enums.Status;

import java.time.LocalDateTime;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        Status status,
        Priority priority,
        LocalDateTime dueAt,
        LocalDateTime remindAt,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm ss")
        LocalDateTime createdAt
) {
}
