package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
final class zzijt extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zziju zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzijt(zziju zzijuVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzijuVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzijt(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzijt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0074, code lost:
    
        r3.zzg.setValue(new com.google.android.gms.internal.wear_companion.zzijl(r2));
        r3 = 5;
        r2 = r11;
        r8 = r17;
        r9 = r18;
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x042a, code lost:
    
        if (r2.emit(r3, r20) != r1) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e A[PHI: r2 r3 r4 r8 r9 r11
  0x007e: PHI (r2v38 kotlinx.coroutines.channels.ChannelIterator) = (r2v47 kotlinx.coroutines.channels.ChannelIterator), (r2v50 kotlinx.coroutines.channels.ChannelIterator) binds: [B:19:0x007c, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r3v16 int) = (r3v28 int), (r3v0 int) binds: [B:19:0x007c, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r4v16 int) = (r4v21 int), (r4v0 int) binds: [B:19:0x007c, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r8v29 char) = (r8v34 char), (r8v0 char) binds: [B:19:0x007c, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r9v34 int) = (r9v41 int), (r9v0 int) binds: [B:19:0x007c, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r11v7 java.lang.Object) = (r11v13 java.lang.Object), (r11v14 java.lang.Object) binds: [B:19:0x007c, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x043f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x02d6 -> B:73:0x02d7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        int i;
        char c;
        ChannelIterator channelIterator;
        Object objM6363withTimeoutOrNullKLykuaI;
        zzaux zzauxVar;
        Object objAwait;
        zzaup zzaupVar;
        String str;
        Object objHasNext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zzc;
        int i3 = 5;
        int i4 = 2;
        char c2 = 0;
        int i5 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Channel channel = this.zzd.zzn;
            if (channel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoSyncChannel");
                channel = null;
            }
            it = channel.iterator();
            this.zza = it;
            this.zzc = i5;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            it = (ChannelIterator) this.zza;
            ResultKt.throwOnFailure(obj);
            objHasNext = obj;
            if (((Boolean) objHasNext).booleanValue()) {
            }
            c = c2;
            i = i5;
            String[] strArr = this.zzd.zze;
            str = strArr[c];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            }
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            zzaupVar = (zzaup) this.zzb;
            channelIterator = (ChannelIterator) this.zza;
            ResultKt.throwOnFailure(obj);
            objAwait = obj;
            c = 0;
            i = 1;
            if (((Boolean) objAwait).booleanValue()) {
            }
            return coroutine_suspended;
        }
        if (i2 == 3) {
            ResultKt.throwOnFailure(obj);
            c = c2;
            i = i5;
            String[] strArr2 = this.zzd.zze;
            str = strArr2[c];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            }
            return Unit.INSTANCE;
        }
        if (i2 != 4) {
            it = (ChannelIterator) this.zza;
            ResultKt.throwOnFailure(obj);
            c = 0;
            i = 1;
            int i6 = 5;
            this.zzd.zzg.setValue(zzijj.zza);
            i3 = i6;
            c2 = c;
            i5 = i;
            this.zza = it;
            this.zzc = i5;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
                if (((Boolean) objHasNext).booleanValue()) {
                    zzaup zzaupVar2 = (zzaup) it.next();
                    zziju zzijuVar = this.zzd;
                    if (zzijuVar.zzi.get()) {
                        String[] strArr3 = zzijuVar.zze;
                        if (Log.isLoggable(strArr3[c2], i3)) {
                            for (String str2 : StringsKt.chunked("Processing write channel while closed, aborting", (4063 - strArr3[i5].length()) - strArr3[c2].length())) {
                                String str3 = strArr3[i5];
                                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + i5 + String.valueOf(str2).length());
                                sb.append(str3);
                                sb.append(" ");
                                sb.append(str2);
                                Log.w(strArr3[c2], sb.toString());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    zzijuVar.zzh = CompletableDeferredKt.CompletableDeferred$default(null, i5, null);
                    String[] strArr4 = zzijuVar.zze;
                    String str4 = strArr4[c2];
                    if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                        int length = (4063 - strArr4[i5].length()) - strArr4[c2].length();
                        int iZzau = zzaupVar2.zzau();
                        c = c2;
                        i = i5;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzau).length() + 17);
                        sb2.append("current message: ");
                        sb2.append(iZzau);
                        for (String str5 : StringsKt.chunked(sb2.toString(), length)) {
                            String str6 = strArr4[i];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb3.append(str6);
                            sb3.append(" ");
                            sb3.append(str5);
                            Log.d(strArr4[c], sb3.toString());
                        }
                    } else {
                        c = c2;
                        i = i5;
                    }
                    zzcoz zzcozVar = zzijuVar.zzl;
                    if (zzcozVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("protoWriter");
                        zzcozVar = null;
                    }
                    SingleValueStream singleValueStreamZza = zzcozVar.zza(zzaupVar2);
                    this.zza = it;
                    this.zzb = zzaupVar2;
                    this.zzc = i4;
                    objAwait = singleValueStreamZza.await(this);
                    if (objAwait != coroutine_suspended) {
                        channelIterator = it;
                        zzaupVar = zzaupVar2;
                        if (((Boolean) objAwait).booleanValue()) {
                            zziju zzijuVar2 = this.zzd;
                            String[] strArr5 = zzijuVar2.zze;
                            String str7 = strArr5[c];
                            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                                int length2 = (4063 - strArr5[i].length()) - strArr5[c].length();
                                int iZzau2 = zzaupVar.zzau();
                                StringBuilder sb4 = new StringBuilder(String.valueOf(iZzau2).length() + 29);
                                sb4.append("error while writing message: ");
                                sb4.append(iZzau2);
                                for (String str8 : StringsKt.chunked(sb4.toString(), length2)) {
                                    String str9 = strArr5[i];
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                                    sb5.append(str9);
                                    sb5.append(" ");
                                    sb5.append(str8);
                                    Log.d(strArr5[c], sb5.toString());
                                }
                            }
                            zzijuVar2.zzg.setValue(zzijj.zza);
                            MutableSharedFlow mutableSharedFlowZza = zzijuVar2.zza();
                            zzijc zzijcVar = zzijc.zzc;
                            this.zza = null;
                            this.zzb = null;
                            this.zzc = 3;
                        } else {
                            zziju zzijuVar3 = this.zzd;
                            String[] strArr6 = zzijuVar3.zze;
                            String str10 = strArr6[c];
                            if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                                int length3 = (4063 - strArr6[i].length()) - strArr6[c].length();
                                int iZzau3 = zzaupVar.zzau();
                                StringBuilder sb6 = new StringBuilder(String.valueOf(iZzau3).length() + 22);
                                sb6.append("successfully written: ");
                                sb6.append(iZzau3);
                                for (String str11 : StringsKt.chunked(sb6.toString(), length3)) {
                                    String str12 = strArr6[i];
                                    StringBuilder sb7 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                                    sb7.append(str12);
                                    sb7.append(" ");
                                    sb7.append(str11);
                                    Log.d(strArr6[c], sb7.toString());
                                }
                            }
                            zzijuVar3.zzg.setValue(zziji.zza);
                            long j = zziju.zzo;
                            zzijs zzijsVar = new zzijs(zzijuVar3, null);
                            this.zza = channelIterator;
                            this.zzb = null;
                            this.zzc = 4;
                            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzijsVar, this);
                            if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                                zzauxVar = (zzaux) objM6363withTimeoutOrNullKLykuaI;
                                if (zzauxVar != null) {
                                    zziju zzijuVar4 = this.zzd;
                                    String[] strArr7 = zzijuVar4.zze;
                                    if (Log.isLoggable(strArr7[c], 6)) {
                                        for (String str13 : StringsKt.chunked("Timed out waiting for response from GMS channel", (4063 - strArr7[i].length()) - strArr7[c].length())) {
                                            String str14 = strArr7[i];
                                            StringBuilder sb8 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                                            sb8.append(str14);
                                            sb8.append(" ");
                                            sb8.append(str13);
                                            Log.e(strArr7[c], sb8.toString());
                                        }
                                    }
                                    MutableSharedFlow mutableSharedFlowZza2 = zzijuVar4.zza();
                                    zzijc zzijcVar2 = zzijc.zzb;
                                    this.zza = channelIterator;
                                    i6 = 5;
                                    this.zzc = 5;
                                    if (mutableSharedFlowZza2.emit(zzijcVar2, this) != coroutine_suspended) {
                                        it = channelIterator;
                                        this.zzd.zzg.setValue(zzijj.zza);
                                        i3 = i6;
                                        c2 = c;
                                        i5 = i;
                                        this.zza = it;
                                        this.zzc = i5;
                                        objHasNext = it.hasNext(this);
                                        if (objHasNext != coroutine_suspended) {
                                        }
                                    }
                                } else {
                                    zziju zzijuVar5 = this.zzd;
                                    String[] strArr8 = zzijuVar5.zze;
                                    String str15 = strArr8[c];
                                    if (zzbne.zza() ? Log.isLoggable(str15, 3) : Log.isLoggable(str15, 4)) {
                                        int length4 = (4063 - strArr8[i].length()) - strArr8[c].length();
                                        int iZzau4 = zzauxVar.zzau();
                                        StringBuilder sb9 = new StringBuilder(String.valueOf(iZzau4).length() + 20);
                                        sb9.append("Completing response ");
                                        sb9.append(iZzau4);
                                        for (String str16 : StringsKt.chunked(sb9.toString(), length4)) {
                                            String str17 = strArr8[i];
                                            StringBuilder sb10 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str16).length());
                                            sb10.append(str17);
                                            sb10.append(" ");
                                            sb10.append(str16);
                                            Log.d(strArr8[c], sb10.toString());
                                        }
                                        zzijuVar5.zzg.setValue(new zzijl(zzauxVar));
                                        i3 = 5;
                                        it = channelIterator;
                                        c2 = c;
                                        i5 = i;
                                        i4 = 2;
                                    } else {
                                        zzijuVar5.zzg.setValue(new zzijl(zzauxVar));
                                        i3 = 5;
                                        it = channelIterator;
                                        c2 = c;
                                        i5 = i;
                                        i4 = 2;
                                    }
                                    this.zza = it;
                                    this.zzc = i5;
                                    objHasNext = it.hasNext(this);
                                    if (objHasNext != coroutine_suspended) {
                                    }
                                }
                            }
                        }
                    }
                }
                c = c2;
                i = i5;
                String[] strArr22 = this.zzd.zze;
                str = strArr22[c];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    for (String str18 : StringsKt.chunked("stopped message writes", (4063 - strArr22[i].length()) - strArr22[c].length())) {
                        String str19 = strArr22[i];
                        StringBuilder sb11 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                        sb11.append(str19);
                        sb11.append(" ");
                        sb11.append(str18);
                        Log.d(strArr22[c], sb11.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        ChannelIterator channelIterator2 = (ChannelIterator) this.zza;
        ResultKt.throwOnFailure(obj);
        channelIterator = channelIterator2;
        c = 0;
        i = 1;
        objM6363withTimeoutOrNullKLykuaI = obj;
        zzauxVar = (zzaux) objM6363withTimeoutOrNullKLykuaI;
        if (zzauxVar != null) {
        }
    }
}
