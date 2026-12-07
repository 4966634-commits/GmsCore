package com.google.android.gms.auth.api.signin;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.oplus.aiunit.vision.fus;
import com.oplus.aiunit.vision.hi8;
import com.oplus.aiunit.vision.ii8;
import com.oplus.aiunit.vision.ise;
import java.util.List;

/* loaded from: classes3.dex */
public final class a {
    @NonNull
    public static GoogleSignInAccount a(@NonNull Context context, @NonNull ii8 ii8Var) {
        ise.m(context, "please provide a valid Context object");
        ise.m(ii8Var, "please provide valid GoogleSignInOptionsExtension");
        GoogleSignInAccount googleSignInAccountC = c(context);
        if (googleSignInAccountC == null) {
            googleSignInAccountC = GoogleSignInAccount.createDefault();
        }
        return googleSignInAccountC.requestExtraScopes(d(ii8Var.b()));
    }

    public static hi8 b(@NonNull Context context, @NonNull GoogleSignInOptions googleSignInOptions) {
        return new hi8(context, (GoogleSignInOptions) ise.l(googleSignInOptions));
    }

    @Nullable
    public static GoogleSignInAccount c(Context context) {
        return fus.c(context).e();
    }

    @NonNull
    public static Scope[] d(@Nullable List<Scope> list) {
        return list == null ? new Scope[0] : (Scope[]) list.toArray(new Scope[list.size()]);
    }
}
