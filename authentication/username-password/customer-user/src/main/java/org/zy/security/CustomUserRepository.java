package org.zy.security;

public interface CustomUserRepository {

    CustomUser findCustomUserByEmail(String email);

}
