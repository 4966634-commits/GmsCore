package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watchfaces.TransferAction;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceEditingRequest;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhyp extends zzbld {
    final /* synthetic */ zzhyq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhyp(zzhyq zzhyqVar, CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        this.zza = zzhyqVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(String str, String str2, byte[] bArr, Continuation continuation) throws zzjkj {
        TransferAction transferAction;
        if (Intrinsics.areEqual(str2, zzaqu.zza.zza())) {
            zzhyq zzhyqVar = this.zza;
            if (Intrinsics.areEqual(str, zzhyqVar.zza)) {
                String[] strArr = zzhyqVar.zzd;
                String str3 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    for (String str4 : StringsKt.chunked("Handling editing transfer request", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str5 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb.append(str5);
                        sb.append(" ");
                        sb.append(str4);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                zzatv zzatvVarZzd = zzatv.zzd(bArr);
                Intrinsics.checkNotNullExpressionValue(zzatvVarZzd, "parseFrom(...)");
                int i = zzhyo.zza[zzatvVarZzd.zzb().ordinal()];
                if (i == 1) {
                    transferAction = TransferAction.ACTION_OPEN_EDITOR;
                } else if (i == 2) {
                    transferAction = TransferAction.ACTION_OPEN_PHOTO_PICKER;
                } else {
                    if (i != 3 && i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    transferAction = TransferAction.UNKNOWN;
                }
                Function1 function1 = zzhyqVar.zzb;
                int iZzc = zzatvVarZzd.zza().zzc();
                String strZzc = zzatvVarZzd.zzc().zzc();
                Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
                boolean zBooleanValue = ((Boolean) function1.invoke(new WatchFaceEditingRequest(iZzc, transferAction, strZzc))).booleanValue();
                zzatp zzatpVarZza = zzats.zza();
                Intrinsics.checkNotNullExpressionValue(zzatpVarZza, "newBuilder(...)");
                if (zBooleanValue) {
                    String[] strArr2 = zzhyqVar.zzd;
                    if (Log.isLoggable(strArr2[0], 2)) {
                        for (String str6 : StringsKt.chunked("Editing transfer request succeeded", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str7 = strArr2[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                            sb2.append(str7);
                            sb2.append(" ");
                            sb2.append(str6);
                            Log.v(strArr2[0], sb2.toString());
                        }
                    }
                    zzatpVarZza.zza(zzatr.zzb);
                } else {
                    String[] strArr3 = zzhyqVar.zzd;
                    if (Log.isLoggable(strArr3[0], 2)) {
                        for (String str8 : StringsKt.chunked("Editing transfer request failed", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str9 = strArr3[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                            sb3.append(str9);
                            sb3.append(" ");
                            sb3.append(str8);
                            Log.v(strArr3[0], sb3.toString());
                        }
                    }
                    zzatpVarZza.zza(zzatr.zzc);
                }
                return ((zzats) zzatpVarZza.zzR()).zzah();
            }
        }
        String[] strArr4 = this.zza.zzd;
        if (Log.isLoggable(strArr4[0], 5)) {
            int length = (4063 - strArr4[1].length()) - strArr4[0].length();
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 39 + String.valueOf(str2).length());
            sb4.append("Skipping - invalid node id or path: ");
            sb4.append(str);
            sb4.append(" - ");
            sb4.append(str2);
            for (String str10 : StringsKt.chunked(sb4.toString(), length)) {
                String str11 = strArr4[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                sb5.append(str11);
                sb5.append(" ");
                sb5.append(str10);
                Log.w(strArr4[0], sb5.toString());
            }
        }
        return Result.INSTANCE.createFailure(Unit.INSTANCE);
    }
}
