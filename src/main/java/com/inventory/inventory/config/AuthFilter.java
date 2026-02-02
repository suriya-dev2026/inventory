package com.inventory.inventory.config;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inventory.inventory.model.User;
import com.inventory.inventory.service.AuthService;
import com.inventory.inventory.utility.AppUtility;
import com.inventory.inventory.utility.JwtUtility;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthFilter extends OncePerRequestFilter{

    private final JwtUtility jwtUtility;

    private final AuthService authService;

    public AuthFilter(JwtUtility jwtUtility, AuthService authService) {

        this.jwtUtility = jwtUtility;
        this.authService = authService;
    }
    private static final List<String> PUBLIC_URLS = List.of(
        "/user/register",
        "/user/login"
    );
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException,IOException{
        String requestURI = request.getRequestURI();
        System.out.println("Request URI =" +request.getRequestURI());
        if(PUBLIC_URLS.stream().anyMatch(requestURI::startsWith) || requestURI.contains("user/register")||
            requestURI.contains("user/login")){
                filterChain.doFilter(request,response);
                return;
        }
        // if(requestURI.contains("/api/swagger-ui/**") || requestURI.contains("/api/swagger-ui/index.html") || requestURI.contains("/api/v3/api-docs") ||
        //    requestURI.contains("/api/user/register") || requestURI.contains("/api/user/login")){
        //     System.out.println("Request Uri........." +requestURI);
        //     filterChain.doFilter(request, response);
        //     return;
        // }
        try{
            String accessToken = getJWTFromRequest(request);
            System.out.println("Access Token" +accessToken);
            if(accessToken == null){
                throw new Exception("Invalid request initiated");
            }
            User userInfo = new User();
            userInfo = authService.getUserByUserToken(accessToken);
            System.out.println("User" + userInfo);
            if(userInfo == null){
                throw new Exception("User Account seems inactive. Please try logging in again or Contact Support");
            }
            if(userInfo.getStatus().equals("loggedout")){
                sendError(response, "error","user loggedout from the system", HttpStatus.UNAUTHORIZED);
                // AppUtility.getStatus(response);
                return;
            }
            System.out.println("UserName "+userInfo);
            LocalDateTime expireTime = AppUtility.addTenMinute(300);
            LocalDateTime currDateTime = LocalDateTime.now();
            if(expireTime.isBefore(currDateTime)){
                // HttpServletResponse httpServletResponse = (HttpServletResponse)response;
                // httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                // httpServletResponse.setContentType("application/json");

                // Map<String,Object> errorDetails = new HashMap<>();
                // errorDetails.put("timestamp", LocalDateTime.now().toString());
                // errorDetails.put("status", HttpServletResponse.SC_UNAUTHORIZED);
                // errorDetails.put("error","Token Expired");
                // errorDetails.put("message","your token has expired, please log in again");
                // ObjectMapper mapper = new ObjectMapper();
                // httpServletResponse.getWriter().write(mapper.writeValueAsString(errorDetails));
                sendError(response, "error", "your token has expired, please log in again", HttpStatus.UNAUTHORIZED);
                return;
            }
            letProceedFurther(userInfo, accessToken, filterChain, request, response);   
        }
        catch(Exception e) {
            try{
                e.printStackTrace();
                sendError(response, "error","Unexcepted error occured.please try again", HttpStatus.UNAUTHORIZED);
            }
            catch(Exception ex){
                ex.printStackTrace();
            }
        } 
    }
    private void letProceedFurther(User userInfo, String accessToken,FilterChain filterChain,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException{
        List<GrantedAuthority> authorities =new ArrayList<GrantedAuthority>();
        authorities.add(new SimpleGrantedAuthority("USER"));
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userInfo, accessToken,authorities);
        SecurityContextHolder.getContext().setAuthentication(auth);
        filterChain.doFilter(request, response);
    }

    private void sendError(HttpServletResponse response, String error,String message , HttpStatus webState)throws Exception{
        HttpServletResponse httpServletResponse = (HttpServletResponse)response;
        httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        httpServletResponse.setContentType("application/json");
        Map<String,Object> errorDetails = new HashMap<>();
        errorDetails.put("timestamp", LocalDateTime.now().toString());
        errorDetails.put("status", HttpServletResponse.SC_UNAUTHORIZED);
        errorDetails.put("error",error);
        errorDetails.put("message",message);
        ObjectMapper mapper = new ObjectMapper();
        httpServletResponse.getWriter().write(mapper.writeValueAsString(errorDetails));
    }

    private String getJWTFromRequest(HttpServletRequest request){
        String authToken = request.getHeader("Authorization");
        System.out.println("AuthToken " +authToken);
        if(authToken !=null && StringUtils.hasText(authToken) && authToken.startsWith("Bearer ")) {
            System.out.println("AuthToken is " +authToken);
            return authToken.substring(7, authToken.length());
        }
            return null;
    }
}

    

