package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.watch.WatchApi;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzhus implements zzcre {
    private final zzbji zza;
    private final zzbmh zzb;
    private final WatchApi zzc;
    private final String zzd;

    public zzhus(zzbji dataClientWriter, zzbmh ioCoroutineDispatcher, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zza = dataClientWriter;
        this.zzb = ioCoroutineDispatcher;
        this.zzc = watchApi;
        this.zzd = "TilesMigrationHandler";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(DataItem dataItem, Continuation continuation) {
        zzhur zzhurVar;
        byte[] data;
        if (continuation instanceof zzhur) {
            zzhurVar = (zzhur) continuation;
            int i = zzhurVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhurVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhurVar = new zzhur(this, continuation);
            }
        }
        zzhur zzhurVar2 = zzhurVar;
        Object objZzb = zzhurVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhurVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            String path = dataItem.getUri().getPath();
            if (path != null && (data = dataItem.getData()) != null) {
                zzbji zzbjiVar = this.zza;
                zzhurVar2.zzc = 1;
                objZzb = zzbji.zzb(zzbjiVar, path, data, null, false, zzhurVar2, 12, null);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(false);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZzb);
        return Boxing.boxBoolean(((SuccessOrFailure) objZzb).isSuccess());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcre
    public final boolean zzb(String nodeId, String path) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(path, "path");
        return Intrinsics.areEqual(path, zzhul.zza.zza(nodeId));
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
        zzhup zzhupVar;
        String str2;
        int i;
        int i2;
        Iterator it;
        List list2;
        String[] strArr;
        if (continuation instanceof zzhup) {
            zzhupVar = (zzhup) continuation;
            int i3 = zzhupVar.zzf;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzhupVar.zzf = i3 - Integer.MIN_VALUE;
            } else {
                zzhupVar = new zzhup(this, continuation);
            }
        }
        Object obj = zzhupVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzhupVar.zzf;
        int i5 = 0;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr2 = zzhut.zza;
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
                strArr = zzhut.zza;
                if (Log.isLoggable(strArr[i], 4)) {
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzhuq(this, str2, null), 3, null);
                return Unit.INSTANCE;
            }
            i2 = i;
            it = list3.iterator();
            list2 = list;
            if (it.hasNext()) {
            }
            strArr = zzhut.zza;
            if (Log.isLoggable(strArr[i], 4)) {
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzhuq(this, str2, null), 3, null);
            return Unit.INSTANCE;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2 = zzhupVar.zzc;
        it = (Iterator) zzhupVar.zzb;
        List list4 = (List) zzhupVar.zza;
        String str5 = zzhupVar.zzg;
        ResultKt.throwOnFailure(obj);
        i = 0;
        if (((Boolean) obj).booleanValue() && (i2 = i2 + 1) < 0) {
            CollectionsKt.throwCountOverflow();
        }
        list2 = list4;
        str2 = str5;
        if (it.hasNext()) {
            DataItem dataItem = (DataItem) it.next();
            zzhupVar.zzg = str2;
            zzhupVar.zza = list2;
            zzhupVar.zzb = it;
            zzhupVar.zzc = i2;
            zzhupVar.zzf = 1;
            Object objZzf = zzf(dataItem, zzhupVar);
            if (objZzf == coroutine_suspended) {
                return coroutine_suspended;
            }
            str5 = str2;
            list4 = list2;
            obj = objZzf;
            if (((Boolean) obj).booleanValue()) {
                CollectionsKt.throwCountOverflow();
            }
            list2 = list4;
            str2 = str5;
            if (it.hasNext()) {
            }
        }
        strArr = zzhut.zza;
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
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzhuq(this, str2, null), 3, null);
        return Unit.INSTANCE;
    }
}
