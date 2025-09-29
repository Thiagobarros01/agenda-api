package thiagosbarros.com.agendaapi.mapper;

import thiagosbarros.com.agendaapi.dto.TaskCreateDTO;
import thiagosbarros.com.agendaapi.dto.TaskResponseDTO;
import thiagosbarros.com.agendaapi.dto.TaskUpdateDTO;
import thiagosbarros.com.agendaapi.model.Task;

public final class TaskMapper {
    private TaskMapper() {}

    public static Task toEntity(TaskCreateDTO dto) {
        return Task.builder()
                .title(dto.title())
                .description(dto.description())
                .status(dto.status())
                .priority(dto.priority())
                .dueAt(dto.dueAt())
                .remindAt(dto.remindAt())
                .build();
    }

    public static void merge(TaskUpdateDTO dto, Task entity) {
        entity.setTitle(dto.title());
        entity.setDescription(dto.description());
        entity.setStatus(dto.status());
        entity.setPriority(dto.priority());
        entity.setDueAt(dto.dueAt());
        entity.setRemindAt(dto.remindAt());
    }

    public static TaskResponseDTO toResponse(Task entity) {
        return new TaskResponseDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getPriority(),
                entity.getDueAt(),
                entity.getRemindAt(),
                entity.getCreatedAt());
    }
}
