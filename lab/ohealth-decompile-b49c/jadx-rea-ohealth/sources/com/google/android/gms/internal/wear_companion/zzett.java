package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes3.dex */
final /* synthetic */ class zzett extends AdaptedFunctionReference implements SuspendFunction, Function3 {
    public static final zzett zza = new zzett();

    public zzett() {
        super(3, zzetp.class, "<init>", "<init>(ZZ)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        int i = zzetz.zza;
        return new zzetp(zBooleanValue, zBooleanValue2);
    }
}
