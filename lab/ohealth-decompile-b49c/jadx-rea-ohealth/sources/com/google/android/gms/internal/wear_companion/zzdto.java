package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzdto extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzi = 0;
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzdtp zzf;
    final /* synthetic */ String zzg;
    final /* synthetic */ LockScreenType zzh;
    private /* synthetic */ Object zzj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdto(zzdtp zzdtpVar, String str, LockScreenType lockScreenType, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzdtpVar;
        this.zzg = str;
        this.zzh = lockScreenType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(Ref.BooleanRef booleanRef, zzdtp zzdtpVar, ProducerScope producerScope, LockScreenConfigurationState lockScreenConfigurationState) {
        if (!booleanRef.element) {
            booleanRef.element = true;
            zzdtpVar.zzj(producerScope, lockScreenConfigurationState);
            SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }
        String str = zzdtq.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Ignoring duplicate configuration finished RPC.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdto zzdtoVar = new zzdto(this.zzf, this.zzg, this.zzh, continuation);
        zzdtoVar.zzj = obj;
        return zzdtoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdto) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x018f, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r7, r1, r14) != r0) goto L36;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzdtc zzdtcVarZzf;
        ProducerScope producerScope;
        zzdtg zzdtgVar;
        zzdte zzdteVar;
        final zzdtc zzdtcVar;
        final zzdte zzdteVar2;
        final zzdtg zzdtgVar2;
        ProducerScope producerScope2;
        LockScreenConfigurationState lockScreenConfigurationState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zze;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope3 = (ProducerScope) this.zzj;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LockScreenType lockScreenType = this.zzh;
            String str = this.zzg;
            String str2 = zzdtq.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(lockScreenType).length() + 47 + String.valueOf(str).length());
                sb.append("Starting lock screen config for type ");
                sb.append(lockScreenType);
                sb.append(" on watch ");
                sb.append(str);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            final zzdtp zzdtpVar = this.zzf;
            zzdtg zzdtgVarZzc = zzdtp.zzc(zzdtpVar, str, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdtn
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    zzdtpVar.zzj(producerScope3, (LockScreenConfigurationState) obj2);
                    return Unit.INSTANCE;
                }
            });
            zzbkz zzbkzVar = zzdtpVar.zza;
            String strA = com.google.android.clockwork.api.common.settings.zzx.zzd.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getPath(...)");
            zzbkzVar.zzc(strA, zzdtgVarZzc, null);
            zzdte zzdteVarZze = zzdtp.zze(zzdtpVar, str, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdtk
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    zzdtpVar.zzj(producerScope3, (LockScreenConfigurationState) obj2);
                    return Unit.INSTANCE;
                }
            });
            zzbkz zzbkzVar2 = zzdtpVar.zza;
            String strA2 = com.google.android.clockwork.api.common.settings.zzx.zze.a();
            Intrinsics.checkNotNullExpressionValue(strA2, "getPath(...)");
            zzbkzVar2.zzc(strA2, zzdteVarZze, null);
            zzdtcVarZzf = zzdtp.zzf(zzdtpVar, str, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdtl
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    return zzdto.zzb(booleanRef, zzdtpVar, producerScope3, (LockScreenConfigurationState) obj2);
                }
            });
            zzbkz zzbkzVar3 = zzdtpVar.zza;
            String strA3 = com.google.android.clockwork.api.common.settings.zzx.zzc.a();
            Intrinsics.checkNotNullExpressionValue(strA3, "getPath(...)");
            zzbkzVar3.zzc(strA3, zzdtcVarZzf, null);
            this.zzj = producerScope3;
            this.zza = zzdtgVarZzc;
            this.zzb = zzdteVarZze;
            this.zzc = zzdtcVarZzf;
            this.zze = 1;
            Object objZzi = zzdtpVar.zzi(str, lockScreenType, this);
            if (objZzi != coroutine_suspended) {
                producerScope = producerScope3;
                obj = objZzi;
                zzdtgVar = zzdtgVarZzc;
                zzdteVar = zzdteVarZze;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            zzdtcVarZzf = (zzdtc) this.zzc;
            zzdteVar = (zzdte) this.zzb;
            zzdtgVar = (zzdtg) this.zza;
            producerScope = (ProducerScope) this.zzj;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            lockScreenConfigurationState = (LockScreenConfigurationState) this.zzd;
            zzdtcVar = (zzdtc) this.zzc;
            zzdteVar2 = (zzdte) this.zzb;
            zzdtgVar2 = (zzdtg) this.zza;
            producerScope2 = (ProducerScope) this.zzj;
            ResultKt.throwOnFailure(obj);
            if (lockScreenConfigurationState != LockScreenConfigurationState.ERROR || lockScreenConfigurationState == LockScreenConfigurationState.CANCELLED) {
                SendChannel.DefaultImpls.close$default(producerScope2.getChannel(), null, 1, null);
            }
            final zzdtp zzdtpVar2 = this.zzf;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdtm
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzdtp zzdtpVar3 = zzdtpVar2;
                    zzbkz zzbkzVar4 = zzdtpVar3.zza;
                    String strA4 = com.google.android.clockwork.api.common.settings.zzx.zzd.a();
                    Intrinsics.checkNotNullExpressionValue(strA4, "getPath(...)");
                    zzbkzVar4.zzd(strA4, zzdtgVar2, null);
                    zzbkz zzbkzVar5 = zzdtpVar3.zza;
                    String strA5 = com.google.android.clockwork.api.common.settings.zzx.zze.a();
                    Intrinsics.checkNotNullExpressionValue(strA5, "getPath(...)");
                    zzbkzVar5.zzd(strA5, zzdteVar2, null);
                    zzbkz zzbkzVar6 = zzdtpVar3.zza;
                    String strA6 = com.google.android.clockwork.api.common.settings.zzx.zzc.a();
                    Intrinsics.checkNotNullExpressionValue(strA6, "getPath(...)");
                    zzbkzVar6.zzd(strA6, zzdtcVar, null);
                    return Unit.INSTANCE;
                }
            };
            this.zzj = null;
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = 3;
        }
        LockScreenConfigurationState lockScreenConfigurationState2 = (LockScreenConfigurationState) obj;
        String str3 = zzdtq.zza;
        if (Log.isLoggable(str3, 4)) {
            new StringBuilder(String.valueOf(lockScreenConfigurationState2).length() + 55);
            Objects.toString(lockScreenConfigurationState2);
            Iterator<String> it2 = StringsKt.chunked("Received change lock screen request result from watch: ".concat(String.valueOf(lockScreenConfigurationState2)), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str3, it2.next());
            }
        }
        this.zzj = producerScope;
        this.zza = zzdtgVar;
        this.zzb = zzdteVar;
        this.zzc = zzdtcVarZzf;
        this.zzd = lockScreenConfigurationState2;
        this.zze = 2;
        if (producerScope.send(lockScreenConfigurationState2, this) != coroutine_suspended) {
            zzdtcVar = zzdtcVarZzf;
            zzdteVar2 = zzdteVar;
            zzdtgVar2 = zzdtgVar;
            producerScope2 = producerScope;
            lockScreenConfigurationState = lockScreenConfigurationState2;
            if (lockScreenConfigurationState != LockScreenConfigurationState.ERROR) {
            }
            SendChannel.DefaultImpls.close$default(producerScope2.getChannel(), null, 1, null);
            final zzdtp zzdtpVar22 = this.zzf;
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdtm
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzdtp zzdtpVar3 = zzdtpVar22;
                    zzbkz zzbkzVar4 = zzdtpVar3.zza;
                    String strA4 = com.google.android.clockwork.api.common.settings.zzx.zzd.a();
                    Intrinsics.checkNotNullExpressionValue(strA4, "getPath(...)");
                    zzbkzVar4.zzd(strA4, zzdtgVar2, null);
                    zzbkz zzbkzVar5 = zzdtpVar3.zza;
                    String strA5 = com.google.android.clockwork.api.common.settings.zzx.zze.a();
                    Intrinsics.checkNotNullExpressionValue(strA5, "getPath(...)");
                    zzbkzVar5.zzd(strA5, zzdteVar2, null);
                    zzbkz zzbkzVar6 = zzdtpVar3.zza;
                    String strA6 = com.google.android.clockwork.api.common.settings.zzx.zzc.a();
                    Intrinsics.checkNotNullExpressionValue(strA6, "getPath(...)");
                    zzbkzVar6.zzd(strA6, zzdtcVar, null);
                    return Unit.INSTANCE;
                }
            };
            this.zzj = null;
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = 3;
        }
        return coroutine_suspended;
    }
}
