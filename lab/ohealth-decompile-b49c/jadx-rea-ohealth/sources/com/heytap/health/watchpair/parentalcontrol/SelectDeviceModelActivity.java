package com.heytap.health.watchpair.parentalcontrol;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel;
import com.heytap.health.watchpair.parentalcontrol.SelectDeviceModelActivity;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.oplus.aiunit.vision.mb1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/SelectDeviceModelActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "<init>", "()V", "", "ob", "()Z", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Wa", "ub", "tb", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "z", "Lkotlin/Lazy;", "rb", "()Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "viewmodel", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SelectDeviceModelActivity extends BaseOobeCompatActivity {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewmodel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pzh
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectDeviceModelActivity.vb(this.i);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment sb() {
        return new FamilyModeUiFragment();
    }

    public static final ParentalControlViewModel vb(SelectDeviceModelActivity selectDeviceModelActivity) {
        String mDeviceMac = selectDeviceModelActivity.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        String mDeviceModel = selectDeviceModelActivity.l;
        Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
        return (ParentalControlViewModel) ViewModelProviders.of(selectDeviceModelActivity, new ParentalControlViewModel.ParentalControlViewModelFactory(mDeviceMac, mDeviceModel)).get(ParentalControlViewModel.class);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.qzh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SelectDeviceModelActivity.sb();
            }
        }, "family_mode_content");
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        Na().setText(R$string.setting_parental_controls);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void l() {
        Ma().getDevicePageLayout().setCurrentPageType(DevicePageType.LOADING);
        za(false);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @NotNull
    public final ParentalControlViewModel rb() {
        return (ParentalControlViewModel) this.viewmodel.getValue();
    }

    public final void tb() {
        startActivity(new Intent(this, (Class<?>) ParentalControlGuideActivity.class));
    }

    public final void ub() {
        l();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new SelectDeviceModelActivity$onStandardModeClick$1(this, null), 2, null);
    }
}
