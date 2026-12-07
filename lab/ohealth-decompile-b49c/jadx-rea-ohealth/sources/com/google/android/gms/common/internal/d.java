package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a;
import com.oplus.aiunit.vision.mfd;

/* loaded from: classes3.dex */
public final class d implements a.b {
    public final /* synthetic */ mfd i;

    public d(mfd mfdVar) {
        this.i = mfdVar;
    }

    @Override // com.google.android.gms.common.internal.a.b
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.i.onConnectionFailed(connectionResult);
    }
}
