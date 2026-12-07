package com.google.android.gms.internal.wear_companion;

import android.os.ParcelFileDescriptor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes3.dex */
final class zzbsb extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbse zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsb(zzbse zzbseVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbseVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbsb(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbsb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:11:0x0044). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzbse zzbseVar = this.zzc;
            com.google.android.libraries.wear.companion.accounts.internal.zzp zzpVar = zzbseVar.zzf;
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = zzbseVar.zzp;
            if (autoCloseInputStream == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputStream");
                autoCloseInputStream = null;
            }
            ReceiveChannel receiveChannelZza = zzpVar.zza(autoCloseInputStream);
            Intrinsics.checkNotNullParameter(receiveChannelZza, "<set-?>");
            zzbseVar.zzc = receiveChannelZza;
            it = zzbseVar.zzb().iterator();
        } else {
            if (i == 1) {
                it = (ChannelIterator) this.zza;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    return Unit.INSTANCE;
                }
                com.google.android.libraries.wear.companion.accounts.internal.zzo zzoVar = (com.google.android.libraries.wear.companion.accounts.internal.zzo) it.next();
                zzbse zzbseVar2 = this.zzc;
                CoroutineDispatcher coroutineDispatcher = zzbseVar2.zzh;
                zzbsa zzbsaVar = new zzbsa(zzoVar, zzbseVar2, null);
                this.zza = it;
                this.zzb = 2;
                if (BuildersKt.withContext(coroutineDispatcher, zzbsaVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            it = (ChannelIterator) this.zza;
            ResultKt.throwOnFailure(obj);
        }
        this.zza = it;
        this.zzb = 1;
        obj = it.hasNext(this);
        if (obj != coroutine_suspended) {
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return coroutine_suspended;
    }
}
