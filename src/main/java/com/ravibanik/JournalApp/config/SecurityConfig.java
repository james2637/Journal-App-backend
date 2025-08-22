package com.ravibanik.JournalApp.config;

import com.ravibanik.JournalApp.service.UserDetailsServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration   // to tell spring boot that we are creating a configuration class
@EnableWebSecurity   // to costomize the web security method
public class SecurityConfig{

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/journal-app/**").permitAll()
                .requestMatchers("/journal/**").authenticated()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
             )
             .formLogin(Customizer.withDefaults())
             .httpBasic(Customizer.withDefaults())
             .csrf(customizer -> customizer.disable()) ;    //disabling csrf using lambda

                 //anouther way to disable csrf using anonymous class
//        Customizer<CsrfConfigurer<HttpSecurity>> csrf = new Customizer<CsrfConfigurer<HttpSecurity>>(){
//            @Override
//            public void customize(CsrfConfigurer<HttpSecurity> customize){
//                customize.disable();
//            }
//        };
//
//        http.csrf(csrf);why


        return http.build();
    }

//    @Bean
//    public UserDetailsService userDetailsService(){                      // creating user and password using hard coded values
//        UserDetails user = User.withDefaultPasswordEncoder()
//                .username("test1")
//                .password("password")
//                .build();
//
//        UserDetails user2 = User.withDefaultPasswordEncoder()
//                .username("test2")
//                .password("p1234")
//                .build();
//
//        return new InMemoryUserDetailsManager(user, user2);
//    }

    @Autowired
    private UserDetailsServiceImplementation userDetailsService;

    @Bean
    public AuthenticationProvider authenticationProvider() {     //for creating user and password using database
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(BpasswordEncoder());
        provider.setUserDetailsService(userDetailsService);

        return provider;
    }

    @Bean
    public PasswordEncoder BpasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
