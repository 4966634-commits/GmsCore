package com.oplus.aiunit.vision;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes7.dex */
public class r7l extends ContentObserver {
    public boolean a;

    public r7l(Handler handler) {
        super(handler);
        this.a = true;
    }

    public final void a() {
        f2b.c("StepAppProviderObserver", "queryStepDataByTime time");
        if (bdl.i().j().d() == null) {
            pc7.e();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        f2b.o("StepAppProviderObserver", "onChange");
        if (this.a) {
            try {
                a();
            } catch (Exception e) {
                this.a = false;
                f2b.g("StepAppProviderObserver", "no ACTIVITY_RECOGNITION permission e = " + e.getMessage());
            }
        }
    }
}
