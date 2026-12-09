package org.microg.gms.wearable;

/**
 * Account-matching control payload types (stock clockwork GMS companion handshake).
 */
public final class AccountMatchingTypes {
    public static final int GET_ACCOUNTS = 3;
    public static final int ACCOUNTS_RESPONSE = 4;
    public static final int REMOVE_ACCOUNTS = 5;
    public static final int REMOVE_ACCOUNTS_CONFIRM = 6;
    public static final int CANCEL = 7;
    public static final int ERROR = 8;

    private static final int LEGACY_GET_ACCOUNTS = 1;
    private static final int LEGACY_ACCOUNTS_RESPONSE = 2;
    private static final int LEGACY_REMOVE_ACCOUNTS = 3;
    private static final int LEGACY_REMOVE_ACCOUNTS_CONFIRM = 4;
    private static final int LEGACY_CANCEL = 5;
    private static final int LEGACY_REMOTE_ERROR = 6;

    private AccountMatchingTypes() {}

    /** Normalize pre-fix microG wire values to stock types. */
    public static int normalizeInbound(int type) {
        switch (type) {
            case LEGACY_GET_ACCOUNTS:
                return GET_ACCOUNTS;
            case LEGACY_ACCOUNTS_RESPONSE:
                return ACCOUNTS_RESPONSE;
            case LEGACY_REMOVE_ACCOUNTS:
                return REMOVE_ACCOUNTS;
            case LEGACY_REMOVE_ACCOUNTS_CONFIRM:
                return REMOVE_ACCOUNTS_CONFIRM;
            case LEGACY_CANCEL:
                return CANCEL;
            case LEGACY_REMOTE_ERROR:
                return ERROR;
            default:
                return type;
        }
    }

    public static boolean isTerminal(int type) {
        return type == CANCEL || type == ERROR;
    }
}