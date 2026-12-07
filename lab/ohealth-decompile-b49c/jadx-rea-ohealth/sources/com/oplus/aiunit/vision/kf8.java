package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.heytap.wearable.clock.ClockMsg;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class kf8 implements Handler.Callback {
    public Handler i;
    public final mf8 j;
    public ContentObserver k;
    public final Context o;
    public final int l = 1;
    public final int m = 2;
    public int n = 1;
    public boolean p = false;

    public class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            if (kf8.this.n != 1) {
                o75.c("GlobalController", "[onChange] --> status:" + kf8.this.n);
                kf8.this.i.sendEmptyMessageDelayed(5, 300L);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                o75.c("GlobalController", "[onChange] --> sendSyncDataToWatch , currentTime=" + jCurrentTimeMillis);
                pa3.b(kf8.this.o, jCurrentTimeMillis);
            }
            if (!lo4.managerApi.isCurrentConnected()) {
                o75.c("GlobalController", "[onChange] --> BT is disconnect");
            } else {
                o75.c("GlobalController", "[onChange] --> start sendSyncDataToWatch");
                kf8.this.r();
            }
        }
    }

    public class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            o75.c("GlobalController", "[onReceive] --> action:" + intent.getAction());
            if (!lo4.managerApi.isCurrentConnected()) {
                kf8.this.p = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                o75.b("GlobalController", "[onReceive] --> BT is disconnect , currentTime=" + jCurrentTimeMillis);
                pa3.b(kf8.this.o, jCurrentTimeMillis);
                return;
            }
            if (kf8.this.n != 1) {
                o75.c("GlobalController", "[onReceive] --> status:" + kf8.this.n);
                return;
            }
            if (kf8.this.p) {
                return;
            }
            kf8.this.p = true;
            o75.c("GlobalController", "[onReceive] --> set timeout to the send data");
            kf8.this.i.sendEmptyMessageDelayed(4, 300L);
        }

        public b() {
        }
    }

    public kf8(Context context) {
        this.o = context;
        k();
        this.j = new mf8(context);
        o(context);
        n();
    }

    public void f(ClockMsg.ClockCityListResponse.ClockCityInfo clockCityInfo) {
        if (clockCityInfo == null) {
            o75.b("GlobalController", "[addClock] --> ClockCityInfo is null");
        } else {
            g(clockCityInfo.getClockCityId());
        }
    }

    public final void g(int i) {
        this.n = 2;
        this.j.a(i);
    }

    public void h(ClockMsg.ClockCityListResponse.ClockCityInfo clockCityInfo) {
        if (clockCityInfo == null) {
            o75.b("GlobalController", "[deleteClock] --> ClockCityInfo is null");
        } else {
            i(clockCityInfo.getClockCityId());
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        int i = message.what;
        if (i == 1) {
            q();
        } else if (i == 2) {
            t((ClockMsg.ClockCityListResponse) message.obj);
        } else if (i == 4) {
            this.p = false;
            r();
        } else if (i == 5) {
            this.n = 1;
        }
        return false;
    }

    public final void i(int i) {
        this.n = 3;
        this.j.c(i);
    }

    public final ArrayList<Integer> j(List<ClockMsg.ClockCityListResponse.ClockCityInfo> list) {
        if (list == null || list.size() == 0) {
            o75.b("GlobalController", "[getCurrentClockId] --> ClockCityInfos is null");
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        Iterator<ClockMsg.ClockCityListResponse.ClockCityInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().getClockCityId()));
        }
        return arrayList;
    }

    public final void k() {
        HandlerThread handlerThread = new HandlerThread("GlobalController");
        handlerThread.start();
        this.i = new Handler(handlerThread.getLooper(), this);
    }

    public void l(int i) {
        o75.c("GlobalController", "[notifyPhoneSendClockVersion] --> ");
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, i, ClockMsg.ClockCommand.newBuilder().setAppVersion(ml0.g()).setClockVersion(nf8.c(this.o) ? 1 : 0).build().toByteArray()));
    }

    public void m() {
        p(16);
    }

    public final void n() {
        if (this.k == null) {
            this.k = new a(new Handler(Looper.getMainLooper()));
        }
        try {
            this.o.getContentResolver().registerContentObserver(mf8.b, true, this.k);
        } catch (Exception e) {
            o75.b("GlobalController", "[registerContentObserver] --> " + e.getMessage());
        }
        o75.c("GlobalController", "[registerContentObserver] --> finish");
    }

    public final void o(Context context) {
        o75.c("GlobalController", "[registerDataChangeBroadcast] --> finish");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.coloros.alarmclock.action.CITIES_DATA_CHANGED");
        orf.a(context, new b(), intentFilter, 2);
    }

    public final void p(int i) {
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, i, ClockMsg.ClockCommand.newBuilder().build().toByteArray()));
    }

    public final void q() {
        ArrayList<ClockMsg.ClockCityListResponse.ClockCityInfo> arrayListD = this.j.d();
        ClockMsg.ClockCityListResponse.Builder builderNewBuilder = ClockMsg.ClockCityListResponse.newBuilder();
        if (arrayListD == null) {
            arrayListD = new ArrayList<>();
        }
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, 11, builderNewBuilder.addAllClockCityList(arrayListD).build().toByteArray()));
    }

    public void r() {
        o75.c("GlobalController", "[sendSyncDataToWatch] --> ");
        this.i.sendEmptyMessage(1);
    }

    public void s(ClockMsg.ClockCityListResponse clockCityListResponse) {
        Message messageObtainMessage = this.i.obtainMessage();
        messageObtainMessage.what = 2;
        messageObtainMessage.obj = clockCityListResponse;
        this.i.sendMessage(messageObtainMessage);
    }

    public void t(ClockMsg.ClockCityListResponse clockCityListResponse) {
        if (clockCityListResponse == null) {
            o75.b("GlobalController", "[syncDataWithPhoneDiff] --> ClockCityListResponse is null");
            return;
        }
        ArrayList<Integer> arrayListJ = j(clockCityListResponse.getClockCityListList());
        ArrayList<Integer> arrayListJ2 = j(this.j.d());
        o75.c("GlobalController", "[syncDataWithPhoneDiff] --> remote:" + arrayListJ + ",local:" + arrayListJ2);
        if (arrayListJ == null || arrayListJ.isEmpty()) {
            if (arrayListJ2 == null || arrayListJ2.isEmpty()) {
                o75.b("GlobalController", "[syncDataWithPhoneDiff] --> local is null");
                return;
            }
            Iterator<Integer> it = arrayListJ2.iterator();
            while (it.hasNext()) {
                i(it.next().intValue());
            }
            return;
        }
        if (arrayListJ2 == null || arrayListJ2.isEmpty()) {
            Iterator<Integer> it2 = arrayListJ.iterator();
            while (it2.hasNext()) {
                g(it2.next().intValue());
            }
            return;
        }
        Iterator<Integer> it3 = arrayListJ2.iterator();
        while (it3.hasNext()) {
            Integer next = it3.next();
            if (!arrayListJ.contains(next)) {
                i(next.intValue());
            }
        }
        o75.c("GlobalController", "[syncDataWithPhoneDiff] --> remote=" + arrayListJ.size() + ",local=" + arrayListJ2.size());
        Iterator<Integer> it4 = arrayListJ.iterator();
        while (it4.hasNext()) {
            Integer next2 = it4.next();
            if (!arrayListJ2.contains(next2)) {
                g(next2.intValue());
            }
        }
    }
}
