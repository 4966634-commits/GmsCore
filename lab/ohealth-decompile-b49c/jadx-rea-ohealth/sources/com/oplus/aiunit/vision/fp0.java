package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class fp0 {
    public static final Uri a = Uri.parse("content://com.coloros.assistantscreen.export.stepprovider/day_statistic");

    public interface a {
        void a(int i);
    }

    public static void a(Context context, a aVar) {
        int i;
        try {
            Cursor cursorQuery = context.getContentResolver().query(a, null, null, null, null);
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("getTodayStepForAssScreen total data number = ");
                sb.append(cursorQuery == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(cursorQuery.getCount()));
                f2b.o("AssistantScreenUtil", sb.toString());
                if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                    f2b.g("AssistantScreenUtil", "getTodayStepForAssScreen no data");
                    aVar.a(0);
                } else {
                    while (true) {
                        if (!cursorQuery.moveToNext()) {
                            i = 0;
                            break;
                        }
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("amount"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("date"));
                        f2b.c("AssistantScreenUtil", "getTodayStepForAssScreen date = " + string2);
                        f2b.c("AssistantScreenUtil", "getTodayStepForAssScreen step = " + string);
                        if (string2.equals(i55.g("yyyy-MM-dd")) && !string.isEmpty()) {
                            i = Integer.parseInt(string);
                            break;
                        }
                    }
                    aVar.a(i);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } finally {
            }
        } catch (SecurityException e) {
            f2b.g("AssistantScreenUtil", "SecurityException no permission :" + e.getMessage());
            aVar.a(0);
        } catch (Exception e2) {
            f2b.g("AssistantScreenUtil", "Exception " + e2.getMessage());
            aVar.a(0);
        }
    }
}
