package com.oplus.aiunit.vision;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.heytap.health.dataShare.StravaActivity;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class xg8 {
    public final nr7 a;
    public final q6c b;
    public final d7h c;
    public final w2f<e5o> d;
    public final w2f<HeartBeatInfo> e;
    public final ds7 f;

    public xg8(nr7 nr7Var, q6c q6cVar, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var) {
        this(nr7Var, q6cVar, new d7h(nr7Var.k()), w2fVar, w2fVar2, ds7Var);
    }

    public static /* synthetic */ String a(xg8 xg8Var, nkm nkmVar) {
        xg8Var.getClass();
        return xg8Var.h((Bundle) nkmVar.m(IOException.class));
    }

    public static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public static boolean i(String str) {
        return zza.zzb.zzb.equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    public nkm<?> c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(l(q6c.c(this.a), "*", bundle));
    }

    public final nkm<String> d(nkm<Bundle> nkmVar) {
        return nkmVar.i(new wc5(), new b74() { // from class: com.oplus.aiunit.vision.vg8
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar2) {
                return xg8.a(this.a, nkmVar2);
            }
        });
    }

    public final String e() {
        try {
            return b(MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1).digest(this.a.m().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    public nkm<CloudMessage> f() {
        return this.c.a();
    }

    public nkm<String> g() {
        return d(l(q6c.c(this.a), "*", new Bundle()));
    }

    @AnyThread
    public final String h(Bundle bundle) throws IOException {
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
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException(zza.zzb.zzb);
    }

    public final void j(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        HeartBeatInfo.HeartBeat heartBeatA;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.a.n().c());
        bundle.putString("gmsv", Integer.toString(this.b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.b.a());
        bundle.putString("app_ver_name", this.b.b());
        bundle.putString("firebase-app-name-hash", e());
        try {
            String strB = ((sca) mmm.a(this.f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) mmm.a(this.f.getId()));
        bundle.putString("cliv", "fcm-24.0.0");
        HeartBeatInfo heartBeatInfo = this.e.get();
        e5o e5oVar = this.d.get();
        if (heartBeatInfo == null || e5oVar == null || (heartBeatA = heartBeatInfo.a("fire-iid")) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatA.getCode()));
        bundle.putString("Firebase-Client", e5oVar.a());
    }

    public nkm<Void> k(boolean z) {
        return this.c.d(z);
    }

    public final nkm<Bundle> l(String str, String str2, Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.c.c(bundle);
        } catch (InterruptedException | ExecutionException e) {
            return mmm.e(e);
        }
    }

    public nkm<?> m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    public nkm<?> n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(l(str, "/topics/" + str2, bundle));
    }

    @VisibleForTesting
    public xg8(nr7 nr7Var, q6c q6cVar, d7h d7hVar, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var) {
        this.a = nr7Var;
        this.b = q6cVar;
        this.c = d7hVar;
        this.d = w2fVar;
        this.e = w2fVar2;
        this.f = ds7Var;
    }
}
