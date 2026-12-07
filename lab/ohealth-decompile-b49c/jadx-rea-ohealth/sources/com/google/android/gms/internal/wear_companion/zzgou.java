package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgou {
    public static final zzgou zza = new zzgou();
    private static final Set zzb = new LinkedHashSet();

    private zzgou() {
    }

    public final void zza(zzgot setupLogger) {
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        zzb.add(setupLogger);
    }

    public final void zzb(zzgot setupLogger) {
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        zzb.remove(setupLogger);
    }

    public final void zzc(Function1 newDimensions) {
        Intrinsics.checkNotNullParameter(newDimensions, "newDimensions");
        Iterator it = zzb.iterator();
        while (it.hasNext()) {
            ((zzgot) it.next()).zzi(newDimensions);
        }
    }
}
