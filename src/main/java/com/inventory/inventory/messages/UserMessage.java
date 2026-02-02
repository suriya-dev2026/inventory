package com.inventory.inventory.messages;

public class UserMessage {

    public static final String LOAD_USER = "user fetched successfully";

    public static final String LOAD_USERS = "users fetched successfully";

    public static final String USER = "user does not exists";

    public static final String USER_ACTIVE = "user is already in active state";

    public static final String ADD_USER = "user added successfully";

    public static final String UPDATE_USER = "user updated successfully";

    public static final String DELETE_USER = "user deleted successfully";

    public static final String INVALID_USER = "Invalid user id";

    public static final String INVALID_PASSWORD = "Invalid password";

    public static final String INVALID_PASSWORD2 = "Invalid password remaining 2 attempt";

    public static final String INVALID_PASSWORD1 = "Invalid password remaining 1 attempt";

    public static final String USER_LOCKED = "Account locked due to 3 failed login attempts. please contact our admin to release the lock";

    public static final String USER_UNLOCK = "user unlocked successfully";

    public static final String PASSWORD_RESET = "Password reset successfully";

    public static final String USER_LOGOUT = "User logout successfully";

}
