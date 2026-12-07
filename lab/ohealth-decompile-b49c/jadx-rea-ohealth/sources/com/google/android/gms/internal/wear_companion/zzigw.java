package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.WatchFaceEditingRequest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzigw extends FunctionReferenceImpl implements Function1 {
    public zzigw(Object obj) {
        super(1, obj, zziic.class, "onWatchFaceEditingRequestReceived", "onWatchFaceEditingRequestReceived(Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceEditingRequest;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        WatchFaceEditingRequest p0 = (WatchFaceEditingRequest) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((zziic) this.receiver).zzaR(p0));
    }
}
