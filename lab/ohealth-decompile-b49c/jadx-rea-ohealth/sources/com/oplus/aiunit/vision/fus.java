package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.util.VisibleForTesting;

/* loaded from: classes3.dex */
public final class fus {

    @Nullable
    public static fus d;

    @VisibleForTesting
    public nfl a;

    @Nullable
    @VisibleForTesting
    public GoogleSignInAccount b;

    @Nullable
    @VisibleForTesting
    public GoogleSignInOptions c;

    public fus(Context context) {
        nfl nflVarB = nfl.b(context);
        this.a = nflVarB;
        this.b = nflVarB.c();
        this.c = this.a.d();
    }

    public static synchronized fus c(@NonNull Context context) {
        return d(context.getApplicationContext());
    }

    public static synchronized fus d(Context context) {
        fus fusVar = d;
        if (fusVar != null) {
            return fusVar;
        }
        fus fusVar2 = new fus(context);
        d = fusVar2;
        return fusVar2;
    }

    public final synchronized void a() {
        this.a.a();
        this.b = null;
        this.c = null;
    }

    public final synchronized void b(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.a.f(googleSignInAccount, googleSignInOptions);
        this.b = googleSignInAccount;
        this.c = googleSignInOptions;
    }

    @Nullable
    public final synchronized GoogleSignInAccount e() {
        return this.b;
    }
}
