package com.google.android.gms.internal.wear_companion;

import java.io.PrintStream;

/* loaded from: classes3.dex */
final class zzjtm extends zzjtl {
    private final PrintStream zza;

    public zzjtm(PrintStream printStream) {
        this.zza = printStream;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtl
    public final void zza(Object obj) {
        this.zza.println(obj);
    }
}
