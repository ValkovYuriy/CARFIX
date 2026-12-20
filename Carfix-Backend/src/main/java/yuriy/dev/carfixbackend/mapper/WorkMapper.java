package yuriy.dev.carfixbackend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import yuriy.dev.carfixbackend.dto.WorkDto;
import yuriy.dev.carfixbackend.model.Work;
import yuriy.dev.carfixbackend.util.ImageConverter;


@Mapper(componentModel = "spring")
public interface WorkMapper {

    @Mapping(target = "imageBase64",source = "image",qualifiedByName = "toBase64")
    WorkDto toDto(Work work);

    @Mapping(target = "image",source = "imageBase64",qualifiedByName = "toByteArray")
    Work toWork(WorkDto workDto);

    @Named("toBase64")
    default String toBase64(byte[] imageBytes) {
        return ImageConverter.toBase64(imageBytes);
    }

    @Named("toByteArray")
    default byte[] toByteArray(String base64String) {
        return ImageConverter.toByteArray(base64String);
    }
}
