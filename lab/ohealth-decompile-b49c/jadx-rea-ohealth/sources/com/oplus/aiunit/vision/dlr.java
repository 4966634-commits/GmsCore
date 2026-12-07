package com.oplus.aiunit.vision;

import com.google.android.gms.internal.fitness.zzfx;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class dlr implements Comparator<zzfx> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzfx zzfxVar, zzfx zzfxVar2) {
        zzfx zzfxVar3 = zzfxVar;
        zzfx zzfxVar4 = zzfxVar2;
        wmr wmrVar = (wmr) zzfxVar3.iterator();
        wmr wmrVar2 = (wmr) zzfxVar4.iterator();
        while (wmrVar.hasNext() && wmrVar2.hasNext()) {
            int iCompare = Integer.compare(zzfx.zza(wmrVar.nextByte()), zzfx.zza(wmrVar2.nextByte()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzfxVar3.size(), zzfxVar4.size());
    }
}
