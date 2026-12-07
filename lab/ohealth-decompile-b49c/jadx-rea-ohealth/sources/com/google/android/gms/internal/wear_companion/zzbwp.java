package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzbwp implements Function0 {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ Ref.LongRef zzb;

    public zzbwp(Ref.ObjectRef objectRef, Ref.LongRef longRef) {
        this.zza = objectRef;
        this.zzb = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(this.zza.element);
        String strM6253toStringimpl = Duration.m6253toStringimpl(this.zzb.element);
        StringBuilder sb = new StringBuilder(String.valueOf(objM4798errorOrNullimpl).length() + 25 + String.valueOf(strM6253toStringimpl).length());
        sb.append("Failed: ");
        sb.append(objM4798errorOrNullimpl);
        sb.append(". Retrying after ");
        sb.append(strM6253toStringimpl);
        return sb.toString();
    }
}
