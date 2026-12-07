package com.google.android.libraries.wear.companion.setup.appupdate;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzd extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ AppUpdateResumeOneTimeWorker zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(AppUpdateResumeOneTimeWorker appUpdateResumeOneTimeWorker, Continuation continuation) {
        super(continuation);
        this.zzb = appUpdateResumeOneTimeWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.doWork(this);
    }
}
