package com.heytap.health.settings.me.google.transfer;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.phoneswitching.EnablePhoneSwitchingError;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingStatus;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.google.account.WearosGoogleAccountActivity;
import com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.view.MaterialLoading;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.ln4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.yx1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003JK\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0014¢\u0006\u0004\b#\u0010\u0003R\u0014\u0010&\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/heytap/health/settings/me/google/transfer/WearosTransferGuideActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Ha", "Ua", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La", "Ga", "Pa", "Sa", "Oa", "", "topImgRes", "", DBHealthReviewPlan.TITLE, "tips", "firstBtnTip", "secondBtnTip", "Landroid/view/View$OnClickListener;", "firstBtnClick", "secondBtnClick", "Ma", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/watchpair/view/PairFailView;", "j", "Lcom/heytap/health/watchpair/view/PairFailView;", "failView", "Landroidx/constraintlayout/widget/Group;", "k", "Landroidx/constraintlayout/widget/Group;", "group", "Lcom/heytap/health/watchpair/view/OobeLayoutView;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchpair/view/OobeLayoutView;", "loadingView", "Lcom/heytap/health/watchpair/view/MaterialLoading;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchpair/view/MaterialLoading;", "progress", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "n", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "dpLayout", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "o", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "currWatch", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", TtmlNode.TAG_P, "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "currActiveDevice", "Landroid/widget/Button;", "q", "Landroid/widget/Button;", "btn", "r", "Z", "canBack", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WearosTransferGuideActivity extends BaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    public PairFailView failView;

    /* renamed from: k, reason: from kotlin metadata */
    public Group group;

    /* renamed from: l, reason: from kotlin metadata */
    public OobeLayoutView loadingView;

    /* renamed from: m, reason: from kotlin metadata */
    public MaterialLoading progress;

    /* renamed from: n, reason: from kotlin metadata */
    public DevicePageLayout dpLayout;

    /* renamed from: o, reason: from kotlin metadata */
    public Watch currWatch;

    /* renamed from: p, reason: from kotlin metadata */
    public UserDeviceInfo currActiveDevice;

    /* renamed from: q, reason: from kotlin metadata */
    public Button btn;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosTransferGuideActivity";

    /* renamed from: r, reason: from kotlin metadata */
    public boolean canBack = true;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/settings/me/google/transfer/WearosTransferGuideActivity$a", "Lcom/oplus/aiunit/vision/vr5;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements vr5 {
        public final /* synthetic */ UserDeviceInfo i;
        public final /* synthetic */ WearosTransferGuideActivity j;
        public final /* synthetic */ View k;

        public a(UserDeviceInfo userDeviceInfo, WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
            this.i = userDeviceInfo;
            this.j = wearosTransferGuideActivity;
            this.k = view;
        }

        public static final void b(UserDeviceInfo userDeviceInfo, UserDeviceInfo userDeviceInfo2, int i, WearosTransferGuideActivity wearosTransferGuideActivity, a aVar, View view) {
            if (UserDeviceInfo.isSameDevice(userDeviceInfo, userDeviceInfo2)) {
                if (UserDeviceInfo.isDisconnectedByWearos(i) || UserDeviceInfo.isConnectedByWearosCloud(i)) {
                    boolean zO = yx1.a.o();
                    String str = wearosTransferGuideActivity.TAG;
                    Watch watch = wearosTransferGuideActivity.currWatch;
                    DevicePageLayout devicePageLayout = null;
                    if (watch == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currWatch");
                        watch = null;
                    }
                    gp4.d(str, "notifyConnectionState DisconnectedByWearos " + watch.getPhoneSwitchingModel().getPhoneSwitchingStatus().getCurrentValue() + ",blueToothEnable:" + zO);
                    if (zO) {
                        return;
                    }
                    lo4.managerApi.B(aVar);
                    PhoneSwitchingStatus phoneSwitchingStatus = PhoneSwitchingStatus.COMPLETED;
                    Watch watch2 = wearosTransferGuideActivity.currWatch;
                    if (watch2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currWatch");
                        watch2 = null;
                    }
                    if (phoneSwitchingStatus == watch2.getPhoneSwitchingModel().getPhoneSwitchingStatus().getCurrentValue()) {
                        return;
                    }
                    view.setVisibility(8);
                    ((BaseActivity) wearosTransferGuideActivity).mToolbar.setVisibility(0);
                    ((BaseActivity) wearosTransferGuideActivity).mToolbar.setTitle(wearosTransferGuideActivity.getString(R$string.settings_transfer_title));
                    wearosTransferGuideActivity.canBack = true;
                    DevicePageLayout devicePageLayout2 = wearosTransferGuideActivity.dpLayout;
                    if (devicePageLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
                    } else {
                        devicePageLayout = devicePageLayout2;
                    }
                    devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vr5
        public void M6(final UserDeviceInfo info, final int state) {
            Intrinsics.checkNotNullParameter(info, "info");
            final UserDeviceInfo userDeviceInfo = this.i;
            final WearosTransferGuideActivity wearosTransferGuideActivity = this.j;
            final View view = this.k;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wbp
                @Override // java.lang.Runnable
                public final void run() {
                    WearosTransferGuideActivity.a.b(info, userDeviceInfo, state, wearosTransferGuideActivity, this, view);
                }
            });
        }
    }

    private final void Ga() {
        Watch watch = this.currWatch;
        if (watch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currWatch");
            watch = null;
        }
        PhoneSwitchingStatus currentValue = watch.getPhoneSwitchingModel().getPhoneSwitchingStatus().getCurrentValue();
        if (currentValue != null && PhoneSwitchingStatus.STARTED == currentValue) {
            gp4.d(this.TAG, "initData phoneSwitchingStatus is start");
            Sa();
            La();
        } else {
            gp4.d(this.TAG, "initData phoneSwitchingStatus:" + currentValue);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WearosTransferGuideActivity$initData$1(this, null), 3, null);
        }
    }

    private final void Ha() {
        Button button = this.btn;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qbp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosTransferGuideActivity.Ia(this.i, view);
            }
        });
    }

    public static final void Ia(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wearosTransferGuideActivity), null, null, new WearosTransferGuideActivity$initListener$1$1(wearosTransferGuideActivity, null), 3, null);
    }

    public static final DevicePageType Ja(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final Unit Ka(WearosTransferGuideActivity wearosTransferGuideActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OobeLayoutView oobeLayoutView = wearosTransferGuideActivity.loadingView;
        if (oobeLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView = null;
        }
        oobeLayoutView.setWatchCenterLayoutParams(it);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Na(WearosTransferGuideActivity wearosTransferGuideActivity, int i, String str, String str2, String str3, String str4, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i2, Object obj) {
        wearosTransferGuideActivity.Ma(i, str, str2, str3, str4, onClickListener, (i2 & 64) != 0 ? null : onClickListener2);
    }

    public static final void Qa(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
        wearosTransferGuideActivity.startActivity(new Intent(wearosTransferGuideActivity, (Class<?>) WearosGoogleAccountActivity.class));
        wearosTransferGuideActivity.finish();
    }

    public static final void Ra(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
        wearosTransferGuideActivity.finish();
    }

    public static final void Ta(WearosTransferGuideActivity wearosTransferGuideActivity) {
        MaterialLoading materialLoading = wearosTransferGuideActivity.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.l();
    }

    public static final void Va(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
        wearosTransferGuideActivity.finish();
    }

    public static final void Wa(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
        wearosTransferGuideActivity.finish();
    }

    public static final void Xa(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
        wearosTransferGuideActivity.finish();
    }

    public final void La() {
        Watch watch = this.currWatch;
        if (watch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currWatch");
            watch = null;
        }
        FlowKt.launchIn(FlowKt.onEach(watch.getPhoneSwitchingModel().getPhoneSwitchingStatus().toFlow(), new WearosTransferGuideActivity$registerTransferStatus$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    public final void Ma(int topImgRes, String title, String tips, String firstBtnTip, String secondBtnTip, View.OnClickListener firstBtnClick, View.OnClickListener secondBtnClick) {
        this.canBack = false;
        this.mToolbar.setVisibility(4);
        DevicePageLayout devicePageLayout = this.dpLayout;
        PairFailView pairFailView = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
        Group group = this.group;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            group = null;
        }
        group.setVisibility(8);
        OobeLayoutView oobeLayoutView = this.loadingView;
        if (oobeLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView = null;
        }
        oobeLayoutView.setVisibility(8);
        PairFailView pairFailView2 = this.failView;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView2 = null;
        }
        pairFailView2.setVisibility(0);
        PairFailView pairFailView3 = this.failView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView3 = null;
        }
        pairFailView3.setTopImg(topImgRes);
        PairFailView pairFailView4 = this.failView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView4 = null;
        }
        pairFailView4.p(title, tips);
        PairFailView pairFailView5 = this.failView;
        if (pairFailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView5 = null;
        }
        pairFailView5.o(firstBtnTip, secondBtnTip);
        PairFailView pairFailView6 = this.failView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView6 = null;
        }
        pairFailView6.setFirstOnclicklistener(firstBtnClick);
        if (secondBtnClick != null) {
            PairFailView pairFailView7 = this.failView;
            if (pairFailView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("failView");
            } else {
                pairFailView = pairFailView7;
            }
            pairFailView.setSecondOnclicklistener(secondBtnClick);
        }
    }

    public final void Oa() {
        this.canBack = true;
        this.mToolbar.setVisibility(0);
        DevicePageLayout devicePageLayout = this.dpLayout;
        Group group = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
        PairFailView pairFailView = this.failView;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView = null;
        }
        pairFailView.setVisibility(8);
        OobeLayoutView oobeLayoutView = this.loadingView;
        if (oobeLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView = null;
        }
        oobeLayoutView.setVisibility(8);
        Group group2 = this.group;
        if (group2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
        } else {
            group = group2;
        }
        group.setVisibility(0);
    }

    public final void Pa() {
        int i = R$drawable.oobe_reset_img;
        String string = getString(R$string.settings_transfer_no_acount_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.settings_transfer_no_acount_tips);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(com.heytap.health.watchpair.R$string.oobe_login);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R$string.settings_button_cancel);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Ma(i, string, string2, string3, string4, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sbp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosTransferGuideActivity.Qa(this.i, view);
            }
        }, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tbp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosTransferGuideActivity.Ra(this.i, view);
            }
        });
    }

    public final void Sa() {
        this.canBack = false;
        this.mToolbar.setVisibility(4);
        DevicePageLayout devicePageLayout = this.dpLayout;
        MaterialLoading materialLoading = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
        Group group = this.group;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            group = null;
        }
        group.setVisibility(8);
        PairFailView pairFailView = this.failView;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView = null;
        }
        pairFailView.setVisibility(8);
        OobeLayoutView oobeLayoutView = this.loadingView;
        if (oobeLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView = null;
        }
        oobeLayoutView.setVisibility(0);
        OobeLayoutView oobeLayoutView2 = this.loadingView;
        if (oobeLayoutView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView2 = null;
        }
        oobeLayoutView2.getTvTitle().setText(getString(com.heytap.health.watchpair.R$string.oobe_transfer_ing_title));
        OobeLayoutView oobeLayoutView3 = this.loadingView;
        if (oobeLayoutView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView3 = null;
        }
        oobeLayoutView3.e();
        OobeLayoutView oobeLayoutView4 = this.loadingView;
        if (oobeLayoutView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView4 = null;
        }
        oobeLayoutView4.getTvTitleTip().setGravity(GravityCompat.START);
        OobeLayoutView oobeLayoutView5 = this.loadingView;
        if (oobeLayoutView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView5 = null;
        }
        oobeLayoutView5.getTvTitleTip().setText(getString(R$string.settings_transfer_title_tip));
        MaterialLoading materialLoading2 = this.progress;
        if (materialLoading2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
        } else {
            materialLoading = materialLoading2;
        }
        materialLoading.post(new Runnable() { // from class: com.oplus.aiunit.vision.rbp
            @Override // java.lang.Runnable
            public final void run() {
                WearosTransferGuideActivity.Ta(this.i);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Ua(Continuation<? super Unit> continuation) {
        WearosTransferGuideActivity$startTransfer$1 wearosTransferGuideActivity$startTransfer$1;
        if (continuation instanceof WearosTransferGuideActivity$startTransfer$1) {
            wearosTransferGuideActivity$startTransfer$1 = (WearosTransferGuideActivity$startTransfer$1) continuation;
            int i = wearosTransferGuideActivity$startTransfer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                wearosTransferGuideActivity$startTransfer$1.label = i - Integer.MIN_VALUE;
            } else {
                wearosTransferGuideActivity$startTransfer$1 = new WearosTransferGuideActivity$startTransfer$1(this, continuation);
            }
        }
        Object objAwait = wearosTransferGuideActivity$startTransfer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wearosTransferGuideActivity$startTransfer$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            Sa();
            ln4 ln4Var = lo4.businessApi;
            UserDeviceInfo userDeviceInfo = this.currActiveDevice;
            Watch watch = null;
            if (userDeviceInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currActiveDevice");
                userDeviceInfo = null;
            }
            String mac = userDeviceInfo.getMac();
            Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
            ln4Var.o("startTransfer", mac);
            gp4.d(this.TAG, "startTransfer");
            Watch watch2 = this.currWatch;
            if (watch2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currWatch");
            } else {
                watch = watch2;
            }
            SingleValueStream<Result<Unit, EnablePhoneSwitchingError>> singleValueStreamEnable = watch.getPhoneSwitchingModel().enable();
            wearosTransferGuideActivity$startTransfer$1.label = 1;
            objAwait = singleValueStreamEnable.await(wearosTransferGuideActivity$startTransfer$1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        EnablePhoneSwitchingError enablePhoneSwitchingError = (EnablePhoneSwitchingError) Result.m4798errorOrNullimpl(((Result) objAwait).getZza());
        if (enablePhoneSwitchingError != null) {
            gp4.d(this.TAG, "phoneSwitchingModel enable fail " + enablePhoneSwitchingError.name());
            String strName = enablePhoneSwitchingError.name();
            switch (strName.hashCode()) {
                case -1653763102:
                    if (strName.equals("LOW_BATTERY")) {
                        int i3 = R$drawable.oobe_fail_error;
                        String string = getString(R$string.settings_transfer_fail_title);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = getString(R$string.settings_transfer_low_battery);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = getString(com.heytap.health.base.R$string.lib_base_dialog_confirm);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        Na(this, i3, string, string2, string3, "", new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lbp
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                WearosTransferGuideActivity.Va(this.i, view);
                            }
                        }, null, 64, null);
                        break;
                    }
                    break;
                case 433141802:
                    if (strName.equals("UNKNOWN")) {
                        int i4 = R$drawable.oobe_fail_error;
                        String string4 = getString(R$string.settings_transfer_fail_title);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        String string5 = getString(R$string.settings_transfer_fail_unknown);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        String string6 = getString(com.heytap.health.base.R$string.lib_base_dialog_confirm);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        Na(this, i4, string4, string5, string6, "", new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nbp
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                WearosTransferGuideActivity.Xa(this.i, view);
                            }
                        }, null, 64, null);
                        break;
                    }
                    break;
                case 1487498288:
                    if (strName.equals("UNAVAILABLE")) {
                        int i5 = R$drawable.oobe_fail_error;
                        String string7 = getString(R$string.settings_transfer_fail_title);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        String string8 = getString(R$string.settings_transfer_watch_unavailable);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        String string9 = getString(com.heytap.health.base.R$string.lib_base_dialog_confirm);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        Na(this, i5, string7, string8, string9, "", new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mbp
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                WearosTransferGuideActivity.Wa(this.i, view);
                            }
                        }, null, 64, null);
                        break;
                    }
                    break;
                case 1607553093:
                    if (strName.equals("NO_GOOGLE_ACCOUNT")) {
                        Pa();
                        break;
                    }
                    break;
            }
        } else {
            gp4.d(this.TAG, "phoneSwitchingModel enable success");
            La();
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21, types: [com.heytap.health.watchpair.view.OobeLayoutView] */
    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_transfer_guide);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.settings_transfer_title));
        initToolbar(this.mToolbar, true);
        View viewFindViewById = findViewById(R$id.fail_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.failView = (PairFailView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.loadingView = (OobeLayoutView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.btn_btm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.btn = (Button) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.guide_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.group = (Group) viewFindViewById4;
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo userDeviceInfoH = ip4Var.h();
        DevicePageType devicePageType = userDeviceInfoH == null ? DevicePageType.DEVICE_CONNECT_ERROR : userDeviceInfoH.isConnectBLE() ? (DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.obp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosTransferGuideActivity.Ja((uv5) obj);
            }
        }) : !userDeviceInfoH.isConnectedByWearosBT() ? DevicePageType.DEVICE_CONNECT_ERROR : DevicePageType.LOADING;
        View viewFindViewById5 = findViewById(R$id.content_view);
        View viewFindViewById6 = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        DevicePageLayout devicePageLayout = (DevicePageLayout) viewFindViewById6;
        this.dpLayout = devicePageLayout;
        DevicePageLayout devicePageLayout2 = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(devicePageType);
        if (devicePageType != DevicePageType.LOADING) {
            return;
        }
        Watch watchQ = WearOsHelper.a.q(userDeviceInfoH != null ? userDeviceInfoH.getMac() : null);
        if (watchQ == null) {
            DevicePageLayout devicePageLayout3 = this.dpLayout;
            if (devicePageLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
            } else {
                devicePageLayout2 = devicePageLayout3;
            }
            devicePageLayout2.setCurrentPageType(DevicePageType.DEVICE_SYNC_TIMEOUT);
            return;
        }
        ip4Var.q(new a(userDeviceInfoH, this, viewFindViewById5));
        Intrinsics.checkNotNull(userDeviceInfoH);
        this.currActiveDevice = userDeviceInfoH;
        this.currWatch = watchQ;
        OobeLayoutView oobeLayoutView = this.loadingView;
        if (oobeLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            oobeLayoutView = null;
        }
        oobeLayoutView.d(new nsa(com.heytap.health.watchpair.R$layout.layout_oobe_account_loading, new Function1() { // from class: com.oplus.aiunit.vision.pbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosTransferGuideActivity.Ka(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        }));
        ?? r8 = this.loadingView;
        if (r8 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            devicePageLayout2 = r8;
        }
        View viewFindViewById7 = devicePageLayout2.findViewById(R$id.progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.progress = (MaterialLoading) viewFindViewById7;
        Ga();
        Ha();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MaterialLoading materialLoading = this.progress;
        if (materialLoading != null) {
            if (materialLoading == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progress");
                materialLoading = null;
            }
            materialLoading.e();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (keyCode != 4 || this.canBack) {
            return super.onKeyDown(keyCode, event);
        }
        return true;
    }
}
