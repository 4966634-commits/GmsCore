package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.measurement.zzdn;

/* loaded from: classes3.dex */
public class ki0 {
    public final zzdn a;

    public interface a extends y0s {
    }

    public ki0(zzdn zzdnVar) {
        this.a = zzdnVar;
    }

    public void a(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle) {
        this.a.C(str, str2, bundle);
    }

    public void b(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        this.a.v(str, str2, obj, true);
    }

    public final void c(boolean z) {
        this.a.w(z);
    }

    public void registerOnMeasurementEventListener(@NonNull a aVar) {
        this.a.q(aVar);
    }

    public void unregisterOnMeasurementEventListener(@NonNull a aVar) {
        this.a.A(aVar);
    }
}
