package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.band.data.AlarmProperty;
import com.heytap.health.band.settings.alarmclock.AlarmClockBean;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class pz {
    public final j11 a;
    public ArrayList<AlarmClockBean> b;
    public ArrayList<AlarmClockBean> c;
    public CopyOnWriteArrayList<uzl> d;
    public agd e;

    public class a extends t5c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void a(int i, int i2, byte[] bArr) {
            if (i2 == 7) {
                pz.this.b.clear();
                Iterator it = pz.this.c.iterator();
                while (it.hasNext()) {
                    pz.this.b.add(((AlarmClockBean) it.next()).m4836clone());
                }
                pz pzVar = pz.this;
                pzVar.k(pzVar.b);
                return;
            }
            if (i2 != 8) {
                if (i2 == 9) {
                    pz.this.l();
                    return;
                }
                return;
            }
            try {
                AlarmProperty.AlarmPropertyInfo from = AlarmProperty.AlarmPropertyInfo.parseFrom(bArr);
                pz.this.b.clear();
                List<AlarmProperty.AlarmDetail> alarmMessageTList = from.getAlarmMessageTList();
                if (alarmMessageTList != null) {
                    Iterator<AlarmProperty.AlarmDetail> it2 = alarmMessageTList.iterator();
                    while (it2.hasNext()) {
                        pz.this.b.add(AlarmClockBean.buildPbClock(it2.next()));
                    }
                }
                pz pzVar2 = pz.this;
                pzVar2.k(pzVar2.b);
            } catch (InvalidProtocolBufferException e) {
                f2b.v("AlarmClockManager", "notifyMessageReceived InvalidProtocolBufferException " + e);
            }
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void b(int i, int i2, byte[] bArr) {
            if (i2 == 7 || i2 == 8) {
                pz.this.j();
            }
        }
    }

    public static class b {
        public static final pz a = new pz();
    }

    public static pz i() {
        return b.a;
    }

    public void e(uzl uzlVar) {
        if (uzlVar == null || this.d.contains(uzlVar)) {
            return;
        }
        this.d.add(uzlVar);
    }

    public void f(AlarmClockBean alarmClockBean) {
        this.c.clear();
        for (int i = 0; i < this.b.size(); i++) {
            if (!alarmClockBean.equals(this.b.get(i))) {
                this.c.add(this.b.get(i).m4836clone());
            }
        }
        dxg.h("1000806", String.valueOf(this.c.size()));
        o(this.c);
    }

    public ArrayList<AlarmClockBean> g() {
        return this.b;
    }

    public AlarmClockBean h(int i) {
        ArrayList<AlarmClockBean> arrayList = this.b;
        return (arrayList == null || arrayList.size() <= i || i < 0) ? AlarmClockBean.buildDefaultClock() : this.b.get(i);
    }

    public final synchronized void j() {
        Iterator<uzl> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().O2();
        }
    }

    public final synchronized void k(List<AlarmClockBean> list) {
        Iterator<uzl> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c8(list);
        }
    }

    public void l() {
        this.a.b(new MessageEvent(10, 8, new byte[0]));
    }

    public void m(uzl uzlVar) {
        if (uzlVar != null) {
            this.d.remove(uzlVar);
        }
    }

    public void n(AlarmClockBean alarmClockBean) {
        this.c.clear();
        for (int i = 0; i < this.b.size(); i++) {
            this.c.add(this.b.get(i).m4836clone());
        }
        this.c.remove(alarmClockBean);
        this.c.add(alarmClockBean);
        Collections.sort(this.c);
        dxg.h("1000806", String.valueOf(this.c.size()));
        o(this.c);
    }

    public final void o(ArrayList<AlarmClockBean> arrayList) {
        if (arrayList == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(arrayList.get(i).buildPbAlarm(i));
        }
        this.a.b(new MessageEvent(10, 7, AlarmProperty.AlarmPropertyInfo.newBuilder().addAllAlarmMessageT(arrayList2).build().toByteArray()));
    }

    public void p(int i, boolean z) {
        this.c.clear();
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            AlarmClockBean alarmClockBeanClone = this.b.get(i2).m4836clone();
            if (i2 == i) {
                alarmClockBeanClone.setEnable(z);
            }
            this.c.add(alarmClockBeanClone);
        }
        o(this.c);
    }

    public pz() {
        this.c = new ArrayList<>();
        this.d = new CopyOnWriteArrayList<>();
        this.e = new a();
        this.b = new ArrayList<>();
        j11 j11VarA = k11.a();
        this.a = j11VarA;
        j11VarA.c(10, this.e);
    }
}
