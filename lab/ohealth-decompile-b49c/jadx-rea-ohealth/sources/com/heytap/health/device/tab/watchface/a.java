package com.heytap.health.device.tab.watchface;

import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public abstract class a {
    public final int a;
    public final int b;

    /* renamed from: com.heytap.health.device.tab.watchface.a$a, reason: collision with other inner class name */
    public static class C0341a {
        public String a;
        public String b;

        public String a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }

        public void c(String str) {
            this.b = str;
        }

        public void d(String str) {
            this.a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                C0341a c0341a = (C0341a) obj;
                if (Objects.equals(this.a, c0341a.a) && Objects.equals(this.b, c0341a.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }

        public String toString() {
            return "Band {wfUnique=" + this.a + ", previewUrl=" + this.b + "}";
        }
    }

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public abstract void a(String str, String str2, List<C0341a> list);

    public abstract void b(String str, String str2);
}
