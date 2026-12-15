package com.luudinhtam.coffee.security;

import com.luudinhtam.coffee.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.support.RequestContextUtils;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // Because preHandle has a parameter handler is an Object, so I have to check
        // Why check? Interceptor run for ALL requests from DispatcherServlet, not only for request to method in Controller
        // handler could be HandlerMethod: @GetMapping, @PostMapping,...
        //                  ResourceHttpRequestHandler: request to static file: css,js,image,...
        // Must be Controller Methods
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;

        // Annotation on method has higher priority than on class
        // Find and read annotation by Reflection
        // Find on Method first - Priority
        RequireLogin requireLogin = handlerMethod.getMethodAnnotation(RequireLogin.class);

        // Find on Class
        if(requireLogin == null){
            requireLogin = handlerMethod.getBeanType().getAnnotation(RequireLogin.class);
        }

        // Public page, doesn't allow login
        if(requireLogin == null){
            return true;
        }

        // Check for authenticated user
        Account account = (Account) request.getSession().getAttribute("account");
        if(account == null){
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        // Check role (ANY means only need to be logged in)
        // Have a specific role? AND role of account != required role?
        //          True                        True                    => Block

        if (requireLogin.role() != Role.ANY && account.getRole() != requireLogin.role().getValue()) {
            String redirectUrl = request.getContextPath() + "/products"; // Redirect back to .../products

            // Same as redirectAttributes.addFlashAttribute() but in interceptor
            RequestContextUtils.getOutputFlashMap(request).put("message", requireLogin.message()); // Put message into flash map
            RequestContextUtils.saveOutputFlashMap(redirectUrl, request, response); // Save flash map,

            response.sendRedirect(redirectUrl);
            return false;
        }

        return true;

    }
}
