package com.heytap.health.settings.watch.aboutwatch.opensource;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.aboutwatch.opensource.WatchAppOpenSourceActivity;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd9;
import com.support.dialog.R$style;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/settings/watch/aboutwatch/opensource/WatchAppOpenSourceActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Y", "pa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "appPackage", "k", "appLicenseUri", "Landroid/widget/TextView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/TextView;", "licensesView", "Landroidx/appcompat/app/AlertDialog;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/appcompat/app/AlertDialog;", "mLoadingDialog", "Lcom/heytap/health/settings/watch/aboutwatch/opensource/WatchAppOpenSourceViewModel;", "n", "Lcom/heytap/health/settings/watch/aboutwatch/opensource/WatchAppOpenSourceViewModel;", "viewModel", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WatchAppOpenSourceActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OpenSourceFile";

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String appPackage;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String appLicenseUri;

    /* renamed from: l, reason: from kotlin metadata */
    public TextView licensesView;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mLoadingDialog;

    /* renamed from: n, reason: from kotlin metadata */
    public WatchAppOpenSourceViewModel viewModel;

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

    private final void Y() {
        if (this.mLoadingDialog == null) {
            this.mLoadingDialog = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).create();
        }
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            alertDialog.setTitle(R$string.settings_about_watch_loading);
        }
        AlertDialog alertDialog2 = this.mLoadingDialog;
        if (alertDialog2 != null) {
            alertDialog2.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog3 = this.mLoadingDialog;
        if (alertDialog3 != null) {
            alertDialog3.setCancelable(false);
        }
        ed0.INSTANCE.c(this.mLoadingDialog);
    }

    private final void pa() {
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public static final Unit qa(WatchAppOpenSourceActivity watchAppOpenSourceActivity, String str) {
        watchAppOpenSourceActivity.pa();
        if (str != null) {
            TextView textView = watchAppOpenSourceActivity.licensesView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("licensesView");
                textView = null;
            }
            textView.setText(str);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        View viewFindViewById = findViewById(R$id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.licensesView = (TextView) viewFindViewById;
        this.mToolbar.setTitle(getResources().getString(R$string.settings_open_source_licenses_watch));
        initToolbar(this.mToolbar, true);
        if (this.appLicenseUri == null || this.appPackage == null) {
            pa();
            return;
        }
        WatchAppOpenSourceViewModel watchAppOpenSourceViewModel = this.viewModel;
        WatchAppOpenSourceViewModel watchAppOpenSourceViewModel2 = null;
        if (watchAppOpenSourceViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            watchAppOpenSourceViewModel = null;
        }
        String str = this.appLicenseUri;
        Intrinsics.checkNotNull(str);
        String str2 = this.appPackage;
        Intrinsics.checkNotNull(str2);
        watchAppOpenSourceViewModel.t(str, str2);
        WatchAppOpenSourceViewModel watchAppOpenSourceViewModel3 = this.viewModel;
        if (watchAppOpenSourceViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            watchAppOpenSourceViewModel2 = watchAppOpenSourceViewModel3;
        }
        watchAppOpenSourceViewModel2.s().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.tso
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchAppOpenSourceActivity.qa(this.i, (String) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_watch_app_open_source);
        this.appPackage = getIntent().getStringExtra("openSourceLicenseName");
        String stringExtra = getIntent().getStringExtra("openSourceLicenseUri");
        this.appLicenseUri = stringExtra;
        f2b.o(this.TAG, "appPackage:" + this.appPackage + " appLicenseUri:" + fd9.a(stringExtra));
        this.viewModel = (WatchAppOpenSourceViewModel) new ViewModelProvider(this).get(WatchAppOpenSourceViewModel.class);
        Y();
        initView();
    }
}
