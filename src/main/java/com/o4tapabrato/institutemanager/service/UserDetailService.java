package com.o4tapabrato.institutemanager.service;

import com.o4tapabrato.institutemanager.entity.UserEntity;
import com.o4tapabrato.institutemanager.repository.UserEntityRepository;
import com.o4tapabrato.institutemanager.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserDetailService implements UserDetailsService {
    @Autowired
    private UserEntityRepository userEntityRepository;

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        UserEntity user = userEntityRepository.findByUsername(username);
//        if (user == null) {
//            throw new UsernameNotFoundException("No such user !!!");
//        }
//
//        List<SimpleGrantedAuthority> authorities = user.getRoles().stream()
//                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
//                .toList();
//
//        return new CustomUserDetails(
//                user.getUsername(),
//                user.getPassword(),
//                user.getStatus(),
//                user.isEnabled(),
//                authorities
//        );
//    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userEntityRepository.findByUsername(username);
        if(user != null){
            UserDetails userDetails = org.springframework.security.core.userdetails.User
                    .builder()
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .disabled(user.isDisabled())
                    .roles(user.getRoles().toArray(new String[0]))
                    .build();
            return userDetails;
        }
        throw new UsernameNotFoundException("No such user !!!");
    }

}
