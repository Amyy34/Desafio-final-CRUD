package br.com.amy.desafio_final_crud.model.request;

import br.com.amy.desafio_final_crud.model.enums.GunSizeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PostGunRequest {

    @NotBlank(message = "Nome não pode ser vazio!")
    private String name;

    @NotBlank(message = "Peso não pode ser vazio!")
    private String weight;

    @NotBlank(message = "Calibre não pode ser vazio!")
    private String caliber;

    @NotNull(message = "O tamanho é obrigatório!")
    private GunSizeEnum size;

    private boolean automatic;
}
