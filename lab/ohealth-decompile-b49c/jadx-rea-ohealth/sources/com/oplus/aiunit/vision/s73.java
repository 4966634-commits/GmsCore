package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.base.task.ThreadUtils;

/* loaded from: classes2.dex */
public class s73 implements bd1 {
    public Context i;

    public s73(Context context) {
        this.i = context;
    }

    public static /* synthetic */ void b() {
        if (lo4.devicePrimary.messageApi.b(d5c.f())) {
            return;
        }
        f2b.g("ClausePresenter", " not real send AgreeStateMessage ");
    }

    public void f0() {
    }

    public void u(boolean z) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.r73
            @Override // java.lang.Runnable
            public final void run() {
                s73.b();
            }
        });
    }
}
