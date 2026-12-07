package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/DeviceDisconnectFragment;", "Landroidx/fragment/app/Fragment;", "", DBHealthReviewPlan.TITLE, "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "devicePageType", "<init>", "(ILcom/heytap/health/base/view/exceptionview/DevicePageType;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "getTitle", "()I", "j", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceDisconnectFragment extends Fragment {

    /* renamed from: i, reason: from kotlin metadata */
    public final int title;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final DevicePageType devicePageType;

    public /* synthetic */ DeviceDisconnectFragment(int i, DevicePageType devicePageType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? DevicePageType.DEVICE_CONNECT_ERROR : devicePageType);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.lib_base_toolbar);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        appCompatActivity.setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        cOUIToolbar.setTitle(this.title);
        ((DevicePageLayout) view.findViewById(R$id.dpl_layout)).setCurrentPageType(this.devicePageType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDisconnectFragment(int i, @NotNull DevicePageType devicePageType) {
        super(R$layout.lib_ui_device_disconnected);
        Intrinsics.checkNotNullParameter(devicePageType, "devicePageType");
        this.title = i;
        this.devicePageType = devicePageType;
    }
}
