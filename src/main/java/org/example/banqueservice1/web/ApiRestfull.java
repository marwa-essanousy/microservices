package org.example.banqueservice1.web;



import org.example.banqueservice1.service.CompteServiceImpl;
import org.example.banqueservice1.dto.RequestCompteDto;
import org.example.banqueservice1.dto.ResponseCompteDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/comptes")
public class ApiRestfull {
    private CompteServiceImpl compteService;

    public ApiRestfull(CompteServiceImpl compteService) {
        this.compteService = compteService;
    }
    @PostMapping
    public ResponseEntity <ResponseCompteDto> add (@RequestBody RequestCompteDto requestCompteDto)
    {
        ResponseCompteDto responseCompteDto =  compteService.Add_Compte(requestCompteDto);
        return ResponseEntity.ok(responseCompteDto);
    }

    @GetMapping
    public ResponseEntity <List<ResponseCompteDto>> getall(){
        List<ResponseCompteDto> compteDtos = compteService.GetAllCompte();
        return ResponseEntity.ok(compteDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity <ResponseCompteDto> get(@PathVariable int id){
        ResponseCompteDto responseCompteDto = compteService.GetCompteByID(id);
        return ResponseEntity.ok(responseCompteDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity <ResponseCompteDto> update(@PathVariable int id, @RequestBody RequestCompteDto requestCompteDto){
        ResponseCompteDto responseCompteDto = compteService.Update_Compte(id, requestCompteDto);
        return ResponseEntity.ok(responseCompteDto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable int id){
        compteService.DeletCompteByID(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/crediter/{id}/{m}")
    public ResponseEntity <ResponseCompteDto> crediter(@PathVariable int id, @PathVariable Double m){
        ResponseCompteDto responseCompteDto = compteService.Crediter(id, m);
        return ResponseEntity.ok(responseCompteDto);
    }

    @PatchMapping("/debiter/{id}/{m}")
    public ResponseEntity <ResponseCompteDto> debiter(@PathVariable int id, @PathVariable Double m){
        ResponseCompteDto responseCompteDto = compteService.Debiter(id, m);
        return ResponseEntity.ok(responseCompteDto);
    }
}
