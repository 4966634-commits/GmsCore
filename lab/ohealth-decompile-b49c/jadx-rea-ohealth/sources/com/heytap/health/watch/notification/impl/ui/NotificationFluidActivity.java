package com.heytap.health.watch.notification.impl.ui;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.watch.notification.R$string;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import com.oplus.aiunit.vision.xim;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Route(path = "/ntf/FluidActivity")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidFragment;", "Da", "()Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidFragment;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationFluidActivity extends BasicStateActivity<NotificationFluidViewModel> {
    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return xim.o() >= 41 ? R$string.settings_notification_fluid : R$string.settings_notification_fluid_old;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public NotificationFluidFragment Aa() {
        return new NotificationFluidFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
