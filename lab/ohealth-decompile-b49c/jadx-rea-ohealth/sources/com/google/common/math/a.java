package com.google.common.math;

import androidx.camera.video.AudioStats;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.yh6;

/* loaded from: classes4.dex */
public abstract class a {

    public static final class b {
        public final double a;
        public final double b;

        public a a(double d) {
            jse.d(!Double.isNaN(d));
            return yh6.c(d) ? new d(d, this.b - (this.a * d)) : new e(this.a);
        }

        public b(double d, double d2) {
            this.a = d;
            this.b = d2;
        }
    }

    public static final class c extends a {
        public static final c a = new c();

        public String toString() {
            return "NaN";
        }
    }

    public static final class d extends a {
        public final double a;
        public final double b;
        public a c = null;

        public d(double d, double d2) {
            this.a = d;
            this.b = d2;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.a), Double.valueOf(this.b));
        }
    }

    public static final class e extends a {
        public final double a;
        public a b = null;

        public e(double d) {
            this.a = d;
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.a));
        }
    }

    public static a a() {
        return c.a;
    }

    public static a b(double d2) {
        jse.d(yh6.c(d2));
        return new d(AudioStats.AUDIO_AMPLITUDE_NONE, d2);
    }

    public static b c(double d2, double d3) {
        jse.d(yh6.c(d2) && yh6.c(d3));
        return new b(d2, d3);
    }

    public static a d(double d2) {
        jse.d(yh6.c(d2));
        return new e(d2);
    }
}
