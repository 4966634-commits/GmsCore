package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class zzby extends IOException {
    public zzby() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzby(long j, long j2, int i, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i))), th);
    }

    public zzby(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
