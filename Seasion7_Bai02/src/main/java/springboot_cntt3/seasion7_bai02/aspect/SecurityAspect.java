package springboot_cntt3.seasion7_bai02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP"; // Giả lập user chỉ là VIP

    @Before("execution(* springboot_cntt3.seasion7_bai02.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException(
                    "TRUY CẬP BỊ TỪ CHỐI! User không có quyền gọi phương thức: "
                            + joinPoint.getSignature().getName()
            );
        }

        System.out.println("User có quyền ADMIN, cho phép thực hiện.");
    }
}