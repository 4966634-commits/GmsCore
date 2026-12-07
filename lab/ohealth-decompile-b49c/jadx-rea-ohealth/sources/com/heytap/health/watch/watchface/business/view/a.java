package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l1p;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: com.heytap.health.watch.watchface.business.view.a$a, reason: collision with other inner class name */
    public static final class C0424a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;
        public final boolean f;

        public C0424a(int i, int i2, int i3, int i4, float f, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = f;
            this.f = z;
        }
    }

    public static C0424a a(Context context, Proto.DeviceInfo deviceInfo, int i, int i2, int i3) {
        int i4;
        int i5 = 1;
        int iMax = Math.max(i, 1);
        int i6 = (i2 * 2) + (i3 * 2);
        int i7 = iMax - i6;
        int iMax2 = Math.max(i7, 1);
        if (deviceInfo != null) {
            i4 = i7;
            if (deviceInfo.getScreenType() != Proto.ScreenType.SCREEN_TYPE_OVAL) {
                int iMax3 = Math.max(deviceInfo.getScreenWidth(), 1);
                int iMax4 = Math.max(deviceInfo.getScreenHeight(), 1);
                float f = iMax2;
                int i8 = (int) (((iMax4 / iMax3) * f) + i6);
                int iMax5 = Math.max(i8 - i6, 1);
                float fK = l1p.k(context, f, iMax3, deviceInfo.getScreenRadius());
                hnp.a("WfPreviewMetricsHelper", "resolve square: outerIn=" + i + ", outerSafe=" + iMax + ", inset=" + i6 + ", border=" + i2 + ", interBorder=" + i3 + ", device=" + iMax3 + "x" + iMax4 + ", radiusAngle=" + deviceInfo.getScreenRadius() + ", content=" + iMax2 + "x" + iMax5 + ", outerOut=" + iMax + "x" + Math.max(i8, 1) + ", corner=" + fK);
                return new C0424a(iMax, Math.max(i8, 1), iMax2, iMax5, fK, false);
            }
            i5 = 1;
        } else {
            i4 = i7;
        }
        int iMax6 = Math.max(i4, i5);
        float fMin = Math.min(iMax2, iMax6) / 2.0f;
        hnp.a("WfPreviewMetricsHelper", "resolve oval: outerIn=" + i + ", outerSafe=" + iMax + ", inset=" + i6 + ", border=" + i2 + ", interBorder=" + i3 + ", content=" + iMax2 + "x" + iMax6 + ", corner=" + fMin);
        return new C0424a(iMax, iMax, iMax2, iMax6, fMin, true);
    }
}
