package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.oplus.aiunit.vision.vhq;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class h extends vhq {
    public final /* synthetic */ a g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public h(a aVar, @Nullable int i, Bundle bundle) {
        super(aVar, i, bundle);
        Objects.requireNonNull(aVar);
        this.g = aVar;
    }

    @Override // com.oplus.aiunit.vision.vhq
    public final boolean e() {
        this.g.zzc.a(ConnectionResult.RESULT_SUCCESS);
        return true;
    }

    @Override // com.oplus.aiunit.vision.vhq
    public final void f(ConnectionResult connectionResult) {
        a aVar = this.g;
        if (aVar.enableLocalFallback() && aVar.zzg()) {
            aVar.zzf(16);
        } else {
            aVar.zzc.a(connectionResult);
            aVar.onConnectionFailed(connectionResult);
        }
    }
}
