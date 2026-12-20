package EDU.POLYTECH.ds_web5_smida_hamdi.service;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.StudentClubsDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.StudentRequest;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Classroom;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Club;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Student;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.ClassroomRepository;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.ClubRepository;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final ClassroomRepository classroomRepository;
    private final ClubRepository clubRepository;

    public StudentService(StudentRepository studentRepository, ClassroomRepository classroomRepository,
                          ClubRepository clubRepository) {
        this.studentRepository = studentRepository;
        this.classroomRepository = classroomRepository;
        this.clubRepository = clubRepository;
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Etudiant " + id + " introuvable"));
    }

    private Club findClub(Long id) {
        return clubRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Club " + id + " introuvable"));
    }

    public Student create(StudentRequest request) {
        Classroom classroom = classroomRepository.findById(request.classroomId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Classe " + request.classroomId() + " introuvable"));
        Student student = new Student();
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setClassroom(classroom);
        return studentRepository.save(student);
    }

    @Transactional
    public Student addClub(Long id, Long clubId) {
        Student student = findStudent(id);
        Club club = findClub(clubId);
        if (student.getClubs().stream().anyMatch(c -> c.getId().equals(clubId))) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "L'etudiant est deja membre de ce club");
        }
        student.getClubs().add(club);
        return studentRepository.save(student);
    }

    @Transactional
    public Student removeClub(Long id, Long clubId) {
        Student student = findStudent(id);
        findClub(clubId);
        if (!student.getClubs().removeIf(c -> c.getId().equals(clubId))) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "L'etudiant n'est pas membre de ce club");
        }
        return studentRepository.save(student);
    }

    public long count() {
        return studentRepository.count();
    }

    public long countInClubs() {
        return studentRepository.countInClubs();
    }

    public StudentClubsDTO best() {
        return studentRepository.findStudentsOrderByNbClubsDesc().stream().findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aucun etudiant en base"));
    }

    @Transactional(readOnly = true)
    public List<Club> clubsOf(Long id) {
        return List.copyOf(findStudent(id).getClubs());
    }
}
