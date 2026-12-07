package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgtk extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzgto zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtk(zzgto zzgtoVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzgtoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgtk(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgtk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String peerId;
        zzgtk zzgtkVar;
        final String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            str = (String) this.zzb;
            peerId = (String) this.zza;
            ResultKt.throwOnFailure(obj);
            zzgtkVar = this;
        } else {
            ResultKt.throwOnFailure(obj);
            zzgto zzgtoVar = this.zzd;
            peerId = zzgtoVar.zza.zzaq().getPeerId();
            String strZza = zzhl.zzc.zza();
            zzbib zzbibVar = zzgtoVar.zzd;
            Intrinsics.checkNotNull(strZza);
            this.zza = peerId;
            this.zzb = strZza;
            this.zzc = 1;
            zzgtkVar = this;
            obj = zzbibVar.zzc(strZza, false, zzgtkVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strZza;
        }
        final Set set = (Set) obj;
        if (set.contains(peerId)) {
            zzgtp.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgti
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    String str2 = str;
                    int length = String.valueOf(str2).length();
                    String str3 = peerId;
                    StringBuilder sb = new StringBuilder(length + 27 + String.valueOf(str3).length());
                    sb.append("Capability ");
                    sb.append(str2);
                    sb.append(" found in node: ");
                    sb.append(str3);
                    return sb.toString();
                }
            });
            zzgto zzgtoVar2 = zzgtkVar.zzd;
            synchronized (zzgtoVar2.zzg) {
                zzgtoVar2.zzg.zzb(CdmPermissionSyncConsentStep.ConsentStatus.INITIALIZED);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            zzgtp.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgtj
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    String str2 = str;
                    int length = String.valueOf(str2).length();
                    String str3 = peerId;
                    int length2 = String.valueOf(str3).length();
                    Set set2 = set;
                    StringBuilder sb = new StringBuilder(length + 23 + length2 + 1 + String.valueOf(set2).length());
                    sb.append("Capability ");
                    sb.append(str2);
                    sb.append(" not found: ");
                    sb.append(str3);
                    sb.append("/");
                    sb.append(set2);
                    return sb.toString();
                }
            });
            zzgto zzgtoVar3 = zzgtkVar.zzd;
            synchronized (zzgtoVar3.zzg) {
                zzgtoVar3.zzg.zzb(CdmPermissionSyncConsentStep.ConsentStatus.SKIP);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
