package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

@WorkerThread
/* loaded from: classes3.dex */
public interface zdq {
    void b(@Nullable IAccountAccessor iAccountAccessor, @Nullable Set set);

    void c(ConnectionResult connectionResult);

    void zab(int i);
}
