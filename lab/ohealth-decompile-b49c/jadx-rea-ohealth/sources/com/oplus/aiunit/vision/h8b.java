package com.oplus.aiunit.vision;

import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.main.protocol.UpdateAccountRegionHelper;
import java.util.Objects;

/* loaded from: classes8.dex */
public class h8b extends y6a {
    public static /* synthetic */ void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f2b.o("MainProcessInitializer", "initStep | service=" + u1.c().a("/sports/step").navigation() + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public String getTag() {
        return "MainProcessInitializer";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        new pde(this.mApplication).d();
        if (hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false)) {
            ThreadUtils.doInBackground("MPr#initStep", new Runnable() { // from class: com.oplus.aiunit.vision.f8b
                @Override // java.lang.Runnable
                public final void run() {
                    h8b.a();
                }
            });
        }
        ((WatchMainService) u1.c().a("/watchmain/WatchService").navigation()).a(this.mApplication);
        dxg.i(this.mApplication, "", "", "");
        u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        final k32 k32Var = k32.a;
        Objects.requireNonNull(k32Var);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.g8b
            @Override // java.lang.Runnable
            public final void run() {
                k32Var.B();
            }
        }, 1000L);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        UpdateAccountRegionHelper.a();
    }
}
