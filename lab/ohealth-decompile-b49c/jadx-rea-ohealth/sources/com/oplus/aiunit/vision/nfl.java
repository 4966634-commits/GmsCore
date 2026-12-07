package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class nfl {
    public static final Lock c = new ReentrantLock();

    @Nullable
    public static nfl d;
    public final Lock a = new ReentrantLock();
    public final SharedPreferences b;

    @VisibleForTesting
    public nfl(Context context) {
        this.b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @NonNull
    public static nfl b(@NonNull Context context) {
        ise.l(context);
        Lock lock = c;
        lock.lock();
        try {
            if (d == null) {
                d = new nfl(context.getApplicationContext());
            }
            nfl nflVar = d;
            lock.unlock();
            return nflVar;
        } catch (Throwable th) {
            c.unlock();
            throw th;
        }
    }

    public static final String i(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    public void a() {
        this.a.lock();
        try {
            this.b.edit().clear().apply();
        } finally {
            this.a.unlock();
        }
    }

    @Nullable
    public GoogleSignInAccount c() {
        String strH;
        String strH2 = h("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strH2) && (strH = h(i("googleSignInAccount", strH2))) != null) {
            try {
                return GoogleSignInAccount.zaa(strH);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Nullable
    public GoogleSignInOptions d() {
        String strH;
        String strH2 = h("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strH2) && (strH = h(i("googleSignInOptions", strH2))) != null) {
            try {
                return GoogleSignInOptions.zaa(strH);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Nullable
    public String e() {
        return h("refreshToken");
    }

    public void f(@NonNull GoogleSignInAccount googleSignInAccount, @NonNull GoogleSignInOptions googleSignInOptions) {
        ise.l(googleSignInAccount);
        ise.l(googleSignInOptions);
        g("defaultGoogleSignInAccount", googleSignInAccount.zac());
        ise.l(googleSignInAccount);
        ise.l(googleSignInOptions);
        String strZac = googleSignInAccount.zac();
        g(i("googleSignInAccount", strZac), googleSignInAccount.zad());
        g(i("googleSignInOptions", strZac), googleSignInOptions.zab());
    }

    public final void g(@NonNull String str, @NonNull String str2) {
        this.a.lock();
        try {
            this.b.edit().putString(str, str2).apply();
        } finally {
            this.a.unlock();
        }
    }

    @Nullable
    public final String h(@NonNull String str) {
        this.a.lock();
        try {
            return this.b.getString(str, null);
        } finally {
            this.a.unlock();
        }
    }
}
