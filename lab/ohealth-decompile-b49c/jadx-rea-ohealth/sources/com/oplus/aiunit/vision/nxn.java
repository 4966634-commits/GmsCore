package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watchpair.oversea.adapter.DeviceTypeChoiceAdapter;
import com.heytap.health.watchpair.oversea.adapter.DeviceTypeChoiceOverseaAdapter;

/* loaded from: classes2.dex */
public class nxn {
    public static qx9 a(Context context) {
        return i1f.c() ? new pxn(context) : new oxn(context);
    }

    public static DeviceTypeChoiceAdapter b() {
        return new DeviceTypeChoiceOverseaAdapter();
    }
}
