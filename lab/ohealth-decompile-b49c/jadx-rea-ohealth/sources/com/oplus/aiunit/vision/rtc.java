package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.view.View;

/* loaded from: classes12.dex */
public abstract class rtc implements View.OnClickListener {
    public long i;
    public final int j;

    public rtc() {
        this(600);
    }

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (Math.abs(jUptimeMillis - this.i) <= this.j) {
            lm.f("NoDoubleClickListener", "onClick ignore");
            return;
        }
        lm.f("NoDoubleClickListener", "onClick");
        this.i = jUptimeMillis;
        a(view);
    }

    public rtc(int i) {
        this.i = 0L;
        this.j = i;
    }
}
