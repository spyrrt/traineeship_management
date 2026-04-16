package myy803.traineeshipmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.services.impl.AttributeServiceImpl;
import myy803.traineeshipmanagement.services.impl.UserServiceImpl;



@Configuration
@EnableWebSecurity
@EnableJpaRepositories(basePackages = "myy803.traineeshipmanagement.mappers")
public class WebSecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        return new UserServiceImpl(); 
    }

    @Bean
    public AttributeService attributeService() {
        return new AttributeServiceImpl();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();

        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	http
    	.authorizeHttpRequests(auth -> auth
    			.requestMatchers("/css/**").permitAll()
                .requestMatchers("/images/**").permitAll()
                .requestMatchers("/auth/register", "/auth/save", "/auth/login").permitAll()
                .requestMatchers("/student/**").hasAuthority("STUDENT")
                .requestMatchers("/company/**").hasAuthority("COMPANY")
                .requestMatchers("/professor/**").hasAuthority("PROFESSOR")
                .requestMatchers("/committee/**").hasAuthority("COMMITTEE")
                .requestMatchers("/position/**").authenticated()
                .anyRequest().authenticated()
    	)
    	.formLogin(login -> login
    			.failureUrl("/auth/login?error=true")
    			.loginPage("/auth/login")
    			.defaultSuccessUrl("/" , true)
    			.usernameParameter("username")
    			.passwordParameter("password")
    			.permitAll()
    	)
    	.logout(logout -> logout
    			.logoutUrl("/auth/logout")
    			.logoutRequestMatcher(new AntPathRequestMatcher("/auth/logout"))
    			.logoutSuccessUrl("/auth/login?logout")
    			.invalidateHttpSession(true)
    			.deleteCookies("JSESSIONID")
    			.permitAll()
    	);
    	http.authenticationProvider(authenticationProvider());
    	return http.build();
    		
    }
}
