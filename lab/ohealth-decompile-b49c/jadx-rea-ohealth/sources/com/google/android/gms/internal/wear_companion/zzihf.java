package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzihf extends FunctionReferenceImpl implements Function1 {
    public zzihf(Object obj) {
        super(1, obj, zziic.class, "onFavoritesOrderChanged", "onFavoritesOrderChanged(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        List p0 = (List) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((zziic) this.receiver).zzan(p0);
        return Unit.INSTANCE;
    }
}
