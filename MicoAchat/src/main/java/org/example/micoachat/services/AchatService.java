package org.example.micoachat.services;

import org.example.micoachat.dto.AchatReqDto;
import org.example.micoachat.dto.AchatResDto;

public interface AchatService {

    AchatResDto getAchatById(Long id);
    AchatResDto addAchat(AchatReqDto achatReqDto);
    AchatResDto updateAchat(Long id, AchatReqDto achatReqDto);
    void deleteAchat(Long id);
}
