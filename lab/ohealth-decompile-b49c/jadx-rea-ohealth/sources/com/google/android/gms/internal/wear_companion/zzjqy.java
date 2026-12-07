package com.google.android.gms.internal.wear_companion;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzjqy {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final /* synthetic */ int[] zzc = {zza, zzb};

    public static int[] values$ar$edu$5cefe2e7_0() {
        return new int[]{zza, zzb};
    }

    public static /* synthetic */ String zza(int i) {
        return i != 1 ? i != 2 ? AbstractJsonLexerKt.NULL : DeviceTypes.WATCH : DeviceTypes.PHONE;
    }
}
