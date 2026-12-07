package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* loaded from: classes12.dex */
public class dod {
    public static final boolean a = a();

    public static boolean a() {
        try {
            return OplusBuild.getOplusOSVERSION() >= ((Integer) Class.forName("com.oplus.os.OplusBuild").getField("OplusOS_11_3").get(null)).intValue();
        } catch (Exception e) {
            Log.w("OplusVersionUtils", "isOsVersion_11_3: " + e.toString());
            return false;
        }
    }
}
