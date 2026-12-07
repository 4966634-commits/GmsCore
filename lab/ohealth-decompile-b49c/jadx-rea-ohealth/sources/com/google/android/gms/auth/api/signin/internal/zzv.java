package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.oplus.aiunit.vision.fus;
import com.oplus.aiunit.vision.hi8;
import com.oplus.aiunit.vision.myn;
import com.oplus.aiunit.vision.nfl;

/* loaded from: classes3.dex */
public final class zzv extends zzs {
    private final Context mContext;

    public zzv(Context context) {
        this.mContext = context;
    }

    private final void zzt() {
        if (myn.a(this.mContext, Binder.getCallingUid())) {
            return;
        }
        int callingUid = Binder.getCallingUid();
        StringBuilder sb = new StringBuilder(52);
        sb.append("Calling UID ");
        sb.append(callingUid);
        sb.append(" is not Google Play services.");
        throw new SecurityException(sb.toString());
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zzp
    public final void zzp() {
        zzt();
        nfl nflVarB = nfl.b(this.mContext);
        GoogleSignInAccount googleSignInAccountC = nflVarB.c();
        GoogleSignInOptions googleSignInOptionsD = GoogleSignInOptions.DEFAULT_SIGN_IN;
        if (googleSignInAccountC != null) {
            googleSignInOptionsD = nflVarB.d();
        }
        hi8 hi8VarB = com.google.android.gms.auth.api.signin.a.b(this.mContext, googleSignInOptionsD);
        if (googleSignInAccountC != null) {
            hi8VarB.h();
        } else {
            hi8VarB.i();
        }
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zzp
    public final void zzq() {
        zzt();
        fus.c(this.mContext).a();
    }
}
