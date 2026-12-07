package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzcka implements StreamDisposable {
    private final Job zza;

    public zzcka(Job job) {
        Intrinsics.checkNotNullParameter(job, "job");
        this.zza = job;
    }

    @Override // com.google.android.libraries.wear.common.stream.StreamDisposable
    public final void dispose() {
        Job.DefaultImpls.cancel$default(this.zza, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.google.android.libraries.wear.common.stream.StreamDisposable
    public final boolean isDisposed() {
        return this.zza.isCancelled();
    }
}
