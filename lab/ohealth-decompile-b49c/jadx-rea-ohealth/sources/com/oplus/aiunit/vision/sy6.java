package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import androidx.media3.common.C;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class sy6 {
    public int a = 1;
    public Context b;

    public sy6(Context context) {
        this.b = context;
    }

    public static String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            cArr2[i2] = cArr[(b & 255) >>> 4];
            cArr2[i2 + 1] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    public static String c(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
        messageDigest.update(bArr);
        return a(messageDigest.digest());
    }

    public static sy6 d(Context context) {
        return new sy6(context);
    }

    public final void b() {
        f2b.v("EnvChecker", "doOnCheckFailed...");
        c0f.k("doOnCheckFailed");
    }

    public String e(String str) throws PackageManager.NameNotFoundException {
        int i = this.a;
        this.a = i - 1;
        if (i <= 0) {
            throw new RuntimeException("You can only use EnvChecker once, do not cache or reuse EnvChecker.");
        }
        f(this.b);
        return b1q.e(str, new ska().b());
    }

    public final void f(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE);
        } catch (Exception unused) {
            packageInfo = null;
        }
        if (packageInfo == null || packageInfo.signingInfo == null) {
            f2b.v("EnvChecker", "p p.s null");
            b();
            return;
        }
        String strE = b1q.e(tg0.j, new ska().b());
        String strE2 = b1q.e(tg0.k, new ska().b());
        String strE3 = b1q.e(tg0.l, new ska().b());
        if (strE == null || strE2 == null || strE3 == null) {
            f2b.v("EnvChecker", "sig null");
            b();
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Signature signature : packageInfo.signingInfo.getSigningCertificateHistory()) {
            try {
                arrayList.add(c(signature.toByteArray()));
            } catch (NoSuchAlgorithmException unused2) {
                f2b.v("EnvChecker", "nsae");
                b();
                return;
            }
        }
        boolean z2 = Build.VERSION.SDK_INT >= 33;
        if (arrayList.size() != 2 && z2) {
            f2b.v("EnvChecker", "sig count");
            b();
            return;
        }
        if (z2) {
            Iterator it = arrayList.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (strE3.equals(str)) {
                    z = true;
                }
                if (strE.equals(str) || strE2.equals(str)) {
                    z3 = true;
                }
            }
            if (z && z3) {
                return;
            }
        } else if (strE.equals(arrayList.get(0)) || strE2.equals(arrayList.get(0))) {
            return;
        }
        b();
    }
}
