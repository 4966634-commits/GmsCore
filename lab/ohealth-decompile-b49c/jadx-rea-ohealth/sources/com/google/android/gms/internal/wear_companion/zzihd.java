package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzihd extends FunctionReferenceImpl implements Function1 {
    public zzihd(Object obj) {
        super(1, obj, zziic.class, "onFavoritesInfoAddedOrUpdated", "onFavoritesInfoAddedOrUpdated(Lcom/google/android/libraries/wear/companion/watchfaces/communication/WatchFaceFavoriteInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzhyr p0 = (zzhyr) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((zziic) this.receiver).zzao(p0);
        return Unit.INSTANCE;
    }
}
