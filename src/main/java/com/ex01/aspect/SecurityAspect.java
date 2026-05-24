package com.ex01.aspect;

import com.ex01.security.UserContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
        execution(* com.ex01.service.*.deleteProduct(..))
    """)
    public void checkAdmin() {

        String role = UserContext.getCurrentRole();

        if (!"ADMIN".equals(role)) {
            throw new SecurityException(
                    "Chi Admin moi duoc xoa"
            );
        }
    }
}
