package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class tt7 {
    public static int a(String str) {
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
}
