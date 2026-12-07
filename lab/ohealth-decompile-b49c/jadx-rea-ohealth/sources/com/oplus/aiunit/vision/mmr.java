package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.database.Cursor;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.measurement.zzgg;
import java.util.Map;

/* loaded from: classes3.dex */
public final class mmr implements xmr {
    @Override // com.oplus.aiunit.vision.xmr
    @Nullable
    public final String a(ContentResolver contentResolver, String str) throws zzgg {
        Cursor cursorQuery = contentResolver.query(dkr.a, null, null, new String[]{str}, null);
        try {
            if (cursorQuery == null) {
                throw new zzgg("Failed to connect to GservicesProvider");
            }
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return null;
            }
            String string = cursorQuery.getString(1);
            cursorQuery.close();
            return string;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            try {
                cursorQuery.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xmr
    public final <T extends Map<String, String>> T b(ContentResolver contentResolver, String[] strArr, gnr<T> gnrVar) throws zzgg {
        Cursor cursorQuery = contentResolver.query(dkr.b, null, null, strArr, null);
        try {
            if (cursorQuery == null) {
                throw new zzgg("Failed to connect to GservicesProvider");
            }
            T t = (T) gnrVar.zza(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                t.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            cursorQuery.close();
            return t;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            try {
                cursorQuery.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
