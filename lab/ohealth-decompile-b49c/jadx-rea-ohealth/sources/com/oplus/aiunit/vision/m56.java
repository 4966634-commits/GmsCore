package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.wearable.devicemanager.bean.PreferenceProvider;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class m56 extends sdn {
    public static final HashMap<String, b> b = new HashMap<>();

    public class a implements Observer<String> {
        public final /* synthetic */ LiveData i;
        public final /* synthetic */ int j;

        public a(LiveData liveData, int i) {
            this.i = liveData;
            this.j = i;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            f2b.o("DeviceTimeHandler", "[onChanged] --> sync data result=" + str + ", start sync time");
            m56.this.m(1, 0L);
            this.i.removeObserver(this);
            m56.this.g(this.j, true);
        }
    }

    public static class b {
        public final String a;
        public final String b = "mOldTime";
        public final String c = "mOldTimeZoneInMinutes";

        public b(String str) {
            this.a = kpl.b(str);
        }

        public int a() {
            return hnh.m(c()).o("mOldTime");
        }

        public int b() {
            return hnh.m(c()).o("mOldTimeZoneInMinutes");
        }

        public final String c() {
            return "TimeHolder_" + this.a;
        }

        public void d(int i) {
            hnh.m(c()).z("mOldTime", i);
        }

        public void e(int i) {
            hnh.m(c()).z("mOldTimeZoneInMinutes", i);
        }
    }

    @Override // com.oplus.aiunit.vision.sdn
    @SuppressLint({"CheckResult"})
    public void c(MessageEvent messageEvent, final int i) {
        PreferenceProvider.rsp_update_gmt_time_t from;
        try {
            from = PreferenceProvider.rsp_update_gmt_time_t.parseFrom(messageEvent.getData());
        } catch (InvalidProtocolBufferException unused) {
            f2b.g("DeviceTimeHandler", "[dealWithSyncTimeRsp] --> parse error");
            from = null;
        }
        if (from == null) {
            return;
        }
        f2b.o("DeviceTimeHandler", "[dealWithSyncTimeRsp] --> " + from);
        if (from.getType() == 1) {
            final int oldTime = from.getOldTime();
            if (Math.abs(oldTime - (System.currentTimeMillis() / 1000)) >= 10) {
                ocd.d0(0).D0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.l56
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) throws Throwable {
                        this.i.l(oldTime, i, (Integer) obj);
                    }
                });
                return;
            } else {
                f2b.o("DeviceTimeHandler", "[dealWithSyncTimeRsp] --> abs<10, start sync timeZone");
                n();
                return;
            }
        }
        if (from.getType() == 0) {
            f2b.o("DeviceTimeHandler", "[dealWithSyncTimeRsp] --> allow sync time , start sync timeZone");
            n();
        } else {
            g(i, true);
            f2b.v("DeviceTimeHandler", "[dealWithSyncTimeRsp] --> res type !0!1");
        }
    }

    @Override // com.oplus.aiunit.vision.sdn
    public void f(int i) {
        b bVarK = k();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        PreferenceProvider.req_update_gmt_time_t req_update_gmt_time_tVarBuild = PreferenceProvider.req_update_gmt_time_t.newBuilder().setTime(iCurrentTimeMillis).setOldTime(bVarK.a()).build();
        bVarK.d(iCurrentTimeMillis);
        PreferenceProvider.PreferenceBody preferenceBodyBuild = PreferenceProvider.PreferenceBody.newBuilder().setCmd(PreferenceProvider.PREFERENCE.OPPO_CMD_TIME_PROFILE).setGmttime(PreferenceProvider.oppo_time_profile_param_t.newBuilder().setGmt(req_update_gmt_time_tVarBuild).build()).build();
        byte[] byteArray = preferenceBodyBuild.toByteArray();
        f2b.o("DeviceTimeHandler", "[requestSyncTime] --> " + preferenceBodyBuild);
        lo4.devicePrimary.messageApi.b(new MessageEvent(1, 5, byteArray));
    }

    @NotNull
    public b k() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        HashMap<String, b> map = b;
        b bVar = map.get(currentConnectId);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(currentConnectId);
        map.put(currentConnectId, bVar2);
        return bVar2;
    }

    public final /* synthetic */ void l(int i, int i2, Integer num) throws Throwable {
        LiveData<String> liveDataA0 = ((IDataSyncService) u1.c().g(IDataSyncService.class)).A0(i, 1);
        liveDataA0.observeForever(new a(liveDataA0, i2));
    }

    public void m(int i, long j) {
        b bVarK = k();
        int offset = (Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000) / 60;
        PreferenceProvider.req_update_sys_time_t req_update_sys_time_tVarBuild = PreferenceProvider.req_update_sys_time_t.newBuilder().setTime((int) (System.currentTimeMillis() / 1000)).setOldTime(bVarK.a()).setTimezone(offset).setOldTimezone(bVarK.b()).setTimezoneId(TimeZone.getDefault().getID() == null ? "" : TimeZone.getDefault().getID()).setType(0).build();
        bVarK.e(offset);
        PreferenceProvider.PreferenceBody preferenceBodyBuild = PreferenceProvider.PreferenceBody.newBuilder().setCmd(PreferenceProvider.PREFERENCE.OPPO_CMD_TIME_PROFILE).setGmttime(PreferenceProvider.oppo_time_profile_param_t.newBuilder().setSys(req_update_sys_time_tVarBuild).build()).build();
        byte[] byteArray = preferenceBodyBuild.toByteArray();
        f2b.o("DeviceTimeHandler", "[syncTime] --> " + preferenceBodyBuild.toString());
        lo4.devicePrimary.messageApi.b(new MessageEvent(1, 5, byteArray));
    }

    public void n() {
        b bVarK = k();
        int offset = (Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000) / 60;
        PreferenceProvider.req_update_sys_time_t req_update_sys_time_tVarBuild = PreferenceProvider.req_update_sys_time_t.newBuilder().setTime((int) (System.currentTimeMillis() / 1000)).setOldTime(bVarK.a()).setTimezone(offset).setOldTimezone(bVarK.b()).setTimezoneId(TimeZone.getDefault().getID() == null ? "" : TimeZone.getDefault().getID()).setType(1).build();
        bVarK.e(offset);
        PreferenceProvider.PreferenceBody preferenceBodyBuild = PreferenceProvider.PreferenceBody.newBuilder().setCmd(PreferenceProvider.PREFERENCE.OPPO_CMD_TIME_PROFILE).setGmttime(PreferenceProvider.oppo_time_profile_param_t.newBuilder().setSys(req_update_sys_time_tVarBuild).build()).build();
        byte[] byteArray = preferenceBodyBuild.toByteArray();
        f2b.o("DeviceTimeHandler", "[syncTimeZone] --> " + preferenceBodyBuild.toString());
        lo4.devicePrimary.messageApi.b(new MessageEvent(1, 5, byteArray));
    }
}
