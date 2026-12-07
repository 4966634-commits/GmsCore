package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class zzjig extends IOException {
    public zzjig() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzjig(long j, long j2, int i, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i))), th);
    }

    public zzjig(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
