package com.heytap.health.watchpair.setting.wearos.sync;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.sync.WearosSyncActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.i3m;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.nsa;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u0005R\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/sync/WearosSyncActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/sync/WearosSyncViewModel;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "", "ya", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Ta", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Eb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "Wa", "status", "Qb", "(Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;)V", "ra", "onDestroy", "Rb", "", "C", "Ljava/lang/String;", "TAG", "D", "Lcom/heytap/health/watchpair/view/WatchView;", "mWatchView", ExifInterface.LONGITUDE_EAST, "I", "mCurrStatue", "Lcom/oplus/aiunit/vision/i3m;", UserInfo.SEX_FEMALE, "Lcom/oplus/aiunit/vision/i3m;", "syncDtaHelper", "Landroid/os/Handler;", "G", "Landroid/os/Handler;", "handler", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosSyncActivity extends BaseWearosOobeActivity<WearosSyncViewModel, ExitSetupStep.Status> {

    /* renamed from: D, reason: from kotlin metadata */
    public WatchView mWatchView;

    /* renamed from: E, reason: from kotlin metadata */
    public int mCurrStatue;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public i3m syncDtaHelper;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosSyncActivity";

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"com/heytap/health/watchpair/setting/wearos/sync/WearosSyncActivity$a", "Lcom/oplus/aiunit/vision/i3m$d;", "", "syncAction", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "b", "()V", "c", IDeviceEvent.FLAG_MAC, "disconnect", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements i3m.d {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void a(String syncAction) {
            Intrinsics.checkNotNullParameter(syncAction, "syncAction");
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void b() {
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void c() {
            gp4.d(WearosSyncActivity.this.TAG, "SyncDtaHelper finishOOBE");
            if (WearosSyncActivity.this.zb().K()) {
                WearosSyncActivity.this.ra();
            }
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void disconnect(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
        }
    }

    public static final void Ob(WearosSyncActivity wearosSyncActivity) {
        gp4.d(wearosSyncActivity.TAG, "exe delay handler finishOOBE");
        wearosSyncActivity.zb().N();
        super.ra();
    }

    public static final Unit Pb(WearosSyncActivity wearosSyncActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosSyncActivity.Ma().setWatchCenterLayoutParams(it);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Eb(@NotNull WatchView watchView) {
        Intrinsics.checkNotNullParameter(watchView, "watchView");
        this.mWatchView = watchView;
        gjd.c(this.l).R1(watchView);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Qb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull ExitSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged:" + status + " ");
        if (Intrinsics.areEqual(status, ExitSetupStep.Status.InProgress.INSTANCE) || Intrinsics.areEqual(status, ExitSetupStep.Status.NotStarted.INSTANCE) || !Intrinsics.areEqual(status, ExitSetupStep.Status.Success.INSTANCE)) {
            return;
        }
        OobeHelper.a.g();
        this.mCurrStatue = 60;
        g5d.k(this, this.k, 60);
        i3m i3mVar = this.syncDtaHelper;
        if (i3mVar != null) {
            i3mVar.g();
        }
        lo4.businessApi.setOobeStatue(this.k, true);
        ra();
        Rb();
    }

    public final void Rb() {
        gp4.d(this.TAG, "release");
        LiveData<ExitSetupStep.Status> liveDataA = zb().A();
        if (liveDataA != null) {
            liveDataA.removeObserver(this);
        }
        i3m i3mVar = this.syncDtaHelper;
        if (i3mVar != null) {
            i3mVar.e();
        }
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return new nsa(R$layout.layou_oobe_pair, new Function1() { // from class: com.oplus.aiunit.vision.bbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosSyncActivity.Pb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        COUIButton cOUIButton = this.btn;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(8);
            cOUIButton.setText(R$string.oobe_setting_finish);
        }
        Na().setText(R$string.oobe_wearos_sync_title);
        Oa().setText(R$string.oobe_wearos_connect_title_tip);
        COUIButton cOUIButton2 = this.btn;
        if (cOUIButton2 != null) {
            cOUIButton2.setVisibility(8);
        }
        i3m i3mVar = new i3m(this, this.k, this.l, new LinkedList());
        i3mVar.i(new a());
        this.syncDtaHelper = i3mVar;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
        i3m i3mVar = this.syncDtaHelper;
        if (i3mVar != null) {
            i3mVar.f();
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        this.mCurrStatue = 52;
        super.onCreate(savedInstanceState);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Rb();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // com.heytap.health.base.BaseOobeActivity
    public void ra() {
        gp4.d(this.TAG, "finishOOBE");
        this.handler.removeCallbacksAndMessages(null);
        this.handler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.cbp
            @Override // java.lang.Runnable
            public final void run() {
                WearosSyncActivity.Ob(this.i);
            }
        }, 1000L);
    }

    @Override // com.heytap.health.base.BaseOobeActivity
    /* renamed from: ya, reason: from getter */
    public int getMCurrStatue() {
        return this.mCurrStatue;
    }
}
