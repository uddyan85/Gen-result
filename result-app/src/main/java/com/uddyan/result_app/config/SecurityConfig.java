package com.uddyan.result_app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//        using http security, we will configure the requests.- any endpoints of http requests.

//        http.authorizeHttpRequests(httpRequest->
//        {
//            httpRequest.requestMatchers("admin/add-result").authenticated(); //private
//            httpRequest.requestMatchers("admin/add-result-action").authenticated(); //private
//            httpRequest.anyRequest().permitAll(); //others are public
//        });


      // Using method chaining
//        http.csrf(e -> e.disable());
        http.authorizeHttpRequests(httpRequest->
            httpRequest.requestMatchers("/admin/add-result").authenticated()
            .requestMatchers("/admin/add-result-action").authenticated()
            .anyRequest().permitAll()
        )
//                .formLogin(Customizer.withDefaults()

                //Customize login page
                .formLogin(formLogin->
                                formLogin.loginPage("/user-login")
                                        .loginProcessingUrl("/do-login")
                                        .successForwardUrl("/admin/result-page") //this method will be POST url
                                        .permitAll()

                ).logout(logout->
                        logout.logoutUrl("/user-logout")
                                .logoutSuccessUrl("/user-login?logout")
                                .permitAll()
                        );

        DefaultSecurityFilterChain build = http.build();
        return build;
    }
}
