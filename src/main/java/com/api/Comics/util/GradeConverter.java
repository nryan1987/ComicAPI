package com.api.Comics.util;

import com.api.Comics.constants.Grade;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class GradeConverter implements AttributeConverter<Grade, String> {
    @Override
    public String convertToDatabaseColumn(Grade attribute) {
        return attribute.toString();
    }

    @Override
    public Grade convertToEntityAttribute(String dbData) {
        return Grade.fromDescription(dbData);
    }
}
