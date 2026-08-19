package btvn.it213_ss6_ex5.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.security.task.DelegatingSecurityContextAsyncTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncSecurityConfig {

    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(25);
        executor.setThreadNamePrefix("RikkeiPay-Async-");
        executor.initialize();

        // Bọc ThreadPoolTaskExecutor bằng DelegatingSecurityContextAsyncTaskExecutor
        // để truyền SecurityContext từ caller thread sang async thread một cách an toàn
        return new DelegatingSecurityContextAsyncTaskExecutor(executor);
    }
}
