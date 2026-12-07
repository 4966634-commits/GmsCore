package com.heytap.health.device_settings.setting;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

@Keep
/* loaded from: classes10.dex */
public class EcgActiveStateBean {
    public long activeTime;
    public String area;
    public boolean isActive;
    public int registerAreaSate;

    public EcgActiveStateBean() {
    }

    @NonNull
    public String toString() {
        return "active = " + this.isActive + "; time = " + this.activeTime + "; area = " + this.area + "; registerAreaSate = " + this.registerAreaSate;
    }

    public EcgActiveStateBean(boolean z, long j, String str, int i) {
        this.isActive = z;
        this.activeTime = j;
        this.area = str;
        this.registerAreaSate = i;
    }
}
