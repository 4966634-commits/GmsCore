package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziei extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ zzaza zzc;
    final /* synthetic */ UserStyleSetting zzd;
    final /* synthetic */ Ref.ObjectRef zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziei(zzieq zzieqVar, zzaza zzazaVar, UserStyleSetting userStyleSetting, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = zzazaVar;
        this.zzd = userStyleSetting;
        this.zze = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziei(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziei) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzieq zzieqVar = this.zzb;
            if (zzieqVar.zzb.zza().contains(zzavg.zzc.zza())) {
                String[] strArr = zzieqVar.zzl;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked("Photo sync is enabled, checking if photo sync complete.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                zzijd zzijdVar = zzieqVar.zzj;
                String str3 = zzieqVar.zze;
                this.zza = 1;
                obj = zzijdVar.zzb(str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) obj).booleanValue()) {
                }
            } else {
                String[] strArr2 = zzieqVar.zzl;
                String str4 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    for (String str5 : StringsKt.chunked("Watch does not have photo sync capability, continue to edit.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str6 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb2.append(str6);
                        sb2.append(" ");
                        sb2.append(str5);
                        Log.d(strArr2[0], sb2.toString());
                    }
                }
            }
        } else if (!((Boolean) obj).booleanValue()) {
            zzieq zzieqVar2 = this.zzb;
            String[] strArr3 = zzieqVar2.zzl;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str7 : StringsKt.chunked("Photo sync not complete for the watch.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str8 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb3.append(str8);
                    sb3.append(" ");
                    sb3.append(str7);
                    Log.i(strArr3[0], sb3.toString());
                }
            }
            zzieqVar2.zzI.zzb(LiveWatchFaceEditor.PhotoSupportType.PHOTO_SYNC_IN_PROGRESS);
            zzieqVar2.zzj.zza(zzieqVar2.zze);
            return Unit.INSTANCE;
        }
        zzieq zzieqVar3 = this.zzb;
        zzaza zzazaVar = this.zzc;
        zzieqVar3.zzq = zzazaVar.zza();
        String[] strArr4 = zzieqVar3.zzl;
        if (Log.isLoggable(strArr4[0], 4)) {
            int length = (4063 - strArr4[1].length()) - strArr4[0].length();
            boolean z = zzieqVar3.zzq;
            StringBuilder sb4 = new StringBuilder(String.valueOf(z).length() + 38);
            sb4.append("processPhotosSupport: hasPhotoSetting=");
            sb4.append(z);
            for (String str9 : StringsKt.chunked(sb4.toString(), length)) {
                String str10 = strArr4[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                sb5.append(str10);
                sb5.append(" ");
                sb5.append(str9);
                Log.i(strArr4[0], sb5.toString());
            }
        }
        if (zzieqVar3.zzq) {
            zzazp zzazpVarZza = zzazaVar.zzb().zza();
            Intrinsics.checkNotNullExpressionValue(zzazpVarZza, "getMetadata(...)");
            zzieqVar3.zzs = this.zzd.getId();
            String[] strArr5 = zzieqVar3.zzl;
            if (Log.isLoggable(strArr5[0], 3)) {
                int length2 = (4063 - strArr5[1].length()) - strArr5[0].length();
                zzazr zzazrVarZza = zzazpVarZza.zza();
                int iZzb = zzazpVarZza.zzb();
                int iZzc = zzazpVarZza.zzc();
                StringBuilder sb6 = new StringBuilder(String.valueOf(zzazrVarZza).length() + 30 + String.valueOf(iZzb).length() + 10 + String.valueOf(iZzc).length());
                sb6.append("photoSelectionType=");
                sb6.append(zzazrVarZza);
                sb6.append(", heightPx=");
                sb6.append(iZzb);
                sb6.append(", widthPx=");
                sb6.append(iZzc);
                for (String str11 : StringsKt.chunked(sb6.toString(), length2)) {
                    String str12 = strArr5[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb7.append(str12);
                    sb7.append(" ");
                    sb7.append(str11);
                    Log.d(strArr5[0], sb7.toString());
                }
            }
            Ref.ObjectRef objectRef = this.zze;
            int i2 = zzieh.zza[zzazpVarZza.zza().ordinal()];
            if (i2 != 1) {
                t = i2 != 2 ? i2 != 3 ? LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE : LiveWatchFaceEditor.PhotoSupportType.SUPPORT_SINGLE : LiveWatchFaceEditor.PhotoSupportType.SUPPORT_MULTIPLE;
            } else {
                String[] strArr6 = zzieqVar3.zzl;
                String str13 = strArr6[0];
                if (zzbne.zza() ? Log.isLoggable(str13, 3) : Log.isLoggable(str13, 4)) {
                    for (String str14 : StringsKt.chunked("photoSelectionType=SELECT_NOT_SPECIFIED, mapping to photoSupportType=SUPPORT_MULTIPLE", (4063 - strArr6[1].length()) - strArr6[0].length())) {
                        String str15 = strArr6[1];
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                        sb8.append(str15);
                        sb8.append(" ");
                        sb8.append(str14);
                        Log.d(strArr6[0], sb8.toString());
                    }
                }
                t = LiveWatchFaceEditor.PhotoSupportType.SUPPORT_MULTIPLE;
            }
            objectRef.element = t;
        }
        zzieqVar3.zzI.zzb(this.zze.element);
        return Unit.INSTANCE;
    }
}
