package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes3.dex */
public final class zzhmq extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ StepCompletionProvider zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhmq(CoroutineExceptionHandler.Companion companion, StepCompletionProvider stepCompletionProvider) {
        super(companion);
        this.zza = stepCompletionProvider;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        zzhmx.zzl.zzd(th, zzhmw.zza);
        this.zza.abortSetup(false);
    }
}
