package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcbg {
    public static final zzcbg zza = new zzcbg();
    private static final String[] zzb = zzbng.zza.zza("WearBR", "[Files]");

    private zzcbg() {
    }

    public final boolean zza(File dir, int i, long j) {
        int length;
        Intrinsics.checkNotNullParameter(dir, "dir");
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null || (length = fileArrListFiles.length) == 0) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(length), 16));
        for (File file : fileArrListFiles) {
            linkedHashMap.put(file, Long.valueOf(file.lastModified()));
        }
        int length2 = fileArrListFiles.length;
        if (length2 > 1) {
            ArraysKt.sortWith(fileArrListFiles, new zzcbf(linkedHashMap));
        }
        boolean z = false;
        for (File file2 : (File[]) ArraysKt.sliceArray(fileArrListFiles, RangesKt.until(8, length2))) {
            Intrinsics.checkNotNull(file2);
            if (System.currentTimeMillis() - file2.lastModified() > 604800000 && file2.delete()) {
                String[] strArr = zzb;
                if (Log.isLoggable(strArr[0], 3)) {
                    int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(String.valueOf(file2).length() + 17);
                    file2.toString();
                    for (String str : StringsKt.chunked("Deleted old file ".concat(String.valueOf(file2)), length3)) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                z = true;
            }
        }
        return z;
    }
}
