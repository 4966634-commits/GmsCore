package com.google.android.gms.internal.wear_companion;

import android.database.Cursor;
import android.util.Log;
import androidx.collection.ArraySet;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.protogen.manager.a;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcbz implements zzcbl {
    private final a zza;
    private final ImmutableMap zzb;

    public zzcbz(a settingManager) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = settingManager;
        this.zzb = zzccd.zza.zza();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Cursor cursor, Continuation continuation) {
        zzcby zzcbyVar;
        Set arraySet;
        int columnIndex;
        int i;
        Object zza;
        if (continuation instanceof zzcby) {
            zzcbyVar = (zzcby) continuation;
            int i2 = zzcbyVar.zzg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcbyVar.zzg = i2 - Integer.MIN_VALUE;
            } else {
                zzcbyVar = new zzcby(this, continuation);
            }
        }
        Object obj = zzcbyVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcbyVar.zzg;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            arraySet = new ArraySet(0, 1, null);
            int columnIndex2 = cursor.getColumnIndex("visible");
            columnIndex = cursor.getColumnIndex("calendar_id");
            String str = zzcca.zza;
            if (Log.isLoggable(str, 3)) {
                StringBuilder sb = new StringBuilder(String.valueOf(columnIndex2).length() + 45 + String.valueOf(columnIndex).length() + 1);
                sb.append("Event visible column idx ");
                sb.append(columnIndex2);
                sb.append(" for calendarId idx ");
                sb.append(columnIndex);
                sb.append(".");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            a aVar = this.zza;
            zzcbyVar.zza = cursor;
            zzcbyVar.zzb = arraySet;
            zzcbyVar.zzc = columnIndex2;
            zzcbyVar.zzd = columnIndex;
            zzcbyVar.zzg = 1;
            Object objZza = zzcdm.zza(aVar, zzcbyVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = columnIndex2;
            zza = objZza;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = zzcbyVar.zzd;
            i = zzcbyVar.zzc;
            arraySet = (Set) zzcbyVar.zzb;
            Cursor cursor2 = (Cursor) zzcbyVar.zza;
            ResultKt.throwOnFailure(obj);
            zza = ((Result) obj).getZza();
            columnIndex = i4;
            cursor = cursor2;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl == null) {
            List list = (List) zza;
            while (cursor.moveToNext()) {
                int i5 = cursor.getInt(i);
                int i6 = cursor.getInt(columnIndex);
                String str2 = zzcca.zza;
                if (Log.isLoggable(str2, 3)) {
                    boolean z = i5 > 0;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(z).length() + 33 + String.valueOf(i6).length() + 1);
                    sb2.append("Is event visible ");
                    sb2.append(z);
                    sb2.append(" for calendarId ");
                    sb2.append(i6);
                    sb2.append(".");
                    Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str2, it2.next());
                    }
                }
                if (i5 <= 0 || list.contains(Boxing.boxInt(i6))) {
                    String str3 = zzcca.zza;
                    if (Log.isLoggable(str3, 4)) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb3.append("Calendar: ");
                        sb3.append(i6);
                        sb3.append(" not permissible for sync.");
                        Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(str3, it3.next());
                        }
                    }
                } else {
                    DataMap dataMapZza = zzcbv.zza(cursor, this.zzb);
                    if (dataMapZza != null) {
                        Boxing.boxBoolean(arraySet.add(dataMapZza));
                    }
                    String str4 = zzcca.zza;
                    if (Log.isLoggable(str4, 3)) {
                        StringBuilder sb4 = new StringBuilder(String.valueOf(dataMapZza).length() + 36 + String.valueOf(i6).length() + 1);
                        sb4.append("Added calendar event ");
                        sb4.append(dataMapZza);
                        sb4.append(" for calendar: ");
                        sb4.append(i6);
                        sb4.append(".");
                        Iterator<String> it4 = StringsKt.chunked(sb4.toString(), 4064 - str4.length()).iterator();
                        while (it4.hasNext()) {
                            Log.d(str4, it4.next());
                        }
                    }
                }
            }
            String str5 = zzcca.zza;
            if (Log.isLoggable(str5, 3)) {
                int size = arraySet.size();
                StringBuilder sb5 = new StringBuilder(String.valueOf(size).length() + 30);
                sb5.append("Converted to ");
                sb5.append(size);
                sb5.append(" DataMap objects.");
                Iterator<String> it5 = StringsKt.chunked(sb5.toString(), 4064 - str5.length()).iterator();
                while (it5.hasNext()) {
                    Log.d(str5, it5.next());
                }
            }
        } else {
            String str6 = zzcca.zza;
            if (Log.isLoggable(str6, 6)) {
                Iterator<String> it6 = StringsKt.chunked("Could not retrieve disabled calendars list. Returning empty result.", 4064 - str6.length()).iterator();
                while (it6.hasNext()) {
                    Log.e(str6, it6.next());
                }
            }
        }
        return arraySet;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbl
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Set zzb() {
        return SetsKt.emptySet();
    }
}
