package ma.gov.projetmicroservice.mappers;

import javax.annotation.processing.Generated;
import ma.gov.projetmicroservice.dtos.CourseDto;
import ma.gov.projetmicroservice.entities.CourseEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-03T21:02:02+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (Oracle Corporation)"
)
@Component
public class CourseMapperImpl implements CourseMapper {

    @Override
    public CourseDto toDTO(CourseEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CourseDto courseDto = new CourseDto();

        courseDto.setId( entity.getId() );
        courseDto.setLabel( entity.getLabel() );
        courseDto.setHours( entity.getHours() );

        return courseDto;
    }

    @Override
    public CourseEntity toEntity(CourseDto dto) {
        if ( dto == null ) {
            return null;
        }

        CourseEntity courseEntity = new CourseEntity();

        courseEntity.setId( dto.getId() );
        courseEntity.setLabel( dto.getLabel() );
        courseEntity.setHours( dto.getHours() );

        return courseEntity;
    }
}
