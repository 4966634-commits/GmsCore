package com.oplus.aiunit.vision;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.zat;

/* loaded from: classes3.dex */
public class cgi extends com.google.android.gms.common.internal.b<com.google.android.gms.signin.internal.zaf> implements seq {
    public static final /* synthetic */ int m = 0;
    public final boolean i;
    public final m93 j;
    public final Bundle k;

    @Nullable
    public final Integer l;

    public cgi(@NonNull Context context, @NonNull Looper looper, boolean z, @NonNull m93 m93Var, @NonNull Bundle bundle, @NonNull c.a aVar, @NonNull c.b bVar) {
        super(context, looper, 44, m93Var, aVar, bVar);
        this.i = true;
        this.j = m93Var;
        this.k = bundle;
        this.l = m93Var.j();
    }

    @NonNull
    public static Bundle c(@NonNull m93 m93Var) {
        m93Var.i();
        Integer numJ = m93Var.j();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", m93Var.a());
        if (numJ != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numJ.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.oplus.aiunit.vision.seq
    public final void a() {
        connect(new a.d(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.seq
    public final void b(com.google.android.gms.signin.internal.zae zaeVar) {
        ise.m(zaeVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountC = this.j.c();
            ((com.google.android.gms.signin.internal.zaf) getService()).zag(new com.google.android.gms.signin.internal.zai(1, new zat(accountC, ((Integer) ise.l(this.l)).intValue(), com.google.android.gms.common.internal.a.DEFAULT_ACCOUNT.equals(accountC.name) ? nfl.b(getContext()).c() : null)), zaeVar);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zaeVar.zab(new com.google.android.gms.signin.internal.zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final /* synthetic */ IInterface createServiceInterface(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof com.google.android.gms.signin.internal.zaf ? (com.google.android.gms.signin.internal.zaf) iInterfaceQueryLocalInterface : new com.google.android.gms.signin.internal.zaf(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final Bundle getGetServiceRequestExtraArgs() {
        m93 m93Var = this.j;
        if (!getContext().getPackageName().equals(m93Var.f())) {
            this.k.putString("com.google.android.gms.signin.internal.realClientPackageName", m93Var.f());
        }
        return this.k;
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final boolean requiresSignIn() {
        return this.i;
    }
}
