package com.google.android.gms.internal.fitness;

import android.util.Log;
import com.google.android.gms.fitness.result.DataReadResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.r6r;

/* loaded from: classes3.dex */
final class zzdp extends zzbf {
    private final ea1<DataReadResult> zzpa;
    private int zzpt;
    private DataReadResult zzpu;

    private zzdp(ea1<DataReadResult> ea1Var) {
        this.zzpt = 0;
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzbc
    public final void zza(DataReadResult dataReadResult) {
        synchronized (this) {
            try {
                if (Log.isLoggable("Fitness", 2)) {
                    int i = this.zzpt;
                    StringBuilder sb = new StringBuilder(33);
                    sb.append("Received batch result ");
                    sb.append(i);
                    Log.v("Fitness", sb.toString());
                }
                DataReadResult dataReadResult2 = this.zzpu;
                if (dataReadResult2 == null) {
                    this.zzpu = dataReadResult;
                } else {
                    dataReadResult2.zzb(dataReadResult);
                }
                int i2 = this.zzpt + 1;
                this.zzpt = i2;
                if (i2 == this.zzpu.zzab()) {
                    this.zzpa.setResult(this.zzpu);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ zzdp(ea1 ea1Var, r6r r6rVar) {
        this(ea1Var);
    }
}
