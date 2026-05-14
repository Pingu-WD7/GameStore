package org.example.gamestore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DesenvolvedoraRequestDTO(
        @NotBlank(message = "Preencha o nome")
        String nome,

        @NotBlank(message = "Preencha o pais")
        String pais,

        @NotNull(message = "Preencha o ano de fundacao")
        Integer anoFundacao

) {

}
