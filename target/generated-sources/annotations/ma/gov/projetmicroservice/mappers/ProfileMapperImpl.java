package ma.gov.projetmicroservice.mappers;

import javax.annotation.processing.Generated;
import ma.gov.projetmicroservice.dtos.ProfileDto;
import ma.gov.projetmicroservice.entities.ProfileEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-03T21:02:02+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (Oracle Corporation)"
)
@Component
public class ProfileMapperImpl implements ProfileMapper {

    @Override
    public ProfileDto toDTO(ProfileEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ProfileDto profileDto = new ProfileDto();

        profileDto.setId( entity.getId() );
        profileDto.setLabel( entity.getLabel() );

        return profileDto;
    }

    @Override
    public ProfileEntity toEntity(ProfileDto dto) {
        if ( dto == null ) {
            return null;
        }

        ProfileEntity profileEntity = new ProfileEntity();

        profileEntity.setId( dto.getId() );
        profileEntity.setLabel( dto.getLabel() );

        return profileEntity;
    }
}
