package com.oplus.aiunit.vision;

import java.time.LocalDate;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public final class tl2 {
    public static String a(LocalDate localDate, String str) {
        return op9.d(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), str);
    }
}
