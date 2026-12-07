package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.UserManagerCompat;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.oplus.aiunit.vision.c5f;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.e5o;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.q19;
import com.oplus.aiunit.vision.rz0;
import com.oplus.aiunit.vision.s19;
import com.oplus.aiunit.vision.t19;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.u19;
import com.oplus.aiunit.vision.w2f;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a implements s19, HeartBeatInfo {
    public final w2f<t19> a;
    public final Context b;
    public final w2f<e5o> c;
    public final Set<q19> d;
    public final Executor e;

    public a(final Context context, final String str, Set<q19> set, w2f<e5o> w2fVar, Executor executor) {
        this((w2f<t19>) new w2f() { // from class: com.oplus.aiunit.vision.kd5
            @Override // com.oplus.aiunit.vision.w2f
            public final Object get() {
                return com.google.firebase.heartbeatinfo.a.d(context, str);
            }
        }, set, executor, w2fVar, context);
    }

    public static /* synthetic */ String c(a aVar) {
        String string;
        synchronized (aVar) {
            try {
                t19 t19Var = aVar.a.get();
                List<u19> listC = t19Var.c();
                t19Var.b();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listC.size(); i++) {
                    u19 u19Var = listC.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", u19Var.c());
                    jSONObject.put("dates", new JSONArray((Collection) u19Var.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public static /* synthetic */ t19 d(Context context, String str) {
        return new t19(context, str);
    }

    public static /* synthetic */ a e(c5f c5fVar, cm3 cm3Var) {
        return new a((Context) cm3Var.a(Context.class), ((nr7) cm3Var.a(nr7.class)).o(), (Set<q19>) cm3Var.d(q19.class), (w2f<e5o>) cm3Var.e(e5o.class), (Executor) cm3Var.g(c5fVar));
    }

    public static /* synthetic */ Void f(a aVar) {
        synchronized (aVar) {
            aVar.a.get().k(System.currentTimeMillis(), aVar.c.get().a());
        }
        return null;
    }

    @NonNull
    public static tl3<a> g() {
        final c5f c5fVarA = c5f.a(rz0.class, Executor.class);
        return tl3.f(a.class, s19.class, HeartBeatInfo.class).b(nj5.l(Context.class)).b(nj5.l(nr7.class)).b(nj5.o(q19.class)).b(nj5.n(e5o.class)).b(nj5.k(c5fVarA)).f(new hm3() { // from class: com.oplus.aiunit.vision.jd5
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return com.google.firebase.heartbeatinfo.a.e(c5fVarA, cm3Var);
            }
        }).d();
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    @NonNull
    public synchronized HeartBeatInfo.HeartBeat a(@NonNull String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        t19 t19Var = this.a.get();
        if (!t19Var.i(jCurrentTimeMillis)) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        t19Var.g();
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    @Override // com.oplus.aiunit.vision.s19
    public nkm<String> b() {
        return !UserManagerCompat.isUserUnlocked(this.b) ? mmm.f("") : mmm.c(this.e, new Callable() { // from class: com.oplus.aiunit.vision.id5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.firebase.heartbeatinfo.a.c(this.i);
            }
        });
    }

    public nkm<Void> h() {
        if (this.d.size() > 0 && UserManagerCompat.isUserUnlocked(this.b)) {
            return mmm.c(this.e, new Callable() { // from class: com.oplus.aiunit.vision.hd5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return com.google.firebase.heartbeatinfo.a.f(this.i);
                }
            });
        }
        return mmm.f(null);
    }

    @VisibleForTesting
    public a(w2f<t19> w2fVar, Set<q19> set, Executor executor, w2f<e5o> w2fVar2, Context context) {
        this.a = w2fVar;
        this.d = set;
        this.e = executor;
        this.c = w2fVar2;
        this.b = context;
    }
}
