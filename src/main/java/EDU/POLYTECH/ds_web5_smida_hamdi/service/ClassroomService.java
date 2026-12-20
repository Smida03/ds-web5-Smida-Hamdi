package EDU.POLYTECH.ds_web5_smida_hamdi.service;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomCountDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomParticipantsDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Classroom;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Student;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.ClassroomRepository;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;
    private final StudentRepository studentRepository;

    public ClassroomService(ClassroomRepository classroomRepository, StudentRepository studentRepository) {
        this.classroomRepository = classroomRepository;
        this.studentRepository = studentRepository;
    }

    public Classroom create(Classroom classroom) {
        classroom.setId(null);
        return classroomRepository.save(classroom);
    }

    public ClassroomParticipantsDTO best() {
        return classroomRepository.findClassroomsOrderByParticipantsDesc().stream().findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Aucune classe avec des etudiants participant a des clubs"));
    }

    public List<ClassroomCountDTO> countParticipants() {
        return classroomRepository.countParticipantsByClassroom();
    }

    public Map<String, List<Student>> participants() {
        Map<String, List<Student>> result = new LinkedHashMap<>();
        for (Student student : studentRepository.findParticipants()) {
            result.computeIfAbsent(student.getClassroom().getName(), k -> new ArrayList<>()).add(student);
        }
        return result;
    }
}
