package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.BaseNearAlertDialog;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.PairManager;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.params.PairParams;
import com.heytap.health.devicepair.manager.task.TaskBindDevice;
import com.heytap.health.devicepair.manager.task.TaskCheckBindStatue;
import com.heytap.health.devicepair.manager.task.TaskCheckLocaIsBound;
import com.heytap.health.devicepair.manager.task.TaskCheckOobeStatus;
import com.heytap.health.devicepair.manager.task.TaskCheckPairIsCorrect;
import com.heytap.health.devicepair.manager.task.TaskCheckSsoid;
import com.heytap.health.devicepair.manager.task.TaskCheckSupportVersion;
import com.heytap.health.devicepair.manager.task.TaskConnectDevice;
import com.heytap.health.devicepair.manager.task.TaskGetDeviceInfo;
import com.heytap.health.devicepair.manager.task.TaskGetParentalControlStatus;
import com.heytap.health.devicepair.manager.task.TaskReportDeviceInfo;
import com.heytap.health.devicepair.manager.task.iwatch.TaskIWatchConnectDevice;
import com.heytap.health.devicepair.manager.task.iwatch.TaskIWatchGetDeviceInfo;
import com.heytap.health.devicepair.ui.devicepair.DevicePairActivity;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class x16 implements PairManager.a {
    public DevicePairActivity i;
    public Context j;
    public PairManager k;
    public final PairContext l;
    public o53 m = new b();
    public BroadcastReceiver n = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (TextUtils.equals(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED") && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0) == 12) {
                x16.this.y();
                x16.this.x();
            }
        }
    }

    public class b extends o53 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.o53
        public void a(@NonNull ResultData resultData) {
            x16.this.i.Jb();
        }

        @Override // com.oplus.aiunit.vision.o53
        public void b(@NonNull ResultData resultData) {
        }
    }

    public class c extends m53 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.m53
        public void b(@NonNull ResultData resultData) {
            iin.d(x16.this.i.getString(com.heytap.health.watchpair.R$string.oobe_device_paired_tip));
            x16.this.i.Ya();
        }

        @Override // com.oplus.aiunit.vision.m53
        public void c(@NonNull ResultData resultData) {
            DevicePairActivity devicePairActivity = x16.this.i;
            devicePairActivity.Pb(devicePairActivity.getString(com.heytap.health.watchpair.R$string.oobe_device_bound_limit_exceeded));
        }
    }

    public class d extends q53 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.q53
        public void b(@NonNull ResultData resultData) {
            x16.this.i.Ib();
        }

        @Override // com.oplus.aiunit.vision.q53
        public void c(@NonNull ResultData resultData) {
            x16.this.i.Mb();
        }

        @Override // com.oplus.aiunit.vision.q53
        public void d(@NonNull ResultData resultData) {
            x16.this.i.Qb();
        }
    }

    public class e extends py9 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.py9
        public void b(@NonNull ResultData resultData) {
            x16.this.i.Fb("", true);
        }
    }

    public class f extends f53 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.f53
        public void b(@NonNull ResultData resultData) {
            x16.this.i.Eb(x16.this.i.getString(com.heytap.health.watchpair.R$string.oobe_account_device_notmatch_title), resultData.c() == 1 ? x16.this.i.getString(com.heytap.health.watchpair.R$string.oobe_account_device_notmatch_tip_oneplus_account) : x16.this.i.getString(com.heytap.health.watchpair.R$string.oobe_account_device_notmatch_tip_oppo_account));
        }
    }

    public class g extends g53 {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.g53
        public void b(@NonNull ResultData resultData) {
        }
    }

    public class h extends at3 {
        public final /* synthetic */ PairParams a;

        public h(PairParams pairParams) {
            this.a = pairParams;
        }

        @Override // com.oplus.aiunit.vision.px1
        public void a(@NonNull ResultData resultData) {
            x16.this.i.Hb();
        }

        @Override // com.oplus.aiunit.vision.at3
        public void b(@NonNull ResultData resultData) {
            x16.this.i.yb();
            x16.this.v();
        }

        @Override // com.oplus.aiunit.vision.at3
        public void c(@NonNull ResultData resultData) {
            String string;
            boolean zW1;
            x16.this.i.Cb();
            if (resultData.getSystemIsCon()) {
                string = "";
                zW1 = false;
            } else {
                string = x16.this.i.getString(com.heytap.health.watchpair.R$string.pairing_other_tip);
                zW1 = b6e.c(this.a.getModel()).W1();
                if (zW1) {
                    string = x16.this.i.getString(com.heytap.health.watchpair.R$string.pair_pin_confirm) + "\n" + string;
                }
            }
            x16.this.i.Fb(string, zW1);
        }

        @Override // com.oplus.aiunit.vision.at3
        public void d(@NonNull ResultData resultData) {
            x16.this.i.Rb();
        }
    }

    public class i extends n53 {
        public i() {
        }

        @Override // com.oplus.aiunit.vision.n53
        public void b(boolean z) {
            x16.this.i.zb(z);
        }
    }

    public class j extends p53 {
        public j() {
        }

        @Override // com.oplus.aiunit.vision.px1
        public void a(@NonNull ResultData resultData) {
            x16.this.i.Hb();
        }

        @Override // com.oplus.aiunit.vision.p53
        public void b(@NonNull ResultData resultData) {
            String string = x16.this.i.getString(com.heytap.health.watchpair.R$string.pair_already_bind_title);
            String string2 = x16.this.i.getString(com.heytap.health.watchpair.R$string.pair_already_bind_notclound_content);
            DevicePairActivity devicePairActivity = x16.this.i;
            devicePairActivity.Kb(string, string2, devicePairActivity.getString(com.heytap.health.watchpair.R$string.pair_already_bind_resetdevice));
        }
    }

    public x16(DevicePairActivity devicePairActivity, PairParams pairParams) {
        this.i = devicePairActivity;
        PairContext pairContext = new PairContext(devicePairActivity, pairParams);
        this.l = pairContext;
        this.k = new PairManager(pairContext);
        m();
    }

    private void s() {
        this.i.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.w16
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q();
            }
        });
    }

    @Override // com.heytap.health.devicepair.manager.PairManager.a
    public void E6(@NonNull ResultData resultData) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.k.n(resultData, this.l.getPairParams().getGmsAssociate());
        this.i.Ab();
    }

    public void h() {
        TextView textView = new TextView(this.i);
        textView.setText(com.heytap.health.watchpair.R$string.pair_already_bind_tip_content);
        textView.setTextSize(12.0f);
        int iA = oth.a(this.i, 25.0f);
        textView.setPadding(iA, iA, iA, 0);
        AlertDialog alertDialogCreate = new BaseNearAlertDialog.Builder(this.i).setView(textView).setNeutralButton(com.heytap.health.watchpair.R$string.pair_already_reset, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t16
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.p(dialogInterface, i2);
            }
        }).setNegativeButton(com.heytap.health.watchpair.R$string.oobe_phone_wear_cancle, (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.show();
    }

    public void i() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        gp4.a("DevicePairP", "device pair presenter onDestroy");
        PairManager pairManager = this.k;
        if (pairManager != null) {
            pairManager.f();
        }
        y();
    }

    public void j() {
        gp4.a("DevicePairP", "device pair presenter init");
        this.j = this.i.getApplicationContext();
    }

    public final boolean k(List<com.heytap.health.devicepair.manager.a> list) {
        list.add(new TaskIWatchConnectDevice(this.l, new e()));
        list.add(new TaskIWatchGetDeviceInfo(this.l));
        return true;
    }

    public final boolean l(List<com.heytap.health.devicepair.manager.a> list) {
        list.add(new tkm(this.l, new f()));
        list.add(new TaskCheckBindStatue(this.l, new g()));
        PairParams pairParams = this.l.getPairParams();
        list.add(new TaskConnectDevice(this.l, new h(pairParams)));
        if (!pairParams.isSecond()) {
            list.add(new hmm(this.l));
        } else if (pairParams.getGmsAssociate()) {
            list.add(new TaskCheckOobeStatus(this.l, new i()));
            list.add(new TaskGetParentalControlStatus(this.l));
        }
        if (pairParams.isTransfer()) {
            list.add(new atn(this.l));
            this.k.d(list);
            return false;
        }
        list.add(new jmm(this.l));
        list.add(new TaskGetDeviceInfo(this.l));
        list.add(new TaskCheckSsoid(this.l, new j()));
        return true;
    }

    public final void m() {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new TaskCheckPairIsCorrect(this.l, this.m));
        linkedList.add(new TaskCheckLocaIsBound(this.l, new c()));
        linkedList.add(new TaskCheckSupportVersion(this.l, new d()));
        if (((Boolean) ur5.e(this.l.getPairParams().getModel()).a(new n16())).booleanValue() ? k(linkedList) : l(linkedList)) {
            linkedList.add(new TaskBindDevice(this.l));
            linkedList.add(new TaskReportDeviceInfo(this.l));
        }
        this.k.d(linkedList);
    }

    public final /* synthetic */ void n() {
        this.i.Ya();
    }

    public final /* synthetic */ Unit o(ResultData resultData) {
        if (resultData.b()) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v16
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.n();
                }
            }, 1000L);
        } else {
            this.k.g(resultData);
        }
        return Unit.INSTANCE;
    }

    public final /* synthetic */ void p(DialogInterface dialogInterface, int i2) {
        this.i.Mb();
        this.k.r(new Function1() { // from class: com.oplus.aiunit.vision.u16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.o((ResultData) obj);
            }
        });
    }

    @Override // com.heytap.health.devicepair.manager.PairManager.a
    public void p5(@NonNull ResultData resultData) {
        s();
        u();
    }

    public final /* synthetic */ void q() {
        this.i.Bb();
    }

    public final /* synthetic */ void r() {
        this.i.Mb();
    }

    public void t() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        orf.a(this.j, this.n, intentFilter, 2);
    }

    public final void u() {
        gp4.a("DevicePairP", "sendPairSuccessBroadcast:" + Thread.currentThread().getName());
        g5d.j(this.j, this.l.getPairParams().getId(), this.l.getPairParams().getModel());
    }

    public final void v() {
        g5d.k(this.j, this.l.getPairParams().getId(), 10);
    }

    public final void w() {
        this.k.s(this);
        this.i.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.s16
            @Override // java.lang.Runnable
            public final void run() {
                this.i.r();
            }
        });
        this.k.t();
    }

    public void x() {
        w();
    }

    public final void y() {
        try {
            this.j.unregisterReceiver(this.n);
        } catch (Exception e2) {
            gp4.d("DevicePairP", "permission e =" + e2.getMessage());
        }
    }
}
