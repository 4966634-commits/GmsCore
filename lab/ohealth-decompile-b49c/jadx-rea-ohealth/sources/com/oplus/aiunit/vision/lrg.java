package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public abstract class lrg<A extends a.b, L> {
    private final twa zaa;

    @Nullable
    private final Feature[] zab;
    private final boolean zac;
    private final int zad;

    public lrg(@NonNull twa<L> twaVar, @Nullable Feature[] featureArr, boolean z, int i) {
        this.zaa = twaVar;
        this.zab = featureArr;
        this.zac = z;
        this.zad = i;
    }

    public void clearListener() {
        this.zaa.a();
    }

    @Nullable
    public twa.a<L> getListenerKey() {
        return this.zaa.b();
    }

    @Nullable
    public Feature[] getRequiredFeatures() {
        return this.zab;
    }

    public abstract void registerListener(@NonNull A a, @NonNull nlm<Void> nlmVar) throws RemoteException;

    public final boolean zaa() {
        return this.zac;
    }

    public final int zab() {
        return this.zad;
    }

    public lrg(@NonNull twa<L> twaVar) {
        this(twaVar, null, false, 0);
    }

    public lrg(@NonNull twa<L> twaVar, @NonNull Feature[] featureArr, boolean z) {
        this(twaVar, featureArr, z, 0);
    }
}
