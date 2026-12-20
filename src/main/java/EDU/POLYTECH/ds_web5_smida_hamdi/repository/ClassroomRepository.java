package EDU.POLYTECH.ds_web5_smida_hamdi.repository;

import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Classroom;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ClassroomRepository extends CrudRepository<Classroom, Long> {

    @Query("SELECT c.name, COUNT(s) FROM Classroom c LEFT JOIN c.students s GROUP BY c.id, c.name")
    List<Object[]> countStudentsByClassroom();
}
