package com.rohan.hospitalManagement.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper getmodelMapper(){
        return new ModelMapper();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

 //   @Bean
    UserDetailsService userDetailsService(){
        UserDetails u1 = User.withUsername("admin")
                .roles("ADMIN")
                .password(passwordEncoder().encode("pass"))
                .build();
        UserDetails u5 = User.withUsername("rohan")
                .roles("ADMIN")
                .password(passwordEncoder().encode("pass"))
                .build();

        UserDetails u2 = User.withUsername("doc")
                .roles("DOCTOR")
                .password(passwordEncoder().encode("pass"))
                .build();

        return new InMemoryUserDetailsManager(u1,u5,u2);
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
