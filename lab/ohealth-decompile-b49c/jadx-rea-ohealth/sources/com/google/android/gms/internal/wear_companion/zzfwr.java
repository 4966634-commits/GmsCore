package com.google.android.gms.internal.wear_companion;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfwr {
    public static final zzfwr zza = new zzfwr();

    private zzfwr() {
    }

    public final byte[] zza(int i, byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        int length = payload.length;
        byte[] bArrArray = ByteBuffer.allocate(length + 7).put(zzfwq.zzj.zza()).putInt(i).putShort((short) length).put(payload).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public final byte[] zzb(int i, boolean z) {
        byte[] bArrArray = ByteBuffer.allocate(6).put(zzfwq.zzl.zza()).putInt(i).put(z ? (byte) 1 : (byte) 0).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }
}
