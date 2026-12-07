package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Status;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class fxr {
    public static l2b a = new l2b("GoogleSignInCommon", new String[0]);

    public static Intent a(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(DBTableConstants.BreathRateTable.CONFIG, signInConfiguration);
        intent.putExtra(DBTableConstants.BreathRateTable.CONFIG, bundle);
        return intent;
    }

    public static hbe<Status> b(com.google.android.gms.common.api.c cVar, Context context, boolean z) {
        a.a("Signing out", new Object[0]);
        c(context);
        return z ? lbe.b(Status.RESULT_SUCCESS, cVar) : cVar.b(new com.google.android.gms.auth.api.signin.internal.a(cVar));
    }

    public static void c(Context context) {
        fus.c(context).a();
        Iterator<com.google.android.gms.common.api.c> it = com.google.android.gms.common.api.c.c().iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        uh8.a();
    }

    public static Intent d(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getFallbackSignInIntent()", new Object[0]);
        Intent intentA = a(context, googleSignInOptions);
        intentA.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return intentA;
    }

    public static hbe<Status> e(com.google.android.gms.common.api.c cVar, Context context, boolean z) {
        a.a("Revoking access", new Object[0]);
        String strE = nfl.b(context).e();
        c(context);
        return z ? lar.a(strE) : cVar.b(new com.google.android.gms.auth.api.signin.internal.b(cVar));
    }

    public static Intent f(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent intentA = a(context, googleSignInOptions);
        intentA.setAction("com.google.android.gms.auth.NO_IMPL");
        return intentA;
    }
}
