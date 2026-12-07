package com.google.android.libraries.wear.companion.timesync.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes4.dex */
public final class zzb {
    public static final zza zza = new zza(null);
    private static final Map zzb = new LinkedHashMap();

    public final void zza(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Map map = zzb;
        Job job = (Job) map.get(nodeId);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        map.remove(nodeId);
    }

    public final void zzb(String nodeId, Job newJob) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(newJob, "newJob");
        zza(nodeId);
        zzb.put(nodeId, newJob);
    }
}
