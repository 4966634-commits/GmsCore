package com.coui.responsiveui.config;

import com.oplus.aiunit.vision.sxn;
import java.util.Objects;

/* loaded from: classes9.dex */
public class UIConfig {
    public Status a;
    public int b;
    public sxn c;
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

    public UIConfig(Status status, sxn sxnVar, int i, WindowType windowType) {
        this.a = status;
        this.c = sxnVar;
        this.b = i;
        this.d = windowType;
    }

    public int a() {
        return this.b;
    }

    public sxn b() {
        return this.c;
    }

    public Status c() {
        return this.a;
    }

    public WindowType d() {
        return this.d;
    }

    public void e(sxn sxnVar) {
        this.c = sxnVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UIConfig uIConfig = (UIConfig) obj;
            if (this.b == uIConfig.b && this.a == uIConfig.a && Objects.equals(this.c, uIConfig.c)) {
                return true;
            }
        }
        return false;
    }

    public void f(Status status) {
        this.a = status;
    }

    public void g(WindowType windowType) {
        this.d = windowType;
    }

    public int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c);
    }

    public String toString() {
        return "UIConfig{mStatus= " + this.a + ", mOrientation=" + this.b + ", mScreenSize=" + this.c + ", mWindowType=" + this.d + "}";
    }
}
