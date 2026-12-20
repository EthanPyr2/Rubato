package com.ethan.rubato.repertoire.mapper;

import com.ethan.rubato.repertoire.dto.ComposerResponse;
import com.ethan.rubato.repertoire.entity.Composer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ComposerMapper {
    ComposerResponse composerToResponse(Composer composer);
}
