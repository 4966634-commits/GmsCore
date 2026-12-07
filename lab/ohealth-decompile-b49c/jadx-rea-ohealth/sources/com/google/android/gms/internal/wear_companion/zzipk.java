package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
final class zzipk extends zzipz {
    public zzipk(String str, Class cls, boolean z) {
        super("tags", cls, false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipz
    public final /* synthetic */ void zzb(Object obj, zzipy zzipyVar) {
        zzitd zzitdVar = (zzitd) obj;
        if (zzitdVar == null) {
            return;
        }
        for (Map.Entry entry : zzitdVar.zzb().entrySet()) {
            if (((Set) entry.getValue()).isEmpty()) {
                zzipyVar.zza((String) entry.getKey(), null);
            } else {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    zzipyVar.zza((String) entry.getKey(), it.next());
                }
            }
        }
    }
}
