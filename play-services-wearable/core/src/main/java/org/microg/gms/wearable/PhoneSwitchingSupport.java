package org.microg.gms.wearable;

/**
 * OHealth / wear_companion phone switching (zzagy): RPC paths and capability name.
 */
public final class PhoneSwitchingSupport {

    /** Companion capability {@code zzbcj.zzc("phone_switching", ...)}. */
    public static final String CAPABILITY_PHONE_SWITCHING = "phone_switching";

    public static final String PATH_ENABLE_PHONE_SWITCHING_REQUEST =
            "/enable_phone_switching/rpc/enable_phone_switching_request";
    public static final String PATH_ENABLE_PHONE_SWITCHING_RESPONSE =
            "/enable_phone_switching/rpc/enable_phone_switching_response";

    private PhoneSwitchingSupport() {
    }

    public static boolean isPhoneSwitchingDataPath(String path) {
        if (path == null || path.isEmpty()) return false;
        return path.startsWith("/enable_phone_switching/");
    }

    public static boolean isPhoneSwitchingRpcPath(String path) {
        if (path == null) return false;
        return PATH_ENABLE_PHONE_SWITCHING_REQUEST.equals(path)
                || PATH_ENABLE_PHONE_SWITCHING_RESPONSE.equals(path);
    }
}