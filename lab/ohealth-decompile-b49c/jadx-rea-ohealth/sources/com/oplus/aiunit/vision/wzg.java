package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* loaded from: classes2.dex */
public class wzg {
    public static String a(String str) {
        try {
            Context contextA = jf8.a();
            Resources resources = contextA.getResources();
            return resources.getString(resources.getIdentifier(str, TypedValues.Custom.S_STRING, contextA.getPackageName()));
        } catch (Exception e) {
            hnp.b("ResUtils", "[getString] --> error=" + e.getMessage());
            return "";
        }
    }
}
