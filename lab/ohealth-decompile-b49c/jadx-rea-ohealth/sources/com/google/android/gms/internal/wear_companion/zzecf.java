package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzecf extends FunctionReferenceImpl implements Function1 {
    public static final zzecf zza = new zzecf();

    public zzecf() {
        super(1, zzzm.class, "getName", "getName()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzzm p0 = (zzzm) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.zza();
    }
}
