package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public abstract class x1o<A extends a.b, L> {
    private final twa.a zaa;

    public x1o(@NonNull twa.a<L> aVar) {
        this.zaa = aVar;
    }

    @NonNull
    public twa.a<L> getListenerKey() {
        return this.zaa;
    }

    public abstract void unregisterListener(@NonNull A a, @NonNull nlm<Boolean> nlmVar) throws RemoteException;
}
