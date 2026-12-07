package com.oplus.aiunit.vision;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.launch.LaunchActivity;

/* loaded from: classes10.dex */
public class tra implements pra {
    public LaunchActivity i;
    public rra j;

    public tra(@NonNull LaunchActivity launchActivity) {
        this.i = launchActivity;
    }

    @Override // com.oplus.aiunit.vision.pra
    public void D() {
        WindowManager windowManager = (WindowManager) this.i.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        hnh.l().z(LaunchConstant.HEIGHT_PIXELS, i);
        hnh.l().z(LaunchConstant.WIDTH_PIXELS, i2);
    }

    @Override // com.oplus.aiunit.vision.pra
    public void F() {
        b();
    }

    public void b() {
        rra rraVar = this.j;
        if (rraVar == null) {
            this.j = new rra(this.i);
        } else {
            rraVar.b();
        }
        if (this.i.isFinishing()) {
            return;
        }
        new wt7().c(this.j);
        hnh.m(LaunchConstant.OOBE_NAME).z(LaunchConstant.LAST_VERSION_CODE, ml0.g());
    }
}
