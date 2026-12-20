package EDU.POLYTECH.ds_web5_smida_hamdi.controller;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.MyApiResponse;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.StudentClubsDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.StudentRequest;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Club;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Student;
import EDU.POLYTECH.ds_web5_smida_hamdi.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Students", description = "Gestion des etudiants et statistiques")
@SecurityRequirement(name = "bearerAuth")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "Creer un etudiant (classroomId dans le body)")
    @PostMapping
    public ResponseEntity<MyApiResponse<Student>> create(@Valid @RequestBody StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MyApiResponse.success("Etudiant cree", studentService.create(request)));
    }

    @Operation(summary = "Inscrire un etudiant a un club (409 s'il est deja membre)")
    @PostMapping("/{id}/clubs/{clubId}")
    public MyApiResponse<Student> addClub(@PathVariable Long id, @PathVariable Long clubId) {
        return MyApiResponse.success("Etudiant inscrit au club", studentService.addClub(id, clubId));
    }

    @Operation(summary = "Desinscrire un etudiant d'un club")
    @DeleteMapping("/{id}/clubs/{clubId}")
    public MyApiResponse<Student> removeClub(@PathVariable Long id, @PathVariable Long clubId) {
        return MyApiResponse.success("Etudiant desinscrit du club", studentService.removeClub(id, clubId));
    }

    @Operation(summary = "S1 - Nombre total d'etudiants")
    @GetMapping("/count")
    public MyApiResponse<Long> count() {
        return MyApiResponse.success("Nombre total d'etudiants", studentService.count());
    }

    @Operation(summary = "S2 - Nombre d'etudiants inscrits a au moins un club")
    @GetMapping("/in-clubs/count")
    public MyApiResponse<Long> countInClubs() {
        return MyApiResponse.success("Nombre d'etudiants inscrits a au moins un club", studentService.countInClubs());
    }

    @Operation(summary = "S3 - Meilleur etudiant (plus grand nombre de clubs)")
    @GetMapping("/best")
    public MyApiResponse<StudentClubsDTO> best() {
        return MyApiResponse.success("Etudiant inscrit au plus grand nombre de clubs", studentService.best());
    }

    @Operation(summary = "C6 - Liste des clubs d'un etudiant")
    @GetMapping("/{id}/clubs")
    public MyApiResponse<List<Club>> clubsOf(@PathVariable Long id) {
        return MyApiResponse.success("Clubs de l'etudiant " + id, studentService.clubsOf(id));
    }
}
