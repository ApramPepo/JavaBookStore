package com.bookstore.javabookstore.infrastructure.persistence.mapper;

import com.bookstore.javabookstore.domain.model.User;
import com.bookstore.javabookstore.infrastructure.persistence.entity.UserEntity;
import com.bookstore.javabookstore.infrastructure.persistence.entity.UserEntity.RoleEntity;

/**
 * Utility class to map between the User domain model and the UserEntity persistence model.
 */
public class UserMapper {
    public static UserEntity toEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPasswordHash(),
                toRoleEntity(user.getRole())
        );
    }

    public static User toDomain(UserEntity entity) {
        return User.reconstitute(
                entity.getId(),
                entity.getUsername(),
                entity.getEmail(),
                entity.getPasswordHash(),
                toRoleDomain(entity.getRole())
        );
    }

    private static RoleEntity toRoleEntity(User.Role role) {
        return switch (role) {
            case CUSTOMER -> RoleEntity.CUSTOMER;
            case ADMIN -> RoleEntity.ADMIN;
        };
    }

    private static User.Role toRoleDomain(RoleEntity role) {
     return switch (role) {
         case CUSTOMER -> User.Role.CUSTOMER;
         case ADMIN -> User.Role.ADMIN;
     };
    }
}
