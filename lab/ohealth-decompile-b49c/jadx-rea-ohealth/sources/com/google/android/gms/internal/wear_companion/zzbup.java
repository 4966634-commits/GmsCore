package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbup implements zzbuo {
    private final zzbji zza;
    private final String[] zzb;
    private zzdc zzc;

    public zzbup(zzbji dataClientWriter, zzdc context) {
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = dataClientWriter;
        zzbnf zzbnfVar = zzbng.zza;
        String strName = context.name();
        StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 2);
        sb.append("[");
        sb.append(strName);
        sb.append("]");
        this.zzb = zzbnfVar.zza("WearAuditRecording", sb.toString());
        this.zzc = context;
    }

    private final zzcu zze(zzbur zzburVar, zzdc value, zzck value2, String str) {
        zzcl builder = zzcu.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzcz builder2 = zzdg.zza();
        Intrinsics.checkNotNullParameter(builder2, "builder");
        zzdf value3 = zzdf.PHONE;
        Intrinsics.checkNotNullParameter(value3, "value");
        builder2.zza(value3);
        Intrinsics.checkNotNullParameter(value, "value");
        builder2.zzb(value);
        zzjjo zzjjoVarZzR = builder2.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzdg value4 = (zzdg) zzjjoVarZzR;
        Intrinsics.checkNotNullParameter(value4, "value");
        builder.zza(value4);
        zzjmq value5 = zzjnu.zzb(System.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(value5, "fromMillis(...)");
        Intrinsics.checkNotNullParameter(value5, "value");
        builder.zzb(value5);
        if (zzburVar instanceof zzbus) {
            zzco value6 = ((zzbus) zzburVar).zza();
            Intrinsics.checkNotNullParameter(value6, "value");
            builder.zzc(value6);
        } else {
            if (!(zzburVar instanceof zzbut)) {
                throw new NoWhenBranchMatchedException();
            }
            zzct value7 = ((zzbut) zzburVar).zza();
            Intrinsics.checkNotNullParameter(value7, "value");
            builder.zzd(value7);
        }
        Intrinsics.checkNotNullParameter(value2, "value");
        builder.zze(value2);
        zzjjo zzjjoVarZzR2 = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
        return (zzcu) zzjjoVarZzR2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbuo
    public final void zza(zzdc value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Setting audit context -> ".concat(String.valueOf(value.name())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        String strName = value.name();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strName).length() + 2);
        sb2.append("[");
        sb2.append(strName);
        sb2.append("]");
        zzbng.zzb(strArr, sb2.toString());
        this.zzc = value;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbuo
    public final Object zzb(zzco zzcoVar, zzck zzckVar, String str, Continuation continuation) {
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strName = zzcoVar.name();
            String strName2 = zzckVar.name();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 32 + String.valueOf(strName2).length());
            sb.append("Recording shared audit event: ");
            sb.append(strName);
            sb.append(": ");
            sb.append(strName2);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        zzcu zzcuVarZze = zze(new zzbus(zzcoVar), this.zzc, zzckVar, null);
        zzbji zzbjiVar = this.zza;
        String strZza = zzbuq.zza(zzcoVar);
        byte[] bArrZzah = zzcuVarZze.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        return zzbji.zzb(zzbjiVar, strZza, bArrZzah, null, false, continuation, 12, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbuo
    public final Object zzc(zzco zzcoVar, Continuation continuation) {
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Removing shared audit event: ".concat(String.valueOf(zzcoVar.name())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return this.zza.zzd(zzbjh.zza.zza().zzd(zzbuq.zza(zzcoVar)), continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbuo
    public final Object zzd(String str, WatchSpecificSetting watchSpecificSetting, zzck zzckVar, String str2, Continuation continuation) {
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String featureName = watchSpecificSetting.getFeatureName();
            String name = watchSpecificSetting.getName();
            String strName = zzckVar.name();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31 + String.valueOf(featureName).length() + 1 + String.valueOf(name).length() + 2 + String.valueOf(strName).length());
            sb.append("(");
            sb.append(str);
            sb.append(") Recording node audit event: ");
            sb.append(featureName);
            sb.append("/");
            sb.append(name);
            sb.append(": ");
            sb.append(strName);
            for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr[0], sb2.toString());
            }
        }
        zzcu zzcuVarZze = zze(new zzbut(watchSpecificSetting), this.zzc, zzckVar, null);
        zzbji zzbjiVar = this.zza;
        String strZzb = zzbuq.zzb(str, watchSpecificSetting);
        byte[] bArrZzah = zzcuVarZze.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        return zzbji.zzb(zzbjiVar, strZzb, bArrZzah, null, false, continuation, 12, null);
    }
}
