package org.example.gamestore.service;

import org.example.gamestore.dto.DesenvolvedoraRequestDTO;
import org.example.gamestore.dto.DesenvolvedoraResponseDTO;
import org.example.gamestore.model.Desenvolvedora;
import org.example.gamestore.repository.DesenvolvedoraRepository;
import org.springframework.stereotype.Service;

@Service
public class DesenvolvedoraService {

    private final DesenvolvedoraRepository repository;

    public DesenvolvedoraService(DesenvolvedoraRepository repository){
        this.repository = repository;
    }

    private DesenvolvedoraResponseDTO toResponseDTO(Desenvolvedora desenvolvedora){
        return new DesenvolvedoraResponseDTO(
                desenvolvedora.getId(),
                desenvolvedora.getNome(),
                desenvolvedora.getAnoFundacao(),
                desenvolvedora.getPais()
        );
    }

    private Desenvolvedora toEntity(DesenvolvedoraRequestDTO dto){
        Desenvolvedora desenvolvedora = new Desenvolvedora();

        desenvolvedora.setNome(dto.nome());
        desenvolvedora.setAnoFundacao(dto.anoFundacao());
        desenvolvedora.setPais(dto.pais());

        return desenvolvedora;
    }

    public DesenvolvedoraResponseDTO salvar(DesenvolvedoraRequestDTO dto){
        Desenvolvedora desenvolvedora = toEntity(dto);
        Desenvolvedora salvo = repository.save(desenvolvedora);
        return toResponseDTO(salvo);
    }

    public DesenvolvedoraResponseDTO buscaPorId(Long id) {
        Desenvolvedora desenvolvedora = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Desenvolvedor não encontrado"));
        return toResponseDTO(desenvolvedora);
    }

}
