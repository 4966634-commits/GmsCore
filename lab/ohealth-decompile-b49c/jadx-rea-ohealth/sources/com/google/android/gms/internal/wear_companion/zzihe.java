package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzihe extends FunctionReferenceImpl implements Function1 {
    public zzihe(Object obj) {
        super(1, obj, zziic.class, "onFavoritesInfoDeleted", "onFavoritesInfoDeleted(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        ((zziic) this.receiver).zzg(((Number) obj).intValue());
        return Unit.INSTANCE;
    }
}
