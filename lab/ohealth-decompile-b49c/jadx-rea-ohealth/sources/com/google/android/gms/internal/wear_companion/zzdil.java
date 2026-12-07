package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EuiccError;
import com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmDownloadSetupStep;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdil extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdim zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdil(zzdim zzdimVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdimVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdil(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdil) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        if (r14 != r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        if (r14 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0111, code lost:
    
        if (r14 == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzdex zzdexVar;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdim zzdimVar = this.zzb;
            zzdimVar.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.IN_PROGRESS, null, null, 6, null));
            zzdjc zzdjcVar = zzdimVar.zze;
            if (zzdjcVar instanceof zzdjb) {
                zzdey zzdeyVar = zzdimVar.zzd;
                String str = zzdimVar.zzc;
                String strZzb = ((zzdjb) zzdimVar.zze).zzb();
                String strZza = ((zzdjb) zzdimVar.zze).zza().zza();
                this.zza = 1;
                obj = zzdeyVar.zzi(str, strZzb, strZza, this);
            } else if (zzdjcVar instanceof zzdiy) {
                zzdey zzdeyVar2 = zzdimVar.zzd;
                String str2 = zzdimVar.zzc;
                String strZzm = zzdimVar.zzf.zzm();
                this.zza = 2;
                obj = zzdeyVar2.zzk(str2, strZzm, this);
            } else {
                if (!(zzdjcVar instanceof zzdja)) {
                    throw new IllegalStateException("Confirm download not allowed for the current flow");
                }
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zzdVarZzb = ((zzdja) zzdimVar.zze).zzb();
                if (!(zzdVarZzb instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza)) {
                    throw new IllegalStateException("Check failed.");
                }
                String[] strArr = zzdim.zzo;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str3 : StringsKt.chunked("Get profile metadata from SM-DP: ".concat(((com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza) zzdVarZzb).zza()), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb.append(str4);
                        sb.append(" ");
                        sb.append(str3);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                zzdey zzdeyVar3 = zzdimVar.zzd;
                String str5 = zzdimVar.zzc;
                String strZza2 = ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza) zzdVarZzb).zza();
                this.zza = 3;
                obj = zzdeyVar3.zzj(str5, strZza2, this);
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (i != 1) {
            zzdexVar = i != 2 ? (zzdex) obj : (zzdex) obj;
        }
        zzdexVar = (zzdex) obj;
        if (zzdexVar instanceof zzdet) {
            zzdim zzdimVar2 = this.zzb;
            zzdet zzdetVar = (zzdet) zzdexVar;
            zzdimVar2.zze.zza().zzf(zzdetVar.zza());
            zzdimVar2.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.AVAILABLE, zzdetVar.zza(), null, 4, null));
        } else if (zzdexVar instanceof zzdeo) {
            zzdeo zzdeoVar = (zzdeo) zzdexVar;
            Set setZza = zzdeoVar.zza();
            zzdim zzdimVar3 = this.zzb;
            Iterator it = setZza.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (zzdimVar3.zzf.zze().contains((String) next)) {
                    break;
                }
            }
            String str6 = (String) next;
            if (str6 != null || zzdeoVar.zza().contains("")) {
                zzdimVar3.zze.zza().zzf(str6 == null ? "" : str6);
                zzdimVar3.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.AVAILABLE, str6 == null ? "" : str6, null, 4, null));
            } else {
                zzdimVar3.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.UNAVAILABLE, null, null, 6, null));
            }
        } else if (zzdexVar instanceof zzdeu) {
            this.zzb.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.DEVICE_CONNECTION_ERROR, null, null, 6, null));
        } else if (zzdexVar instanceof zzdek) {
            this.zzb.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.ALREADY_INSTALLED, null, null, 6, null));
        } else if (zzdexVar instanceof zzder) {
            this.zzb.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.UNAVAILABLE, null, null, 6, null));
        } else if (zzdexVar instanceof zzdes) {
            this.zzb.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.BUSY, null, null, 6, null));
        } else if (zzdexVar instanceof zzdeq) {
            zzdim zzdimVar4 = this.zzb;
            if (zzdimVar4.zze instanceof zzdja) {
                String[] strArr2 = zzdim.zzo;
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str7 : StringsKt.chunked("No profile available on DP+, continue to start subscription", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str8 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb2.append(str8);
                        sb2.append(" ");
                        sb2.append(str7);
                        Log.i(strArr2[0], sb2.toString());
                    }
                }
                ((zzdja) zzdimVar4.zze).zzc(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzc.zza);
                zzdimVar4.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.CONTINUE, null, null, 6, null));
            } else {
                String[] strArr3 = zzdim.zzo;
                if (Log.isLoggable(strArr3[0], 6)) {
                    for (String str9 : StringsKt.chunked("Failed to get profile metadata.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str10 = strArr3[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                        sb3.append(str10);
                        sb3.append(" ");
                        sb3.append(str9);
                        Log.e(strArr3[0], sb3.toString());
                    }
                }
                zzdimVar4.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.EUICC_ERROR, null, EuiccError.INSTANCE.zza(((zzdeq) zzdexVar).zza()), 2, null));
            }
        } else {
            String[] strArr4 = zzdim.zzo;
            if (Log.isLoggable(strArr4[0], 5)) {
                for (String str11 : StringsKt.chunked("Unexpected result types for get profile metadata operation", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str12 = strArr4[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb4.append(str12);
                    sb4.append(" ");
                    sb4.append(str11);
                    Log.w(strArr4[0], sb4.toString());
                }
            }
            this.zzb.zzk.zzb(new ConfirmDownloadSetupStep.Status(ConfirmDownloadSetupStep.State.FAILURE, null, null, 6, null));
        }
        return Unit.INSTANCE;
    }
}
