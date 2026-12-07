package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EuiccError;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdit extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzdiu zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdit(zzdiu zzdiuVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdiuVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzdiu zzdiuVar, zzdex zzdexVar, List list) {
        DownloadProfileSetupStep.Status status = (DownloadProfileSetupStep.Status) zzdiuVar.zzk.zza();
        if ((status != null ? status.getState() : null) == DownloadProfileSetupStep.State.IN_PROGRESS) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    zzdep zzdepVar = (zzdep) zzdexVar;
                    if (Intrinsics.areEqual(((WatchProfileInfo) it.next()).getIccid(), zzdepVar.zza())) {
                        String[] strArr = zzdiu.zzr;
                        if (Log.isLoggable(strArr[0], 4)) {
                            int length = (4063 - strArr[1].length()) - strArr[0].length();
                            String strZza = zzdepVar.zza();
                            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 54);
                            sb.append("Received profile info for iccid ");
                            sb.append(strZza);
                            sb.append(", restart subscription");
                            for (String str : StringsKt.chunked(sb.toString(), length)) {
                                String str2 = strArr[1];
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                                sb2.append(str2);
                                sb2.append(" ");
                                sb2.append(str);
                                Log.i(strArr[0], sb2.toString());
                            }
                        }
                        ((zzdja) zzdiuVar.zze).zzc(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzc.zza);
                        zzdiuVar.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.CONTINUE, null, false, 6, null));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdit(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdit) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0094, code lost:
    
        if (r0 != r7) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c5, code lost:
    
        if (r0 != r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f8, code lost:
    
        if (r0 != r7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019f, code lost:
    
        if (r0 != r7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x025f, code lost:
    
        if (r0 != r7) goto L66;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzh;
        Object objZzg;
        Object objZzg2;
        final zzdex zzdexVar;
        final Function1 function1;
        Object objZzf;
        zzdit zzditVar = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = zzditVar.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdiu zzdiuVar = zzditVar.zzc;
            zzdiuVar.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.IN_PROGRESS, null, false, 6, null));
            zzdjc zzdjcVar = zzdiuVar.zze;
            if (zzdjcVar instanceof zzdjb) {
                zzdey zzdeyVar = zzdiuVar.zzd;
                String str = zzdiuVar.zzc;
                String strZzb = ((zzdjb) zzdiuVar.zze).zzb();
                String strZza = ((zzdjb) zzdiuVar.zze).zza().zza();
                boolean zZzw = zzdiuVar.zzf.zzw();
                zzditVar.zzb = 1;
                objZzg2 = zzdeyVar.zzg(str, strZzb, strZza, zZzw, true, this);
                zzditVar = this;
            } else if (zzdjcVar instanceof zzdiz) {
                zzdey zzdeyVar2 = zzdiuVar.zzd;
                String str2 = zzdiuVar.zzc;
                String strZzb2 = ((zzdiz) zzdiuVar.zze).zzb();
                boolean zZzw2 = zzdiuVar.zzf.zzw();
                zzditVar.zzb = 2;
                objZzg = zzdeyVar2.zzg(str2, strZzb2, null, zZzw2, true, this);
                zzditVar = this;
            } else if (zzdjcVar instanceof zzdiy) {
                String strZze = ((zzdiy) zzdiuVar.zze).zza().zze();
                if (strZze == null) {
                    throw new IllegalStateException("Carrier name is null for default SM-DP download.");
                }
                zzdey zzdeyVar3 = zzdiuVar.zzd;
                String str3 = zzdiuVar.zzc;
                boolean zZzw3 = zzdiuVar.zzf.zzw();
                zzditVar.zzb = 3;
                objZzh = zzdeyVar3.zzl(str3, strZze, zZzw3, true, zzditVar);
            } else {
                if (!(zzdjcVar instanceof zzdja)) {
                    throw new NoWhenBranchMatchedException();
                }
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zzdVarZzb = ((zzdja) zzdiuVar.zze).zzb();
                if (!(zzdVarZzb instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza)) {
                    throw new IllegalStateException("Check failed.");
                }
                String[] strArr = zzdiu.zzr;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str4 : StringsKt.chunked("Downloading profile from SM-DP: ".concat(((com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza) zzdVarZzb).zza()), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str5 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb.append(str5);
                        sb.append(" ");
                        sb.append(str4);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                zzdey zzdeyVar4 = zzdiuVar.zzd;
                String str6 = zzdiuVar.zzc;
                String strZza2 = ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza) zzdVarZzb).zza();
                boolean zZzw4 = zzdiuVar.zzf.zzw();
                zzditVar.zzb = 4;
                objZzh = zzdeyVar4.zzh(str6, strZza2, zZzw4, false, zzditVar);
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            objZzg2 = obj;
            zzdexVar = (zzdex) objZzg2;
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            objZzg = obj;
            zzdexVar = (zzdex) objZzg;
        } else {
            if (i != 3 && i != 4) {
                Function1 function12 = (Function1) zzditVar.zza;
                ResultKt.throwOnFailure(obj);
                function1 = function12;
                objZzf = obj;
                List listEmptyList = (List) objZzf;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                function1.invoke(listEmptyList);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objZzh = obj;
            zzdexVar = (zzdex) objZzh;
        }
        if (zzdexVar instanceof zzdep) {
            String[] strArr2 = zzdiu.zzr;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str7 : StringsKt.chunked("Profile download succeeded for iccid ".concat(String.valueOf(((zzdep) zzdexVar).zza())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str8 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb2.append(str8);
                    sb2.append(" ");
                    sb2.append(str7);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            final zzdiu zzdiuVar2 = zzditVar.zzc;
            if (zzdiuVar2.zze instanceof zzdja) {
                function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdir
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        return zzdit.zzb(zzdiuVar2, zzdexVar, (List) obj2);
                    }
                };
                synchronized (zzdiuVar2.zzl) {
                    try {
                        zzdiuVar2.zzm = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdis
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Object invoke(Object obj2) {
                                function1.invoke((List) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                        zzdey zzdeyVar5 = zzdiuVar2.zzd;
                        String str9 = zzdiuVar2.zzc;
                        Function1 function13 = zzdiuVar2.zzm;
                        if (function13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profileChangedHandler");
                            function13 = null;
                        }
                        zzdeyVar5.zzb(str9, function13);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                zzdiu zzdiuVar3 = zzditVar.zzc;
                zzdey zzdeyVar6 = zzdiuVar3.zzd;
                String str10 = zzdiuVar3.zzc;
                zzditVar.zza = function1;
                zzditVar.zzb = 5;
                objZzf = zzdeyVar6.zzf(str10, zzditVar);
            } else {
                zzdiu zzdiuVar4 = zzditVar.zzc;
                zzdiuVar4.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.SUCCESS, null, zzdiuVar4.zzf.zzw(), 2, null));
                zzdiuVar4.zza(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza);
            }
        } else if (zzdexVar instanceof zzdek) {
            zzditVar.zzc.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.ALREADY_INSTALLED, null, false, 6, null));
        } else if (zzdexVar instanceof zzdev) {
            String[] strArr3 = zzdiu.zzr;
            if (Log.isLoggable(strArr3[0], 5)) {
                for (String str11 : StringsKt.chunked("Confirmation code required ", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str12 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb3.append(str12);
                    sb3.append(" ");
                    sb3.append(str11);
                    Log.w(strArr3[0], sb3.toString());
                }
            }
            zzdiu zzdiuVar5 = zzditVar.zzc;
            if (zzdiu.zzi(zzdiuVar5)) {
                if (zzdiu.zzj(zzdiuVar5)) {
                    return Unit.INSTANCE;
                }
                String[] strArr4 = zzdiu.zzr;
                if (Log.isLoggable(strArr4[0], 5)) {
                    for (String str13 : StringsKt.chunked("Cannot navigate to confirmation code entry step.", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                        String str14 = strArr4[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                        sb4.append(str14);
                        sb4.append(" ");
                        sb4.append(str13);
                        Log.w(strArr4[0], sb4.toString());
                    }
                }
            }
            zzdiuVar5.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.FAILURE, null, false, 6, null));
        } else if (zzdexVar instanceof zzdeu) {
            zzditVar.zzc.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.DEVICE_CONNECTION_ERROR, null, false, 6, null));
        } else if (zzdexVar instanceof zzdes) {
            zzditVar.zzc.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.BUSY, null, false, 6, null));
        } else {
            zzdiu zzdiuVar6 = zzditVar.zzc;
            if (zzdiuVar6.zze instanceof zzdja) {
                ((zzdja) zzdiuVar6.zze).zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl.zza);
                zzdiuVar6.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.CONTINUE, null, false, 6, null));
            } else if (zzdexVar instanceof zzdeq) {
                String[] strArr5 = zzdiu.zzr;
                if (Log.isLoggable(strArr5[0], 6)) {
                    int length = (4063 - strArr5[1].length()) - strArr5[0].length();
                    int iZza = ((zzdeq) zzdexVar).zza();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(iZza).length() + 35);
                    sb5.append("Profile download failed with code: ");
                    sb5.append(iZza);
                    for (String str15 : StringsKt.chunked(sb5.toString(), length)) {
                        String str16 = strArr5[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                        sb6.append(str16);
                        sb6.append(" ");
                        sb6.append(str15);
                        Log.e(strArr5[0], sb6.toString());
                    }
                }
                zzdiuVar6.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.EUICC_ERROR, EuiccError.INSTANCE.zza(((zzdeq) zzdexVar).zza()), false, 4, null));
            } else {
                String[] strArr6 = zzdiu.zzr;
                if (Log.isLoggable(strArr6[0], 6)) {
                    int length2 = (4063 - strArr6[1].length()) - strArr6[0].length();
                    new StringBuilder(String.valueOf(zzdexVar).length() + 33);
                    Objects.toString(zzdexVar);
                    for (String str17 : StringsKt.chunked("Unexpected download result type: ".concat(String.valueOf(zzdexVar)), length2)) {
                        String str18 = strArr6[1];
                        StringBuilder sb7 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                        sb7.append(str18);
                        sb7.append(" ");
                        sb7.append(str17);
                        Log.e(strArr6[0], sb7.toString());
                    }
                }
                zzdiuVar6.zzk.zzb(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.FAILURE, null, false, 6, null));
            }
        }
        return Unit.INSTANCE;
    }
}
