package com.heytap.health.watchpair.parentalcontrol;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel;
import com.heytap.health.watchpair.parentalcontrol.fragment.OobeParentalControlFragment;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.r17;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/OobeParentalControlActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "<init>", "()V", "", "vb", "Landroid/os/Bundle;", "savedInstanceState", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "Wa", CmcdData.STREAM_TYPE_LIVE, "Cb", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "type", "Bb", "(Lcom/heytap/health/base/view/exceptionview/DevicePageType;)V", "Lkotlin/Function0;", "retryClick", "Db", "(Lkotlin/jvm/functions/Function0;)V", "", "z", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "wb", "()Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "Ab", "(Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;)V", "viewmodel", "B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class OobeParentalControlActivity extends BaseOobeCompatActivity {

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: A, reason: from kotlin metadata */
    public ParentalControlViewModel viewmodel;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OobeParentalControlActivity";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/OobeParentalControlActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)V", "", "FRAGMENT_TAG", "Ljava/lang/String;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) OobeParentalControlActivity.class));
        }

        public Companion() {
        }
    }

    public static final boolean Eb(Function0 function0, DevicePageLayout devicePageLayout) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vb() {
        l();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(wb()), Dispatchers.getIO(), null, new OobeParentalControlActivity$getParentalControlsStatus$1(this, null), 2, null);
    }

    public static final Fragment xb(OobeParentalControlActivity oobeParentalControlActivity) {
        OobeParentalControlFragment oobeParentalControlFragment = new OobeParentalControlFragment();
        Bundle bundle = new Bundle();
        bundle.putString("settingsDeviceMac", oobeParentalControlActivity.k);
        bundle.putString("settingsDeviceMacType", oobeParentalControlActivity.l);
        oobeParentalControlFragment.setArguments(bundle);
        return oobeParentalControlFragment;
    }

    public static final Unit yb(OobeParentalControlActivity oobeParentalControlActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        oobeParentalControlActivity.Ma().setListAboveProgressLayoutParams(it);
        return Unit.INSTANCE;
    }

    public static final DevicePageType zb(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public final void Ab(@NotNull ParentalControlViewModel parentalControlViewModel) {
        Intrinsics.checkNotNullParameter(parentalControlViewModel, "<set-?>");
        this.viewmodel = parentalControlViewModel;
    }

    public final void Bb(@NotNull DevicePageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        za(true);
        Ka().setCurrentPageType(type);
    }

    public final void Cb() {
        za(true);
        Ka().setCurrentPageType(DevicePageType.NORMAL);
    }

    public final void Db(@NotNull final Function0<Unit> retryClick) {
        Intrinsics.checkNotNullParameter(retryClick, "retryClick");
        za(true);
        Ka().setCustomExceptionBean(new r17(R$drawable.lib_base_device_disconnet, R$string.lib_base_communication_fail_timeout, R$string.lib_base_communication_fail_timeout_retry, true));
        Ka().setCurrentPageType(DevicePageType.CUSTOM);
        Ka().setOnRetryListener(new hgd() { // from class: com.oplus.aiunit.vision.bkd
            @Override // com.oplus.aiunit.vision.hgd
            public final boolean e3(DevicePageLayout devicePageLayout) {
                return OobeParentalControlActivity.Eb(retryClick, devicePageLayout);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return new e68(new Function0() { // from class: com.oplus.aiunit.vision.yjd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OobeParentalControlActivity.xb(this.i);
            }
        }, "oobe_parental_control", new Function1() { // from class: com.oplus.aiunit.vision.zjd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeParentalControlActivity.yb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            finish();
            return;
        }
        ta(userDeviceInfoH.getMac(), userDeviceInfoH.getModel());
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        String mDeviceModel = this.l;
        Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
        Ab((ParentalControlViewModel) new ViewModelProvider(this, new ParentalControlViewModel.ParentalControlViewModelFactory(mDeviceMac, mDeviceModel)).get(ParentalControlViewModel.class));
        za(true);
        Na().setText(com.heytap.health.watchpair.R$string.oobe_parental_control_title);
        COUIButton cOUIButton = this.btn;
        if (cOUIButton != null) {
            cOUIButton.setText(com.heytap.health.watchpair.R$string.oobe_next);
        }
        if (userDeviceInfoH.isConnectBLE()) {
            Bb((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.akd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OobeParentalControlActivity.zb((uv5) obj);
                }
            }));
        } else if (userDeviceInfoH.isDisconnectedByOppo()) {
            Bb(DevicePageType.DEVICE_CONNECT_ERROR);
        } else {
            vb();
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
        l();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(wb()), Dispatchers.getIO(), null, new OobeParentalControlActivity$onFirstButtonClick$1(this, null), 2, null);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void l() {
        Ka().setCurrentPageType(DevicePageType.LOADING);
    }

    @NotNull
    public final ParentalControlViewModel wb() {
        ParentalControlViewModel parentalControlViewModel = this.viewmodel;
        if (parentalControlViewModel != null) {
            return parentalControlViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewmodel");
        return null;
    }
}
