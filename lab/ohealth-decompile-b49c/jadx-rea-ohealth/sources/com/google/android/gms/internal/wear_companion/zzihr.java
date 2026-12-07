package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzihr extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zziic zzf;
    final /* synthetic */ int zzg;
    final /* synthetic */ zzbpe zzh;
    final /* synthetic */ List zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihr(zziic zziicVar, int i, zzbpe zzbpeVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzf = zziicVar;
        this.zzg = i;
        this.zzh = zzbpeVar;
        this.zzi = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihr(this.zzf, this.zzg, this.zzh, this.zzi, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x02fb, code lost:
    
        if (r2.zzaN(r3, r4, r20) != r1) goto L62;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhyr zzhyrVar;
        Object objZzav;
        zzieq zzieqVar;
        Object objZzaP;
        zziff zziffVar;
        zzieq zzieqVar2;
        zzhyr zzhyrVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zze;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zziic zziicVar = this.zzf;
            int i2 = this.zzg;
            zzhyrVar = (zzhyr) zziicVar.zzF.get(Boxing.boxInt(i2));
            if (zzhyrVar != null) {
                this.zza = zzhyrVar;
                this.zze = 1;
                objZzav = zziicVar.zzav(zzhyrVar, this);
                if (objZzav != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            String[] strArr = zziicVar.zzs;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked(zzifi.zza((byte) 57, i2, "f:", " saveCombinedPhotos: Failure - no WatchFaceFavoriteInfo"), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
            this.zzh.zzb(SuccessOrFailure.FAILURE);
            return Unit.INSTANCE;
        }
        if (i == 1) {
            zzhyr zzhyrVar3 = (zzhyr) this.zza;
            ResultKt.throwOnFailure(obj);
            zzhyrVar = zzhyrVar3;
            objZzav = obj;
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                zziic zziicVar2 = this.zzf;
                zziicVar2.zzar();
                zziicVar2.zzam();
                return Unit.INSTANCE;
            }
            zzieqVar2 = (zzieq) this.zzd;
            zzieq zzieqVar3 = (zzieq) this.zzc;
            zziffVar = (zziff) this.zzb;
            zzhyrVar2 = (zzhyr) this.zza;
            ResultKt.throwOnFailure(obj);
            zzieqVar = zzieqVar3;
            objZzaP = obj;
            zzieqVar2.zzb((List) objZzaP);
            zziffVar.zzc(zzieqVar);
            this.zzh.zzb(SuccessOrFailure.SUCCESS);
            zziic zziicVar3 = this.zzf;
            zziicVar3.zzc().put(Boxing.boxInt(zzhyrVar2.zza()), zziffVar);
            int i3 = this.zzg;
            List list = this.zzi;
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = 3;
        }
        zziff zziffVar2 = (zziff) objZzav;
        if (zziffVar2 != null) {
            zziic zziicVar4 = this.zzf;
            zziff zziffVar3 = (zziff) zziicVar4.zzc().get(Boxing.boxInt(zzhyrVar.zza()));
            if ((zziffVar3 != null ? zziffVar3.zze() : null) == null) {
                String[] strArr2 = zziicVar4.zzs;
                int i4 = this.zzg;
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str3 : StringsKt.chunked(zzifi.zza((byte) 80, i4, "f:", " saveCombinedPhotos: FAILURE - Current watch face live editor provider is null"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.i(strArr2[0], sb2.toString());
                    }
                }
                this.zzh.zzb(SuccessOrFailure.FAILURE);
                return Unit.INSTANCE;
            }
            if (!zziicVar4.zzu.zzc()) {
                String[] strArr3 = zziicVar4.zzs;
                int i5 = this.zzg;
                String str5 = strArr3[0];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    int length = (4063 - strArr3[1].length()) - strArr3[0].length();
                    zziby zzibyVar = zziicVar4.zzu;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i5).length() + 22 + String.valueOf(zzibyVar).length() + 60);
                    sb3.append("f:");
                    sb3.append(i5);
                    sb3.append(" saveCombinedPhotos:");
                    sb3.append(zzibyVar);
                    sb3.append(" FAILURE - LiveEditor exists but editing session not started");
                    for (String str6 : StringsKt.chunked(sb3.toString(), length)) {
                        String str7 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(" ");
                        sb4.append(str6);
                        Log.d(strArr3[0], sb4.toString());
                    }
                }
                this.zzh.zzb(SuccessOrFailure.FAILURE);
                return Unit.INSTANCE;
            }
            String[] strArr4 = zziicVar4.zzs;
            int i6 = this.zzg;
            if (Log.isLoggable(strArr4[0], 4)) {
                int length2 = (4063 - strArr4[1].length()) - strArr4[0].length();
                zziby zzibyVar2 = zziicVar4.zzu;
                StringBuilder sb5 = new StringBuilder(String.valueOf(i6).length() + 22 + String.valueOf(zzibyVar2).length() + 33);
                sb5.append("f:");
                sb5.append(i6);
                sb5.append(" saveCombinedPhotos:");
                sb5.append(zzibyVar2);
                sb5.append(" SUCCESS - using same live editor");
                for (String str8 : StringsKt.chunked(sb5.toString(), length2)) {
                    String str9 = strArr4[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb6.append(str9);
                    sb6.append(" ");
                    sb6.append(str8);
                    Log.i(strArr4[0], sb6.toString());
                }
            }
            LiveWatchFaceEditor liveEditor = zziffVar3.getLiveEditor();
            Intrinsics.checkNotNull(liveEditor, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.impl.LiveWatchFaceEditorImpl");
            zzieqVar = (zzieq) liveEditor;
            List list2 = this.zzi;
            this.zza = zzhyrVar;
            this.zzb = zziffVar2;
            this.zzc = zzieqVar;
            this.zzd = zzieqVar;
            this.zze = 2;
            objZzaP = zziicVar4.zzaP(list2, this);
            if (objZzaP != coroutine_suspended) {
                zziffVar = zziffVar2;
                zzieqVar2 = zzieqVar;
                zzhyrVar2 = zzhyrVar;
                zzieqVar2.zzb((List) objZzaP);
                zziffVar.zzc(zzieqVar);
                this.zzh.zzb(SuccessOrFailure.SUCCESS);
                zziic zziicVar32 = this.zzf;
                zziicVar32.zzc().put(Boxing.boxInt(zzhyrVar2.zza()), zziffVar);
                int i32 = this.zzg;
                List list3 = this.zzi;
                this.zza = null;
                this.zzb = null;
                this.zzc = null;
                this.zzd = null;
                this.zze = 3;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
