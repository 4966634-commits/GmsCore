package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.base.constant.LaunchConstant;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes12.dex */
public class agn {
    public static final TimeZone a = TimeZone.getDefault();
    public static final List<Integer> b = new ArrayList(7);
    public static SimpleDateFormat c = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    public static SimpleDateFormat d = new SimpleDateFormat("HH", Locale.getDefault());

    static {
        int i = 0;
        while (i < 7) {
            i++;
            b.add(Integer.valueOf(i));
        }
    }

    public static String a(long j) {
        return d(j, LaunchConstant.DATE_FORMAT);
    }

    public static long b(long j) {
        Calendar calendar = Calendar.getInstance(a);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static List<String> c(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        for (long jB = b(j); jB < j2; jB += 86400000) {
            int[] iArrI = i(jB);
            if (!arrayList.contains(String.valueOf(iArrI[0]))) {
                arrayList.add(String.valueOf(iArrI[0]));
            }
        }
        return arrayList;
    }

    public static String d(long j, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
        simpleDateFormat.setTimeZone(a);
        return simpleDateFormat.format(new Date(j));
    }

    public static boolean e(String str) {
        return TextUtils.equals(str, String.valueOf(i(System.currentTimeMillis())[0]));
    }

    public static long f(String str, String str2) throws ParseException {
        try {
            Date date = new SimpleDateFormat(str2, Locale.getDefault()).parse(str);
            if (date == null) {
                return -1L;
            }
            Calendar calendar = Calendar.getInstance(a);
            calendar.setTime(date);
            return calendar.getTimeInMillis();
        } catch (ParseException e) {
            ll2.b("TimeUtils", "ParseException : " + e.getMessage());
            return -1L;
        }
    }

    public static long g(int i) {
        return f(String.valueOf(i), "yyyyMMdd");
    }

    public static String h(List<String> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(" ");
        }
        return sb.toString();
    }

    @NonNull
    public static int[] i(long j) {
        Date date = new Date(j);
        return new int[]{Integer.parseInt(c.format(date)), Integer.parseInt(d.format(date))};
    }
}
