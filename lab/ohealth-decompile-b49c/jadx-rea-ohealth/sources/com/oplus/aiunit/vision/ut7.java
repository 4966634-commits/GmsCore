package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;

/* loaded from: classes2.dex */
public class ut7 {
    public static String a(String str) {
        try {
            String[] strArrSplit = str.split("\\.");
            return (strArrSplit.length == 3 && strArrSplit[1].length() == 1) ? strArrSplit[1] : ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
        } catch (Exception unused) {
            hnp.b("FirmwareUtil", "[getFirmwareId] firmwareVersion " + str + " convert error.");
            return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
        }
    }

    public static int b(String str) {
        int iIntValue = 1;
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 3 && strArrSplit[1].length() == 1) {
                iIntValue = Integer.valueOf(strArrSplit[2].split("_")[0]).intValue();
            }
        } catch (Exception unused) {
            hnp.b("FirmwareUtil", "[getFirmwareVersionCode] firmwareVersion " + str + " convert error.");
        }
        hnp.d("FirmwareUtil", "[getFirmwareMainVersionCode] mainVersionCode " + iIntValue);
        return iIntValue;
    }

    public static int c(String str) {
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 3 && strArrSplit[1].length() == 1) {
                String[] strArrSplit2 = strArrSplit[2].split("_");
                return (Integer.valueOf(strArrSplit2[0]).intValue() * 10000) + Integer.valueOf(strArrSplit2[1]).intValue();
            }
        } catch (Exception unused) {
            hnp.b("FirmwareUtil", "[getFirmwareVersionCode] firmwareVersion " + str + " convert error.");
        }
        return 1;
    }

    public static boolean d(String str, int i) {
        int iB = b(str);
        hnp.d("FirmwareUtil", "[isNoLessDeviceVersionCode] currentMainVersionCode " + iB + " comparedVersionCode " + i);
        return iB >= i;
    }
}
