package com.heytap.health.devicelog.nocloud;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$menu;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceFeedBackResultActivity;
import com.heytap.health.devicelog.DeviceLogSyncActivity;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.health.devicelog.history.HistoryActivity;
import com.heytap.health.devicelog.nocloud.DeviceLogsGetActivity;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import com.oplus.aiunit.vision.p3c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/devicelog/nocloud/DeviceLogsGetActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/devicelog/nocloud/LogsGetViewModel;", "Lcom/oplus/aiunit/vision/p3c;", "<init>", "()V", "", "Ba", "()I", "b4", "()Ljava/lang/Integer;", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/devicelog/nocloud/DeviceLogsFragment;", "Fa", "()Lcom/heytap/health/devicelog/nocloud/DeviceLogsFragment;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceLogsGetUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceLogsGetUI.kt\ncom/heytap/health/devicelog/nocloud/DeviceLogsGetActivity\n+ 2 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n+ 3 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt$goTo$1\n+ 4 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,66:1\n775#2,2:67\n777#2:70\n775#3:69\n200#4:71\n*S KotlinDebug\n*F\n+ 1 DeviceLogsGetUI.kt\ncom/heytap/health/devicelog/nocloud/DeviceLogsGetActivity\n*L\n25#1:67,2\n25#1:70\n25#1:69\n36#1:71\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceLogsGetActivity extends BasicStateActivity<LogsGetViewModel> implements p3c {
    public static final int l = BasicStateActivity.k;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit Ea(DeviceLogsGetActivity deviceLogsGetActivity, com.heytap.health.devicelog.feedback.a aVar) {
        Exception error;
        boolean z = aVar instanceof a.Error;
        if (z || (aVar instanceof a.LogkitOk)) {
            deviceLogsGetActivity.closeDialogLoading();
            DeviceFeedBackResultActivity.Companion aVar2 = DeviceFeedBackResultActivity.INSTANCE;
            FeedbackOption value = deviceLogsGetActivity.ua().f0().getValue();
            Intrinsics.checkNotNull(value);
            FeedbackOption feedbackOption = value;
            String message = null;
            if (!z) {
                aVar = null;
            }
            a.Error error2 = (a.Error) aVar;
            if (error2 != null && (error = error2.getError()) != null) {
                message = error.getMessage();
            }
            aVar2.a(deviceLogsGetActivity, feedbackOption, message);
            deviceLogsGetActivity.finish();
        } else if ((aVar instanceof a.C0344a) || (aVar instanceof a.b) || (aVar instanceof a.d)) {
            deviceLogsGetActivity.closeDialogLoading();
            DeviceLogSyncActivity.Companion aVar3 = DeviceLogSyncActivity.INSTANCE;
            FeedbackOption value2 = deviceLogsGetActivity.ua().f0().getValue();
            Intrinsics.checkNotNull(value2);
            aVar3.a(deviceLogsGetActivity, value2);
            deviceLogsGetActivity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return R$string.device_settings_title_get_logs;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Fa, reason: merged with bridge method [inline-methods] */
    public DeviceLogsFragment Aa() {
        return new DeviceLogsFragment();
    }

    @Override // com.oplus.aiunit.vision.p3c
    @NotNull
    public Integer b4() {
        return Integer.valueOf(R$menu.setting_device_feedback_menu);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ua().e0().d().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.gz5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogsGetActivity.Ea(this.i, (com.heytap.health.devicelog.feedback.a) obj);
            }
        }));
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != R$id.menu_history) {
            return super.onOptionsItemSelected(item);
        }
        Intent intent = new Intent(this, (Class<?>) HistoryActivity.class);
        Unit unit = Unit.INSTANCE;
        startActivity(intent);
        return true;
    }
}
