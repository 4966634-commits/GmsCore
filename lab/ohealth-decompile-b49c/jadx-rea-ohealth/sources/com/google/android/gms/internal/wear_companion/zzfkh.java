package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public class zzfkh {
    public static String zza(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return zzfkj.zza(messageDigest.digest());
        } catch (Exception e) {
            OdsaLog.d("The Exception is occurred on ShaAlgorithm");
            if (e.getCause() == null) {
                return null;
            }
            OdsaLog.d("cause : ".concat(String.valueOf(e.getCause().toString())));
            return null;
        }
    }
}
