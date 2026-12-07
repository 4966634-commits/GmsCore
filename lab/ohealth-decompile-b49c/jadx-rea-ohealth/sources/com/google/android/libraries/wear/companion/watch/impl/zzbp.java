package com.google.android.libraries.wear.companion.watch.impl;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzhxh;
import com.google.android.gms.internal.wear_companion.zzhxk;
import com.google.android.libraries.wear.companion.watch.UnpairResult;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes4.dex */
final class zzbp extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzl = 0;
    Object zza;
    int zzb;
    int zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzhxk zze;
    final /* synthetic */ zzbr zzf;
    final /* synthetic */ boolean zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ boolean zzi;
    final /* synthetic */ boolean zzj;
    final /* synthetic */ zzbpe zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbp(boolean z, zzhxk zzhxkVar, zzbr zzbrVar, boolean z2, boolean z3, boolean z4, boolean z5, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = z;
        this.zze = zzhxkVar;
        this.zzf = zzbrVar;
        this.zzg = z2;
        this.zzh = z3;
        this.zzi = z4;
        this.zzj = z5;
        this.zzk = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbp(this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r15 != r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        if (r15 != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (r15 != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d1, code lost:
    
        if (com.google.android.libraries.wear.companion.watch.impl.zzbr.zzc(r13.zzf, r13) == r0) goto L51;
     */
    /* JADX WARN: Path cross not found for [B:4:0x000d, B:16:0x0047], limit reached: 49 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6 A[PHI: r13 r15
  0x00f6: PHI (r13v4 com.google.android.libraries.wear.companion.watch.impl.zzbp) = 
  (r13v6 com.google.android.libraries.wear.companion.watch.impl.zzbp)
  (r13v7 com.google.android.libraries.wear.companion.watch.impl.zzbp)
 binds: [B:31:0x00ab, B:40:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r15v21 com.google.android.libraries.wear.companion.watch.UnpairResult) = 
  (r15v22 com.google.android.libraries.wear.companion.watch.UnpairResult)
  (r15v23 com.google.android.libraries.wear.companion.watch.UnpairResult)
 binds: [B:31:0x00ab, B:40:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0141  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d1 -> B:11:0x002b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzbp zzbpVar;
        final UnpairResult unpairResult;
        int i;
        Map mapZza;
        final zzhxk zzhxkVar;
        UnpairResult unpairResult2;
        UnpairResult unpairResult3;
        final int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.zzc;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zzd) {
                zzhxk zzhxkVar2 = this.zze;
                String strZza = zzhxkVar2.zza();
                String strOrNull = zzhxkVar2.getMacAddress().orNull();
                zzhxh zzhxhVar = this.zzf.zzl;
                this.zzc = 1;
                obj = zzhxhVar.zzc(strZza, strOrNull, this);
            } else {
                zzhxk zzhxkVar3 = this.zze;
                if (zzhxkVar3.isEmulator()) {
                    zzhxh zzhxhVar2 = this.zzf.zzl;
                    String displayName = zzhxkVar3.getDisplayName();
                    String peerId = zzhxkVar3.getPeerId();
                    this.zzc = 2;
                    obj = zzhxhVar2.zza(displayName, peerId, this);
                } else {
                    zzbr zzbrVar = this.zzf;
                    boolean z = this.zzg;
                    boolean z2 = this.zzh;
                    boolean z3 = this.zzi;
                    boolean z4 = this.zzj;
                    zzhxh zzhxhVar3 = zzbrVar.zzl;
                    this.zzc = 3;
                    zzbpVar = this;
                    obj = zzhxhVar3.zzb(zzhxkVar3, z, z2, z3, z4, zzbpVar);
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(obj);
            unpairResult = (UnpairResult) obj;
            zzbpVar = this;
            i = 1;
            if (i >= 4) {
            }
            return coroutine_suspended;
        }
        if (i3 == 2) {
            ResultKt.throwOnFailure(obj);
            unpairResult = (UnpairResult) obj;
            zzbpVar = this;
            i = 1;
            if (i >= 4) {
            }
            return coroutine_suspended;
        }
        if (i3 == 3) {
            ResultKt.throwOnFailure(obj);
            zzbpVar = this;
            unpairResult = (UnpairResult) obj;
            i = 1;
            if (i >= 4) {
                zzbr zzbrVar2 = zzbpVar.zzf;
                mapZza = zzbrVar2.zza();
                zzhxkVar = zzbpVar.zze;
                if (mapZza.containsKey(zzhxkVar.getPeerId())) {
                }
                Context appContext = zzbrVar2.zzc;
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intent intent = new Intent(appContext, (Class<?>) PairedWatchesBroadcastReceiver.class);
                intent.setAction("com.google.android.libraries.wear.companion.watch.impl.ACTION_WATCH_UNPAIRED");
                appContext.sendBroadcast(intent);
                zzbrVar2.zzO.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzbm
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        String peerId2 = zzhxkVar.getPeerId();
                        int length = String.valueOf(peerId2).length();
                        UnpairResult unpairResult4 = unpairResult;
                        StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(unpairResult4).length());
                        sb.append("Finished unpairing ");
                        sb.append(peerId2);
                        sb.append(": ");
                        sb.append(unpairResult4);
                        return sb.toString();
                    }
                });
                zzbpVar.zza = unpairResult;
                zzbpVar.zzc = 6;
                if (zzhxkVar.zzf(zzbpVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i3 != 4) {
            if (i3 != 5) {
                unpairResult2 = (UnpairResult) this.zza;
                ResultKt.throwOnFailure(obj);
                zzbpVar = this;
                zzbpVar.zzk.zzb(unpairResult2);
                return Unit.INSTANCE;
            }
            i2 = this.zzb;
            unpairResult3 = (UnpairResult) this.zza;
            ResultKt.throwOnFailure(obj);
            zzbpVar = this;
            unpairResult = unpairResult3;
            zzbr zzbrVar3 = zzbpVar.zzf;
            if (zzbrVar3.zza().containsKey(zzbpVar.zze.getPeerId())) {
                zzbrVar3.zzO.zzc(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzbo
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        int i4 = i2;
                        StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 64);
                        sb.append("Connection config for the watch exists even after ");
                        sb.append(i4);
                        sb.append(" second delay.");
                        return sb.toString();
                    }
                });
                i = i2 + 1;
                if (i >= 4) {
                    Duration.Companion companion = Duration.INSTANCE;
                    long duration = DurationKt.toDuration(1, DurationUnit.SECONDS);
                    zzbpVar.zza = unpairResult;
                    zzbpVar.zzb = i;
                    zzbpVar.zzc = 4;
                    if (DelayKt.m6353delayVtjQ1oo(duration, zzbpVar) != coroutine_suspended) {
                        i2 = i;
                        unpairResult3 = unpairResult;
                        zzbpVar.zza = unpairResult3;
                        zzbpVar.zzb = i2;
                        zzbpVar.zzc = 5;
                    }
                }
                return coroutine_suspended;
            }
            zzbr zzbrVar22 = zzbpVar.zzf;
            mapZza = zzbrVar22.zza();
            zzhxkVar = zzbpVar.zze;
            if (mapZza.containsKey(zzhxkVar.getPeerId())) {
                zzbrVar22.zzO.zzc(zzbn.zza);
            }
            Context appContext2 = zzbrVar22.zzc;
            Intrinsics.checkNotNullParameter(appContext2, "appContext");
            Intent intent2 = new Intent(appContext2, (Class<?>) PairedWatchesBroadcastReceiver.class);
            intent2.setAction("com.google.android.libraries.wear.companion.watch.impl.ACTION_WATCH_UNPAIRED");
            appContext2.sendBroadcast(intent2);
            zzbrVar22.zzO.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzbm
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    String peerId2 = zzhxkVar.getPeerId();
                    int length = String.valueOf(peerId2).length();
                    UnpairResult unpairResult4 = unpairResult;
                    StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(unpairResult4).length());
                    sb.append("Finished unpairing ");
                    sb.append(peerId2);
                    sb.append(": ");
                    sb.append(unpairResult4);
                    return sb.toString();
                }
            });
            zzbpVar.zza = unpairResult;
            zzbpVar.zzc = 6;
            if (zzhxkVar.zzf(zzbpVar) != coroutine_suspended) {
                unpairResult2 = unpairResult;
                zzbpVar.zzk.zzb(unpairResult2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        i2 = this.zzb;
        unpairResult3 = (UnpairResult) this.zza;
        ResultKt.throwOnFailure(obj);
        zzbpVar = this;
        zzbpVar.zza = unpairResult3;
        zzbpVar.zzb = i2;
        zzbpVar.zzc = 5;
    }
}
