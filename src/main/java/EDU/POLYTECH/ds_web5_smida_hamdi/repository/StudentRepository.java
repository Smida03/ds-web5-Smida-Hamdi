package EDU.POLYTECH.ds_web5_smida_hamdi.repository;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.StudentClubsDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Student;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface StudentRepository extends CrudRepository<Student, Long> {

    @Query("SELECT COUNT(DISTINCT s) FROM Student s JOIN s.clubs c")
    long countInClubs();

    @Query("SELECT new EDU.POLYTECH.ds_web5_smida_hamdi.dto.StudentClubsDTO(s, COUNT(c)) " +
            "FROM Student s LEFT JOIN s.clubs c GROUP BY s ORDER BY COUNT(c) DESC, s.id ASC")
    List<StudentClubsDTO> findStudentsOrderByNbClubsDesc();

    @Query("SELECT DISTINCT s FROM Student s JOIN s.clubs c ORDER BY s.id")
    List<Student> findParticipants();
}
