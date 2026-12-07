package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kx3;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.mfd;
import com.oplus.aiunit.vision.sg8;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public abstract class b<T extends IInterface> extends a<T> implements a.f {

    @Nullable
    private static volatile Executor zaa;
    private final m93 zab;
    private final Set zac;

    @Nullable
    private final Account zad;

    @VisibleForTesting
    public b(@NonNull Context context, @NonNull Handler handler, int i, @NonNull m93 m93Var) {
        super(context, handler, sg8.b(context), com.google.android.gms.common.a.m(), i, null, null);
        this.zab = (m93) ise.l(m93Var);
        this.zad = m93Var.a();
        this.zac = zab(m93Var.d());
    }

    private final Set zab(@NonNull Set set) {
        Set<Scope> setValidateScopes = validateScopes(set);
        Iterator<Scope> it = setValidateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setValidateScopes;
    }

    public static void zag(@Nullable Executor executor) {
        zaa = executor;
    }

    @Override // com.google.android.gms.common.internal.a
    @Nullable
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.a
    @Nullable
    public Executor getBindServiceExecutor() {
        return zaa;
    }

    @NonNull
    public final m93 getClientSettings() {
        return this.zab;
    }

    @NonNull
    public Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.internal.a
    @NonNull
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.EMPTY_SET;
    }

    @NonNull
    public Set<Scope> validateScopes(@NonNull Set<Scope> set) {
        return set;
    }

    public b(@NonNull Context context, @NonNull Looper looper, int i, @NonNull m93 m93Var) {
        this(context, looper, sg8.b(context), com.google.android.gms.common.a.m(), i, m93Var, null, null);
    }

    @Deprecated
    public b(@NonNull Context context, @NonNull Looper looper, int i, @NonNull m93 m93Var, @NonNull c.a aVar, @NonNull c.b bVar) {
        this(context, looper, i, m93Var, (kx3) aVar, (mfd) bVar);
    }

    public b(@NonNull Context context, @NonNull Looper looper, int i, @NonNull m93 m93Var, @NonNull kx3 kx3Var, @NonNull mfd mfdVar) {
        this(context, looper, sg8.b(context), com.google.android.gms.common.a.m(), i, m93Var, (kx3) ise.l(kx3Var), (mfd) ise.l(mfdVar));
    }

    @VisibleForTesting
    public b(@NonNull Context context, @NonNull Looper looper, @NonNull sg8 sg8Var, @NonNull com.google.android.gms.common.a aVar, int i, @NonNull m93 m93Var, @Nullable kx3 kx3Var, @Nullable mfd mfdVar) {
        super(context, looper, sg8Var, aVar, i, kx3Var == null ? null : new c(kx3Var), mfdVar != null ? new d(mfdVar) : null, m93Var.h());
        this.zab = m93Var;
        this.zad = m93Var.a();
        this.zac = zab(m93Var.d());
    }
}
