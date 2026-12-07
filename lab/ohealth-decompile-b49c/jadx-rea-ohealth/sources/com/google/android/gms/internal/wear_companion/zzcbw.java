package com.google.android.gms.internal.wear_companion;

import android.database.Cursor;
import android.util.Log;
import androidx.collection.ArraySet;
import com.google.android.gms.wearable.DataMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcbw implements zzcbl {
    private final Map zza;

    public zzcbw(Map typeLookup) {
        Intrinsics.checkNotNullParameter(typeLookup, "typeLookup");
        this.zza = typeLookup;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbl
    public final Object zza(Cursor cursor, Continuation continuation) {
        ArraySet arraySet = new ArraySet(0, 1, null);
        while (cursor.moveToNext()) {
            DataMap dataMapZza = zzcbv.zza(cursor, this.zza);
            if (dataMapZza != null) {
                arraySet.add(dataMapZza);
            }
        }
        String str = zzcbx.zza;
        if (Log.isLoggable(str, 3)) {
            int size = arraySet.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 30);
            sb.append("Converted to ");
            sb.append(size);
            sb.append(" DataMap objects.");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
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
