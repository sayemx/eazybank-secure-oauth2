package com.sayem.eazybank.oauth2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.oauth2.client.CommonOAuth2Provider;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class projectSecurityConfig {
	
	@Bean
	SecurityFilterChain defaultSecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
		
		httpSecurity.authorizeHttpRequests(request -> request
				.requestMatchers("/secure").authenticated()
				.anyRequest().permitAll())
				.formLogin(Customizer.withDefaults())
				.oauth2Login(Customizer.withDefaults());
		
		return httpSecurity.build();
		
	}
	
	/*
	 * @Bean ClientRegistrationRepository clientRegistrationRepository() {
	 * ClientRegistration github = githubClientRegistration(); ClientRegistration
	 * facebook = facebookClientRegistration(); return new
	 * InMemoryClientRegistrationRepository(github, facebook); }
	 * 
	 * @Bean ClientRegistration githubClientRegistration() { return
	 * CommonOAuth2Provider.GITHUB.getBuilder("github")
	 * .clientId("Ov23lispMaa9hzvl5i8N")
	 * .clientSecret("82f4f88894fe228a59877c917c5f581efa2e2e11") .build(); }
	 * 
	 * @Bean ClientRegistration facebookClientRegistration() { return
	 * CommonOAuth2Provider.FACEBOOK.getBuilder("facebook")
	 * .clientId("1665005918222324")
	 * .clientSecret("d4ca0365a60d0ea051832e8c308ef3f0") .build(); }
	 */
	
	
}
