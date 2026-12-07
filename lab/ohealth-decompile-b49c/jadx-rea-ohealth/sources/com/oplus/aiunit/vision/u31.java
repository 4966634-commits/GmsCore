package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.lifecycle.Observer;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.task.ThreadUtils;

/* loaded from: classes8.dex */
public interface u31 {
    default void configOrientationByScreen(final BaseActivity baseActivity) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            K4(baseActivity);
        } else {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.s31
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.K4(baseActivity);
                }
            });
        }
    }

    default boolean isNeedSetLandscape() {
        return false;
    }

    default boolean isNeedSetPortrait() {
        return true;
    }

    /* renamed from: observeConfigOrientation, reason: merged with bridge method [inline-methods] */
    default void K4(final BaseActivity baseActivity) {
        com.heytap.health.base.resposiveui.config.a.m(baseActivity).p().observe(baseActivity, new Observer() { // from class: com.oplus.aiunit.vision.t31
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.P3(baseActivity, (NearUIConfig.Status) obj);
            }
        });
    }

    /* renamed from: setOrientationByScreen, reason: merged with bridge method [inline-methods] */
    default void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
        f2b.o("BaseActivityOrientation", "current ui config status:" + status);
        int i = 1;
        if (status == NearUIConfig.Status.FOLD) {
            int i2 = baseActivity.getResources().getConfiguration().orientation;
            if (isNeedSetPortrait()) {
                if (!BaseActivity.isExpanded && i2 == 1) {
                    return;
                }
            } else if (!isNeedSetLandscape()) {
                i = -1;
            } else if (!BaseActivity.isExpanded && i2 == 2) {
                return;
            } else {
                i = 0;
            }
        } else {
            BaseActivity.isExpanded = true;
            i = 13;
        }
        f2b.o("BaseActivityOrientation", "current orientation:" + baseActivity.getRequestedOrientation() + ", request orientation:" + i);
        if (baseActivity.getRequestedOrientation() != i) {
            baseActivity.setRequestedOrientation(i);
        }
    }
}
