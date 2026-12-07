package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.proto.Proto;

/* loaded from: classes2.dex */
public abstract class e61<V> extends rg1<V> {
    public final String k = getClass().getSimpleName();
    public Proto.DeviceInfo l;

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        try {
            this.l = Proto.DeviceInfo.parseFrom(oea.d(intent, "bundle_device_info"));
        } catch (Exception e) {
            hnp.g(this.k, "[initArguments]  InvalidProtocolBufferException " + e.getMessage());
        }
        hnp.a(this.k, "[initArguments]  mDeviceInfo " + this.l);
        q();
    }

    public void q() {
        if (this.l == null) {
            r();
        }
    }

    public void r() {
        Context contextI = i();
        if (contextI != null) {
            ((AppCompatActivity) contextI).finish();
        }
    }

    public Proto.DeviceInfo s() {
        return this.l;
    }
}
