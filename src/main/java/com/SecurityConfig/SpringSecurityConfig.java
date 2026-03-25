// package com.SecurityConfig;

// import java.beans.Customizer;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// @EnableWebSecurity
// public class SpringSecurityConfig {
//     @Bean
//     public SecurityFilterChain SecurityFilterChain(HttpSecurity httpSecurity) throws Exception
//     {
//         httpSecurity
//                     .authorizeHttpRequests(
//                         request->request.anyRequest().authenticated()
//                     )

//                     .httpBasic(org.springframework.security.config.Customizer.withDefaults());
                
//         return httpSecurity.build();
//     }

//     @Bean
//     public UserDetailsService UserDetailsService()
//     {
//         UserDetails user1=User.withUsername("vikas")
//                               .password(passwordEncoder().encode("vikas@123"))
//                               .roles("USERS")
//                               .build();

//         return new InMemoryUserDetailsManager(user1);
//     }

//     @Bean
//     public PasswordEncoder passwordEncoder()
//     {
//         return new BCryptPasswordEncoder();
//     }


// }
