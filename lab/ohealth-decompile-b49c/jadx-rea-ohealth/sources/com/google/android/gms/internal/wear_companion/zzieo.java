package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;

/* loaded from: classes3.dex */
final class zzieo extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ zzieq zzd;
    final /* synthetic */ CompletableJob zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ zzbpe zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzieo(boolean z, zzieq zzieqVar, CompletableJob completableJob, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = z;
        this.zzd = zzieqVar;
        this.zze = completableJob;
        this.zzf = str;
        this.zzg = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzieo(this.zzc, this.zzd, this.zze, this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzieo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e8, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m6362withTimeoutKLykuaI(r12, r2, r18) != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0348, code lost:
    
        if (r2 != r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x03c2, code lost:
    
        if (r2 != r1) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0364  */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        zzidz zzidzVar;
        boolean z2;
        String[] strArr;
        String[] strArr2;
        Object objZzf;
        List listZzf;
        Object objZze;
        zzieq zzieqVar;
        ?? r17;
        zzibc zzibcVar;
        Object objZzV;
        SuccessOrFailure successOrFailure;
        ?? r172;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zzb;
        boolean z3 = false;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zzc) {
                zzieq zzieqVar2 = this.zzd;
                CompletableJob completableJob = this.zze;
                String[] strArr3 = zzieqVar2.zzl;
                if (Log.isLoggable(strArr3[0], 4)) {
                    int length = (4063 - strArr3[1].length()) - strArr3[0].length();
                    int iCount = SequencesKt.count(completableJob.getChildren());
                    StringBuilder sb = new StringBuilder(String.valueOf(iCount).length() + 42);
                    sb.append("Stop edit: waiting for ");
                    sb.append(iCount);
                    sb.append(" commits to resolve");
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArr3[1];
                        boolean z4 = z3;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.i(strArr3[z4 ? 1 : 0], sb2.toString());
                        z3 = z4 ? 1 : 0;
                    }
                }
                z2 = z3;
                completableJob.complete();
                try {
                    long j = zzieq.zzN;
                    zzien zzienVar = new zzien(completableJob, null);
                    this.zzb = 1;
                } catch (TimeoutCancellationException unused) {
                    Job.DefaultImpls.cancel$default((Job) this.zze, (CancellationException) null, 1, (Object) null);
                    strArr = this.zzd.zzl;
                    if (Log.isLoggable(strArr[z2 ? 1 : 0], 5)) {
                    }
                    zzieqVar = this.zzd;
                    synchronized (zzieqVar.zzK) {
                    }
                }
            } else {
                z = false;
                i = 1;
                zzidzVar = null;
                if (this.zzc) {
                    int i4 = i;
                    Job.DefaultImpls.cancel$default((Job) this.zze, (CancellationException) null, i4, (Object) null);
                    zzieq zzieqVar3 = this.zzd;
                    strArr2 = zzieqVar3.zzl;
                    if (Log.isLoggable(strArr2[z ? 1 : 0], 4)) {
                    }
                    zzibs zzibsVar = zzieqVar3.zzf;
                    this.zzb = 4;
                    objZzf = zzibsVar.zzf(this);
                    r172 = z;
                }
            }
        } else {
            if (i2 == 1) {
                try {
                    ResultKt.throwOnFailure(obj);
                    z2 = false;
                } catch (TimeoutCancellationException unused2) {
                    z2 = false;
                    Job.DefaultImpls.cancel$default((Job) this.zze, (CancellationException) null, 1, (Object) null);
                    strArr = this.zzd.zzl;
                    if (Log.isLoggable(strArr[z2 ? 1 : 0], 5)) {
                        int length2 = (4063 - strArr[1].length()) - strArr[z2 ? 1 : 0].length();
                        String strM6253toStringimpl = Duration.m6253toStringimpl(zzieq.zzN);
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strM6253toStringimpl).length() + 104);
                        sb3.append("Stop edit: waited for ");
                        sb3.append(strM6253toStringimpl);
                        sb3.append(" for commits to resolve, but not all did. Closing session with most recent commit.");
                        for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                            String str4 = strArr[1];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                            sb4.append(str4);
                            sb4.append(" ");
                            sb4.append(str3);
                            Log.w(strArr[z2 ? 1 : 0], sb4.toString());
                        }
                    }
                    zzieqVar = this.zzd;
                    synchronized (zzieqVar.zzK) {
                    }
                }
                zzieqVar = this.zzd;
                synchronized (zzieqVar.zzK) {
                    zzidzVar = zzieqVar.zzM;
                }
                zzieq zzieqVar4 = this.zzd;
                if (zzidzVar == null) {
                    String[] strArr4 = zzieqVar4.zzl;
                    if (Log.isLoggable(strArr4[z2 ? 1 : 0], 5)) {
                        for (String str5 : StringsKt.chunked("Trying to save with no committed edits! Aborting session instead.", (4063 - strArr4[1].length()) - strArr4[z2 ? 1 : 0].length())) {
                            String str6 = strArr4[i3];
                            int i5 = i3;
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + i3 + String.valueOf(str5).length());
                            sb5.append(str6);
                            sb5.append(" ");
                            sb5.append(str5);
                            Log.w(strArr4[z2 ? 1 : 0], sb5.toString());
                            i3 = i5;
                        }
                    }
                }
                i = i3;
                z = z2;
                if (this.zzc || zzidzVar == null) {
                    int i42 = i;
                    Job.DefaultImpls.cancel$default((Job) this.zze, (CancellationException) null, i42, (Object) null);
                    zzieq zzieqVar32 = this.zzd;
                    strArr2 = zzieqVar32.zzl;
                    if (Log.isLoggable(strArr2[z ? 1 : 0], 4)) {
                        for (String str7 : StringsKt.chunked("Stop edit: aborting and discarding changes", (4063 - strArr2[i42].length()) - strArr2[z ? 1 : 0].length())) {
                            String str8 = strArr2[1];
                            StringBuilder sb6 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                            sb6.append(str8);
                            sb6.append(" ");
                            sb6.append(str7);
                            Log.i(strArr2[z ? 1 : 0], sb6.toString());
                        }
                    }
                    zzibs zzibsVar2 = zzieqVar32.zzf;
                    this.zzb = 4;
                    objZzf = zzibsVar2.zzf(this);
                    r172 = z;
                } else {
                    zzieq zzieqVar5 = this.zzd;
                    String[] strArr5 = zzieqVar5.zzl;
                    if (Log.isLoggable(strArr5[z ? 1 : 0], 4)) {
                        int length3 = (4063 - strArr5[i].length()) - strArr5[z ? 1 : 0].length();
                        new StringBuilder(zzidzVar.toString().length() + 47);
                        zzidzVar.toString();
                        for (String str9 : StringsKt.chunked("Stop edit: saving changes and ending with edit ".concat(zzidzVar.toString()), length3)) {
                            String str10 = strArr5[i];
                            StringBuilder sb7 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                            sb7.append(str10);
                            sb7.append(" ");
                            sb7.append(str9);
                            Log.i(strArr5[z ? 1 : 0], sb7.toString());
                        }
                    }
                    listZzf = zzieqVar5.zzf();
                    zzibs zzibsVar3 = zzieqVar5.zzf;
                    zzaty zzatyVarZzr = zzieq.zzr(zzieqVar5, zzidzVar);
                    this.zza = listZzf;
                    this.zzb = 2;
                    objZze = zzibsVar3.zze(zzatyVarZzr, listZzf, this);
                    r17 = z;
                    if (objZze != coroutine_suspended) {
                        zzibcVar = (zzibc) objZze;
                        if (zzibcVar == zzibc.zzc) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 2) {
                ResultKt.throwOnFailure(obj);
                if (i2 != 3) {
                    objZzf = obj;
                    r172 = 0;
                    zzibc zzibcVar2 = (zzibc) objZzf;
                    if (zzibcVar2 == zzibc.zzb) {
                        zzieq zzieqVar6 = this.zzd;
                        String[] strArr6 = zzieqVar6.zzl;
                        if (Log.isLoggable(strArr6[r172], 5)) {
                            for (String str11 : StringsKt.chunked("Stop edit: cannot abort - no session in progress.", (4063 - strArr6[1].length()) - strArr6[r172].length())) {
                                String str12 = strArr6[1];
                                StringBuilder sb8 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                                sb8.append(str12);
                                sb8.append(" ");
                                sb8.append(str11);
                                Log.w(strArr6[r172], sb8.toString());
                            }
                        }
                        zzbgf zzbgfVar = zzieqVar6.zzk;
                        zzifh zzifhVar = zzifh.zzg;
                        String str13 = this.zzf;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str14 = String.format("nodeId=%s,favoriteId=%s,error=SessionEndedStatus.%s", Arrays.copyOf(new Object[]{zzieqVar6.zze, Boxing.boxInt(zzieqVar6.zzb.getFavoriteId()), zzibcVar2}, 3));
                        Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                        zzbgfVar.zza(zzifhVar, str13, str14);
                        successOrFailure = SuccessOrFailure.FAILURE;
                    } else if (zzibcVar2 == zzibc.zzf) {
                        zzieq zzieqVar7 = this.zzd;
                        String[] strArr7 = zzieqVar7.zzl;
                        if (Log.isLoggable(strArr7[r172], 4)) {
                            for (String str15 : StringsKt.chunked("Stop edit: session aborted manually", (4063 - strArr7[1].length()) - strArr7[r172].length())) {
                                String str16 = strArr7[1];
                                StringBuilder sb9 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                                sb9.append(str16);
                                sb9.append(" ");
                                sb9.append(str15);
                                Log.i(strArr7[r172], sb9.toString());
                            }
                        }
                        zzbgf zzbgfVar2 = zzieqVar7.zzk;
                        zzifh zzifhVar2 = zzifh.zzh;
                        String str17 = this.zzf;
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String str18 = String.format("nodeId=%s,favoriteId=%s,status=SessionEndedStatus.%s", Arrays.copyOf(new Object[]{zzieqVar7.zze, Boxing.boxInt(zzieqVar7.zzb.getFavoriteId()), zzibcVar2}, 3));
                        Intrinsics.checkNotNullExpressionValue(str18, "format(...)");
                        zzbgfVar2.zza(zzifhVar2, str17, str18);
                        successOrFailure = SuccessOrFailure.SUCCESS;
                    } else {
                        zzieq zzieqVar8 = this.zzd;
                        String[] strArr8 = zzieqVar8.zzl;
                        if (Log.isLoggable(strArr8[r172], 4)) {
                            for (String str19 : StringsKt.chunked("Stop edit: session aborted", (4063 - strArr8[1].length()) - strArr8[r172].length())) {
                                String str20 = strArr8[1];
                                StringBuilder sb10 = new StringBuilder(String.valueOf(str20).length() + 1 + String.valueOf(str19).length());
                                sb10.append(str20);
                                sb10.append(" ");
                                sb10.append(str19);
                                Log.i(strArr8[r172], sb10.toString());
                            }
                        }
                        if (this.zzc) {
                            zzbgf zzbgfVar3 = zzieqVar8.zzk;
                            zzifh zzifhVar3 = zzifh.zzg;
                            String str21 = this.zzf;
                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                            String str22 = String.format("nodeId=%s,favoriteId=%s,error=SessionEndedStatus.%s", Arrays.copyOf(new Object[]{zzieqVar8.zze, Boxing.boxInt(zzieqVar8.zzb.getFavoriteId()), zzibcVar2}, 3));
                            Intrinsics.checkNotNullExpressionValue(str22, "format(...)");
                            zzbgfVar3.zza(zzifhVar3, str21, str22);
                            successOrFailure = SuccessOrFailure.FAILURE;
                        } else {
                            zzbgf zzbgfVar4 = zzieqVar8.zzk;
                            zzifh zzifhVar4 = zzifh.zzh;
                            String str23 = this.zzf;
                            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                            String str24 = String.format("nodeId=%s,favoriteId=%s,status=SessionEndedStatus.%s", Arrays.copyOf(new Object[]{zzieqVar8.zze, Boxing.boxInt(zzieqVar8.zzb.getFavoriteId()), zzibcVar2}, 3));
                            Intrinsics.checkNotNullExpressionValue(str24, "format(...)");
                            zzbgfVar4.zza(zzifhVar4, str23, str24);
                            successOrFailure = SuccessOrFailure.SUCCESS;
                        }
                    }
                } else {
                    objZzV = obj;
                    successOrFailure = (SuccessOrFailure) objZzV;
                }
            } else {
                List list = (List) this.zza;
                ResultKt.throwOnFailure(obj);
                listZzf = list;
                r17 = 0;
                i = 1;
                objZze = obj;
                zzibcVar = (zzibc) objZze;
                if (zzibcVar == zzibc.zzc) {
                    zzieq zzieqVar9 = this.zzd;
                    String[] strArr9 = zzieqVar9.zzl;
                    if (Log.isLoggable(strArr9[r17], 5)) {
                        int length4 = (4063 - strArr9[i].length()) - strArr9[r17].length();
                        new StringBuilder(String.valueOf(zzibcVar).length() + 28);
                        Objects.toString(zzibcVar);
                        for (String str25 : StringsKt.chunked("Stop edit: save failed with ".concat(String.valueOf(zzibcVar)), length4)) {
                            String str26 = strArr9[i];
                            StringBuilder sb11 = new StringBuilder(String.valueOf(str26).length() + 1 + String.valueOf(str25).length());
                            sb11.append(str26);
                            sb11.append(" ");
                            sb11.append(str25);
                            Log.w(strArr9[r17], sb11.toString());
                        }
                    }
                    zzbgf zzbgfVar5 = zzieqVar9.zzk;
                    zzifh zzifhVar5 = zzifh.zzg;
                    String str27 = this.zzf;
                    StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                    String str28 = String.format("nodeId=%s,favoriteId=%s,error=SessionEndedStatus.%s", Arrays.copyOf(new Object[]{zzieqVar9.zze, Boxing.boxInt(zzieqVar9.zzb.getFavoriteId()), zzibcVar}, 3));
                    Intrinsics.checkNotNullExpressionValue(str28, "format(...)");
                    zzbgfVar5.zza(zzifhVar5, str27, str28);
                    successOrFailure = SuccessOrFailure.FAILURE;
                } else {
                    zzieq zzieqVar10 = this.zzd;
                    String str29 = this.zzf;
                    this.zza = null;
                    this.zzb = 3;
                    objZzV = zzieqVar10.zzV(listZzf, str29, this);
                }
            }
        }
        this.zzg.zzb(successOrFailure);
        return Unit.INSTANCE;
    }
}
