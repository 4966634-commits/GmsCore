package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.oplus.aiunit.vision.hca;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class oz9 implements hca {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");
    public final tca a;
    public final Context b;
    public final String c;
    public final ds7 d;
    public final cw4 e;
    public hca.a f;

    public oz9(Context context, String str, ds7 ds7Var, cw4 cw4Var) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.b = context;
        this.c = str;
        this.d = ds7Var;
        this.e = cw4Var;
        this.a = new tca();
    }

    public static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    @NonNull
    public static String e(@NonNull String str) {
        return g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    public static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    @Override // com.oplus.aiunit.vision.hca
    @NonNull
    public synchronized hca.a a() {
        if (!n()) {
            return this.f;
        }
        m2b.f().i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesQ = CommonUtils.q(this.b);
        String string = sharedPreferencesQ.getString("firebase.installation.id", null);
        m2b.f().i("Cached Firebase Installation ID: " + string);
        if (this.e.d()) {
            FirebaseInstallationId firebaseInstallationIdD = d(false);
            m2b.f().i("Fetched Firebase Installation ID: " + firebaseInstallationIdD.getFid());
            if (firebaseInstallationIdD.getFid() == null) {
                firebaseInstallationIdD = new FirebaseInstallationId(string == null ? c() : string, null);
            }
            if (Objects.equals(firebaseInstallationIdD.getFid(), string)) {
                this.f = hca.a.a(l(sharedPreferencesQ), firebaseInstallationIdD);
            } else {
                this.f = hca.a.a(b(firebaseInstallationIdD.getFid(), sharedPreferencesQ), firebaseInstallationIdD);
            }
        } else if (k(string)) {
            this.f = hca.a.b(l(sharedPreferencesQ));
        } else {
            this.f = hca.a.b(b(c(), sharedPreferencesQ));
        }
        m2b.f().i("Install IDs: " + this.f);
        return this.f;
    }

    @NonNull
    public final synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        m2b.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    @NonNull
    public FirebaseInstallationId d(boolean z) {
        String strB;
        String str = null;
        if (z) {
            try {
                strB = ((sca) y9o.f(this.d.a(false))).b();
            } catch (Exception e) {
                m2b.f().l("Error getting Firebase authentication token.", e);
            }
        } else {
            strB = null;
        }
        try {
            str = (String) y9o.f(this.d.getId());
        } catch (Exception e2) {
            m2b.f().l("Error getting Firebase installation id.", e2);
        }
        return new FirebaseInstallationId(str, strB);
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.a.a(this.b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }

    public final String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    public final String m(String str) {
        return str.replaceAll(h, "");
    }

    public final boolean n() {
        hca.a aVar = this.f;
        if (aVar != null) {
            return aVar.e() == null && this.e.d();
        }
        return true;
    }
}
