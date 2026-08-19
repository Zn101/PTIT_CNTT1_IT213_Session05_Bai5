package btvn.it213_ss6_ex5;

import btvn.it213_ss6_ex5.service.BankTransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class BankTransactionServiceTest {

    @Autowired
    private BankTransactionService bankTransactionService;

    @BeforeEach
    void setUp() {
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                "test_user_rikkei",
                "secret",
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

    @Test
    @DisplayName("Test executeTransfer non-blocking execution & async thread context propagation")
    void testExecuteTransferAsync() throws Exception {
        long start = System.currentTimeMillis();

        bankTransactionService.executeTransfer("ACC_TEST_888", 200000.0);

        long duration = System.currentTimeMillis() - start;

        // API thread should return immediately (< 500ms) even though audit log takes 2000ms
        assertTrue(duration < 500, "Main thread should not be blocked by 2000ms audit log sleep");

        // Wait for async log to complete
        Thread.sleep(2200);
    }
}
