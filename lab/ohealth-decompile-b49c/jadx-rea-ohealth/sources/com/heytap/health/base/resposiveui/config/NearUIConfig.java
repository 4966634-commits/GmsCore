package com.heytap.health.base.resposiveui.config;

import com.oplus.aiunit.vision.nqc;
import java.util.Objects;

/* loaded from: classes8.dex */
public class NearUIConfig {
    public Status a;
    public int b;
    public nqc c;
    public WindowType d;

    public enum Status {
        FOLD("fd"),
        UNFOLDING("fding"),
        UNFOLD("ufd"),
        UNKNOWN("unknown");

        private String mName;

        Status(String str) {
            this.mName = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mName;
        }
    }

    public enum WindowType {
        SMALL,
        MEDIUM,
        LARGE
    }

    public NearUIConfig(Status status, nqc nqcVar, int i, WindowType windowType) {
        this.a = status;
        this.c = nqcVar;
        this.b = i;
        this.d = windowType;
    }

    public int a() {
        return this.b;
    }

    public nqc b() {
        return this.c;
    }

    public Status c() {
        return this.a;
    }

    public void d(nqc nqcVar) {
        this.c = nqcVar;
    }

    public void e(Status status) {
        this.a = status;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NearUIConfig nearUIConfig = (NearUIConfig) obj;
            if (this.b == nearUIConfig.b && this.a == nearUIConfig.a && Objects.equals(this.c, nearUIConfig.c)) {
                return true;
            }
        }
        return false;
    }

    public void f(WindowType windowType) {
        this.d = windowType;
    }

    public int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c);
    }

    public String toString() {
        return "UIConfig{mStatus= " + this.a + ", mOrientation=" + this.b + ", mScreenSize=" + this.c + ", mWindowType=" + this.d + "}";
    }
}
