package br.com.issler.azura_api.database.converters;

import br.com.issler.azura_api.contracts.PaymentFailureReasonType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PaymentFailureReasonConverter implements AttributeConverter<PaymentFailureReasonType, String> {

    @Override
    public String convertToDatabaseColumn(PaymentFailureReasonType attribute) {
        return attribute != null ? attribute.name() : null;
    }

    @Override
    public PaymentFailureReasonType convertToEntityAttribute(String dbData) {
        if(dbData == null) return null;

        return PaymentFailureReasonType.fromName(dbData);
    }
}
