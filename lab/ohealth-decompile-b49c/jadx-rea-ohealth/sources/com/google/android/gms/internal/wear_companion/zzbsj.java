package com.google.android.gms.internal.wear_companion;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes3.dex */
public final class zzbsj implements com.google.android.libraries.wear.companion.accounts.internal.zzp {
    public static final zzbsh zza = new zzbsh(null);
    private static final String zzc;
    private final zzbmh zzb;

    static {
        String strZzb = zzbne.zzb("StreamReader");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzbsj(zzbmh ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.zzb = ioCoroutineDispatcher;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzp
    public final ReceiveChannel zza(InputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        zzbmh zzbmhVar = this.zzb;
        Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmhVar.zza()), null, null, new zzbsi(stream, channelChannel$default, null), 3, null);
        return channelChannel$default;
    }
}
