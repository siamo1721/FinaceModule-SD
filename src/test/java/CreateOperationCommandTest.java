import org.example.command.Command;
import org.example.command.CreateOperationCommand;
import org.example.domain.OperationType;
import org.example.dto.CreateOperationRequest;
import org.example.facade.OperationFacade;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class CreateOperationCommandTest {

    @Test
    void shouldExecuteCommand() {

        OperationFacade facade = mock(OperationFacade.class);

        CreateOperationRequest request = new CreateOperationRequest();

        request.setType(OperationType.INCOME);
        request.setAccountId(UUID.randomUUID());
        request.setAmount(BigDecimal.valueOf(100));
        request.setDate(LocalDate.now());
        request.setDescription("salary");
        request.setCategoryId(UUID.randomUUID());

        Command command = new CreateOperationCommand(facade, request);

        command.execute();

        verify(facade).create(request);
    }
}