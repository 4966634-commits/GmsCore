package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class zzfga {
    private static final String zza = "HmacSHA1";

    public static String zza(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, zza);
        Mac mac = Mac.getInstance(zza);
        mac.init(secretKeySpec);
        String strZza = zzfkj.zza(mac.doFinal(bArr));
        OdsaLog.s("calculateRFC2104HMAC: ".concat(strZza));
        return strZza.substring(0, 32);
    }
}
