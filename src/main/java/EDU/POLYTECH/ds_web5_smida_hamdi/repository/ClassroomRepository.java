package EDU.POLYTECH.ds_web5_smida_hamdi.repository;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomCountDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomParticipantsDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Classroom;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ClassroomRepository extends CrudRepository<Classroom, Long> {

    @Query("SELECT new EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomParticipantsDTO(cl, COUNT(DISTINCT s)) " +
            "FROM Classroom cl JOIN cl.students s JOIN s.clubs c " +
            "GROUP BY cl ORDER BY COUNT(DISTINCT s) DESC, cl.id ASC")
    List<ClassroomParticipantsDTO> findClassroomsOrderByParticipantsDesc();

    @Query("SELECT new EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomCountDTO(cl.name, COUNT(DISTINCT s)) " +
            "FROM Classroom cl JOIN cl.students s JOIN s.clubs c " +
            "GROUP BY cl.id, cl.name ORDER BY cl.id")
    List<ClassroomCountDTO> countParticipantsByClassroom();
}
