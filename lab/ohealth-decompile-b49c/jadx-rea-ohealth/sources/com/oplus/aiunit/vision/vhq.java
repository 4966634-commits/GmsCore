package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* loaded from: classes3.dex */
public abstract class vhq extends oxq {
    public final int d;

    @Nullable
    public final Bundle e;
    public final /* synthetic */ com.google.android.gms.common.internal.a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public vhq(com.google.android.gms.common.internal.a aVar, @Nullable int i, Bundle bundle) {
        super(aVar, Boolean.TRUE);
        Objects.requireNonNull(aVar);
        this.f = aVar;
        this.d = i;
        this.e = bundle;
    }

    @Override // com.oplus.aiunit.vision.oxq
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        int i = this.d;
        if (i != 0) {
            this.f.zzd(1, null);
            Bundle bundle = this.e;
            f(new ConnectionResult(i, bundle != null ? (PendingIntent) bundle.getParcelable(com.google.android.gms.common.internal.a.KEY_PENDING_INTENT) : null));
        } else {
            if (e()) {
                return;
            }
            this.f.zzd(1, null);
            f(new ConnectionResult(8, null));
        }
    }

    public abstract boolean e();

    public abstract void f(ConnectionResult connectionResult);
}
