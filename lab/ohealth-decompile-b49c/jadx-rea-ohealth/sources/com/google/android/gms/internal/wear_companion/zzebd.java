package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Node;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzebd {
    private final zzedm zza;
    private final Node zzb;
    private final Job zzc;

    public zzebd(zzedm singleDeviceAdaptiveBridging, Node node, Job job) {
        Intrinsics.checkNotNullParameter(singleDeviceAdaptiveBridging, "singleDeviceAdaptiveBridging");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(job, "job");
        this.zza = singleDeviceAdaptiveBridging;
        this.zzb = node;
        this.zzc = job;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzebd)) {
            return false;
        }
        zzebd zzebdVar = (zzebd) obj;
        return Intrinsics.areEqual(this.zza, zzebdVar.zza) && Intrinsics.areEqual(this.zzb, zzebdVar.zzb) && Intrinsics.areEqual(this.zzc, zzebdVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        zzedm zzedmVar = this.zza;
        int length = zzedmVar.toString().length();
        Node node = this.zzb;
        int length2 = String.valueOf(node).length();
        Job job = this.zzc;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 6 + String.valueOf(job).length() + 1);
        sb.append("BridgingImplementation(singleDeviceAdaptiveBridging=");
        sb.append(zzedmVar);
        sb.append(", node=");
        sb.append(node);
        sb.append(", job=");
        sb.append(job);
        sb.append(")");
        return sb.toString();
    }

    public final zzedm zza() {
        return this.zza;
    }

    public final Node zzb() {
        return this.zzb;
    }

    public final Job zzc() {
        return this.zzc;
    }
}
