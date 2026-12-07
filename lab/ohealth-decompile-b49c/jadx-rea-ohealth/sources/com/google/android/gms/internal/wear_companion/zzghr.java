package com.google.android.gms.internal.wear_companion;

import androidx.annotation.OpenForTesting;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.oplus.aiunit.vision.nkm;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzghr {
    public static final /* synthetic */ int zza = 0;
    private static final zzggz zzb = new zzggz(null);
    private static final zzdbp zze = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[ConnRestrictions]");
    private final ConnectionClient zzc;
    private final zzgzz zzd;

    public zzghr(ConnectionClient connectionClient, zzgzz setupState) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        this.zzc = connectionClient;
        this.zzd = setupState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(zzghr zzghrVar, Continuation continuation) {
        zzghq zzghqVar;
        if (continuation instanceof zzghq) {
            zzghqVar = (zzghq) continuation;
            int i = zzghqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzghqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzghqVar = new zzghq(zzghrVar, continuation);
            }
        }
        Object obj = zzghqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzghqVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        zzgzz zzgzzVar = zzghrVar.zzd;
        final ConnectionType zzb2 = zzgzzVar.getConnectionUserType().getZzb();
        if (zzb2 == ConnectionType.TETHERED || zzb2 == ConnectionType.UNTETHERED) {
            zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzghi
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i3 = zzghr.zza;
                    ConnectionType connectionType = zzb2;
                    new StringBuilder(String.valueOf(connectionType).length() + 37);
                    Objects.toString(connectionType);
                    return String.valueOf(connectionType).concat(" doesn't support restrictions update.");
                }
            });
            return Unit.INSTANCE;
        }
        ConnectionParams connectionParamsZzb = zzcuy.zzb(zzcuy.zza(zzb2, true), zzgzzVar.zzD());
        ConnectionParams connectionParamsZzb2 = zzcuy.zzb(zzcuy.zza(zzb2, false), zzgzzVar.zzD());
        if (zzcuy.zzc(connectionParamsZzb, connectionParamsZzb2)) {
            zze.zzg(zzgha.zza);
            return Unit.INSTANCE;
        }
        zzghqVar.zzc = 1;
        Object objZzh = zzghrVar.zzh(connectionParamsZzb2, zzghqVar);
        return objZzh == coroutine_suspended ? coroutine_suspended : objZzh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(ConnectionParams connectionParams, Continuation continuation) {
        zzghp zzghpVar;
        ConnectionParams connectionParams2;
        final String str;
        Object objCreateFailure;
        if (continuation instanceof zzghp) {
            zzghpVar = (zzghp) continuation;
            int i = zzghpVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzghpVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzghpVar = new zzghp(this, continuation);
            }
        }
        Object obj = zzghpVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzghpVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            final String strZza = this.zzd.zzaq().zza();
            zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzghb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i3 = zzghr.zza;
                    return "Going to update the restrictions for Connection: ".concat(String.valueOf(strZza));
                }
            });
            nkm<ConnectionConfiguration[]> configs = this.zzc.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzghpVar.zza = connectionParams;
            zzghpVar.zze = strZza;
            zzghpVar.zzd = 1;
            Object objZzc = zzbiy.zzc(configs, zzghpVar);
            if (objZzc != coroutine_suspended) {
                connectionParams2 = connectionParams;
                str = strZza;
                objCreateFailure = objZzc;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        str = zzghpVar.zze;
        connectionParams2 = (ConnectionParams) zzghpVar.zza;
        ResultKt.throwOnFailure(obj);
        objCreateFailure = ((Result) obj).getZza();
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure);
        if (objM4798errorOrNullimpl != null) {
            Result.Companion companion = Result.INSTANCE;
            zze.zzd((Exception) objM4798errorOrNullimpl, zzghc.zza);
            objCreateFailure = companion.createFailure(zzghj.zza);
        }
        if (Result.m4803isSuccessimpl(objCreateFailure)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objCreateFailure;
            int length = connectionConfigurationArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    objCreateFailure = null;
                    break;
                }
                ConnectionConfiguration connectionConfiguration = connectionConfigurationArr[i3];
                if (Intrinsics.areEqual(str, connectionConfiguration.getName())) {
                    objCreateFailure = connectionConfiguration;
                    break;
                }
                i3++;
            }
        }
        if (objCreateFailure == null) {
            Result.Companion companion2 = Result.INSTANCE;
            zze.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzghd
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i4 = zzghr.zza;
                    return "No ConnectionConfig found with name: ".concat(String.valueOf(str));
                }
            });
            objCreateFailure = companion2.createFailure(zzghj.zzb);
        }
        if (!Result.m4803isSuccessimpl(objCreateFailure)) {
            return objCreateFailure;
        }
        ConnectionConfiguration connectionConfigurationBuild = ConnectionConfiguration.builder((ConnectionConfiguration) objCreateFailure).setRestrictions(zzcuy.zzd(connectionParams2)).build();
        zze.zzg(zzghe.zza);
        Intrinsics.checkNotNull(connectionConfigurationBuild);
        zzghpVar.zza = null;
        zzghpVar.zze = null;
        zzghpVar.zzd = 2;
        Object objZzi = zzi(str, connectionConfigurationBuild, zzghpVar);
        return objZzi == coroutine_suspended ? coroutine_suspended : objZzi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[PHI: r7 r8
  0x0096: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:25:0x0088, B:27:0x0094, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r8v9 java.lang.Object) = (r8v4 java.lang.Object), (r8v6 java.lang.Object), (r8v13 java.lang.Object) binds: [B:25:0x0088, B:27:0x0094, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, ConnectionConfiguration connectionConfiguration, Continuation continuation) {
        zzgho zzghoVar;
        Object objZzb;
        if (continuation instanceof zzgho) {
            zzghoVar = (zzgho) continuation;
            int i = zzghoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzghoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzghoVar = new zzgho(this, continuation);
            }
        }
        Object obj = zzghoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzghoVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> nkmVarPutConfig = this.zzc.putConfig(connectionConfiguration);
            Intrinsics.checkNotNullExpressionValue(nkmVarPutConfig, "putConfig(...)");
            zzghoVar.zzd = str;
            zzghoVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarPutConfig, zzghoVar);
            if (objZzb != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ((Result) obj).getZza();
            }
            str = zzghoVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(objZzb)) {
                return objZzb;
            }
            zzghoVar.zzd = null;
            zzghoVar.zzc = 3;
            Object objZzk = zzk(str, zzghoVar);
            return objZzk == coroutine_suspended ? coroutine_suspended : objZzk;
        }
        str = zzghoVar.zzd;
        ResultKt.throwOnFailure(obj);
        objZzb = ((Result) obj).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Result.Companion companion = Result.INSTANCE;
            zze.zzf((Exception) objM4798errorOrNullimpl, zzghf.zza);
            objZzb = companion.createFailure(zzghj.zzc);
        }
        if (Result.m4803isSuccessimpl(objZzb)) {
            zzghoVar.zzd = str;
            zzghoVar.zzc = 2;
            objZzb = zzj(str, zzghoVar);
            if (objZzb != coroutine_suspended) {
                if (Result.m4803isSuccessimpl(objZzb)) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, Continuation continuation) {
        zzghk zzghkVar;
        Object objZzb;
        if (continuation instanceof zzghk) {
            zzghkVar = (zzghk) continuation;
            int i = zzghkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzghkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzghkVar = new zzghk(this, continuation);
            }
        }
        zzghk zzghkVar2 = zzghkVar;
        Object obj = zzghkVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzghkVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzdbp zzdbpVar = zze;
            zzghl zzghlVar = new zzghl(this, str, null);
            zzghkVar2.zzc = 1;
            objZzb = zzcjl.zzb(zzdbpVar, 1000L, 5000L, 2.0d, zzghlVar, zzghkVar2);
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
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            return objZzb;
        }
        Result.Companion companion = Result.INSTANCE;
        zze.zzf((Exception) objM4798errorOrNullimpl, zzghg.zza);
        return companion.createFailure(zzghj.zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(String str, Continuation continuation) {
        zzghm zzghmVar;
        Object objZzb;
        if (continuation instanceof zzghm) {
            zzghmVar = (zzghm) continuation;
            int i = zzghmVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzghmVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzghmVar = new zzghm(this, continuation);
            }
        }
        zzghm zzghmVar2 = zzghmVar;
        Object obj = zzghmVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzghmVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzdbp zzdbpVar = zze;
            zzghn zzghnVar = new zzghn(this, str, null);
            zzghmVar2.zzc = 1;
            objZzb = zzcjl.zzb(zzdbpVar, 1000L, 5000L, 2.0d, zzghnVar, zzghmVar2);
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
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            return objZzb;
        }
        Result.Companion companion = Result.INSTANCE;
        zze.zzf((Exception) objM4798errorOrNullimpl, zzghh.zza);
        return companion.createFailure(zzghj.zze);
    }

    public final Object zza(Continuation continuation) {
        return zzb(this, continuation);
    }
}
