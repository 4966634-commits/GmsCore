package com.google.android.gms.internal.wear_companion;

import android.database.Cursor;
import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcbv {
    private static final String zza;

    static {
        String strZzb = zzbne.zzb("CursorToDataMap");
        zzbni.zzb(strZzb);
        zza = strZzb;
    }

    public static final DataMap zza(Cursor cursor, Map nameTypeLookup) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        Intrinsics.checkNotNullParameter(nameTypeLookup, "nameTypeLookup");
        DataMap dataMap = new DataMap();
        int columnCount = cursor.getColumnCount();
        String str = zza;
        if (Log.isLoggable(str, 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(columnCount).length() + 14);
            sb.append("column count: ");
            sb.append(columnCount);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        int columnCount2 = cursor.getColumnCount();
        for (int i = 0; i < columnCount2; i++) {
            int type = cursor.getType(i);
            String columnName = cursor.getColumnName(i);
            if (Log.isLoggable(str, 3)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(columnName).length() + 24 + String.valueOf(type).length());
                sb2.append("column name: ");
                sb2.append(columnName);
                sb2.append(" and type: ");
                sb2.append(type);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            if (nameTypeLookup.containsKey(columnName)) {
                zzccc zzcccVar = (zzccc) nameTypeLookup.get(columnName);
                if ((zzcccVar == null || type != zzcccVar.zza()) && Log.isLoggable(str, 5)) {
                    int length = String.valueOf(zzcccVar).length();
                    StringBuilder sb3 = new StringBuilder(length + 21 + String.valueOf(columnName).length() + 9 + String.valueOf(type).length());
                    sb3.append("Expected ");
                    sb3.append(zzcccVar);
                    sb3.append(" for column ");
                    sb3.append(columnName);
                    sb3.append(" but got ");
                    sb3.append(type);
                    Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str, it3.next());
                    }
                }
                if (zzcccVar == null) {
                    continue;
                } else {
                    int i2 = zzcbu.zza[zzcccVar.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        try {
                            dataMap.putLong(columnName, cursor.getLong(i));
                        } catch (Exception unused) {
                            String str2 = zza;
                            if (Log.isLoggable(str2, 6)) {
                                Iterator<String> it4 = StringsKt.chunked("Failed to getLong from column ".concat(String.valueOf(columnName)), 4064 - str2.length()).iterator();
                                while (it4.hasNext()) {
                                    Log.e(str2, it4.next());
                                }
                            }
                            return null;
                        }
                    } else if (i2 != 3) {
                        continue;
                    } else {
                        try {
                            String string = cursor.getString(i);
                            Intrinsics.checkNotNull(string);
                            dataMap.putString(columnName, string);
                        } catch (Exception unused2) {
                            String str3 = zza;
                            if (Log.isLoggable(str3, 6)) {
                                Iterator<String> it5 = StringsKt.chunked("Failed to getString from column ".concat(String.valueOf(columnName)), 4064 - str3.length()).iterator();
                                while (it5.hasNext()) {
                                    Log.e(str3, it5.next());
                                }
                            }
                            return null;
                        }
                    }
                }
            } else if (Log.isLoggable(str, 3)) {
                Iterator<String> it6 = StringsKt.chunked("Dropping unknown column: ".concat(String.valueOf(columnName)), 4064 - str.length()).iterator();
                while (it6.hasNext()) {
                    Log.d(str, it6.next());
                }
            }
        }
        return dataMap;
    }
}
