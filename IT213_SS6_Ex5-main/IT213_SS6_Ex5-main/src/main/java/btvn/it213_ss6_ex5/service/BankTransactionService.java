package btvn.it213_ss6_ex5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankTransactionService {

    private final AuditLogService auditLogService;

    @Autowired
    public BankTransactionService(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

    public void executeTransfer(String toAccount, double amount) {
        String threadName = Thread.currentThread().getName();
        // Nghiệp vụ xử lý chuyển tiền trong Core Banking DB...
        System.out.println("[" + threadName + "] Core Banking: Transferred " + amount + " to account " + toAccount);

        // Gọi phương thức ghi chép kiểm toán bất đồng bộ qua Spring Bean Proxy của AuditLogService
        auditLogService.writeAuditLog(toAccount, amount);
    }
}
