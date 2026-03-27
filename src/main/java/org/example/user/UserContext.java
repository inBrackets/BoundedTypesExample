package org.example.user;

import org.example.InitContext;
import org.example.InitContextBuilder;

public class UserContext implements InitContext {
    private final String username;
    private final String email;

    // Private constructor to enforce builder usage
    private UserContext(UserContextBuilder builder) {
        this.username = builder.username;
        this.email = builder.email;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    // Builder for UserContext
    public static class UserContextBuilder extends InitContextBuilder<UserContext, UserContextBuilder> {
        private String username;
        private String email;

        public UserContextBuilder username(String username) {
            this.username = username;
            return self();
        }

        public UserContextBuilder email(String email) {
            this.email = email;
            return self();
        }

        @Override
        public UserContext build() {
            return new UserContext(this);
        }

        @Override
        protected UserContextBuilder self() {
            return this;
        }
    }
}
