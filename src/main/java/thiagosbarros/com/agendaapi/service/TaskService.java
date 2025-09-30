package thiagosbarros.com.agendaapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import thiagosbarros.com.agendaapi.dto.TaskCreateDTO;
import thiagosbarros.com.agendaapi.dto.TaskResponseDTO;
import thiagosbarros.com.agendaapi.dto.TaskUpdateDTO;
import thiagosbarros.com.agendaapi.enums.Priority;
import thiagosbarros.com.agendaapi.enums.Status;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskService {
    TaskResponseDTO create(TaskCreateDTO dto);
    TaskResponseDTO update(Long id, TaskUpdateDTO dto);
    void delete(Long id);
    TaskResponseDTO getById(Long id);
    Page<TaskResponseDTO> search(String q, Status status, Priority priority, LocalDateTime dueFrom, LocalDateTime dueTo, Pageable pageable);

    List<TaskResponseDTO> getAll();
}
