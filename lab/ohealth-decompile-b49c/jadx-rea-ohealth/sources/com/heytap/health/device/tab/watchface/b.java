package com.heytap.health.device.tab.watchface;

import com.heytap.health.device.tab.watchface.a;
import com.oplus.aiunit.vision.zji;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class b {
    public List<zji> a;
    public List<a.C0341a> b;

    public List<a.C0341a> a() {
        return this.b;
    }

    public List<zji> b() {
        return this.a;
    }

    public void c(List<a.C0341a> list) {
        this.b = list;
    }

    public void d(List<zji> list) {
        this.a = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
