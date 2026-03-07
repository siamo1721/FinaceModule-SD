import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.dto.CreateOperationRequest;
import org.example.factory.OperationFactory;
import org.example.factory.impl.OperationFactoryImpl;
import org.example.mapper.OperationMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class OperationFactoryTest {

    private OperationFactory factory;

    @BeforeEach
    void setup() {
        OperationMapper mapper = Mappers.getMapper(OperationMapper.class);
        factory = new OperationFactoryImpl(mapper);
    }

    @Test
    void shouldCreateOperation() {

        CreateOperationRequest request = new CreateOperationRequest();

        request.setType(OperationType.INCOME);
        request.setAccountId(UUID.randomUUID());
        request.setAmount(BigDecimal.valueOf(100));
        request.setDate(LocalDate.now());
        request.setDescription("salary");
        request.setCategoryId(UUID.randomUUID());

        Operation operation = factory.create(request);

        assertNotNull(operation);
        assertEquals(request.getAmount(), operation.getAmount());
        assertEquals(request.getDescription(), operation.getDescription());
    }
}
