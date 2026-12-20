package EDU.POLYTECH.ds_web5_smida_hamdi.controller;

import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomCountDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.ClassroomParticipantsDTO;
import EDU.POLYTECH.ds_web5_smida_hamdi.dto.MyApiResponse;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Classroom;
import EDU.POLYTECH.ds_web5_smida_hamdi.entity.Student;
import EDU.POLYTECH.ds_web5_smida_hamdi.service.ClassroomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/classrooms")
@Tag(name = "Classrooms", description = "Gestion des classes et statistiques")
@SecurityRequirement(name = "bearerAuth")
public class ClassroomController {

    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @Operation(summary = "Creer une classe")
    @PostMapping
    public ResponseEntity<MyApiResponse<Classroom>> create(@Valid @RequestBody Classroom classroom) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MyApiResponse.success("Classe creee", classroomService.create(classroom)));
    }

    @Operation(summary = "K1 - Meilleure classe (max d'etudiants participant a des clubs)")
    @GetMapping("/best")
    public MyApiResponse<ClassroomParticipantsDTO> best() {
        return MyApiResponse.success("Classe ayant le plus d'etudiants participant a des clubs", classroomService.best());
    }

    @Operation(summary = "K2 - Nombre d'etudiants participant a des clubs, par classe")
    @GetMapping("/club-participants/count")
    public MyApiResponse<List<ClassroomCountDTO>> countParticipants() {
        return MyApiResponse.success("Nombre de participants par classe", classroomService.countParticipants());
    }

    @Operation(summary = "K3 - Liste des etudiants participant a des clubs, par classe")
    @GetMapping("/club-participants")
    public MyApiResponse<Map<String, List<Student>>> participants() {
        return MyApiResponse.success("Participants par classe", classroomService.participants());
    }
}
