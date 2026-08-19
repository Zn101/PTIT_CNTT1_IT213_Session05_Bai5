package btvn.it213_ss6_ex5;

import btvn.it213_ss6_ex5.service.BankTransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;

@SpringBootApplication
public class It213Ss6Ex5Application {

    public static void main(String[] args) {
        SpringApplication.run(It213Ss6Ex5Application.class, args);
    }

    @Bean
    public CommandLineRunner demoRunner(BankTransactionService bankTransactionService) {
        return args -> {
            System.out.println("=========================================================================");
            System.out.println(">>> DEMO XỬ LÝ GIAO DỊCH BẤT ĐỒNG BỘ & QUẢN LÝ SECURITY CONTEXT <<<");
            System.out.println("=========================================================================");

            // 1. Giả lập đăng nhập người dùng trên luồng chính (Main/Request Thread)
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                    "user_rikkeipay_01",
                    "password123",
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
            );
            SecurityContextHolder.getContext().setAuthentication(auth);
            
            System.out.println("[" + Thread.currentThread().getName() + "] Current Security Context User: " 
                    + SecurityContextHolder.getContext().getAuthentication().getName());

            // 2. Đo thời gian thực thi của luồng API chính
            long startTime = System.currentTimeMillis();
            
            bankTransactionService.executeTransfer("ACC_987654321", 1500000.0);
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            System.out.println("[" + Thread.currentThread().getName() + "] API Response sent to client in: " + duration + " ms");
            System.out.println("-------------------------------------------------------------------------");

            // Chờ luồng bất đồng bộ (2000ms) hoàn thành ghi Audit Log trước khi ứng dụng kết thúc
            Thread.sleep(2500);

            // Clear context
            SecurityContextHolder.clearContext();
            System.out.println("=========================================================================");
            System.out.println(">>> HOÀN THÀNH DEMO <<<");
            System.out.println("=========================================================================");
        };
    }
}
