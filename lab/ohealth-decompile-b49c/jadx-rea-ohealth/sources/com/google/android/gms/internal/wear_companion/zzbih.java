package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.AnyThread;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbih implements zzbib {
    private final CapabilityClient zza;

    public zzbih(CapabilityClient capabilityClient) {
        Intrinsics.checkNotNullParameter(capabilityClient, "capabilityClient");
        this.zza = capabilityClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzi(String str, Result result) {
        Object zza = result.getZza();
        if (Result.m4803isSuccessimpl(zza)) {
            String str2 = zzbii.zza;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Added listener for ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str3 = zzbii.zza;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Error while adding listener for ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzj(zzbhy zzbhyVar, Result result) {
        Object zza = result.getZza();
        if (Result.m4803isSuccessimpl(zza)) {
            Boolean bool = (Boolean) zza;
            String str = zzbii.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(zzbhyVar).length() + 19 + String.valueOf(bool).length());
                sb.append("Removed listener ");
                sb.append(zzbhyVar);
                sb.append(": ");
                sb.append(bool);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str2 = zzbii.zza;
            if (Log.isLoggable(str2, 5)) {
                new StringBuilder(String.valueOf(zzbhyVar).length() + 34);
                Objects.toString(zzbhyVar);
                Iterator<String> it2 = StringsKt.chunked("Error while removing listener for ".concat(String.valueOf(zzbhyVar)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbib
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, Continuation continuation) {
        zzbie zzbieVar;
        Object objZzb;
        if (continuation instanceof zzbie) {
            zzbieVar = (zzbie) continuation;
            int i = zzbieVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbieVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbieVar = new zzbie(this, continuation);
            }
        }
        Object obj = zzbieVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbieVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> nkmVarAddLocalCapability = this.zza.addLocalCapability(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarAddLocalCapability, "addLocalCapability(...)");
            zzbieVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarAddLocalCapability, zzbieVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        if (Result.m4803isSuccessimpl(objZzb)) {
            objZzb = zzbia.zza;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            return objZzb;
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        return ((exc instanceof ApiException) && ((ApiException) exc).getStatusCode() == 4006) ? zzbia.zzb : Result.INSTANCE.createFailure(exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbib
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzbig zzbigVar;
        Object objZzb;
        if (continuation instanceof zzbig) {
            zzbigVar = (zzbig) continuation;
            int i = zzbigVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbigVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbigVar = new zzbig(this, continuation);
            }
        }
        Object obj = zzbigVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbigVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> nkmVarRemoveLocalCapability = this.zza.removeLocalCapability(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarRemoveLocalCapability, "removeLocalCapability(...)");
            zzbigVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarRemoveLocalCapability, zzbigVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        if (Result.m4803isSuccessimpl(objZzb)) {
            objZzb = zzbia.zza;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            return objZzb;
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        return ((exc instanceof ApiException) && ((ApiException) exc).getStatusCode() == 4007) ? zzbia.zzb : Result.INSTANCE.createFailure(exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbib
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, boolean z, Continuation continuation) {
        zzbif zzbifVar;
        Object objZzc;
        if (continuation instanceof zzbif) {
            zzbifVar = (zzbif) continuation;
            int i = zzbifVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbifVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbifVar = new zzbif(this, continuation);
            }
        }
        Object obj = zzbifVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbifVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<CapabilityInfo> capability = this.zza.getCapability(str, !z ? 1 : 0);
            Intrinsics.checkNotNullExpressionValue(capability, "getCapability(...)");
            zzbifVar.zzc = 1;
            objZzc = zzbiy.zzc(capability, zzbifVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            return zzbhz.zza((CapabilityInfo) objZzc);
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        String str2 = zzbii.zza;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it = StringsKt.chunked("Failed to get capability", 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next(), exc);
            }
        }
        return SetsKt.emptySet();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbib
    @AnyThread
    public final void zze(final String capability, zzbhy listener) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(listener, "listener");
        nkm<Void> nkmVarAddListener = this.zza.addListener(listener.zza(), zzbiz.zza.zza("*", capability), 0);
        Intrinsics.checkNotNullExpressionValue(nkmVarAddListener, "addListener(...)");
        zzbiy.zzd(nkmVarAddListener, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbid
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzbih.zzi(capability, (Result) obj);
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbib
    @AnyThread
    public final void zzf(final zzbhy listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        nkm<Boolean> nkmVarRemoveListener = this.zza.removeListener(listener.zza());
        Intrinsics.checkNotNullExpressionValue(nkmVarRemoveListener, "removeListener(...)");
        zzbiy.zze(nkmVarRemoveListener, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbic
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzbih.zzj(listener, (Result) obj);
            }
        });
    }
}
