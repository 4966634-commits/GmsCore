package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamite.DynamiteModule;
import com.oplus.aiunit.vision.kbe;

/* loaded from: classes3.dex */
public class hi8 extends com.google.android.gms.common.api.b<GoogleSignInOptions> {
    public static final b a = new b(null);

    @VisibleForTesting
    public static int b = a.a;

    @VisibleForTesting
    public enum a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final /* synthetic */ int[] e = {1, 2, 3, 4};

        public static int[] a() {
            return (int[]) e.clone();
        }
    }

    public static class b implements kbe.a<ji8, GoogleSignInAccount> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.kbe.a
        @Nullable
        public final /* synthetic */ GoogleSignInAccount convert(p2h p2hVar) {
            return ((ji8) p2hVar).a();
        }

        public /* synthetic */ b(yyq yyqVar) {
            this();
        }
    }

    public hi8(@NonNull Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, du0.g, googleSignInOptions, new sf0());
    }

    @NonNull
    public Intent g() {
        Context applicationContext = getApplicationContext();
        int i = yyq.a[j() - 1];
        return i != 1 ? i != 2 ? fxr.f(applicationContext, getApiOptions()) : fxr.a(applicationContext, getApiOptions()) : fxr.d(applicationContext, getApiOptions());
    }

    public nkm<Void> h() {
        return kbe.b(fxr.e(asGoogleApiClient(), getApplicationContext(), j() == a.c));
    }

    public nkm<Void> i() {
        return kbe.b(fxr.b(asGoogleApiClient(), getApplicationContext(), j() == a.c));
    }

    public final synchronized int j() {
        try {
            if (b == a.a) {
                Context applicationContext = getApplicationContext();
                com.google.android.gms.common.a aVarM = com.google.android.gms.common.a.m();
                int iH = aVarM.h(applicationContext, 12451000);
                if (iH == 0) {
                    b = a.d;
                } else if (aVarM.b(applicationContext, iH, null) != null || DynamiteModule.a(applicationContext, "com.google.android.gms.auth.api.fallback") == 0) {
                    b = a.b;
                } else {
                    b = a.c;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
