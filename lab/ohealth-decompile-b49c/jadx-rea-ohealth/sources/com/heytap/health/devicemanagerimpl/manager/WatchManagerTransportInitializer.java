package com.heytap.health.devicemanagerimpl.manager;

import androidx.annotation.Keep;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.manager.WatchManagerTransportInitializer;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tx5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/manager/WatchManagerTransportInitializer;", "", "<init>", "()V", "TAG", "", "init", "", "businessInit", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class WatchManagerTransportInitializer {

    @NotNull
    public static final WatchManagerTransportInitializer INSTANCE = new WatchManagerTransportInitializer();

    @NotNull
    private static final String TAG = "WatchManagerTransportInitializer";

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/health/devicemanagerimpl/manager/WatchManagerTransportInitializer$a", "Lcom/oplus/aiunit/vision/tx5;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "q", "(Ljava/util/List;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements tx5 {
        @Override // com.oplus.aiunit.vision.tx5
        public void q(List<? extends UserDeviceInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            list.isEmpty();
        }
    }

    private WatchManagerTransportInitializer() {
    }

    private final void businessInit() {
        er5 er5Var = er5.a;
        er5Var.e();
        er5Var.j("account login success", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0() {
        INSTANCE.businessInit();
        lo4.managerApi.e(new a());
    }

    public final void init() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.c1p
            @Override // java.lang.Runnable
            public final void run() {
                WatchManagerTransportInitializer.init$lambda$0();
            }
        });
    }
}
