package com.google.android.gms.internal.wear_companion;

import android.util.Printer;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbnc extends PrintWriter implements Printer {
    private final zzbnd zza;

    public /* synthetic */ zzbnc(Writer writer, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        String indentStr = (i3 & 2) != 0 ? "  " : null;
        Intrinsics.checkNotNullParameter(indentStr, "indentStr");
        char[] charArray = indentStr.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        zzbnd zzbndVar = new zzbnd(writer, charArray, 0, (i3 & 8) != 0 ? 0 : i2);
        super(zzbndVar);
        this.zza = zzbndVar;
    }

    @Override // java.io.PrintWriter
    public final void println() throws IOException {
        write(10);
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final void zzb(int i) {
        this.zza.zzb(i);
    }
}
