package com.google.android.gms.internal.wear_companion;

import java.util.logging.Formatter;
import java.util.logging.LogRecord;

/* loaded from: classes3.dex */
final class zzbgq extends Formatter {
    private zzbgq() {
        throw null;
    }

    @Override // java.util.logging.Formatter
    public final String format(LogRecord logRecord) {
        return String.valueOf(logRecord.getMessage()).concat("\n");
    }

    public /* synthetic */ zzbgq(byte[] bArr) {
    }
}
