package kdg.be.pathpilot.security;


import kdg.be.pathpilot.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    CustomUserDetailsService customUserDetailsService;

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       http
//               .csrf(csrf -> csrf.disable()) // Updated syntax to disable CSRF
               .authorizeHttpRequests(authorizeRequests ->
                       authorizeRequests
                               .requestMatchers("/dashboard/**").authenticated() // dashboard only after logged in
                               .requestMatchers(
                                       antMatcher(
                                       HttpMethod.POST, "/api/arduino"
                                       )
                               ).permitAll()
                               .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
                               .anyRequest().permitAll()

               )
               .csrf(csrf -> csrf.ignoringRequestMatchers(
                       antMatcher(HttpMethod.POST, "/api/arduino")  // Disabled specifically for the arduino.
               ))
               .formLogin(formLogin ->
                       formLogin
                               .loginPage("/login")
                               .defaultSuccessUrl("/dashboard", true) // Redirect to dashboard after login
                               .permitAll()
               )
               .logout(logout ->
                       logout
                               .logoutSuccessUrl("/")
                               .permitAll()

               );

       return http.build();
   }
    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder());

    }}
