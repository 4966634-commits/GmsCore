package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgys extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgyw zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgys(zzgyw zzgywVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgys zzgysVar = new zzgys(this.zzb, continuation);
        zzgysVar.zzd = obj;
        return zzgysVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgys) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bc, code lost:
    
        if (r14 != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00dd, code lost:
    
        if (r6.zzz(r13) == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6 A[PHI: r14
  0x00a6: PHI (r14v8 java.lang.Object) = (r14v5 java.lang.Object), (r14v7 java.lang.Object), (r14v32 java.lang.Object) binds: [B:17:0x009a, B:19:0x00a4, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca A[PHI: r14
  0x00ca: PHI (r14v12 java.lang.Object) = (r14v8 java.lang.Object), (r14v26 java.lang.Object) binds: [B:21:0x00ac, B:24:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final Object objZza;
        zzgyw zzgywVar;
        Object objM4798errorOrNullimpl;
        zzbpm zzbpmVar;
        final ExitSetupStep.Status failed;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.zzd;
            final zzgyw zzgywVar2 = this.zzb;
            zzgywVar2.zzu.zzb(ExitSetupStep.Status.InProgress.INSTANCE);
            final ConnectionUserType connectionUserType = zzgywVar2.zzd.getConnectionUserType();
            zzgywVar2.zzn.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyr
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    ConnectionUserType connectionUserType2 = connectionUserType;
                    StringBuilder sb = new StringBuilder(String.valueOf(connectionUserType2).length() + 60);
                    sb.append("AwaitDataSyncFeatureFlagEnabled: true, ConnectionUserType: ");
                    sb.append(connectionUserType2);
                    sb.append("}");
                    return sb.toString();
                }
            });
            ArrayList arrayList = new ArrayList();
            if (com.google.android.libraries.wear.companion.setup.model.zzb.zza(connectionUserType)) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgyl(zzgywVar2, null), 3, null));
            }
            arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzgyo(zzgywVar2, null), 3, null));
            this.zza = 1;
            objZza = zzbmg.zza(arrayList, true, this);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                objZza = ((Result) obj).getZza();
                zzgywVar = this.zzb;
                if (Result.m4803isSuccessimpl(objZza)) {
                    zzgyw zzgywVar3 = this.zzb;
                    objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
                    if (objM4798errorOrNullimpl == null) {
                    }
                } else {
                    zzgja zzgjaVar = zzgywVar.zzg;
                    this.zzd = zzgywVar;
                    this.zza = 3;
                    objZza = zzgjaVar.zze(this);
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                ResultKt.throwOnFailure(obj);
                failed = ExitSetupStep.Status.Success.INSTANCE;
                zzgyw zzgywVar4 = this.zzb;
                zzgywVar4.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyq
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        ExitSetupStep.Status status = failed;
                        new StringBuilder(String.valueOf(status).length() + 31);
                        Objects.toString(status);
                        return "Tasks completed, issue status: ".concat(String.valueOf(status));
                    }
                });
                zzgywVar4.zzu.zzb(failed);
                return Unit.INSTANCE;
            }
            zzgywVar = (zzgyw) this.zzd;
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
            zzgywVar.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyp
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return "Maybe detach result: ".concat(Result.m4810toStringimpl(objZza));
                }
            });
            zzgyw zzgywVar32 = this.zzb;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
            if (objM4798errorOrNullimpl == null) {
                ExitSetupStep.Error error = (ExitSetupStep.Error) objM4798errorOrNullimpl;
                zzgnx zzgnxVar = zzgywVar32.zzm;
                switch (zzgxr.zzb[error.ordinal()]) {
                    case 1:
                        zzbpmVar = zzbpm.zzai;
                        break;
                    case 2:
                        zzbpmVar = zzbpm.zzaj;
                        break;
                    case 3:
                        zzbpmVar = zzbpm.zzad;
                        break;
                    case 4:
                        zzbpmVar = zzbpm.zzae;
                        break;
                    case 5:
                        zzbpmVar = zzbpm.zzaf;
                        break;
                    case 6:
                        zzbpmVar = zzbpm.zzag;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                zzgnxVar.zze(zzgywVar32, zzbpmVar, false);
                failed = new ExitSetupStep.Status.Failed(error);
                zzgyw zzgywVar42 = this.zzb;
                zzgywVar42.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyq
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        ExitSetupStep.Status status = failed;
                        new StringBuilder(String.valueOf(status).length() + 31);
                        Objects.toString(status);
                        return "Tasks completed, issue status: ".concat(String.valueOf(status));
                    }
                });
                zzgywVar42.zzu.zzb(failed);
                return Unit.INSTANCE;
            }
            this.zzd = null;
            this.zza = 4;
        }
        zzgyw zzgywVar5 = this.zzb;
        if (Result.m4803isSuccessimpl(objZza)) {
            this.zza = 2;
            objZza = zzgywVar5.zzA(this);
            if (objZza != coroutine_suspended) {
                zzgywVar = this.zzb;
                if (Result.m4803isSuccessimpl(objZza)) {
                }
            }
            return coroutine_suspended;
        }
        zzgyw zzgywVar422 = this.zzb;
        zzgywVar422.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                ExitSetupStep.Status status = failed;
                new StringBuilder(String.valueOf(status).length() + 31);
                Objects.toString(status);
                return "Tasks completed, issue status: ".concat(String.valueOf(status));
            }
        });
        zzgywVar422.zzu.zzb(failed);
        return Unit.INSTANCE;
    }
}
