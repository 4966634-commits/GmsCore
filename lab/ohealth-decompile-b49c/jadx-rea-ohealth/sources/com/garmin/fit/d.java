package com.garmin.fit;

import com.garmin.fit.Fit;
import com.oplus.aiunit.vision.lao;
import com.oplus.aiunit.vision.mao;
import com.oplus.aiunit.vision.u2f;

/* loaded from: classes9.dex */
public class d {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Fit.ProtocolVersion.values().length];
            a = iArr;
            try {
                iArr[Fit.ProtocolVersion.V1_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static u2f a(Fit.ProtocolVersion protocolVersion) {
        return a.a[protocolVersion.ordinal()] != 1 ? new mao() : new lao();
    }
}
