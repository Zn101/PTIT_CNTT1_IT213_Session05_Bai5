package btvn.it213_ss6_ex5.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {

    @Async("taskExecutor")
    public void writeAuditLog(String toAccount, double amount) {
        String threadName = Thread.currentThread().getName();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUser = (auth != null) ? auth.getName() : "ANONYMOUS / NULL";

        System.out.println("[" + threadName + "] Audit log: transaction initiated by user [" + currentUser + "]");

        // Giả lập tiến trình ghi Audit Log tốn thời gian (2s)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Audit log recording interrupted: " + e.getMessage());
        }

        System.out.println("[" + threadName + "] Audit log successfully written to database for transaction to account " + toAccount + " with amount " + amount);
    }
}
