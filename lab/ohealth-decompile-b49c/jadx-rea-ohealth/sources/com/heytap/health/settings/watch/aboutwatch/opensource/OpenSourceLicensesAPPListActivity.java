package com.heytap.health.settings.watch.aboutwatch.opensource;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceLicensesAPPListActivity;
import com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceLiensesAdapter;
import com.oplus.aiunit.vision.OpenSourceBean;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.lo4;
import com.support.dialog.R$style;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceLicensesAPPListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Y", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "qa", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "j", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "dataListView", "Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceLiensesAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceLiensesAdapter;", "mAdapter", "Landroidx/appcompat/app/AlertDialog;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/appcompat/app/AlertDialog;", "mLoadingDialog", "Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceAppListViewModel;", "n", "Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceAppListViewModel;", "viewModel", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OpenSourceLicensesAPPListActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OpenSourceListActivity";

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Watch watch;

    /* renamed from: k, reason: from kotlin metadata */
    public RecyclerView dataListView;

    /* renamed from: l, reason: from kotlin metadata */
    public OpenSourceLiensesAdapter mAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mLoadingDialog;

    /* renamed from: n, reason: from kotlin metadata */
    public OpenSourceAppListViewModel viewModel;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceLicensesAPPListActivity$a", "Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceLiensesAdapter$a;", "Lcom/oplus/aiunit/vision/bmd;", "key", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/bmd;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements OpenSourceLiensesAdapter.a {
        public a() {
        }

        @Override // com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceLiensesAdapter.a
        public void a(OpenSourceBean key) {
            Intent intent;
            Intrinsics.checkNotNullParameter(key, "key");
            if (key.getUri() != null) {
                intent = new Intent(((BaseActivity) OpenSourceLicensesAPPListActivity.this).mContext, (Class<?>) WatchAppOpenSourceActivity.class);
                Intrinsics.checkNotNull(intent.putExtra("openSourceLicenseUri", key.getUri()));
            } else {
                intent = new Intent(((BaseActivity) OpenSourceLicensesAPPListActivity.this).mContext, (Class<?>) OpenSourceLicensesAppActivity.class);
            }
            intent.putExtra("openSourceLicenseName", key.getLicenseKey().getName());
            OpenSourceLicensesAPPListActivity.this.startActivity(intent);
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

    private final void initView() {
        View viewFindViewById = findViewById(R$id.rc_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.dataListView = (RecyclerView) viewFindViewById;
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_open_source_licenses_watch));
        initToolbar(this.mToolbar, true);
        this.viewModel = (OpenSourceAppListViewModel) new ViewModelProvider(this).get(OpenSourceAppListViewModel.class);
        Y();
        this.watch = WearOsHelper.a.q(lo4.managerApi.getCurrActiveMac());
        RecyclerView recyclerView = this.dataListView;
        OpenSourceLiensesAdapter openSourceLiensesAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataListView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new COUILinearLayoutManager(this, 1, false));
        this.mAdapter = new OpenSourceLiensesAdapter();
        RecyclerView recyclerView2 = this.dataListView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataListView");
            recyclerView2 = null;
        }
        OpenSourceLiensesAdapter openSourceLiensesAdapter2 = this.mAdapter;
        if (openSourceLiensesAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            openSourceLiensesAdapter2 = null;
        }
        recyclerView2.setAdapter(openSourceLiensesAdapter2);
        Watch watch = this.watch;
        if (watch != null) {
            OpenSourceAppListViewModel openSourceAppListViewModel = this.viewModel;
            if (openSourceAppListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                openSourceAppListViewModel = null;
            }
            openSourceAppListViewModel.z(watch);
        } else {
            OpenSourceAppListViewModel openSourceAppListViewModel2 = this.viewModel;
            if (openSourceAppListViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                openSourceAppListViewModel2 = null;
            }
            openSourceAppListViewModel2.w(false);
        }
        OpenSourceAppListViewModel openSourceAppListViewModel3 = this.viewModel;
        if (openSourceAppListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            openSourceAppListViewModel3 = null;
        }
        openSourceAppListViewModel3.y().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.cmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenSourceLicensesAPPListActivity.ra(this.i, (List) obj);
            }
        }));
        OpenSourceLiensesAdapter openSourceLiensesAdapter3 = this.mAdapter;
        if (openSourceLiensesAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            openSourceLiensesAdapter = openSourceLiensesAdapter3;
        }
        openSourceLiensesAdapter.v(new a());
    }

    public static final Unit ra(OpenSourceLicensesAPPListActivity openSourceLicensesAPPListActivity, List list) {
        openSourceLicensesAPPListActivity.qa();
        if (list != null) {
            OpenSourceLiensesAdapter openSourceLiensesAdapter = openSourceLicensesAPPListActivity.mAdapter;
            if (openSourceLiensesAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                openSourceLiensesAdapter = null;
            }
            openSourceLiensesAdapter.u(list);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_open_source_licenses_app_list);
        initView();
    }

    public final void qa() {
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }
}
