package org.example.micoachat.web;


import org.example.micoachat.dto.AchatReqDto;
import org.example.micoachat.dto.AchatResDto;
import org.example.micoachat.mapper.AchatMapper;
import org.example.micoachat.services.AchatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/achats")
public class AchatController {

    final AchatService achatService;
    final AchatMapper mapper;

    public AchatController(AchatService achatService, AchatMapper mapper) {
        this.achatService = achatService;
        this.mapper = mapper;
    }


    @GetMapping("/{id}")
    public AchatResDto findById(@PathVariable Long id) {
        return achatService.getAchatById(id);
    }

    @PostMapping("/add")
    public AchatResDto add(@RequestBody AchatReqDto achat) {

        return achatService.addAchat(achat);
    }
    @PutMapping("/{id}")
    public AchatResDto update(@PathVariable Long id, @RequestBody AchatReqDto achat) {
        return achatService.updateAchat(id, achat);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        achatService.deleteAchat(id);

    }
}

