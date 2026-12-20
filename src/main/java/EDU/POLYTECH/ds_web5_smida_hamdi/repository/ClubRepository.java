package EDU.POLYTECH.ds_web5_smida_hamdi.repository;

import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Club;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ClubRepository extends CrudRepository<Club, Long> {

    @Query("SELECT c.name, COUNT(m) FROM Club c LEFT JOIN c.members m GROUP BY c.id, c.name ORDER BY COUNT(m) DESC")
    List<Object[]> countMembersByClub();
}
