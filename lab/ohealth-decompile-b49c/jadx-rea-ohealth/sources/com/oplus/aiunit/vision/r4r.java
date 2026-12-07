package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class r4r extends a.AbstractC0197a<ngr, GoogleSignInOptions> {
    @Override // com.google.android.gms.common.api.a.AbstractC0197a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, m93 m93Var, @Nullable GoogleSignInOptions googleSignInOptions, c.a aVar, c.b bVar) {
        return new ngr(context, looper, m93Var, googleSignInOptions, aVar, bVar);
    }

    @Override // com.google.android.gms.common.api.a.e
    public final /* synthetic */ List getImpliedScopes(@Nullable Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.EMPTY_LIST : googleSignInOptions.getScopes();
    }
}
