package com.learn.tixora.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.learn.tixora.security.jwt.AuthEntryPointJwt;
import com.learn.tixora.security.jwt.AuthTokenFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private AuthEntryPointJwt authEntryPointJwt;
	
	@Autowired
	private AuthTokenFilter authTokenFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
		
		
		
		httpSecurity
		.csrf(csrf->csrf.disable())
		.cors(Customizer.withDefaults())
		.authorizeHttpRequests(request->
		{
			request.requestMatchers(HttpMethod.POST,"/bookings/createBooking/**","/seats/names","/users/register","/auth/login","/payments","/message","/bookingSeats","/bookings")
			.permitAll()
			.requestMatchers(HttpMethod.GET,"/movies/**","/bookings/user/**","/bookingSeats/shows/{showId}","/users/check-mobileNo","/movies/genre/**","/theatres/**","/seats/**","/seats/shows/**","/screens/**","/screens/{theatreId}/screens","/payments/**","/bookingSeats/**","/bookings/**","/shows","/shows/{movieId}/shows","/shows/{movieId}/theatres","/theatres")
			.permitAll()
			.requestMatchers(HttpMethod.POST,"/theatres","/seats/**","/screens","/movies","/shows","/theatres")
			.hasAnyRole("ADMIN","SUPER_ADMIN")
			.requestMatchers(HttpMethod.GET,"/message","/users","/seats/**","/screens","/payments/**","/message/**","/movies/**","/bookingSeats","/bookings","/shows","/theatres")
			.hasAnyRole("ADMIN","SUPER_ADMIN")
			.requestMatchers(HttpMethod.PUT,"/movies/**","/theatres/**","/seats/**","/screens/**","/shows/**")
			.hasAnyRole("ADMIN","SUPER_ADMIN")
			.requestMatchers(HttpMethod.DELETE,"/movies/**","/theatres/**","/seats/**","/screens/**","/payments/**","/message/**","/bookingSeats/**","/bookings/**","/shows/**")
			.hasAnyRole("ADMIN","SUPER_ADMIN")
			.anyRequest()
			.authenticated();
		});
		
		  httpSecurity.exceptionHandling(authentication->
	        authentication.authenticationEntryPoint(authEntryPointJwt));

	      httpSecurity.addFilterBefore(authTokenFilter, UsernamePasswordAuthenticationFilter.class);
		return httpSecurity.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
//	global config for cors
	@Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
   
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
        
    }
	
	 @Bean
	 public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
	        return authenticationConfiguration.getAuthenticationManager();
	    }
	

}
