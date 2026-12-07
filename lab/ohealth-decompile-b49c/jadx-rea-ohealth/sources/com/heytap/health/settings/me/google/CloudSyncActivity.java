package com.heytap.health.settings.me.google;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.common.base.Optional;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.google.CloudSyncActivity;
import com.heytap.sporthealth.blib.weiget.COUISwitchExKt;
import com.oplus.aiunit.vision.f2b;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/settings/me/google/CloudSyncActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "sa", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "j", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "cloudSyncSwitch", "", "k", "Z", "isCloudSync", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CloudSyncActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CloudSyncActivity";

    /* renamed from: j, reason: from kotlin metadata */
    public COUISwitch cloudSyncSwitch;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isCloudSync;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/me/google/CloudSyncActivity$a", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements COUISwitch.d {
        public a() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            CloudSyncActivity.this.sa();
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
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

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.settings_google_cloud_sync));
        initToolbar(this.mToolbar, true);
        View viewFindViewById = findViewById(R$id.cloud_sync_checked_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUISwitch cOUISwitch = (COUISwitch) viewFindViewById;
        this.cloudSyncSwitch = cOUISwitch;
        COUISwitch cOUISwitch2 = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudSyncSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setLoadingStyle(true);
        ((DevicePageLayout) findViewById(R$id.dpl_layout)).setCurrentPageType(DevicePageType.NORMAL);
        CompanionSdk.INSTANCE.getApiProvider().getCloudSyncApi().isEnabled().toLiveData().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.gb3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CloudSyncActivity.ra(this.i, (Optional) obj);
            }
        }));
        COUISwitch cOUISwitch3 = this.cloudSyncSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudSyncSwitch");
        } else {
            cOUISwitch2 = cOUISwitch3;
        }
        cOUISwitch2.setOnLoadingStateChangedListener(new a());
    }

    public static final Unit ra(CloudSyncActivity cloudSyncActivity, Optional optional) {
        f2b.o(cloudSyncActivity.TAG, " getCloudSyncApi = " + optional.get());
        Object obj = optional.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        cloudSyncActivity.isCloudSync = ((Boolean) obj).booleanValue();
        COUISwitch cOUISwitch = cloudSyncActivity.cloudSyncSwitch;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudSyncSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setChecked(cloudSyncActivity.isCloudSync);
        return Unit.INSTANCE;
    }

    public static final Unit ta(CloudSyncActivity cloudSyncActivity, boolean z, Boolean bool) {
        f2b.o(cloudSyncActivity.TAG, "Change cloud sync enable, isSuccess: " + bool);
        if (bool.booleanValue()) {
            cloudSyncActivity.isCloudSync = z;
        }
        COUISwitch cOUISwitch = cloudSyncActivity.cloudSyncSwitch;
        COUISwitch cOUISwitch2 = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudSyncSwitch");
            cOUISwitch = null;
        }
        COUISwitchExKt.a(cOUISwitch);
        COUISwitch cOUISwitch3 = cloudSyncActivity.cloudSyncSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudSyncSwitch");
        } else {
            cOUISwitch2 = cOUISwitch3;
        }
        cOUISwitch2.setChecked(cloudSyncActivity.isCloudSync);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_google_cloud_sync);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        initView();
    }

    public final void sa() {
        final boolean z = !this.isCloudSync;
        CompanionSdk.INSTANCE.getApiProvider().getCloudSyncApi().setCloudSyncEnabled(z).toLiveData().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.hb3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CloudSyncActivity.ta(this.i, z, (Boolean) obj);
            }
        }));
    }
}
