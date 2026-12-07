package com.heytap.device.data.sporthealth.receive;

import com.oplus.aiunit.vision.jp4;
import java.util.List;

/* loaded from: classes8.dex */
public interface o extends jp4.a {

    public static class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public static a a(int i, int i2) {
            return new a(i, i2);
        }
    }

    List<a> U9();
}
