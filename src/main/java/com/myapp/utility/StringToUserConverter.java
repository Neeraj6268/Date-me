package com.myapp.utility;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import com.myapp.dto.UpdateUserProfileDto;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public  class StringToUserConverter  implements Converter<String, UpdateUserProfileDto> {
    private ObjectMapper objectMapper=null;

    @Override
    @SneakyThrows
    public  UpdateUserProfileDto convert(String source) {
        objectMapper=new ObjectMapper();
        return objectMapper.readValue(source, UpdateUserProfileDto.class);
    }

    @Override
    public JavaType getInputType(TypeFactory typeFactory) {
        return null;
    }

    @Override
    public JavaType getOutputType(TypeFactory typeFactory) {
        return null;
    }


}
