package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzkk extends zzor {
    private final WeakReference zza;
    private final WeakReference zzb;

    public zzkk(Map map, Object obj, ea1 ea1Var) {
        super(ea1Var);
        this.zza = new WeakReference(map);
        this.zzb = new WeakReference(obj);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzy(Status status) {
        Map map = (Map) this.zza.get();
        Object obj = this.zzb.get();
        if (!status.getStatus().isSuccess() && map != null && obj != null) {
            synchronized (map) {
                try {
                    zzqk zzqkVar = (zzqk) map.remove(obj);
                    if (zzqkVar != null) {
                        zzqkVar.zzA();
                    }
                } finally {
                }
            }
        }
        zzR(status);
    }
}
