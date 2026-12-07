package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcbn implements zzcbk {
    private final ContentResolver zza;

    public zzcbn(ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.zza = contentResolver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.wear_companion.zzcbn] */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v9, types: [android.database.Cursor] */
    @Override // com.google.android.gms.internal.wear_companion.zzcbk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Uri uri, zzcbl zzcblVar, String[] strArr, String str, String[] strArr2, String str2, Continuation continuation) {
        zzcbm zzcbmVar;
        zzcbl zzcblVar2 = zzcblVar;
        if (continuation instanceof zzcbm) {
            zzcbmVar = (zzcbm) continuation;
            int i = zzcbmVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcbmVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzcbmVar = new zzcbm(this, continuation);
            }
        }
        Object objZza = zzcbmVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcbmVar.zze;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objZza);
                    Cursor cursorQuery = this.zza.query(uri, strArr, str, strArr2, str2);
                    if (cursorQuery == null) {
                        String str3 = zzcbo.zza;
                        if (Log.isLoggable(str3, 3)) {
                            Iterator<String> it = StringsKt.chunked("Got null cursor. Returning defaultValue from queryAndProcess", 4064 - str3.length()).iterator();
                            while (it.hasNext()) {
                                Log.d(str3, it.next());
                            }
                        }
                        return zzcblVar2.zzb();
                    }
                    zzcbmVar.zza = zzcblVar2;
                    zzcbmVar.zzb = cursorQuery;
                    zzcbmVar.zze = 1;
                    objZza = zzcblVar2.zza(cursorQuery, zzcbmVar);
                    zzcblVar2 = zzcblVar2;
                    this = cursorQuery;
                    if (objZza == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Cursor cursor = (Cursor) zzcbmVar.zzb;
                    zzcbl zzcblVar3 = (zzcbl) zzcbmVar.zza;
                    ResultKt.throwOnFailure(objZza);
                    zzcblVar2 = zzcblVar3;
                    this = cursor;
                }
                return objZza;
            } catch (IllegalArgumentException e) {
                String str4 = zzcbo.zza;
                if (Log.isLoggable(str4, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("Cursor data was badly formed", 4064 - str4.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str4, it2.next(), e);
                    }
                }
                return zzcblVar2.zzb();
            } finally {
                this.close();
            }
        } catch (SQLiteException e2) {
            String str5 = zzcbo.zza;
            if (Log.isLoggable(str5, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Cursor query failed", 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str5, it3.next(), e2);
                }
            }
            return zzcblVar2.zzb();
        } catch (IllegalArgumentException e3) {
            String str6 = zzcbo.zza;
            if (Log.isLoggable(str6, 5)) {
                Iterator<String> it4 = StringsKt.chunked("Cursor query failed", 4064 - str6.length()).iterator();
                while (it4.hasNext()) {
                    Log.w(str6, it4.next(), e3);
                }
            }
            return zzcblVar2.zzb();
        }
    }
}
