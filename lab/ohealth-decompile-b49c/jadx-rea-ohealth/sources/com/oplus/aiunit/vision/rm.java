package com.oplus.aiunit.vision;

import java.time.LocalDate;

/* loaded from: classes8.dex */
public class rm {
    public static int a(String str) throws NumberFormatException {
        v2b.e("AccountUtils", "getUserAge :" + str);
        try {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length < 3) {
                return LocalDate.now().getYear() - 1990;
            }
            int i = 0;
            int i2 = Integer.parseInt(strArrSplit[0]);
            int i3 = Integer.parseInt(strArrSplit[1]);
            int i4 = Integer.parseInt(strArrSplit[2]);
            LocalDate localDateNow = LocalDate.now();
            if (localDateNow.getMonthValue() <= i3 && (localDateNow.getMonthValue() != i3 || localDateNow.getDayOfMonth() < i4)) {
                i = 1;
            }
            int year = (localDateNow.getYear() - i2) - i;
            v2b.e("AccountUtils", "getUserAge:" + year);
            return year;
        } catch (Exception e) {
            f2b.g("AccountUtils", "getUserAge error:" + e.getMessage());
            return LocalDate.now().getYear() - 1990;
        }
    }
}
