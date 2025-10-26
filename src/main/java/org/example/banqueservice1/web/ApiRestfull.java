package org.example.banqueservice1.web;



import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.servers.Server;
import org.example.banqueservice1.service.CompteServiceImpl;
import org.example.banqueservice1.dto.RequestCompteDto;
import org.example.banqueservice1.dto.ResponseCompteDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@OpenAPIDefinition(
        info = @Info(
                title = "API de gestion des Comptes Bancaires",
                version = "1.0",
                description = "Cette API permet de gérer les comptes bancaires : création, mise à jour, suppression et opérations de crédit/débit."
        ),
        servers = @Server(url = "http://localhost:8081")
)
@RestController
@RequestMapping("/v1/comptes")
public class ApiRestfull {
    private CompteServiceImpl compteService;

    public ApiRestfull(CompteServiceImpl compteService) {
        this.compteService = compteService;
    }
    @Operation(
            summary = "Créer un nouveau compte",
            description = "Ajoute un compte bancaire dans le système",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Compte créé avec succès",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class))),
                    @ApiResponse(responseCode = "400", description = "Requête invalide")
            }
    )
    @PostMapping
    public ResponseEntity <ResponseCompteDto> add (@RequestBody RequestCompteDto requestCompteDto)
    {
        ResponseCompteDto responseCompteDto =  compteService.Add_Compte(requestCompteDto);
        return ResponseEntity.ok(responseCompteDto);
    }


    @Operation(
            summary = "Lister tous les comptes",
            description = "Retourne la liste complète des comptes bancaires existants",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class))),
                    @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
            }
    )

    @GetMapping
    public ResponseEntity <List<ResponseCompteDto>> getall(){
        List<ResponseCompteDto> compteDtos = compteService.GetAllCompte();
        return ResponseEntity.ok(compteDtos);
    }

    @Operation(
            summary = "Récupérer un compte par ID",
            description = "Retourne les informations d’un compte bancaire à partir de son identifiant",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Compte trouvé",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class))),
                    @ApiResponse(responseCode = "404", description = "Compte introuvable")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity <ResponseCompteDto> get(@PathVariable int id){
        ResponseCompteDto responseCompteDto = compteService.GetCompteByID(id);
        return ResponseEntity.ok(responseCompteDto);
    }

    @Operation(
            summary = "Mettre à jour un compte",
            description = "Modifie les informations d’un compte existant",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Compte mis à jour avec succès"),
                    @ApiResponse(responseCode = "404", description = "Compte introuvable")
            }
    )

    @PutMapping("/{id}")
    public ResponseEntity <ResponseCompteDto> update(@PathVariable int id, @RequestBody RequestCompteDto requestCompteDto){
        ResponseCompteDto responseCompteDto = compteService.Update_Compte(id, requestCompteDto);
        return ResponseEntity.ok(responseCompteDto);
    }
    @Operation(
            summary = "Supprimer un compte",
            description = "Supprime un compte bancaire à partir de son identifiant",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Compte supprimé avec succès"),
                    @ApiResponse(responseCode = "404", description = "Compte introuvable")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable int id){
        compteService.DeletCompteByID(id);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Créditer un compte",
            description = "Ajoute un montant au solde d’un compte",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Compte crédité avec succès",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class))),
                    @ApiResponse(responseCode = "404", description = "Compte introuvable")
            }
    )

    @PatchMapping("/crediter/{id}/{m}")
    public ResponseEntity <ResponseCompteDto> crediter(@PathVariable int id, @PathVariable Double m){
        ResponseCompteDto responseCompteDto = compteService.Crediter(id, m);
        return ResponseEntity.ok(responseCompteDto);
    }

    @Operation(
            summary = "Débiter un compte",
            description = "Retire un montant du solde d’un compte",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Compte débité avec succès",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class))),
                    @ApiResponse(responseCode = "404", description = "Compte introuvable")
            }
    )
    @PatchMapping("/debiter/{id}/{m}")
    public ResponseEntity <ResponseCompteDto> debiter(@PathVariable int id, @PathVariable Double m){
        ResponseCompteDto responseCompteDto = compteService.Debiter(id, m);
        return ResponseEntity.ok(responseCompteDto);
    }
}
