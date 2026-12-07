package com.google.firebase.crashlytics.internal.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.oplus.aiunit.vision.c8i;
import com.oplus.aiunit.vision.cw4;
import com.oplus.aiunit.vision.d8i;
import com.oplus.aiunit.vision.e8i;
import com.oplus.aiunit.vision.ff5;
import com.oplus.aiunit.vision.gf5;
import com.oplus.aiunit.vision.him;
import com.oplus.aiunit.vision.id4;
import com.oplus.aiunit.vision.in9;
import com.oplus.aiunit.vision.m2b;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.ntl;
import com.oplus.aiunit.vision.oz9;
import com.oplus.aiunit.vision.sk2;
import com.oplus.aiunit.vision.vn7;
import com.oplus.aiunit.vision.w7i;
import com.oplus.aiunit.vision.z7i;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a implements c8i {
    public final Context a;
    public final d8i b;
    public final z7i c;
    public final id4 d;
    public final sk2 e;
    public final e8i f;
    public final cw4 g;
    public final AtomicReference<w7i> h;
    public final AtomicReference<nlm<w7i>> i;

    /* renamed from: com.google.firebase.crashlytics.internal.settings.a$a, reason: collision with other inner class name */
    public class C0248a implements ntl<Void, Void> {
        public C0248a() {
        }

        @Override // com.oplus.aiunit.vision.ntl
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public nkm<Void> a(@Nullable Void r5) throws Exception {
            JSONObject jSONObjectA = a.this.f.a(a.this.b, true);
            if (jSONObjectA != null) {
                w7i w7iVarB = a.this.c.b(jSONObjectA);
                a.this.e.c(w7iVarB.c, jSONObjectA);
                a.this.q(jSONObjectA, "Loaded settings: ");
                a aVar = a.this;
                aVar.r(aVar.b.f);
                a.this.h.set(w7iVarB);
                ((nlm) a.this.i.get()).e(w7iVarB);
            }
            return mmm.f(null);
        }
    }

    public a(Context context, d8i d8iVar, id4 id4Var, z7i z7iVar, sk2 sk2Var, e8i e8iVar, cw4 cw4Var) {
        AtomicReference<w7i> atomicReference = new AtomicReference<>();
        this.h = atomicReference;
        this.i = new AtomicReference<>(new nlm());
        this.a = context;
        this.b = d8iVar;
        this.d = id4Var;
        this.c = z7iVar;
        this.e = sk2Var;
        this.f = e8iVar;
        this.g = cw4Var;
        atomicReference.set(ff5.b(id4Var));
    }

    public static a l(Context context, String str, oz9 oz9Var, in9 in9Var, String str2, String str3, vn7 vn7Var, cw4 cw4Var) {
        String strG = oz9Var.g();
        him himVar = new him();
        return new a(context, new d8i(str, oz9Var.h(), oz9Var.i(), oz9Var.j(), oz9Var, CommonUtils.h(CommonUtils.m(context), str, str3, str2), str3, str2, DeliveryMechanism.determineFrom(strG).getId()), himVar, new z7i(himVar), new sk2(vn7Var), new gf5(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), in9Var), cw4Var);
    }

    @Override // com.oplus.aiunit.vision.c8i
    public w7i a() {
        return this.h.get();
    }

    @Override // com.oplus.aiunit.vision.c8i
    public nkm<w7i> b() {
        return this.i.get().a();
    }

    public boolean k() {
        return !n().equals(this.b.f);
    }

    public final w7i m(SettingsCacheBehavior settingsCacheBehavior) throws Throwable {
        w7i w7iVar = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectB = this.e.b();
                if (jSONObjectB != null) {
                    w7i w7iVarB = this.c.b(jSONObjectB);
                    if (w7iVarB == null) {
                        m2b.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.d.a();
                    if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) && w7iVarB.a(jA)) {
                        m2b.f().i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        m2b.f().i("Returning cached settings.");
                        return w7iVarB;
                    } catch (Exception e) {
                        e = e;
                        w7iVar = w7iVarB;
                        m2b.f().e("Failed to get cached settings", e);
                        return w7iVar;
                    }
                }
                m2b.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final String n() {
        return CommonUtils.q(this.a).getString("existing_instance_identifier", "");
    }

    public nkm<Void> o(SettingsCacheBehavior settingsCacheBehavior, Executor executor) throws Throwable {
        w7i w7iVarM;
        if (!k() && (w7iVarM = m(settingsCacheBehavior)) != null) {
            this.h.set(w7iVarM);
            this.i.get().e(w7iVarM);
            return mmm.f(null);
        }
        w7i w7iVarM2 = m(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (w7iVarM2 != null) {
            this.h.set(w7iVarM2);
            this.i.get().e(w7iVarM2);
        }
        return this.g.i(executor).r(executor, new C0248a());
    }

    public nkm<Void> p(Executor executor) {
        return o(SettingsCacheBehavior.USE_CACHE, executor);
    }

    public final void q(JSONObject jSONObject, String str) throws JSONException {
        m2b.f().b(str + jSONObject.toString());
    }

    @SuppressLint({"CommitPrefEdits"})
    public final boolean r(String str) {
        SharedPreferences.Editor editorEdit = CommonUtils.q(this.a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }
}
