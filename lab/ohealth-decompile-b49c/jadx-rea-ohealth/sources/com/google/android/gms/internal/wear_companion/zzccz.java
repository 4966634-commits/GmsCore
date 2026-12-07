package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ActorScope;
import kotlinx.coroutines.channels.ChannelIterator;

/* loaded from: classes3.dex */
final class zzccz extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzcda zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzccz(zzcda zzcdaVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzcdaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzccz zzcczVar = new zzccz(this.zzc, continuation);
        zzcczVar.zze = obj;
        return zzcczVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzccz) create((ActorScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        if (r12 == r0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0064 -> B:16:0x0068). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        ChannelIterator channelIterator;
        Object objHasNext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            it = ((ActorScope) this.zze).getChannel().iterator();
            this.zze = it;
            this.zza = null;
            this.zzb = 1;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            final zzcct zzcctVar = (zzcct) this.zza;
            channelIterator = (ChannelIterator) this.zze;
            ResultKt.throwOnFailure(obj);
            Object objZza = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(objZza)) {
                List list = (List) objZza;
                String str = zzcdb.zza;
                if (Log.isLoggable(str, 3)) {
                    zzccs zzccsVarZzb = zzcctVar.zzb();
                    int id = zzcctVar.zza().getId();
                    StringBuilder sb = new StringBuilder(String.valueOf(zzccsVarZzb).length() + 25 + String.valueOf(id).length() + 1);
                    sb.append("Performing ");
                    sb.append(zzccsVarZzb);
                    sb.append(" for calendar ");
                    sb.append(id);
                    sb.append(".");
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str, it2.next());
                    }
                }
                Set mutableSet = CollectionsKt.toMutableSet(list);
                int i2 = zzccy.zza[zzcctVar.zzb().ordinal()];
                if (i2 == 1) {
                    mutableSet.remove(Boxing.boxInt(zzcctVar.zza().getId()));
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mutableSet.add(Boxing.boxInt(zzcctVar.zza().getId()));
                }
                String str2 = zzcdb.zza;
                if (Log.isLoggable(str2, 4)) {
                    new StringBuilder(String.valueOf(mutableSet).length() + 30);
                    Objects.toString(mutableSet);
                    Iterator<String> it3 = StringsKt.chunked("Setting disabled calendars to ".concat(String.valueOf(mutableSet)), 4064 - str2.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str2, it3.next());
                    }
                }
                zzcda zzcdaVar = this.zzc;
                com.google.android.clockwork.api.common.settings.zzq zzqVarZzc = com.google.android.clockwork.api.common.settings.zzr.zzc();
                zzqVarZzc.zza(mutableSet);
                zzjjo zzjjoVarZzR = zzqVarZzc.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                a aVar = zzcdaVar.zzc;
                SharedSetting SETTING_DISABLED_CALENDARS = com.google.android.clockwork.api.common.settings.zzc.zza;
                Intrinsics.checkNotNullExpressionValue(SETTING_DISABLED_CALENDARS, "SETTING_DISABLED_CALENDARS");
                aVar.zza(SETTING_DISABLED_CALENDARS, (com.google.android.clockwork.api.common.settings.zzr) zzjjoVarZzR).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzccx
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        zzcctVar.zzc().zzb((SuccessOrFailure) obj2);
                        return Unit.INSTANCE;
                    }
                });
            }
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
            if (objM4798errorOrNullimpl != null) {
                String str3 = zzcdb.zza;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it4 = StringsKt.chunked("Could not retrieve disabled calendars list.", 4064 - str3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.e(str3, it4.next());
                    }
                }
                zzcctVar.zzc().zzb(SuccessOrFailure.FAILURE);
            }
            it = channelIterator;
            this.zze = it;
            this.zza = null;
            this.zzb = 1;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
                channelIterator = it;
                obj = objHasNext;
                if (((Boolean) obj).booleanValue()) {
                    return Unit.INSTANCE;
                }
                zzcctVar = (zzcct) channelIterator.next();
                a aVar2 = this.zzc.zzc;
                this.zze = channelIterator;
                this.zza = zzcctVar;
                this.zzb = 2;
                objZza = zzcdm.zza(aVar2, this);
            }
            return coroutine_suspended;
        }
        ChannelIterator channelIterator2 = (ChannelIterator) this.zze;
        ResultKt.throwOnFailure(obj);
        channelIterator = channelIterator2;
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
