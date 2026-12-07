package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zzcbk {
    static /* synthetic */ Object zzb(zzcbk zzcbkVar, Uri uri, zzcbl zzcblVar, String[] strArr, String str, String[] strArr2, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            strArr = new String[0];
        }
        String[] strArr3 = strArr;
        String str3 = (i & 8) != 0 ? null : str;
        if ((i & 16) != 0) {
            strArr2 = new String[0];
        }
        return zzcbkVar.zza(uri, zzcblVar, strArr3, str3, strArr2, (i & 32) != 0 ? null : str2, continuation);
    }

    Object zza(Uri uri, zzcbl zzcblVar, String[] strArr, String str, String[] strArr2, String str2, Continuation continuation);
}
