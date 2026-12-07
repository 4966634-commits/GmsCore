package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes4.dex */
public final class zzj {
    public static final Object zza(SendChannel sendChannel, Object obj, Continuation continuation) {
        Object objSend;
        return (sendChannel.isClosedForSend() || (objSend = sendChannel.send(obj, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objSend;
    }
}
