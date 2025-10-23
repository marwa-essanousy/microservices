package org.example.banqueservice1.mappers;


import org.example.banqueservice1.entities.Compte;
import org.example.banqueservice1.dto.RequestCompteDto;
import org.example.banqueservice1.dto.ResponseCompteDto;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {
    public Compte DTO_To_Entity(RequestCompteDto ResquestCompteDto){
        Compte compte = new Compte();
        BeanUtils.copyProperties(ResquestCompteDto,compte);
        return compte;

    }
    public ResponseCompteDto Entity_To_DTO(Compte compte){
        ResponseCompteDto responseCompteDto = new ResponseCompteDto();
        BeanUtils.copyProperties(compte,responseCompteDto);
        return responseCompteDto;
    }


}