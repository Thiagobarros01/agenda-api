package thiagosbarros.com.agendaapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import thiagosbarros.com.agendaapi.dto.TaskCreateDTO;
import thiagosbarros.com.agendaapi.dto.TaskResponseDTO;
import thiagosbarros.com.agendaapi.dto.TaskUpdateDTO;
import thiagosbarros.com.agendaapi.enums.Priority;
import thiagosbarros.com.agendaapi.enums.Status;
import thiagosbarros.com.agendaapi.exception.NotFoundException;
import thiagosbarros.com.agendaapi.mapper.TaskMapper;
import thiagosbarros.com.agendaapi.model.Task;
import thiagosbarros.com.agendaapi.repository.TaskRepository;
import thiagosbarros.com.agendaapi.service.TaskService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponseDTO create(TaskCreateDTO dto) {
        Task task = taskRepository.save(TaskMapper.toEntity(dto));
        return TaskMapper.toResponse(task);
    }

    @Override
    public TaskResponseDTO update(Long id, TaskUpdateDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Task "+ id + " not found!"));
        TaskMapper.merge(dto, task);
        return TaskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        if (!taskRepository.existsById(id)) throw new NotFoundException("Task " + id + " not found!");
        taskRepository.deleteById(id);
    }

    @Override
    public TaskResponseDTO getById(Long id) {
        return taskRepository.findById(id)
                .map(TaskMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Task " + id + " not found!"));
    }

    @Override
    public Page<TaskResponseDTO> search(String q, Status status, Priority priority, LocalDateTime dueFrom, LocalDateTime dueTo, Pageable pageable) {
        return null;
    }

    @Override
    public List<TaskResponseDTO> getAll() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(TaskMapper::toResponse).collect(Collectors.toList());
    }
}
