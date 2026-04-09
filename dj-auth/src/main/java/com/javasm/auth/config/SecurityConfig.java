package com.javasm.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    /**
     * spring boot 3 之前的配置
     **/

    /**
     * 声明一个 PasswordEncoder ，
     *      在 userservice 中注入使用
     *      同时 spring security 自动使用这个解密
     * 这样数据库存储的密码就不需要 "{加密方式}"，这样的前缀
     * @return
     */
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
                .antMatchers("/auth/login/code").permitAll()
                .anyRequest().authenticated()
                .and()
                .formLogin()
                .and()
                .sessionManagement(session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf().disable();

    }

    /**
     * spring boot 3 之后的配置
     **/
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        return http.authorizeHttpRequests(
//                        //指定的请求地址，不用认证
//                        auth -> {
//                            auth.requestMatchers("/auth/login/code", "/auth/login/code").permitAll()
//                                    //其他所有请求（anyRequest）都必须是已认证用户
//                                    .anyRequest().authenticated();
//                        })
//                .formLogin(form -> form.permitAll())
//                .csrf(csrf -> csrf.disable())
//                .build();
//    }
}
