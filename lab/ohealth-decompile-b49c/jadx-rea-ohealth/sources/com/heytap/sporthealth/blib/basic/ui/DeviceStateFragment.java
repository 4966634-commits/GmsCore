package com.heytap.sporthealth.blib.basic.ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.p3c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/heytap/sporthealth/blib/basic/ui/DeviceStateFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceStateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceStateFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/DeviceStateFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,75:1\n157#2,8:76\n*S KotlinDebug\n*F\n+ 1 DeviceStateFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/DeviceStateFragment\n*L\n44#1:76,8\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceStateFragment extends Fragment implements BaseViewSizeControl {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sporthealth/blib/basic/ui/DeviceStateFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "devicePageType", "Lcom/heytap/sporthealth/blib/basic/ui/DeviceStateFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/health/base/view/exceptionview/DevicePageType;)Lcom/heytap/sporthealth/blib/basic/ui/DeviceStateFragment;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sporthealth.blib.basic.ui.DeviceStateFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceStateFragment a(int title, @NotNull DevicePageType devicePageType) {
            Intrinsics.checkNotNullParameter(devicePageType, "devicePageType");
            DeviceStateFragment deviceStateFragment = new DeviceStateFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(DBHealthReviewPlan.TITLE, title);
            bundle.putString("tips", devicePageType.getMsg());
            bundle.putInt("img", devicePageType.getImgRes());
            bundle.putInt("devicePageType", devicePageType.getValue());
            deviceStateFragment.setArguments(bundle);
            return deviceStateFragment;
        }

        public Companion() {
        }
    }

    public DeviceStateFragment() {
        super(R$layout.lib_ui_device_disconnected);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        Integer numB4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        int i = requireArguments().getInt(DBHealthReviewPlan.TITLE);
        DevicePageType devicePageType = DevicePageType.values()[requireArguments().getInt("devicePageType")];
        DevicePageLayout devicePageLayout = (DevicePageLayout) view.findViewById(R$id.dpl_layout);
        handleContentView(devicePageLayout);
        view.setPadding(view.getPaddingLeft(), oth.g(), view.getPaddingRight(), view.getPaddingBottom());
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.lib_base_toolbar);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        final AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        appCompatActivity.setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        if (devicePageType != DevicePageType.LOADING && (appCompatActivity instanceof p3c) && (numB4 = ((p3c) appCompatActivity).b4()) != null) {
            cOUIToolbar.inflateMenu(numB4.intValue());
            cOUIToolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.g46
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return appCompatActivity.onOptionsItemSelected(menuItem);
                }
            });
            cOUIToolbar.refresh();
        }
        if (i != 0) {
            cOUIToolbar.setTitle(i);
        } else {
            cOUIToolbar.setTitle("");
        }
        KeyEventDispatcher.Component componentRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.base.view.exceptionview.OnRetryListener");
        devicePageLayout.setOnRetryListener((hgd) componentRequireActivity);
        devicePageLayout.setCurrentPageType(devicePageType);
        String string = requireArguments().getString("tips", "");
        if (!TextUtils.isEmpty(string)) {
            devicePageLayout.setExceptionTips(string);
        }
        int i2 = requireArguments().getInt("img", 0);
        if (i2 != 0) {
            devicePageLayout.setExceptionImage(i2);
            devicePageLayout.setExceptionTitle(string);
            devicePageLayout.setExceptionTips("");
        }
    }
}
