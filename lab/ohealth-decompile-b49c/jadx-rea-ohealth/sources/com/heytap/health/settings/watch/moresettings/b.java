package com.heytap.health.settings.watch.moresettings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.adbproxy.ADBProxyActivity;
import com.heytap.health.band.settings.about.AboutBandActivity;
import com.heytap.health.band.settings.preference.PreferenceActivity;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.PbDeviceInfo;
import com.heytap.health.settings.me.google.CloudSyncActivity;
import com.heytap.health.settings.me.google.WearosGoogleListActivity;
import com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity;
import com.heytap.health.settings.me.minev2.bugreport.BugreportActivity;
import com.heytap.health.settings.me.sportpermission.SportPermissionActivity;
import com.heytap.health.settings.watch.aboutwatch.AboutWatchActivity;
import com.heytap.health.settings.watch.accessibility.AccessibilitySettingActivity;
import com.heytap.health.settings.watch.calendar.CalendarSyncActivity;
import com.heytap.health.settings.watch.display.DisPlayAndBrightnessActivity;
import com.heytap.health.settings.watch.disturb.DisturbModeActivity;
import com.heytap.health.settings.watch.findwatch.FindWatchActivity;
import com.heytap.health.settings.watch.general.GeneralSettingsActivity;
import com.heytap.health.settings.watch.moresettings.a;
import com.heytap.health.settings.watch.screenshot.ScreenShotActivity;
import com.heytap.sporthealth.blib.weiget.CardViewBean;
import com.oplus.aiunit.vision.MoresettingBean;
import com.oplus.aiunit.vision.cec;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lf1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pec;
import com.oplus.aiunit.vision.s5c;
import com.oplus.aiunit.vision.tec;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.v83;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.w26;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.yyn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class b implements a.InterfaceC0381a {
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final Bundle m;
    public a.b n;
    public BaseActivity o;
    public final mz0 p;
    public final String q;
    public yyn r;
    public BroadcastReceiver s = new C0382b();
    public vr5 t = new c();
    public s5c u = new d();
    public lf1.a v = new e();

    public class a implements yx1.a {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.yx1.a
        public void a() {
        }

        @Override // com.oplus.aiunit.vision.yx1.a
        public void onSuccess() {
            b.this.n.v2(101);
            lo4.managerApi.connectDeviceByMac(new ConnectParams(this.a, "MoreSettingPresenter connect"));
        }
    }

    /* renamed from: com.heytap.health.settings.watch.moresettings.b$b, reason: collision with other inner class name */
    public class C0382b extends BroadcastReceiver {
        public C0382b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                f2b.o("MoreSettingsPresenter", "receive request action");
                if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1) == 12) {
                    b.this.n.v2(101);
                    lo4.managerApi.connectDeviceByMac(new ConnectParams(b.this.i, "MoreSettingPresenter bluetooth on"));
                }
            }
        }
    }

    public class c implements vr5 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.vr5
        public void M6(@NonNull UserDeviceInfo userDeviceInfo, int i) {
            if (TextUtils.equals(b.this.i, userDeviceInfo.getMac())) {
                if (userDeviceInfo.isConnectByOppo()) {
                    b.this.n.v2(102);
                } else {
                    if (UserDeviceInfo.isConnecteding(b.this.n.F2())) {
                        return;
                    }
                    b.this.n.v2(103);
                }
            }
        }
    }

    public class d extends s5c {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.s5c
        public void i(PbDeviceInfo pbDeviceInfo) {
            if (pbDeviceInfo == null || !b.this.i.equals(pbDeviceInfo.getDeviceBtMac())) {
                return;
            }
            f2b.c("MoreSettingsPresenter", "update deviceinfo : " + pbDeviceInfo.getDeviceModel());
            b.this.m.putString("settingsDeviceMacType", pbDeviceInfo.getDeviceModel());
            b.this.m.putString("settingsDeviceMacVersion", pbDeviceInfo.getDeviceSoftVersion());
        }
    }

    public class e implements lf1.a {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.lf1.a
        public void a() {
            u1.c().a("/app/MainActivity").withFlags(67108864).addFlags(268435456).withString("unbinded_node_id", b.this.i).navigation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a.b bVar, Bundle bundle) {
        this.n = bVar;
        this.o = (BaseActivity) bVar;
        this.m = bundle;
        this.i = bundle.getString("settingsDeviceMac");
        this.j = bundle.getString("settingsDeviceBleMac");
        this.l = bundle.getInt("settginsDeviceType");
        this.k = bundle.getString("settingsDeviceMacVersion");
        this.q = bundle.getString("settingsDeviceMacType");
        mz0 mz0VarH = mz0.h();
        this.p = mz0VarH;
        mz0VarH.k(this.o);
        this.r = new yyn(this.o);
        Z();
    }

    private void Z() {
        this.p.l(1, this.u);
        lo4.managerApi.q(this.t);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        orf.a(this.o, this.s, intentFilter, 2);
    }

    @Override // com.heytap.health.settings.watch.moresettings.a.InterfaceC0381a
    public List<CardViewBean> N() {
        w26 w26VarA;
        List<MoresettingBean> listN3 = pec.a(this.i).N3();
        ArrayList arrayList = new ArrayList();
        for (MoresettingBean moresettingBean : listN3) {
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : moresettingBean.a()) {
                if (num.intValue() != 0 && num.intValue() != 4 && (w26VarA = cec.a(num.intValue())) != null) {
                    arrayList2.add(w26VarA);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new tec(arrayList2));
            }
        }
        return arrayList;
    }

    @Override // com.heytap.health.settings.watch.moresettings.a.InterfaceC0381a
    public void U() {
        this.p.l(1, this.u);
    }

    @Override // com.heytap.health.settings.watch.moresettings.a.InterfaceC0381a
    public void j0(int i) {
        if (i == 5) {
            Intent intent = new Intent(this.o, (Class<?>) FindWatchActivity.class);
            intent.putExtra("settingsDeviceMac", this.i);
            this.o.startActivity(intent);
            return;
        }
        if (i == 12) {
            this.o.startActivity(new Intent(this.o, (Class<?>) SportPermissionActivity.class));
            return;
        }
        if (i == 15) {
            u1.c().a("/contacysync/ContactSettingActivity").withString("currentMac", this.i).navigation();
            return;
        }
        if (i == 28) {
            u1.c().a("/ic/AlarmNotify").withString("settingsDeviceMac", this.i).navigation();
            u1o.b(-1, 2);
            return;
        }
        if (i == 30) {
            if (((Boolean) ur5.e(this.q).a(new v83())).booleanValue()) {
                Intent intent2 = new Intent(this.o, (Class<?>) PreferenceActivity.class);
                intent2.putExtra("settingsDeviceMacBundle", this.m);
                this.o.startActivity(intent2);
                return;
            } else {
                Intent intent3 = new Intent(this.o, (Class<?>) com.heytap.health.settings.watch.preferences.PreferenceActivity.class);
                intent3.putExtra("settingsDeviceMacBundle", this.m);
                this.o.startActivity(intent3);
                return;
            }
        }
        if (i == 8) {
            Intent intent4 = ((Boolean) ur5.e(this.q).a(new v83())).booleanValue() ? new Intent(this.o, (Class<?>) AboutBandActivity.class) : new Intent(this.o, (Class<?>) AboutWatchActivity.class);
            intent4.putExtra("settingsDeviceMacBundle", this.m);
            this.o.startActivity(intent4);
            dxg.f("630401");
            return;
        }
        if (i == 9) {
            p0();
            dxg.f("630501");
            return;
        }
        if (i == 32) {
            u1.c().a("/interconnection/WeatherActivity").withString("currentMac", this.i).withString("settingsDeviceMacType", this.q).navigation();
            return;
        }
        if (i == 33) {
            this.o.startActivity(new Intent(this.o, (Class<?>) BugreportActivity.class));
            return;
        }
        switch (i) {
            case 35:
                Intent intent5 = new Intent(this.o, (Class<?>) AccessibilitySettingActivity.class);
                intent5.putExtra("settingsDeviceMac", this.m.getString("settingsDeviceMac"));
                this.o.startActivity(intent5);
                break;
            case 36:
                Intent intent6 = new Intent(this.o, (Class<?>) CalendarSyncActivity.class);
                intent6.putExtra("settingsDeviceMac", this.m.getString("settingsDeviceMac"));
                this.o.startActivity(intent6);
                break;
            case 37:
                this.o.startActivity(new Intent(this.o, (Class<?>) ScreenShotActivity.class));
                break;
            case 38:
                Intent intent7 = new Intent(this.o, (Class<?>) DisPlayAndBrightnessActivity.class);
                intent7.putExtra("settingsDeviceMac", this.i);
                this.o.startActivity(intent7);
                break;
            case 39:
                this.o.startActivity(new Intent(this.o, (Class<?>) WearosGoogleListActivity.class));
                break;
            case 40:
                this.o.startActivity(new Intent(this.o, (Class<?>) CloudSyncActivity.class));
                break;
            case 41:
                Intent intent8 = new Intent(this.o, (Class<?>) GeneralSettingsActivity.class);
                intent8.putExtra("settingsDeviceMac", this.i);
                this.o.startActivity(intent8);
                break;
            case 42:
                this.o.startActivity(new Intent(this.o, (Class<?>) DisturbModeActivity.class));
                break;
            case 43:
                this.o.startActivity(new Intent(this.o, (Class<?>) WearosTransferGuideActivity.class));
                break;
            case 44:
                u1.c().a("/ntf/FluidActivity").navigation();
                break;
            default:
                switch (i) {
                    case 46:
                        this.o.startActivity(new Intent(this.o, (Class<?>) ADBProxyActivity.class));
                        break;
                    case 47:
                        u1.c().a("/ntf/QuickReplyManageActivity").withString("currentMac", this.i).navigation();
                        break;
                    case 48:
                        u1.c().a("/ic/ThirdWorldClock").withString("currentMac", this.i).withString("settingsDeviceBleMac", this.j).navigation();
                        break;
                    case 49:
                        u1.c().a("/watch_music/MusicManageActivity").withString("currentMac", this.i).withString("settingsDeviceBleMac", this.j).navigation();
                        break;
                }
        }
    }

    public final void o0() {
        lo4.managerApi.B(this.t);
        this.p.B(1, this.u);
        this.o.unregisterReceiver(this.s);
    }

    @Override // com.heytap.health.settings.watch.moresettings.a.InterfaceC0381a
    public void onDestroy() {
        o0();
    }

    public final void p0() {
        this.r.a(this.v);
        this.r.x(this.i, this.q, true);
    }

    @Override // com.heytap.health.settings.watch.moresettings.a.InterfaceC0381a
    public void v(String str) {
        if (str == null) {
            this.n.v2(103);
        } else {
            yx1.a.r(this.o, new a(str));
        }
    }
}
