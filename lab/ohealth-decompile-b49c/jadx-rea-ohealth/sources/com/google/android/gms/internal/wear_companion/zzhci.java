package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzhci extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzhcx zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhci(zzhcx zzhcxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhcxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhci zzhciVar = new zzhci(this.zzb, continuation);
        zzhciVar.zzd = obj;
        return zzhciVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhci) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0125  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0069 -> B:18:0x006a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzjkj {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzd;
            if (!this.zzb.zza().get()) {
            }
        } else {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.zzd;
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = coroutineScope;
                zzhcx.zzs.zzg(zzhce.zza);
                zzhch zzhchVar = new zzhch(BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new zzhcg(this.zzb, null), 3, null), null);
                this.zzd = coroutineScope2;
                this.zza = 2;
                obj = TimeoutKt.withTimeoutOrNull(60000L, zzhchVar, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            coroutineScope = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) obj;
            if (bArr == null) {
                final zzali zzaliVarZzb = zzali.zzb(bArr);
                Intrinsics.checkNotNullExpressionValue(zzaliVarZzb, "parseFrom(...)");
                zzhcx.zzs.zzg(zzhbx.zza);
                switch (zzhcf.zza[zzaliVarZzb.zza().ordinal()]) {
                    case 1:
                    case 2:
                        zzhcx.zzs.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhca
                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Object invoke() {
                                zzalh zzalhVarZza = zzaliVarZzb.zza();
                                StringBuilder sb = new StringBuilder(String.valueOf(zzalhVarZza).length() + 33);
                                sb.append("Check in success from ping with ");
                                sb.append(zzalhVarZza);
                                sb.append(".");
                                return sb.toString();
                            }
                        });
                        zzhcx zzhcxVar = this.zzb;
                        zzhcxVar.zza().set(true);
                        zzhcxVar.zzr(GmsCheckInSetupStep.Status.Success.INSTANCE);
                        break;
                    case 3:
                    case 4:
                        zzhcx.zzs.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhcb
                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Object invoke() {
                                zzalh zzalhVarZza = zzaliVarZzb.zza();
                                StringBuilder sb = new StringBuilder(String.valueOf(zzalhVarZza).length() + 32);
                                sb.append("Check in failed from ping with ");
                                sb.append(zzalhVarZza);
                                sb.append(".");
                                return sb.toString();
                            }
                        });
                        zzhcx zzhcxVar2 = this.zzb;
                        zzhcxVar2.zza().set(true);
                        zzhcxVar2.zzr(GmsCheckInSetupStep.Status.Failed.INSTANCE);
                        break;
                    case 5:
                        zzhcx.zzs.zze(zzhcc.zza);
                        zzhcx zzhcxVar3 = this.zzb;
                        zzhcxVar3.zza().set(true);
                        zzhcxVar3.zzr(GmsCheckInSetupStep.Status.Failed.INSTANCE);
                        break;
                    case 6:
                        zzhcx.zzs.zzg(zzhcd.zza);
                        break;
                    default:
                        zzhcx.zzs.zze(zzhbz.zza);
                        break;
                }
            } else {
                zzhcx.zzs.zze(zzhby.zza);
                zzhcx zzhcxVar4 = this.zzb;
                zzbkz zzbkzVar = zzhcxVar4.zze;
                String strZza = zzald.zzb.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
                zzbkzVar.zzd(strZza, zzhcxVar4.zzq(), null);
                zzhcxVar4.zza().set(true);
                zzhcxVar4.zzr(GmsCheckInSetupStep.Status.Failed.INSTANCE);
            }
            if (!this.zzb.zza().get()) {
                this.zzd = coroutineScope;
                this.zza = 1;
                if (DelayKt.delay(60000L, this) != coroutine_suspended) {
                    CoroutineScope coroutineScope22 = coroutineScope;
                    zzhcx.zzs.zzg(zzhce.zza);
                    zzhch zzhchVar2 = new zzhch(BuildersKt__Builders_commonKt.async$default(coroutineScope22, null, null, new zzhcg(this.zzb, null), 3, null), null);
                    this.zzd = coroutineScope22;
                    this.zza = 2;
                    obj = TimeoutKt.withTimeoutOrNull(60000L, zzhchVar2, this);
                    if (obj != coroutine_suspended) {
                        coroutineScope = coroutineScope22;
                        byte[] bArr2 = (byte[]) obj;
                        if (bArr2 == null) {
                        }
                        if (!this.zzb.zza().get()) {
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }
}
