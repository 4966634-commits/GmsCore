package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzboy implements StreamDisposable {
    private final zzjtj zza;

    public zzboy(zzjtj disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.zza = disposable;
    }

    @Override // com.google.android.libraries.wear.common.stream.StreamDisposable
    public final void dispose() {
        this.zza.zzd();
    }

    @Override // com.google.android.libraries.wear.common.stream.StreamDisposable
    public final boolean isDisposed() {
        return this.zza.zze();
    }
}
