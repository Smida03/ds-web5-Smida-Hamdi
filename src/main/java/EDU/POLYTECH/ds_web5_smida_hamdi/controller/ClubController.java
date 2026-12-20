package EDU.POLYTECH.ds_web5_smida_hamdi.controller;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubCountDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClubMembersDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.MyApiResponse;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Club;
import EDU.POLYTECH.ds_web5_smida_hamdi.service.ClubService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clubs")
@Tag(name = "Clubs", description = "Gestion des clubs et statistiques")
@SecurityRequirement(name = "bearerAuth")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @Operation(summary = "Creer un club")
    @PostMapping
    public ResponseEntity<MyApiResponse<Club>> create(@Valid @RequestBody Club club) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MyApiResponse.success("Club cree", clubService.create(club)));
    }

    @Operation(summary = "C1 - Nombre total de clubs")
    @GetMapping("/count")
    public MyApiResponse<Long> count() {
        return MyApiResponse.success("Nombre total de clubs", clubService.count());
    }

    @Operation(summary = "C2 - Club ayant le plus d'adherents")
    @GetMapping("/best")
    public MyApiResponse<ClubMembersDTO> best() {
        return MyApiResponse.success("Club ayant le plus d'adherents", clubService.best());
    }

    @Operation(summary = "C3 - Club ayant le moins d'adherents (un club a 0 membre compte)")
    @GetMapping("/worst")
    public MyApiResponse<ClubMembersDTO> worst() {
        return MyApiResponse.success("Club ayant le moins d'adherents", clubService.worst());
    }

    @Operation(summary = "C4 - Nombre d'etudiants d'un club (404 si club inconnu)")
    @GetMapping("/{id}/students-count")
    public MyApiResponse<Long> countStudents(@PathVariable Long id) {
        return MyApiResponse.success("Nombre d'etudiants du club " + id, clubService.countStudents(id));
    }

    @Operation(summary = "C5 - Nombre d'etudiants par club")
    @GetMapping("/students-count")
    public MyApiResponse<List<ClubCountDTO>> countStudentsByClub() {
        return MyApiResponse.success("Nombre d'etudiants par club", clubService.countStudentsByClub());
    }
}
