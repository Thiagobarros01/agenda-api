package thiagosbarros.com.agendaapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import thiagosbarros.com.agendaapi.enums.Priority;
import thiagosbarros.com.agendaapi.enums.Status;

import java.time.LocalDateTime;

public record TaskCreateDTO(
        @NotBlank(message = "título é obrigatório")
        @Size(max = 120)
        String title,
        @Size(max = 400)
        String description,
        Status status,
        Priority priority,
        LocalDateTime dueAt,
        LocalDateTime remindAt
) {
}
