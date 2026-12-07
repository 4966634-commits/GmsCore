package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.internal.zzad;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.oplus.aiunit.vision.g6t;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.k5t;
import com.oplus.aiunit.vision.rc9;
import com.oplus.aiunit.vision.t3t;
import com.oplus.aiunit.vision.wc0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public final class g {

    @VisibleForTesting(otherwise = 2)
    public static volatile zzad g;

    @Nullable
    public static Context i;
    public static final zzm a = new zzd(zzj.zzf("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
    public static final zzm b = new zze(zzj.zzf("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
    public static final zzm c = new zzf(zzj.zzf("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    public static final zzm d = new zzg(zzj.zzf("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    public static final zzm e = new zzh(zzj.zzf("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    public static final zzm f = new zzi(zzj.zzf("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    public static final Object h = new Object();

    public static synchronized void a(Context context) {
        if (i != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            i = context.getApplicationContext();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static void b() throws DynamiteModule.LoadingException {
        if (g != null) {
            return;
        }
        ise.l(i);
        synchronized (h) {
            try {
                if (g == null) {
                    g = zzac.zzb(DynamiteModule.e(i, DynamiteModule.f, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g6t c(t3t t3tVar) {
        g6t g6tVarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            ise.l(i);
            try {
                b();
                ise.l(i);
                zzp zzpVarB = t3tVar.b(i);
                try {
                    zzr zzrVarZzf = t3tVar.a() ? g.zzf(zzpVarB) : g.zzh(zzpVarB);
                    if (zzrVarZzf.zza()) {
                        g6tVarD = g6t.f(zzrVarZzf.zze(), zzrVarZzf.zzc());
                    } else {
                        String strZzb = zzrVarZzf.zzb();
                        PackageManager.NameNotFoundException nameNotFoundException = zzrVarZzf.zzd() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strZzb == null) {
                            strZzb = "error checking package certificate";
                        }
                        g6tVarD = g6t.g(zzrVarZzf.zze(), zzrVarZzf.zzd(), strZzb, nameNotFoundException);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    g6tVarD = g6t.d("module call", e2);
                }
            } catch (DynamiteModule.LoadingException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                g6tVarD = g6t.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return g6tVarD;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    @Deprecated
    public static g6t d(String str, zzj zzjVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, zzjVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static /* synthetic */ String e(boolean z, String str, zzj zzjVar) throws NoSuchAlgorithmException {
        String str2 = (z || !f(str, zzjVar, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = wc0.b(MessageDigestAlgorithms.SHA_256);
        ise.l(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, rc9.a(messageDigestB.digest(zzjVar.zzc())), Boolean.valueOf(z), "12451000.false");
    }

    @Deprecated
    public static g6t f(final String str, final zzj zzjVar, final boolean z, boolean z2) {
        try {
            b();
            ise.l(i);
            try {
                return g.zze(new zzt(str, zzjVar, z, z2), ObjectWrapper.wrap(i.getPackageManager())) ? g6t.b() : new k5t(new Callable() { // from class: com.google.android.gms.common.e
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return g.e(z, str, zzjVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return g6t.d("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return g6t.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
