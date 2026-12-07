package com.heytap.health.devicelog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceFeedBackResultActivity;
import com.heytap.health.devicelog.DeviceLogSyncActivity;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import com.oplus.aiunit.vision.kki;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/devicelog/DeviceLogSyncActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/devicelog/LogSyncViewModel;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/health/devicelog/DeviceLogSyncFragment;", "Fa", "()Lcom/heytap/health/devicelog/DeviceLogSyncFragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceLogSyncActivity extends BasicStateActivity<LogSyncViewModel> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = BasicStateActivity.k;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/devicelog/DeviceLogSyncActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "option", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/devicelog/feedback/FeedbackOption;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceLogSyncFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceLogSyncFragment.kt\ncom/heytap/health/devicelog/DeviceLogSyncActivity$Companion\n+ 2 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n*L\n1#1,105:1\n776#2,2:106\n*S KotlinDebug\n*F\n+ 1 DeviceLogSyncFragment.kt\ncom/heytap/health/devicelog/DeviceLogSyncActivity$Companion\n*L\n23#1:106,2\n*E\n"})
    /* renamed from: com.heytap.health.devicelog.DeviceLogSyncActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @NotNull FeedbackOption option) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(option, "option");
            Intent intent = new Intent(context, (Class<?>) DeviceLogSyncActivity.class);
            intent.putExtra("option", option);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    public static final Unit Ea(DeviceLogSyncActivity deviceLogSyncActivity, a aVar) {
        if (aVar instanceof a.Error) {
            DeviceFeedBackResultActivity.Companion companion = DeviceFeedBackResultActivity.INSTANCE;
            a.Error error = (a.Error) aVar;
            FeedbackOption fbOption = error.getFbOption();
            String message = error.getError().getMessage();
            if (message == null) {
                message = error.getError().toString();
            }
            companion.a(deviceLogSyncActivity, fbOption, message);
            deviceLogSyncActivity.finish();
        } else if (aVar instanceof a.LogkitOk) {
            DeviceFeedBackResultActivity.Companion.b(DeviceFeedBackResultActivity.INSTANCE, deviceLogSyncActivity, ((a.LogkitOk) aVar).getFbOption(), null, 4, null);
            deviceLogSyncActivity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return 0;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Fa, reason: merged with bridge method [inline-methods] */
    public DeviceLogSyncFragment Aa() {
        return new DeviceLogSyncFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        kki.m(this, R$string.device_settings_log_uploading, Integer.valueOf(R$string.device_settings_log_uploading_desc), null, 4, null);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ua().f0().d().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.py5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceLogSyncActivity.Ea(this.i, (com.heytap.health.devicelog.feedback.a) obj);
            }
        }));
    }
}
