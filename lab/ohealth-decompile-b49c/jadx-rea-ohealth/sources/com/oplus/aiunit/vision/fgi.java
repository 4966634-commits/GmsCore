package com.oplus.aiunit.vision;

import android.content.Context;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class fgi {
    public static PublicKey a(byte[] bArr, String str) {
        try {
            return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArr));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            w1e.c("convertPublicKey get exception - " + e.getMessage());
            return null;
        }
    }

    public static List<e4f> b() {
        ArrayList arrayList = new ArrayList();
        e4f e4fVar = new e4f();
        e4fVar.c("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEvE0DoqARwzQKOb/b0cx7B0BQ4Ux8mTdND8rX9KHproZAuOP/M049VdcJ53sjVujUF1URD4IGMtkId2QYwXoDHw==");
        e4fVar.d("OK");
        arrayList.add(e4fVar);
        return arrayList;
    }

    public static byte[] c(Context context, String str, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArrB = v13.b(str, v13.e(context, str));
        byte[] bArr5 = new byte[bArrB.length + i + 10];
        wim.a(bArr, 0, bArr5, 0, 1);
        wim.a(bArr2, 0, bArr5, 1, 1);
        wim.a(bArrB, 0, bArr5, 2, bArrB.length);
        wim.a(bArr3, 0, bArr5, bArrB.length + 2, 4);
        wim.a(bArr4, 0, bArr5, bArrB.length + 6, i);
        wim.a(wim.d(i), 0, bArr5, bArrB.length + i + 6, 4);
        return bArr5;
    }

    public static boolean d(String str, Signature signature, byte[] bArr, byte[] bArr2) throws SignatureException, InvalidKeyException {
        PublicKey publicKeyA = a(n31.a(str), "EC");
        if (publicKeyA == null) {
            return false;
        }
        signature.initVerify(publicKeyA);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    public static boolean e(Context context, String str, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws NoSuchAlgorithmException {
        Throwable th;
        byte[] bArrC = c(context, str, bArr, i, bArr2, bArr3, bArr4);
        boolean z = false;
        try {
            Signature signature = Signature.getInstance("SHA256withECDSA");
            List<e4f> listB = b();
            boolean zD = false;
            for (int i2 = 0; i2 < listB.size(); i2++) {
                try {
                    if ("OK".equals(listB.get(i2).b()) && (zD = d(listB.get(i2).a(), signature, bArrC, bArr5))) {
                        return true;
                    }
                } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
                    th = e;
                    z = zD;
                    w1e.c("Verify signing get an exception is " + th.getMessage());
                    return z;
                }
            }
            return zD;
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e2) {
            th = e2;
        }
    }
}
