import org.example.domain.OperationType;
import org.example.dto.CreateOperationRequest;
import org.example.facade.OperationFacade;
import org.example.service.OperationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class FinanceFacadeTest {

    private OperationService operationService;
    private OperationFacade facade;

    @BeforeEach
    void setup() {
        operationService = mock(OperationService.class);
        facade = new OperationFacade(operationService);
    }

    @Test
    void shouldCreateOperationViaFacade() {

        CreateOperationRequest request = new CreateOperationRequest();

        request.setType(OperationType.INCOME);
        request.setAccountId(UUID.randomUUID());
        request.setAmount(BigDecimal.valueOf(100));
        request.setDate(LocalDate.now());
        request.setDescription("salary");
        request.setCategoryId(UUID.randomUUID());

        facade.create(request);

        verify(operationService).create(request);
    }
}