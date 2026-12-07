package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.dumpable.Dumpable;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public interface zzdbl extends Dumpable {
    @Override // com.google.android.libraries.wear.companion.dumpable.Dumpable
    default void dump(PrintWriter writer, String[] strArr) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (writer instanceof zzbnc) {
            zza((zzbnc) writer);
        } else {
            zza(new zzbnc(writer, null, 0, 0, 14, null));
        }
    }

    void zza(zzbnc zzbncVar);
}
