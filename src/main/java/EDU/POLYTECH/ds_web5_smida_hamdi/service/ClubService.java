package EDU.POLYTECH.ds_web5_smida_hamdi.service;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubCountDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubMembersDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Club;
import EDU.POLYTECH.ds_web5_smida_hamdi.repository.ClubRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClubService {

    private final ClubRepository clubRepository;

    public ClubService(ClubRepository clubRepository) {
        this.clubRepository = clubRepository;
    }

    public Club create(Club club) {
        club.setId(null);
        return clubRepository.save(club);
    }

    public long count() {
        return clubRepository.count();
    }

    public ClubMembersDTO best() {
        return clubRepository.findClubsOrderByMembersDesc().stream().findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aucun club en base"));
    }

    public ClubMembersDTO worst() {
        return clubRepository.findClubsOrderByMembersAsc().stream().findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aucun club en base"));
    }

    public long countStudents(Long id) {
        if (!clubRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Club " + id + " introuvable");
        }
        return clubRepository.countMembers(id);
    }

    public List<ClubCountDTO> countStudentsByClub() {
        return clubRepository.countMembersByClub();
    }
}
