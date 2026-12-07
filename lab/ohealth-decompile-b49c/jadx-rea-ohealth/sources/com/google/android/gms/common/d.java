package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.common.zzah;
import com.oplus.aiunit.vision.f2t;
import com.oplus.aiunit.vision.fnq;
import com.oplus.aiunit.vision.g6t;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.mvs;
import com.oplus.aiunit.vision.ujq;
import com.oplus.aiunit.vision.wc0;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class d {
    public static d c;
    public final Context a;
    public volatile String b;

    public d(@NonNull Context context) {
        this.a = context.getApplicationContext();
    }

    @NonNull
    public static d a(@NonNull Context context) {
        ise.l(context);
        synchronized (d.class) {
            try {
                if (c == null) {
                    g.a(context);
                    c = new d(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(PackageInfo packageInfo, boolean z) {
        zzah zzahVarZzj;
        if (packageInfo == null) {
            return false;
        }
        if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            zzah zzahVar = z ? f.c : f.b;
            Object obj = wc0.a;
            mvs.a(true);
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                zzahVarZzj = zzah.zzj();
            } else {
                int i = zzah.zzd;
                ujq ujqVar = new ujq();
                for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                    ujqVar.b(signature.toByteArray());
                }
                zzahVarZzj = ujqVar.d();
            }
            if (zzahVarZzj.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            zzah zzahVarZzh = zzahVarZzj.zzh();
            int size = zzahVarZzh.size();
            int i2 = 0;
            while (i2 < size) {
                byte[] bArr = (byte[]) zzahVarZzh.get(i2);
                fnq fnqVarListIterator = zzahVar.listIterator(0);
                do {
                    int i3 = i2 + 1;
                    if (fnqVarListIterator.hasNext()) {
                    }
                } while (!Arrays.equals(bArr, (byte[]) fnqVarListIterator.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z ? f(packageInfo, f.a) : f(packageInfo, f.a[0])) != null;
        }
    }

    public static zzj f(PackageInfo packageInfo, zzj... zzjVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < zzjVarArr.length; i++) {
                if (zzjVarArr[i].equals(zzkVar)) {
                    return zzjVarArr[i];
                }
            }
        }
        return null;
    }

    public boolean b(@NonNull PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (d(packageInfo, false)) {
            return true;
        }
        if (d(packageInfo, true)) {
            if (c.honorsDebugCertificates(this.a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i) throws PackageManager.NameNotFoundException {
        g6t g6tVarC;
        int length;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            g6tVarC = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ise.l(g6tVarC);
                    break;
                }
                g6tVarC = e(packagesForUid[i2], false, false);
                if (g6tVarC.a) {
                    break;
                }
                i2++;
            }
        } else {
            g6tVarC = g6t.c("no pkgs");
        }
        g6tVarC.e();
        return g6tVarC.a;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public final g6t e(String str, boolean z, boolean z2) throws PackageManager.NameNotFoundException {
        g6t g6tVarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return g6t.c("null pkg");
        }
        if (str.equals(this.b)) {
            return g6t.b();
        }
        zzm zzmVar = g.a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            g.b();
        } catch (RemoteException | DynamiteModule.LoadingException e) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
        if (g.g.zzg()) {
            f2t f2tVar = new f2t(null);
            f2tVar.a(str);
            f2tVar.b(c.honorsDebugCertificates(this.a));
            f2tVar.c(true);
            g6tVarC = g.c(f2tVar.d());
        } else {
            try {
                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, 134217792);
                boolean zHonorsDebugCertificates = c.honorsDebugCertificates(this.a);
                if (packageInfo == null) {
                    g6tVarC = g6t.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        g6tVarC = g6t.c("single cert required");
                    } else {
                        zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        g6t g6tVarD = g.d(str2, zzkVar, zHonorsDebugCertificates, false);
                        g6tVarC = (!g6tVarD.a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !g.d(str2, zzkVar, false, true).a) ? g6tVarD : g6t.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                return g6t.d("no pkg ".concat(str), e2);
            }
        }
        if (g6tVarC.a) {
            this.b = str;
        }
        return g6tVarC;
    }
}
