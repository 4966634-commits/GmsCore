package com.oplus.aiunit.vision;

import androidx.core.view.ViewCompat;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes8.dex */
public class zfn {
    public static Calendar a(byte[] bArr) {
        int i = (bArr[3] & 255) | ((bArr[0] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[1] << 16) & 16711680) | ((bArr[2] << 8) & 65280);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(i * 1000);
        return gregorianCalendar;
    }
}
