package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.ArraySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzae extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzak zzb;
    int zzc;
    ArraySet zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzae(zzak zzakVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzakVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzd(false, 0L, this);
    }
}
