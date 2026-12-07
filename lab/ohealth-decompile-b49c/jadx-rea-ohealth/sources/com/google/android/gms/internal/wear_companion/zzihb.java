package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
final /* synthetic */ class zzihb extends FunctionReferenceImpl implements Function1 {
    public zzihb(Object obj) {
        super(1, obj, zziic.class, "onWatchFaceFlavorAddedOrUpdated", "onWatchFaceFlavorAddedOrUpdated(Lcom/google/android/libraries/wear/companion/watchfaces/communication/WatchFaceFlavorInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzhys p0 = (zzhys) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        zziic zziicVar = (zziic) this.receiver;
        BuildersKt__Builders_commonKt.launch$default(zziicVar.zzy, null, null, new zzihl(zziicVar, p0, null), 3, null);
        return Unit.INSTANCE;
    }
}
