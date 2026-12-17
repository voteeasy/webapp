package de.voteeasy.seeding;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public final class CredentialsPrinter {
    // run in order to see passwords and their hashes in case you add new users or change existing passwords
    public static void main(final String[] args) {
        // args = new String[] {"justanexample"};
        if (args != null && args.length >= 1) {
            for (String arg : args) {
                System.err.println("'" + arg + "' results in '{bcrypt}" + new BCryptPasswordEncoder().encode(arg) + "'");
            }
            System.err.println("HINT! you need to add a prefix '{bcrypt}'");
        }
    }

}
