package ma.gov.projetmicroservice.mappers;

import javax.annotation.processing.Generated;
import ma.gov.projetmicroservice.dtos.UserDto;
import ma.gov.projetmicroservice.entities.UserEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-03T21:02:02+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserEntity toEntity(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        UserEntity userEntity = new UserEntity();

        userEntity.setId( userDto.getId() );
        userEntity.setName( userDto.getName() );
        userEntity.setLogin( userDto.getLogin() );
        userEntity.setPassword( userDto.getPassword() );

        return userEntity;
    }

    @Override
    public UserDto toDto(UserEntity userEntity) {
        if ( userEntity == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( userEntity.getId() );
        userDto.setName( userEntity.getName() );
        userDto.setLogin( userEntity.getLogin() );
        userDto.setPassword( userEntity.getPassword() );

        return userDto;
    }
}
