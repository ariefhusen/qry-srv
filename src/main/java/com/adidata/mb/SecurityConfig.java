package com.adidata.mb;

import java.util.Properties;

import org.jasypt.encryption.StringEncryptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	private final Logger logger = LoggerFactory.getLogger(SecurityConfig.class);

	@Autowired
	private StringEncryptor stringEncryptor;

	@Value("${qs.auth}")
	private String auths;

	@Bean
	public UserDetailsService inMemoryUserDetailsManager() {
		final Properties props = new Properties();
		logger.info(">> got value: {}", auths);
		String[] ud = this.stringEncryptor.decrypt(auths).split("\\:");
		props.put(ud[0], "{noop}"+ud[1]+",USER,enabled");
		return new InMemoryUserDetailsManager(props);
	}

	@Bean
	public SecurityFilterChain configure(HttpSecurity http) throws Exception {
		http
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests((authz) -> authz
				.requestMatchers(AUTH_WHITELIST).permitAll()
				.anyRequest().authenticated())
		.httpBasic(Customizer.withDefaults());

		return http.build();
	}

	private static final String[] AUTH_WHITELIST = {
			// -- swagger ui
			"/swagger",
			"/v3/api-docs",
			"/swagger-resources",
			"/swagger-resources/**",
			"/configuration/ui",
			"/configuration/**",
			"/swagger-ui.html",
			"/webjars/**"
			// other public endpoints of your API may be appended to this array
	};
}
