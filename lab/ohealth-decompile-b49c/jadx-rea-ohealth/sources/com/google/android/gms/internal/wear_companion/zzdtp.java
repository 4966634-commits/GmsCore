package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdtp implements zzdts {
    private final zzbkz zza;
    private final zzbla zzb;
    private final CoroutineDispatcher zzc;
    private final zzbjd zzd;

    public zzdtp(zzbkz messageClientReceiver, zzbla sender, CoroutineDispatcher mainDispatcher, zzbjd dataClientReader) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        this.zza = messageClientReceiver;
        this.zzb = sender;
        this.zzc = mainDispatcher;
        this.zzd = dataClientReader;
    }

    public static final /* synthetic */ zzdtg zzc(zzdtp zzdtpVar, String str, Function1 function1) {
        return new zzdtg(str, function1, zzdtpVar.zzc);
    }

    public static final /* synthetic */ zzdte zze(zzdtp zzdtpVar, String str, Function1 function1) {
        return new zzdte(str, function1, zzdtpVar.zzc);
    }

    public static final /* synthetic */ zzdtc zzf(zzdtp zzdtpVar, String str, Function1 function1) {
        return new zzdtc(str, function1, zzdtpVar.zzc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0170, code lost:
    
        if (kotlinx.coroutines.DelayKt.m6353delayVtjQ1oo(r11, r2) != r3) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0170 -> B:13:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, LockScreenType lockScreenType, Continuation continuation) {
        zzdtj zzdtjVar;
        com.google.android.clockwork.api.common.settings.zzaa zzaaVar;
        com.google.android.clockwork.api.common.settings.zzi zziVar;
        int i;
        String str2;
        zzdtj zzdtjVar2;
        int i2;
        String str3;
        com.google.android.clockwork.api.common.settings.zzi zziVar2;
        int i3;
        byte[] bArr;
        if (continuation instanceof zzdtj) {
            zzdtjVar = (zzdtj) continuation;
            int i4 = zzdtjVar.zze;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzdtjVar.zze = i4 - Integer.MIN_VALUE;
            } else {
                zzdtjVar = new zzdtj(this, continuation);
            }
        }
        Object obj = zzdtjVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = zzdtjVar.zze;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            com.google.android.clockwork.api.common.settings.zzh zzhVarZza = com.google.android.clockwork.api.common.settings.zzi.zza();
            Intrinsics.checkNotNullParameter(lockScreenType, "<this>");
            int i6 = zzdtt.zza[lockScreenType.ordinal()];
            if (i6 == 1) {
                zzaaVar = com.google.android.clockwork.api.common.settings.zzaa.NONE;
            } else if (i6 == 2) {
                zzaaVar = com.google.android.clockwork.api.common.settings.zzaa.PIN;
            } else {
                if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zzaaVar = com.google.android.clockwork.api.common.settings.zzaa.GESTURE;
            }
            zzhVarZza.zza(zzaaVar);
            zzjjo zzjjoVarZzR = zzhVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zziVar = (com.google.android.clockwork.api.common.settings.zzi) zzjjoVarZzR;
            i = 0;
            str2 = str;
            zzdtjVar2 = zzdtjVar;
            i2 = 1;
            if (i < i2) {
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = zzdtjVar.zzb;
                i3 = zzdtjVar.zza;
                zziVar2 = zzdtjVar.zzg;
                str3 = zzdtjVar.zzf;
                ResultKt.throwOnFailure(obj);
                zzdtjVar2 = zzdtjVar;
                i2 = i3;
                zziVar = zziVar2;
                str2 = str3;
                i++;
                if (i < i2) {
                    return LockScreenConfigurationState.ERROR;
                }
                zzbla zzblaVar = this.zzb;
                String strA = com.google.android.clockwork.api.common.settings.zzx.zzb.a();
                Intrinsics.checkNotNullExpressionValue(strA, "getPath(...)");
                byte[] bArrZzah = zziVar.zzah();
                Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
                zzdtjVar2.zzf = str2;
                zzdtjVar2.zzg = zziVar;
                zzdtjVar2.zza = i2;
                zzdtjVar2.zzb = i;
                zzdtjVar2.zze = 1;
                Object objZzd = zzbla.zzd(zzblaVar, str2, strA, bArrZzah, null, zzdtjVar2, 8, null);
                if (objZzd != coroutine_suspended) {
                    str3 = str2;
                    zziVar2 = zziVar;
                    obj = objZzd;
                    i3 = i2;
                    zzdtjVar = zzdtjVar2;
                    bArr = (byte[]) obj;
                    if (bArr == null) {
                        try {
                            com.google.android.clockwork.api.common.settings.zzo zzoVarZzb = com.google.android.clockwork.api.common.settings.zzo.zzb(bArr);
                            Intrinsics.checkNotNullExpressionValue(zzoVarZzb, "parseFrom(...)");
                            int i7 = zzdta.zza[zzoVarZzb.zza().ordinal()];
                            if (i7 == 1) {
                                return LockScreenConfigurationState.CONFIGURING_NEW_LOCK_ON_WATCH;
                            }
                            if (i7 == 2) {
                                return LockScreenConfigurationState.VERIFYING_CURRENT_LOCK_ON_WATCH;
                            }
                            if (i7 == 3 || i7 == 4) {
                                return LockScreenConfigurationState.ERROR;
                            }
                            throw new NoWhenBranchMatchedException();
                        } catch (zzjkj e) {
                            String str4 = zzdtq.zza;
                            if (Log.isLoggable(str4, 5)) {
                                Iterator<String> it = StringsKt.chunked("failed parsing response", 4064 - str4.length()).iterator();
                                while (it.hasNext()) {
                                    Log.w(str4, it.next(), e);
                                }
                            }
                            return LockScreenConfigurationState.ERROR;
                        }
                    }
                    String str5 = zzdtq.zza;
                    if (Log.isLoggable(str5, 4)) {
                        Iterator<String> it2 = StringsKt.chunked("Failed to send change request. Retrying in ".concat(String.valueOf(Duration.m6253toStringimpl(zzdtq.zzb))), 4064 - str5.length()).iterator();
                        while (it2.hasNext()) {
                            Log.i(str5, it2.next());
                        }
                    }
                    long j = zzdtq.zzb;
                    zzdtjVar.zzf = str3;
                    zzdtjVar.zzg = zziVar2;
                    zzdtjVar.zza = i3;
                    zzdtjVar.zzb = i;
                    zzdtjVar.zze = 2;
                }
                return coroutine_suspended;
            }
            i = zzdtjVar.zzb;
            i3 = zzdtjVar.zza;
            zziVar2 = zzdtjVar.zzg;
            str3 = zzdtjVar.zzf;
            ResultKt.throwOnFailure(obj);
            bArr = (byte[]) obj;
            if (bArr == null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(SendChannel sendChannel, LockScreenConfigurationState lockScreenConfigurationState) {
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(sendChannel, lockScreenConfigurationState);
        if (!ChannelResult.m6388isSuccessimpl(objTrySendBlocking)) {
            String str = zzdtq.zza;
            Throwable thM6382exceptionOrNullimpl = ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
            if (thM6382exceptionOrNullimpl == null) {
                thM6382exceptionOrNullimpl = new Throwable();
            }
            if (Log.isLoggable(str, 5)) {
                String strM6389toStringimpl = ChannelResult.m6389toStringimpl(objTrySendBlocking);
                StringBuilder sb = new StringBuilder(String.valueOf(lockScreenConfigurationState).length() + 24 + String.valueOf(strM6389toStringimpl).length());
                sb.append("Failed to send ");
                sb.append(lockScreenConfigurationState);
                sb.append(", result=");
                sb.append(strM6389toStringimpl);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), thM6382exceptionOrNullimpl);
                }
            }
        }
        if (lockScreenConfigurationState == LockScreenConfigurationState.ERROR || lockScreenConfigurationState == LockScreenConfigurationState.CANCELLED) {
            SendChannel.DefaultImpls.close$default(sendChannel, null, 1, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdts
    public final Flow zza(String nodeId, LockScreenType type) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(type, "type");
        return FlowKt.callbackFlow(new zzdto(this, nodeId, type, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzdth zzdthVar;
        if (continuation instanceof zzdth) {
            zzdthVar = (zzdth) continuation;
            int i = zzdthVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdthVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdthVar = new zzdth(this, continuation);
            }
        }
        Object objZze = zzdthVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdthVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            zzbjd zzbjdVar = this.zzd;
            String strA = com.google.android.clockwork.api.common.settings.zzx.zza.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getPath(...)");
            zzdthVar.zzc = 1;
            objZze = zzbjdVar.zze(strA, zzdthVar);
            if (objZze != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZze);
            return objZze;
        }
        ResultKt.throwOnFailure(objZze);
        zzdti zzdtiVar = new zzdti(null);
        zzdthVar.zzc = 2;
        Object objZzf = ((zzbja) objZze).zzf(zzdtiVar, zzdthVar);
        return objZzf == coroutine_suspended ? coroutine_suspended : objZzf;
    }
}
