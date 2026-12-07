package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.protogen.manager.local.a;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zziob implements zzcre {
    private final zzbjd zza;
    private final zzbji zzb;
    private final a zzc;
    private final String zzd;

    public zziob(zzbjd dataClientReader, zzbji dataClientWriter, a localSettingManager) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(localSettingManager, "localSettingManager");
        this.zza = dataClientReader;
        this.zzb = dataClientWriter;
        this.zzc = localSettingManager;
        this.zzd = "SettingsMigrationHandler";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final boolean zzb(String nodeId, String path) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(path, "path");
        return StringsKt.startsWith$default(path, "/protogensettings", false, 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0125 -> B:34:0x0128). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.wear_companion.zzcre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, List list, Continuation continuation) {
        zziny zzinyVar;
        String str2;
        int i;
        int i2;
        Iterator it;
        List list2;
        String[] strArr;
        if (continuation instanceof zziny) {
            zzinyVar = (zziny) continuation;
            int i3 = zzinyVar.zzf;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzinyVar.zzf = i3 - Integer.MIN_VALUE;
            } else {
                zzinyVar = new zziny(this, continuation);
            }
        }
        Object obj = zzinyVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzinyVar.zzf;
        int i5 = 0;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr2 = zzioc.zza;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                int size = list.size();
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(size).length() + 6);
                sb.append("[");
                str2 = str;
                sb.append(str2);
                sb.append("] onNodeMigrated handling ");
                sb.append(size);
                sb.append(" items");
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr2[1];
                    int i6 = i5;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[i6], sb2.toString());
                    i5 = i6;
                }
            } else {
                str2 = str;
            }
            i = i5;
            List list3 = list;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                list2 = list;
                i2 = i;
                strArr = zzioc.zza;
                if (Log.isLoggable(strArr[i], 4)) {
                }
                return Unit.INSTANCE;
            }
            i2 = i;
            it = list3.iterator();
            list2 = list;
            if (it.hasNext()) {
            }
            strArr = zzioc.zza;
            if (Log.isLoggable(strArr[i], 4)) {
            }
            return Unit.INSTANCE;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2 = zzinyVar.zzc;
        it = (Iterator) zzinyVar.zzb;
        List list4 = (List) zzinyVar.zza;
        String str5 = zzinyVar.zzg;
        ResultKt.throwOnFailure(obj);
        i = 0;
        if (((Boolean) obj).booleanValue() && (i2 = i2 + 1) < 0) {
            CollectionsKt.throwCountOverflow();
        }
        list2 = list4;
        str2 = str5;
        if (it.hasNext()) {
            DataItem dataItem = (DataItem) it.next();
            zzinyVar.zzg = str2;
            zzinyVar.zza = list2;
            zzinyVar.zzb = it;
            zzinyVar.zzc = i2;
            zzinyVar.zzf = 1;
            Object objZzd = zzd(str2, dataItem, zzinyVar);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
            str5 = str2;
            list4 = list2;
            obj = objZzd;
            if (((Boolean) obj).booleanValue()) {
                CollectionsKt.throwCountOverflow();
            }
            list2 = list4;
            str2 = str5;
            if (it.hasNext()) {
            }
        }
        strArr = zzioc.zza;
        if (Log.isLoggable(strArr[i], 4)) {
            int length2 = (4063 - strArr[1].length()) - strArr[i].length();
            int size2 = list2.size();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 27 + String.valueOf(i2).length() + 4 + String.valueOf(size2).length() + 6);
            sb3.append("[");
            sb3.append(str2);
            sb3.append("] onNodeMigrated restored ");
            sb3.append(i2);
            sb3.append(" of ");
            sb3.append(size2);
            sb3.append(" items");
            for (String str6 : StringsKt.chunked(sb3.toString(), length2)) {
                String str7 = strArr[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb4.append(str7);
                sb4.append(" ");
                sb4.append(str6);
                Log.i(strArr[i], sb4.toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0478, code lost:
    
        if (r2 == r3) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0339, code lost:
    
        if (r0.a(r2, r4, r13) == r3) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(String str, DataItem dataItem, Continuation continuation) {
        zzinz zzinzVar;
        String path;
        String str2;
        byte[] bArr;
        String str3;
        String str4;
        byte[] bArr2;
        String str5;
        zzv zzvVar;
        boolean z;
        String[] strArr;
        String str6 = str;
        String str7 = " from ";
        if (continuation instanceof zzinz) {
            zzinzVar = (zzinz) continuation;
            int i = zzinzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzinzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzinzVar = new zzinz(this, continuation);
            }
        }
        zzinz zzinzVar2 = zzinzVar;
        Object objZzb = zzinzVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzinzVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            byte[] data = dataItem.getData();
            if (data != null && (path = dataItem.getUri().getPath()) != null) {
                if (StringsKt.endsWith$default(path, "/local_setting", false, 2, (Object) null)) {
                    String[] strArr2 = zzioc.zza;
                    if (Log.isLoggable(strArr2[0], 3)) {
                        int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                        StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 20 + path.length());
                        sb.append("[");
                        sb.append(str6);
                        sb.append("] Processing local ");
                        sb.append(path);
                        Iterator<String> it = StringsKt.chunked(sb.toString(), length).iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            String str8 = strArr2[1];
                            Iterator<String> it2 = it;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(next).length());
                            sb2.append(str8);
                            sb2.append(" ");
                            sb2.append(next);
                            Log.d(strArr2[0], sb2.toString());
                            it = it2;
                            str7 = str7;
                        }
                    }
                    str2 = str7;
                    zzbjd zzbjdVar = this.zza;
                    zzinzVar2.zze = str6;
                    zzinzVar2.zza = data;
                    zzinzVar2.zzf = path;
                    zzinzVar2.zzd = 1;
                    Object objZzg = zzbjdVar.zzg(path, zzinzVar2);
                    if (objZzg != coroutine_suspended) {
                        bArr = data;
                        objZzb = objZzg;
                        zzioa zzioaVar = new zzioa(null);
                        zzinzVar2.zze = str6;
                        zzinzVar2.zza = bArr;
                        zzinzVar2.zzf = path;
                        zzinzVar2.zzd = 2;
                        objZzb = ((zzbja) objZzb).zzf(zzioaVar, zzinzVar2);
                        if (objZzb != coroutine_suspended) {
                        }
                    }
                } else {
                    String[] strArr3 = zzioc.zza;
                    if (Log.isLoggable(strArr3[0], 3)) {
                        int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 21 + path.length());
                        sb3.append("[");
                        sb3.append(str6);
                        sb3.append("] Processing remote ");
                        sb3.append(path);
                        for (String str9 : StringsKt.chunked(sb3.toString(), length2)) {
                            String str10 = strArr3[1];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                            sb4.append(str10);
                            sb4.append(" ");
                            sb4.append(str9);
                            Log.d(strArr3[0], sb4.toString());
                        }
                    }
                    zzbji zzbjiVar = this.zzb;
                    zzinzVar2.zzd = 5;
                    objZzb = zzbji.zzb(zzbjiVar, path, data, null, false, zzinzVar2, 12, null);
                }
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(false);
        }
        if (i2 == 1) {
            String str11 = zzinzVar2.zzf;
            byte[] bArr3 = (byte[]) zzinzVar2.zza;
            String str12 = zzinzVar2.zze;
            ResultKt.throwOnFailure(objZzb);
            str2 = " from ";
            bArr = bArr3;
            path = str11;
            str6 = str12;
            zzioa zzioaVar2 = new zzioa(null);
            zzinzVar2.zze = str6;
            zzinzVar2.zza = bArr;
            zzinzVar2.zzf = path;
            zzinzVar2.zzd = 2;
            objZzb = ((zzbja) objZzb).zzf(zzioaVar2, zzinzVar2);
            if (objZzb != coroutine_suspended) {
                str3 = str6;
                str4 = path;
                bArr2 = bArr;
                if (!((Boolean) objZzb).booleanValue()) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 2) {
            if (i2 != 3 && i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzb);
                return Boxing.boxBoolean(((SuccessOrFailure) objZzb).isSuccess());
            }
            str4 = (String) zzinzVar2.zza;
            str5 = zzinzVar2.zze;
            try {
                ResultKt.throwOnFailure(objZzb);
                z = true;
                return Boxing.boxBoolean(z);
            } catch (IOException e) {
                e = e;
                strArr = zzioc.zza;
                boolean z2 = false;
                if (Log.isLoggable(strArr[0], 5)) {
                    int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str5).length() + 31 + String.valueOf(str4).length());
                    sb5.append("[");
                    sb5.append(str5);
                    sb5.append("] Failed to write setting for ");
                    sb5.append(str4);
                    for (String str13 : StringsKt.chunked(sb5.toString(), length3)) {
                        String str14 = strArr[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                        sb6.append(str14);
                        sb6.append(" ");
                        sb6.append(str13);
                        Log.w(strArr[0], sb6.toString(), e);
                    }
                    z2 = false;
                }
                return Boxing.boxBoolean(z2);
            }
        }
        str4 = zzinzVar2.zzf;
        bArr2 = (byte[]) zzinzVar2.zza;
        str3 = zzinzVar2.zze;
        ResultKt.throwOnFailure(objZzb);
        str2 = " from ";
        if (!((Boolean) objZzb).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        String strRemoveSuffix = StringsKt.removeSuffix(str4, (CharSequence) "/local_setting");
        try {
            zzv zzvVarZzb = zzr.zzd(bArr2).zzb();
            Intrinsics.checkNotNullExpressionValue(zzvVarZzb, "getSettingValue(...)");
            zzu zzuVarZza = zzvVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(zzuVarZza, "getValueCase(...)");
            String[] strArr4 = zzioc.zza;
            if (Log.isLoggable(strArr4[0], 2)) {
                int length4 = (4063 - strArr4[1].length()) - strArr4[0].length();
                zzvVar = zzvVarZzb;
                StringBuilder sb7 = new StringBuilder(String.valueOf(str3).length() + 16 + String.valueOf(zzuVarZza).length() + 28 + String.valueOf(strRemoveSuffix).length());
                sb7.append("[");
                sb7.append(str3);
                sb7.append("] Processing a ");
                sb7.append(zzuVarZza);
                sb7.append(" setting from original path ");
                sb7.append(strRemoveSuffix);
                for (String str15 : StringsKt.chunked(sb7.toString(), length4)) {
                    String str16 = strArr4[1];
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                    sb8.append(str16);
                    sb8.append(" ");
                    sb8.append(str15);
                    Log.v(strArr4[0], sb8.toString());
                }
            } else {
                zzvVar = zzvVarZzb;
            }
            int i3 = zzinx.zza[zzuVarZza.ordinal()];
            if (i3 == 1) {
                a aVar = this.zzc;
                Integer numBoxInt = Boxing.boxInt(zzvVar.zzc());
                zzinzVar2.zze = str3;
                zzinzVar2.zza = str4;
                zzinzVar2.zzf = null;
                zzinzVar2.zzd = 3;
            } else {
                if (i3 != 2) {
                    String[] strArr5 = zzioc.zza;
                    if (Log.isLoggable(strArr5[0], 5)) {
                        int length5 = (4063 - strArr5[1].length()) - strArr5[0].length();
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str3).length() + 34 + String.valueOf(zzuVarZza).length() + 6 + String.valueOf(str4).length());
                        sb9.append("[");
                        sb9.append(str3);
                        sb9.append("] Unsupported setting value type ");
                        sb9.append(zzuVarZza);
                        sb9.append(str2);
                        sb9.append(str4);
                        for (String str17 : StringsKt.chunked(sb9.toString(), length5)) {
                            String str18 = strArr5[1];
                            StringBuilder sb10 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                            sb10.append(str18);
                            sb10.append(" ");
                            sb10.append(str17);
                            Log.w(strArr5[0], sb10.toString());
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                a aVar2 = this.zzc;
                Boolean boolBoxBoolean = Boxing.boxBoolean(zzvVar.zze());
                zzinzVar2.zze = str3;
                zzinzVar2.zza = str4;
                zzinzVar2.zzf = null;
                zzinzVar2.zzd = 4;
                if (aVar2.a(strRemoveSuffix, boolBoxBoolean, zzinzVar2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str5 = str3;
                z = true;
            }
            return Boxing.boxBoolean(z);
        } catch (IOException e2) {
            e = e2;
            str5 = str3;
            strArr = zzioc.zza;
            boolean z22 = false;
            if (Log.isLoggable(strArr[0], 5)) {
            }
            return Boxing.boxBoolean(z22);
        }
    }
}
