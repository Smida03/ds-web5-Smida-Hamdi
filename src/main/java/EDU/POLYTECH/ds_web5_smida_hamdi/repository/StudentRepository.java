package EDU.POLYTECH.ds_web5_smida_hamdi.repository;

import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Student;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface StudentRepository extends CrudRepository<Student, Long> {

    @Query("SELECT s.classroom.level, COUNT(s) FROM Student s GROUP BY s.classroom.level")
    List<Object[]> countStudentsByLevel();
}
