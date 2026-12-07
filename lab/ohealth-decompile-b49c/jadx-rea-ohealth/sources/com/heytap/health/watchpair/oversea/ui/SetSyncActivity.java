package com.heytap.health.watchpair.oversea.ui;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.BaseOobeWatchActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.i3m;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.pq5;
import com.oplus.aiunit.vision.q2m;
import com.oplus.aiunit.vision.rq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.v83;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.zde;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class SetSyncActivity extends BaseOobeWatchActivity {
    public String A = "";
    public boolean B = false;
    public int C = -1;
    public i3m D;

    public class a extends OobeHelper.a {
        public a() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(@NonNull String str, @NonNull MessageEvent messageEvent) {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(@NonNull Throwable th) {
        }
    }

    public class b implements i3m.d {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void a(String str) {
            SetSyncActivity.this.A = str;
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void b() {
            SetSyncActivity.this.B = true;
            OobeHelper.a.g();
            SetSyncActivity setSyncActivity = SetSyncActivity.this;
            setSyncActivity.C = 60;
            g5d.k(setSyncActivity, setSyncActivity.k, 60);
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void c() {
            SetSyncActivity.this.ra();
        }

        @Override // com.oplus.aiunit.vision.i3m.d
        public void disconnect(String str) {
        }
    }

    private boolean Jb() {
        return ((Boolean) ur5.e(this.l).a(new v83())).booleanValue();
    }

    private boolean Kb() {
        return ((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.a6i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).R7());
            }
        })).booleanValue();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity
    public void Bb(@NonNull WatchView watchView) {
        gjd.c(this.l).n0(watchView);
    }

    public final Queue<q2m> Hb() {
        LinkedList linkedList = new LinkedList();
        if (!Jb()) {
            if (Lb()) {
                linkedList.offer(new q2m("com.op.smartwear.native.time.RECEIVER"));
                linkedList.offer(new q2m("com.op.smartwear.native.weather.RECEIVER"));
                return linkedList;
            }
            pq5 pq5VarA = rq5.a(this.k);
            linkedList.offer(new q2m("com.op.smartwear.native.time.RECEIVER"));
            if (zde.j(9, "android.permission.READ_CALL_LOG")) {
                linkedList.offer(new q2m("com.op.smartwear.native.call.log.RECEIVER"));
            }
            linkedList.offer(new q2m("com.op.smartwear.native.blacklist.RECEIVER"));
            if (zde.j(9, "android.permission.READ_CONTACTS")) {
                linkedList.offer(new q2m("com.op.smartwear.native.contact.RECEIVER"));
            }
            if (pq5VarA.r3(5) && zde.j(11, "android.permission.READ_CALENDAR")) {
                linkedList.offer(new q2m("com.op.smartwear.native.calendar.RECEIVER"));
            }
            if (pq5VarA.r3(4)) {
                linkedList.offer(new q2m("com.op.smartwear.native.world.time.RECEIVER"));
            }
            if (pq5VarA.r3(2)) {
                linkedList.offer(new q2m("com.op.smartwear.native.weather.RECEIVER"));
            }
        }
        return linkedList;
    }

    public final void Ib(String str) {
        if (Kb()) {
            this.C = 60;
            g5d.k(this, this.k, 60);
            return;
        }
        i3m i3mVar = new i3m(this, this.k, this.l, Hb(), this.B);
        this.D = i3mVar;
        i3mVar.i(new b());
        gp4.a("SetSyncActivity", "currSyncAction:" + str + "  syncDone:" + this.B);
        if (this.B) {
            this.D.k();
        } else {
            this.D.j();
        }
    }

    public final boolean Lb() {
        return ((Boolean) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.z5i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DeviceModel deviceModel = (DeviceModel) obj;
                return Boolean.valueOf(deviceModel.j8() || deviceModel.I7());
            }
        })).booleanValue();
    }

    public final /* synthetic */ Unit Mb(ConstraintLayout.LayoutParams layoutParams) {
        this.oobeLayoutView.setWatchCenterLayoutParams(layoutParams);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NonNull
    public mb1 Sa() {
        return new nsa(R$layout.layou_oobe_pair, new Function1() { // from class: com.oplus.aiunit.vision.y5i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.Mb((ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle bundle) {
        super.Ta(bundle);
        za(false);
        this.tvTitle.setText(R$string.oobe_setting_sync_finish);
        this.tvTitleTip.setText("");
        String string = yim.b().d() ? getString(R$string.oobe_setting_finish) : getString(com.heytap.health.base.R$string.lib_base_continue);
        COUIButton cOUIButton = this.btn;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(0);
            this.btn.setEnabled(true);
            this.btn.setText(string);
        }
        yim.b().e(this);
        if (bundle != null) {
            this.A = bundle.getString("bundle_sync_action", this.A);
            this.B = bundle.getBoolean("bundle_sync_done", this.B);
        }
        Ib(this.A);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
        lo4.businessApi.setOobeStatue(lo4.managerApi.getCurrentConnectId(), true);
        if (Kb()) {
            OobeHelper.a.o(this.k, new a());
            ra();
        } else if (Jb()) {
            g5d.k(getApplicationContext(), this.k, this.C);
            ra();
        } else {
            i3m i3mVar = this.D;
            if (i3mVar != null) {
                i3mVar.f();
            }
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NonNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeWatchActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        this.C = Kb() ? 60 : 52;
        super.onCreate(bundle);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i3m i3mVar = this.D;
        if (i3mVar != null) {
            i3mVar.e();
            this.D = null;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("bundle_sync_action", this.A);
        bundle.putBoolean("bundle_sync_done", this.B);
    }

    @Override // com.heytap.health.base.BaseOobeActivity
    /* renamed from: ya */
    public int getMCurrStatue() {
        return this.C;
    }
}
