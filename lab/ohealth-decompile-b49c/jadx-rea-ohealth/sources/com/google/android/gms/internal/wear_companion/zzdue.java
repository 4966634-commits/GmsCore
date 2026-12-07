package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.channels.ChannelResult;

/* loaded from: classes3.dex */
public final class zzdue {
    public static final zzdue zza = new zzdue();

    private zzdue() {
    }

    public final boolean zza(Object obj) {
        return ChannelResult.m6388isSuccessimpl(obj) || ChannelResult.m6386isClosedimpl(obj);
    }
}
