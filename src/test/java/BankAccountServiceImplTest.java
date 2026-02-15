import org.example.domain.BankAccount;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.BankAccountRepository;
import org.example.repository.OperationRepository;
import org.example.service.BankAccountServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BankAccountServiceImplTest {

    @Mock
    private BankAccountRepository bankRepo;

    @Mock
    private OperationRepository operationRepo;

    @InjectMocks
    private BankAccountServiceImpl accountService;

    private BankAccount account;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        account = new BankAccount(UUID.randomUUID(), "Счёт 1", BigDecimal.ZERO);
    }

    @Test
    void create_shouldSaveAccount() {
        BankAccount created = accountService.create("Счёт 1");
        assertNotNull(created.getId());
        assertEquals("Счёт 1", created.getNameAccount());
        verify(bankRepo, times(1)).save(created);
    }

    @Test
    void getById_existingAccount_shouldReturn() {
        when(bankRepo.findById(account.getId())).thenReturn(Optional.of(account));
        BankAccount result = accountService.getById(account.getId());
        assertEquals(account, result);
    }

    @Test
    void recalculateBalance_shouldUpdateBalance() {
        when(bankRepo.findById(account.getId())).thenReturn(Optional.of(account));

        Operation op1 = new Operation(UUID.randomUUID(), OperationType.INCOME, account.getId(), new BigDecimal("1000"), null, "test", UUID.randomUUID());
        Operation op2 = new Operation(UUID.randomUUID(), OperationType.EXPENSE, account.getId(), new BigDecimal("300"), null, "test", UUID.randomUUID());
        when(operationRepo.findByAccountId(account.getId())).thenReturn(Arrays.asList(op1, op2));

        accountService.recalculateBalance(account.getId());

        assertEquals(new BigDecimal("700"), account.getBalance());
        verify(bankRepo).save(account);
    }

    @Test
    void delete_existingAccount_shouldCallRepo() {
        when(bankRepo.deleteById(account.getId())).thenReturn(Optional.of(account));
        Optional<BankAccount> deleted = accountService.delete(account.getId());
        assertTrue(deleted.isPresent());
        verify(bankRepo).deleteById(account.getId());
    }
}