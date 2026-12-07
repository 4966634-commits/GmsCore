package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final /* synthetic */ class zzhgz implements Function1 {
    static final /* synthetic */ zzhgz zza = new zzhgz();

    private /* synthetic */ zzhgz() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((Boolean) obj).booleanValue() ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }
}
