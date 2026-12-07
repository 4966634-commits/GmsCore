package com.oplus.aiunit.vision;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.heytap.health.dataShare.StravaActivity;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class yg8 {
    public final nr7 a;
    public final r6c b;
    public final d7h c;
    public final w2f<e5o> d;
    public final w2f<HeartBeatInfo> e;
    public final ds7 f;

    @VisibleForTesting
    public yg8(nr7 nr7Var, r6c r6cVar, d7h d7hVar, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var) {
        this.a = nr7Var;
        this.b = r6cVar;
        this.c = d7hVar;
        this.d = w2fVar;
        this.e = w2fVar2;
        this.f = ds7Var;
    }

    public static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public static boolean g(String str) {
        return zza.zzb.zzb.equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    public nkm<?> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return c(j(str, str2, str3, bundle));
    }

    public final nkm<String> c(nkm<Bundle> nkmVar) {
        return nkmVar.i(vr7.a(), new b74(this) { // from class: com.oplus.aiunit.vision.wg8
            public final yg8 a;

            {
                this.a = this;
            }

            @Override // com.oplus.aiunit.vision.b74
            public Object a(nkm nkmVar2) {
                return this.a.h(nkmVar2);
            }
        });
    }

    public final String d() {
        try {
            return a(MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1).digest(this.a.m().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    public nkm<String> e(String str, String str2, String str3) {
        return c(j(str, str2, str3, new Bundle()));
    }

    @AnyThread
    public final String f(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException(zza.zzb.zzb);
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString(StravaActivity.ERROR);
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        String strValueOf = String.valueOf(bundle);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
        sb.append("Unexpected response: ");
        sb.append(strValueOf);
        Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
        throw new IOException(zza.zzb.zzb);
    }

    public final /* synthetic */ String h(nkm nkmVar) throws Exception {
        return f((Bundle) nkmVar.m(IOException.class));
    }

    public final Bundle i(String str, String str2, String str3, Bundle bundle) {
        HeartBeatInfo.HeartBeat heartBeatA;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.a.n().c());
        bundle.putString("gmsv", Integer.toString(this.b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((sca) mmm.a(this.f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e);
        }
        bundle.putString("cliv", "fiid-21.1.0");
        HeartBeatInfo heartBeatInfo = this.e.get();
        e5o e5oVar = this.d.get();
        if (heartBeatInfo != null && e5oVar != null && (heartBeatA = heartBeatInfo.a("fire-iid")) != HeartBeatInfo.HeartBeat.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatA.getCode()));
            bundle.putString("Firebase-Client", e5oVar.a());
        }
        return bundle;
    }

    public final nkm<Bundle> j(String str, String str2, String str3, Bundle bundle) {
        i(str, str2, str3, bundle);
        return this.c.c(bundle);
    }

    public yg8(nr7 nr7Var, r6c r6cVar, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var) {
        this(nr7Var, r6cVar, new d7h(nr7Var.k()), w2fVar, w2fVar2, ds7Var);
    }
}
