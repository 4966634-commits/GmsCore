package com.oplus.aiunit.vision;

import android.os.StrictMode;

/* loaded from: classes3.dex */
public final class g5r {
    public static StrictMode.VmPolicy a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (zoe.i()) {
            StrictMode.setVmPolicy(pxq.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
