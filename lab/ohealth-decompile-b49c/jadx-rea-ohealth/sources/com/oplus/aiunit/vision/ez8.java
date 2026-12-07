package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class ez8 {
    public static final String c = "ez8";
    public List<Object> b = new ArrayList();
    public boolean a = hnh.m("device_bind_list").h("device_bind_state", false);

    public boolean a(String str) {
        f2b.c(c, "supportBloodOxygen() called with: productType = [" + str + "]");
        if (!TextUtils.isEmpty(str) && str.startsWith("OW")) {
            return str.equals("OWWE201");
        }
        return true;
    }
}
