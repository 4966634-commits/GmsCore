package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhkq extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzhks zzb;
    final /* synthetic */ boolean zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhkq(zzhks zzhksVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhksVar;
        this.zzc = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhkq(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhkq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0082, code lost:
    
        if (r13 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (r13 != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        r13 = (com.google.android.gms.internal.wear_companion.zzbuw) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f1, code lost:
    
        if (r7.zzo(r13, r12) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f6, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r1 != 2) goto L42;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final zzbuw zzbuwVar;
        RestoreSetupStep.Status pausedForWifi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final zzhks zzhksVar = this.zzb;
            String name = ((TransferredAccount) CollectionsKt.first(zzhksVar.zzd.zzl())).getAccount().name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            zzhxk zzhxkVar = zzhksVar.zzi;
            zzbux zzbuxVar = null;
            if (zzhxkVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watch");
                zzhxkVar = null;
            }
            boolean zZze = zzhxkVar.zzb().zze();
            final boolean zContains = zzhksVar.zzd.zzX().contains(zzakr.SKIPPABLE_CHARGER_FOR_RESTORE);
            final boolean z = this.zzc;
            zzhks.zzr.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhko
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    boolean z2 = z;
                    int length = String.valueOf(z2).length();
                    boolean z3 = zContains;
                    StringBuilder sb = new StringBuilder(length + 83 + String.valueOf(z3).length());
                    sb.append("resumeSession: ");
                    sb.append(z2);
                    sb.append(", skipChargerForRestore: false, watchSupportsSkipChargerForRestore: ");
                    sb.append(z3);
                    return sb.toString();
                }
            });
            if (z) {
                zzbux zzbuxVar2 = zzhksVar.zzk;
                if (zzbuxVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wearRestoreModel");
                } else {
                    zzbuxVar = zzbuxVar2;
                }
                this.zza = 1;
                obj = zzbuxVar.zzc(lowerCase, zZze, true, this);
            } else {
                zzbux zzbuxVar3 = zzhksVar.zzk;
                if (zzbuxVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wearRestoreModel");
                } else {
                    zzbuxVar = zzbuxVar3;
                }
                this.zza = 2;
                obj = zzbuxVar.zzb(lowerCase, zZze, true, this);
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (i != 1) {
        }
        zzbuwVar = (zzbuw) obj;
        final boolean z2 = this.zzc;
        zzhks.zzr.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhkn
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z3 = z2;
                int length = String.valueOf(z3).length();
                zzbuw zzbuwVar2 = zzbuwVar;
                StringBuilder sb = new StringBuilder(length + 37 + String.valueOf(zzbuwVar2).length());
                sb.append("Restore session, Resuming: ");
                sb.append(z3);
                sb.append(", Result: ");
                sb.append(zzbuwVar2);
                return sb.toString();
            }
        });
        zzhks zzhksVar2 = this.zzb;
        zzhks.zzj(zzhksVar2, zzbuwVar);
        int i2 = zzhkp.zza[zzbuwVar.ordinal()];
        if (i2 == 1) {
            pausedForWifi = RestoreSetupStep.Status.Success.INSTANCE;
        } else if (i2 == 2) {
            pausedForWifi = new RestoreSetupStep.Status.PausedForWifi(new zzhka(zzhksVar2));
        } else if (i2 == 3) {
            pausedForWifi = RestoreSetupStep.Status.Skipped.INSTANCE;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            zzhksVar2.zzg.zze(zzhksVar2, zzbpm.zzJ, false);
            pausedForWifi = new RestoreSetupStep.Status.Failed(RestoreSetupStep.Error.RESTORE_FAILED);
        }
        this.zza = 3;
    }
}
