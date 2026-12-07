package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzjom;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzr zzb;
    final /* synthetic */ DataItem zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzr zzrVar, DataItem dataItem, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzrVar;
        this.zzc = dataItem;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzo(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzr zzrVar = this.zzb;
            Set setZza = zzrVar.zza();
            DataItem dataItem = this.zzc;
            if (!CollectionsKt.contains(setZza, dataItem.getUri().getHost())) {
                String str = zzr.zzg;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("Data event is from unsupported watch node: ".concat(String.valueOf(dataItem.getUri().getHost())), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            String str2 = this.zzd;
            String str3 = zzr.zzg;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Handling watch changed contact: ".concat(str2), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            zzcxc zzcxcVar = zzrVar.zzd;
            zzjom zzjomVar = zzjom.SYNC_WATCH_CONTACTS_CHANGE;
            this.zza = 1;
            if (zzcxcVar.zzf(dataItem, zzjomVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
