package EDU.POLYTECH.ds_web5_smida_hamdi.repository;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubCountDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubMembersDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Club;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClubRepository extends CrudRepository<Club, Long> {

    @Query("SELECT new EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubMembersDTO(c, COUNT(m)) " +
            "FROM Club c LEFT JOIN c.members m GROUP BY c ORDER BY COUNT(m) DESC, c.id ASC")
    List<ClubMembersDTO> findClubsOrderByMembersDesc();

    @Query("SELECT new EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubMembersDTO(c, COUNT(m)) " +
            "FROM Club c LEFT JOIN c.members m GROUP BY c ORDER BY COUNT(m) ASC, c.id ASC")
    List<ClubMembersDTO> findClubsOrderByMembersAsc();

    @Query("SELECT COUNT(m) FROM Club c JOIN c.members m WHERE c.id = :id")
    long countMembers(@Param("id") Long id);

    @Query("SELECT new EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubCountDTO(c.name, COUNT(m)) " +
            "FROM Club c LEFT JOIN c.members m GROUP BY c.id, c.name ORDER BY c.id")
    List<ClubCountDTO> countMembersByClub();
}
