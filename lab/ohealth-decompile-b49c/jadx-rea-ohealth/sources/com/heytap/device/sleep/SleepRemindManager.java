package com.heytap.device.sleep;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.device.sleep.SleepRemindManager;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_data_sync.DeviceDataSyncResult;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.protocol.fitness.FitnessProto$RemindPopUp;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.NewSleepRest;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ocj;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.taj;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.y7j;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.yz;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class SleepRemindManager implements up4.a {
    public boolean i;
    public int j;
    public SleepSettingBean.SleepRestSetting k;
    public final y7j l;
    public final f m;
    public final d n;

    public class a implements Runnable {
        public final /* synthetic */ SportHealthSetting i;
        public final /* synthetic */ CountDownLatch j;

        public a(SportHealthSetting sportHealthSetting, CountDownLatch countDownLatch) {
            this.i = sportHealthSetting;
            this.j = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            SportHealthSetting sportHealthSetting = this.i;
            SleepRemindManager.this.s(this.i, sportHealthSetting == SportHealthSetting.USER_REST_NEW ? SleepModeRepository.b() : SleepModeRepository.a(sportHealthSetting, true));
            this.j.countDown();
            if (this.j.getCount() == 0) {
                SleepRemindManager.this.m();
            }
        }
    }

    public class b extends yv0<Pair<SportHealthSetting, String>> {
        public final /* synthetic */ FitnessProto$RemindPopUp i;

        public b(FitnessProto$RemindPopUp fitnessProto$RemindPopUp) {
            this.i = fitnessProto$RemindPopUp;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Pair<SportHealthSetting, String> pair) {
            SleepRemindManager.this.s((SportHealthSetting) pair.first, (String) pair.second);
            onComplete();
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onComplete() {
            super.onComplete();
            if (!twc.a(jf8.a())) {
                f2b.g("SleepRemindMgr", "Show sleep remind notification, but have no permission");
                return;
            }
            FitnessProto$RemindPopUp fitnessProto$RemindPopUpO = SleepRemindManager.this.o(this.i.getPopUpType(), SleepRemindManager.this.k(this.i.getBedTime(), SleepRemindManager.this.j), this.i.getWakeUpTime());
            f2b.o("SleepRemindMgr", "Show sleep remind notification, RemindPopUP=" + o1e.c(fitnessProto$RemindPopUpO));
            SleepRemindManager.this.l.a(fitnessProto$RemindPopUpO);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            onComplete();
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            a = iArr;
            try {
                iArr[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SportHealthSetting.BED_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SportHealthSetting.USER_REST_NEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ArrayList parcelableArrayListExtra;
            f2b.o("SleepRemindMgr", "action:" + intent.getAction());
            if (TextUtils.equals(intent.getAction(), DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT)) {
                try {
                    parcelableArrayListExtra = intent.getParcelableArrayListExtra(DeviceDataSyncResult.KEY_DEVICE_DATA_SYNC_RESULT);
                } catch (Exception e) {
                    f2b.h("SleepRemindMgr", "exception: ", e);
                    parcelableArrayListExtra = null;
                }
                f2b.o("SleepRemindMgr", "action:" + intent.getAction());
                if (bwa.a(parcelableArrayListExtra)) {
                    return;
                }
                Iterator it = parcelableArrayListExtra.iterator();
                while (it.hasNext()) {
                    DeviceDataSyncResult deviceDataSyncResult = (DeviceDataSyncResult) it.next();
                    f2b.o("SleepRemindMgr", "item:" + deviceDataSyncResult.toString());
                    if (deviceDataSyncResult.getResultCode() == 1 && deviceDataSyncResult.getDataType() == 21) {
                        SleepRemindManager.this.z();
                        return;
                    }
                }
            }
        }
    }

    public static class e {
        public static final SleepRemindManager a = new SleepRemindManager();
    }

    public static class f extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"SLEEP_REMIND_ACTION".equals(intent.getAction())) {
                return;
            }
            int intExtra = intent.getIntExtra("SLEEP_REMIND_TYPE", -1);
            int intExtra2 = intent.getIntExtra("SLEEP_REMIND_BED_TIME", -1);
            int intExtra3 = intent.getIntExtra("SLEEP_REMIND_WAKE_UP_TIME", -1);
            f2b.o("SleepRemindMgr", "SleepRemindReceiver onReceive, remindType=" + intExtra + ", bedTime=" + intExtra2 + ", wakeUpTime=" + intExtra3);
            if (intExtra == -1) {
                return;
            }
            SleepRemindManager.q().x(SleepRemindManager.q().o(FitnessProto$RemindPopUp.PopUpType.forNumber(intExtra), intExtra2, intExtra3), false);
            context.unregisterReceiver(this);
            SleepRemindManager.l("Cancel after alarm received");
        }
    }

    public static /* synthetic */ udd c(SportHealthSetting sportHealthSetting, CommonBackBean commonBackBean) {
        if (commonBackBean.getErrorCode() == 0) {
            f2b.o("SleepRemindMgr", "On SleepSoundManager read success: " + sportHealthSetting.name());
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (arrayList != null && arrayList.size() != 0 && !TextUtils.isEmpty(((UserPreference) arrayList.get(0)).getValue())) {
                String value = ((UserPreference) arrayList.get(0)).getValue();
                f2b.o("SleepRemindMgr", "Read preference Sleep model success, value=" + value);
                return ocd.d0(Pair.create(sportHealthSetting, value));
            }
        }
        String strC = pcj.c(sportHealthSetting);
        f2b.o("SleepRemindMgr", "Read preference is empty, name=" + sportHealthSetting.name() + ", use defaultValue=" + strC);
        return ocd.d0(Pair.create(sportHealthSetting, strC));
    }

    public static void l(String str) {
        f2b.o("SleepRemindMgr", "cancelRemindAlarm， reason=" + str);
        Context contextA = jf8.a();
        Intent intent = new Intent("SLEEP_REMIND_ACTION");
        intent.setPackage(contextA.getPackageName());
        ((AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(contextA, 11004, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
    }

    public static SleepRemindManager q() {
        return e.a;
    }

    public final int k(int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        int iE = pcj.e(i2);
        int iG = pcj.g(i2);
        int iE2 = pcj.e(i);
        int iG2 = ((i < i2 ? 1440 : 0) + ((iE2 * 60) + pcj.g(i))) - ((iE * 60) + iG);
        return pcj.i(iG2 / 60, iG2 % 60);
    }

    public final void m() {
        ThreadUtils.doInBackground("SleepRemind", new Runnable() { // from class: com.oplus.aiunit.vision.o9j
            @Override // java.lang.Runnable
            public final void run() {
                this.i.y();
            }
        });
    }

    public final void n(FitnessProto$RemindPopUp.PopUpType popUpType, int i, int i2, long j) {
        f2b.o("SleepRemindMgr", "createRemindAlarm, timeInterval=" + j);
        Context contextA = jf8.a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("SLEEP_REMIND_ACTION");
        orf.a(contextA, this.m, intentFilter, 4);
        Intent intent = new Intent("SLEEP_REMIND_ACTION");
        intent.setPackage(contextA.getPackageName());
        intent.putExtra("SLEEP_REMIND_TYPE", popUpType.getNumber());
        intent.putExtra("SLEEP_REMIND_BED_TIME", i);
        intent.putExtra("SLEEP_REMIND_WAKE_UP_TIME", i2);
        yz.a((AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM), 0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(contextA, 11004, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE));
    }

    public final FitnessProto$RemindPopUp o(FitnessProto$RemindPopUp.PopUpType popUpType, int i, int i2) {
        return FitnessProto$RemindPopUp.newBuilder().setBedTime(i).setWakeUpTime(i2).setPopUpType(popUpType).setPopUpTypeValue(popUpType.getNumber()).build();
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NonNull Node node) {
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NonNull Node node) {
    }

    public final NewSleepRest p(List<NewSleepRest> list) {
        return taj.a.g(new ArrayList(list));
    }

    public final List<SportHealthSetting> r() {
        return Arrays.asList(SportHealthSetting.BED_TIME_SWITCH, SportHealthSetting.BED_TIME, SportHealthSetting.USER_REST_NEW);
    }

    public final void s(SportHealthSetting sportHealthSetting, String str) {
        int i = c.a[sportHealthSetting.ordinal()];
        if (i == 1) {
            this.i = pcj.x(str);
        } else if (i == 2) {
            this.j = pcj.y(str);
        } else {
            if (i != 3) {
                return;
            }
            this.k = (SleepSettingBean.SleepRestSetting) nk8.b(str, new TypeToken<SleepSettingBean.SleepRestSetting>() { // from class: com.heytap.device.sleep.SleepRemindManager.3
            }.getType());
        }
    }

    public final boolean t() {
        SleepSettingBean.SleepRestSetting sleepRestSetting = this.k;
        return sleepRestSetting != null && sleepRestSetting.isSleepRestSwitch() && this.i;
    }

    public final void u() {
        l("Update remind cancel first");
        CountDownLatch countDownLatch = new CountDownLatch(r().size());
        Iterator<SportHealthSetting> it = r().iterator();
        while (it.hasNext()) {
            ThreadUtils.doInBackground("SleepRemind", new a(it.next(), countDownLatch));
        }
    }

    @SuppressLint({"CheckResult"})
    public final ocd<Pair<SportHealthSetting, String>> v(final SportHealthSetting sportHealthSetting) {
        return SportHealthDataAPI.getInstance().getUserPreferenceNew(bm.a().getSsoid(), sportHealthSetting.name(), "", true).D0(pz8.a()).h0(oc0.b()).N(new g98() { // from class: com.oplus.aiunit.vision.p9j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return SleepRemindManager.c(sportHealthSetting, (CommonBackBean) obj);
            }
        });
    }

    public final void w() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT);
        orf.a(jf8.a(), this.n, intentFilter, 4);
    }

    public void x(FitnessProto$RemindPopUp fitnessProto$RemindPopUp, boolean z) {
        if (z && ((Boolean) ur5.d(pcj.b()).a(new ocj())).booleanValue()) {
            this.l.a(fitnessProto$RemindPopUp);
            return;
        }
        f2b.o("SleepRemindMgr", "showSleepNotification  isDeviceSend=" + z);
        v(SportHealthSetting.BED_TIME).subscribe(new b(fitnessProto$RemindPopUp));
    }

    public final void y() {
        if (!t()) {
            l("Update bed remind, remind switch is close");
            return;
        }
        SleepSettingBean.SleepRestSetting sleepRestSetting = this.k;
        if (sleepRestSetting == null) {
            l("Update bed remind, rest is null");
            return;
        }
        List<SleepSettingBean.SleepRest> sleepRests = sleepRestSetting.getSleepRests();
        List<NewSleepRest> listL = taj.a.l(sleepRests);
        f2b.o("SleepRemindMgr", "Merge rest, oldSize=}" + sleepRests.size() + " newSize=" + listL.size());
        NewSleepRest newSleepRestP = p(listL);
        if (newSleepRestP == null) {
            f2b.o("SleepRemindMgr", "Update remind next rest not found");
            return;
        }
        f2b.o("SleepRemindMgr", "Sleep remind found next rest=" + newSleepRestP);
        long jR = newSleepRestP.r();
        if (jR < GlobalBean.ACCOUNT_INTERVAL_TIME) {
            f2b.o("SleepRemindMgr", "Found next rest, but gap < 2 hours");
            return;
        }
        long timeInMillis = newSleepRestP.e().getTimeInMillis();
        long jCurrentTimeMillis = (timeInMillis - System.currentTimeMillis()) - (pcj.z(this.j) * 60000);
        if (jCurrentTimeMillis <= 0) {
            f2b.o("SleepRemindMgr", "Found next rest, but interval <= 0");
            return;
        }
        f2b.o("SleepRemindMgr", "Create remind alarm, interval=" + jCurrentTimeMillis + ", bedTime=" + newSleepRestP.getBedTimeStr() + " wakeUp=" + newSleepRestP.getWakeUpTimeStr() + " gap=" + jR + " realBedTime=" + timeInMillis);
        n(FitnessProto$RemindPopUp.PopUpType.BED_TIME, newSleepRestP.getBedTime(), newSleepRestP.getWakeUpTime(), jCurrentTimeMillis);
    }

    public void z() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.m9j
            @Override // java.lang.Runnable
            public final void run() {
                this.i.u();
            }
        });
    }

    public SleepRemindManager() {
        f2b.o("SleepRemindMgr", "SleepRemindManager init");
        this.l = new y7j();
        this.m = new f();
        this.n = new d();
        jz0.n().i(this);
        w();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.n9j
            @Override // java.lang.Runnable
            public final void run() {
                this.i.z();
            }
        });
    }
}
