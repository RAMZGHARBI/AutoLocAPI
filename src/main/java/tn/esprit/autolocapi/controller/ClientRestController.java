package tn.esprit.autolocapi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.service.IClientService;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientRestController {

    private final IClientService clientService;

    @PostMapping
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.ajouterClientDto(dto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto getClient(@PathVariable Long id) {
        return clientService.getClientDtoById(id);
    }
}