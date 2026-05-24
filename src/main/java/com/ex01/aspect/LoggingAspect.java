package com.ex01.aspect;

import com.ex01.model.entity.InventoryLog;
import com.ex01.repository.InventoryLogRepository;
import com.ex01.security.UserContext;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("""
        execution(* com.ex01.service.*.stockIn(..))
        && args(sku, quantity)
    """)
    public void logStockIn(
            String sku,
            Integer quantity) {

        saveLog("STOCK_IN", sku, quantity);
    }

    @AfterReturning("""
        execution(* com.ex01.service.*.stockOut(..))
        && args(sku, quantity)
    """)
    public void logStockOut(
            String sku,
            Integer quantity) {

        saveLog("STOCK_OUT", sku, quantity);
    }

    private void saveLog(
            String action,
            String sku,
            Integer quantity) {

        InventoryLog log = new InventoryLog();

        log.setTimeStamp(LocalDateTime.now());
        log.setUsername(UserContext.getCurrentUser());
        log.setAction(action);

        log.setDetail(
                "Quantity changed: " + quantity
                        + ", SKU: " + sku
        );

        logRepository.save(log);
    }
}
