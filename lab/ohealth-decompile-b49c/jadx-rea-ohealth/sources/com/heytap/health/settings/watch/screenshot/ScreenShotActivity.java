package com.heytap.health.settings.watch.screenshot;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$color;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.screenshot.ScreenShotActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.vr5;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0004J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lcom/heytap/health/settings/watch/screenshot/ScreenShotActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "initView", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "", "ta", "()Z", "qa", "wa", "va", "ua", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/watch/screenshot/ScreenShotViewModel;", "j", "Lcom/heytap/health/settings/watch/screenshot/ScreenShotViewModel;", "viewModel", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "screenShot", "Landroid/widget/RelativeLayout;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/RelativeLayout;", "dataView", CmcdData.OBJECT_TYPE_MANIFEST, "noDataView", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ScreenShotActivity extends BaseActivity implements vr5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DeviceScreenShot";

    /* renamed from: j, reason: from kotlin metadata */
    public ScreenShotViewModel viewModel;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView screenShot;

    /* renamed from: l, reason: from kotlin metadata */
    public RelativeLayout dataView;

    /* renamed from: m, reason: from kotlin metadata */
    public RelativeLayout noDataView;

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

    public static final void ra(ScreenShotActivity screenShotActivity, View view) {
        if (screenShotActivity.ta()) {
            screenShotActivity.qa();
        } else {
            iin.e(screenShotActivity.getString(R$string.settings_watch_screen_shot_device_disconnected));
        }
    }

    public static final Unit sa(ScreenShotActivity screenShotActivity, Boolean bool) {
        screenShotActivity.ua();
        if (bool.booleanValue()) {
            iin.e(screenShotActivity.getString(R$string.settings_watch_screen_shot_success));
        } else if (screenShotActivity.ta()) {
            iin.e(screenShotActivity.getString(R$string.settings_watch_screen_shot_fail));
        } else {
            iin.e(screenShotActivity.getString(R$string.settings_watch_screen_shot_device_disconnected));
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        f2b.o(this.TAG, "on connect state changed=" + state);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(info.getMac())) {
            return;
        }
        ScreenShotViewModel screenShotViewModel = null;
        if (info.isDisconnected()) {
            ScreenShotViewModel screenShotViewModel2 = this.viewModel;
            if (screenShotViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                screenShotViewModel2 = null;
            }
            screenShotViewModel2.s();
        }
        if (info.isConnect()) {
            ScreenShotViewModel screenShotViewModel3 = this.viewModel;
            if (screenShotViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                screenShotViewModel = screenShotViewModel3;
            }
            screenShotViewModel.r();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void initView() {
        View viewFindViewById = findViewById(R$id.tv_screen_shot);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.screenShot = (TextView) viewFindViewById;
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        View viewFindViewById2 = findViewById(R$id.rll_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.dataView = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.rl_nodata);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.noDataView = (RelativeLayout) viewFindViewById3;
        this.mToolbar.setTitle(R$string.settings_watch_screen_shot_title);
        initToolbar(this.mToolbar, true);
        ScreenShotViewModel screenShotViewModel = null;
        if (ta()) {
            RelativeLayout relativeLayout = this.dataView;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataView");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(0);
            RelativeLayout relativeLayout2 = this.noDataView;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noDataView");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(8);
        } else {
            RelativeLayout relativeLayout3 = this.dataView;
            if (relativeLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataView");
                relativeLayout3 = null;
            }
            relativeLayout3.setVisibility(8);
            RelativeLayout relativeLayout4 = this.noDataView;
            if (relativeLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noDataView");
                relativeLayout4 = null;
            }
            relativeLayout4.setVisibility(0);
        }
        TextView textView = this.screenShot;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jth
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenShotActivity.ra(this.i, view);
            }
        });
        ScreenShotViewModel screenShotViewModel2 = this.viewModel;
        if (screenShotViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            screenShotViewModel2 = null;
        }
        screenShotViewModel2.r();
        ScreenShotViewModel screenShotViewModel3 = this.viewModel;
        if (screenShotViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            screenShotViewModel3 = null;
        }
        if (screenShotViewModel3.p()) {
            va();
        } else {
            ua();
        }
        ScreenShotViewModel screenShotViewModel4 = this.viewModel;
        if (screenShotViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            screenShotViewModel4 = null;
        }
        screenShotViewModel4.u();
        ScreenShotViewModel screenShotViewModel5 = this.viewModel;
        if (screenShotViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            screenShotViewModel5 = null;
        }
        screenShotViewModel5.o().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.kth
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenShotActivity.sa(this.i, (Boolean) obj);
            }
        }));
        ScreenShotViewModel screenShotViewModel6 = this.viewModel;
        if (screenShotViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            screenShotViewModel = screenShotViewModel6;
        }
        View viewFindViewById4 = findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        screenShotViewModel.v((FrameLayout) viewFindViewById4);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_screen_shot);
        this.viewModel = (ScreenShotViewModel) new ViewModelProvider(this).get(ScreenShotViewModel.class);
        f2b.o(this.TAG, "ScreenShotActivity on create");
        lo4.managerApi.q(this);
        initView();
    }

    public final void qa() {
        va();
        wa();
    }

    public final boolean ta() {
        return lo4.managerApi.isCurrentConnected();
    }

    public final void ua() {
        TextView textView = this.screenShot;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
            textView = null;
        }
        textView.setText(getText(R$string.settings_watch_screen_shot));
        TextView textView3 = this.screenShot;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
            textView3 = null;
        }
        textView3.setTextColor(getColor(R$color.settings_color_ffffffff));
        TextView textView4 = this.screenShot;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
        } else {
            textView2 = textView4;
        }
        textView2.setBackground(getDrawable(R$drawable.settings_screen_shot_click_bg1));
    }

    public final void va() {
        TextView textView = this.screenShot;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
            textView = null;
        }
        textView.setText(getText(R$string.settings_watch_screen_shoting));
        TextView textView3 = this.screenShot;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
            textView3 = null;
        }
        textView3.setTextColor(getColor(R$color.settings_screen_shot_text));
        TextView textView4 = this.screenShot;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenShot");
        } else {
            textView2 = textView4;
        }
        textView2.setBackground(getDrawable(R$drawable.settings_screen_shot_click_bg2));
    }

    public final void wa() {
        if (!ta()) {
            iin.e(getString(R$string.settings_watch_screen_shot_device_disconnected));
            return;
        }
        ScreenShotViewModel screenShotViewModel = this.viewModel;
        if (screenShotViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            screenShotViewModel = null;
        }
        screenShotViewModel.t();
    }
}
