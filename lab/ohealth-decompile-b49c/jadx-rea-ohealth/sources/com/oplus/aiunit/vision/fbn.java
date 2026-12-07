package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.wearable.clock.ClockMsg;
import com.heytap.wearable.watch.clock.WorldClockRepository;
import com.heytap.wearable.watch.clock.model.TimeZoneCityItem;
import com.heytap.wearable.watch.clock.model.TimeZoneCityProvider;
import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import com.heytap.wearable.watch.clock.model.WorldClockMainApi;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.function.ToIntFunction;

/* loaded from: classes7.dex */
public class fbn {
    public final Context a;
    public boolean b;

    public fbn(Context context) {
        this.a = context;
    }

    public final WorldClockCityData a(ClockMsg.ClockCityListResponse.ClockCityInfo clockCityInfo) {
        int clockCityId = clockCityInfo.getClockCityId();
        String clockTimezone = clockCityInfo.getClockTimezone();
        String clockName = clockCityInfo.getClockName();
        int clockOffset = clockCityInfo.getClockOffset();
        TimeZoneCityItem timeZoneCityItemL = TimeZoneCityProvider.a.l(clockCityId, Locale.getDefault());
        if (timeZoneCityItemL != null) {
            if (TextUtils.isEmpty(clockTimezone)) {
                clockTimezone = timeZoneCityItemL.getTimezoneId();
            }
            if (TextUtils.isEmpty(clockName)) {
                clockName = timeZoneCityItemL.getCityName();
            }
            if (clockOffset == 0) {
                clockOffset = timeZoneCityItemL.getUtcOffsetSeconds();
            }
        }
        int i = clockOffset;
        if (clockTimezone == null) {
            clockTimezone = "";
        }
        return new WorldClockCityData(clockCityId, clockTimezone, clockName == null ? "" : clockName, i, clockCityInfo.getClockSortPos());
    }

    public final void b(MessageEvent messageEvent) {
        try {
            int clockCityId = ClockMsg.ClockCityListResponse.ClockCityInfo.parseFrom(messageEvent.getData()).getClockCityId();
            o75.c("ThirdWorldClockController", "handleWatchAdd: cityId=" + clockCityId);
            TimeZoneCityItem timeZoneCityItemL = TimeZoneCityProvider.a.l(clockCityId, Locale.getDefault());
            if (timeZoneCityItemL == null) {
                o75.b("ThirdWorldClockController", "[handleWatchAdd] --> city not found, cityId=" + clockCityId);
                return;
            }
            List<WorldClockCityData> listC = WorldClockRepository.a.c(new WorldClockCityData(timeZoneCityItemL.getCityId(), timeZoneCityItemL.getTimezoneId(), timeZoneCityItemL.getCityName(), timeZoneCityItemL.getUtcOffsetSeconds(), 0));
            j();
            WorldClockMainApi.h(listC);
        } catch (Exception e) {
            o75.b("ThirdWorldClockController", "[handleWatchAdd] --> " + e.getMessage());
        }
    }

    public final void c(MessageEvent messageEvent) {
        try {
            long time = ClockMsg.ClockCommand.parseFrom(messageEvent.getData()).getTime();
            long jA = pa3.a(this.a);
            o75.c("ThirdWorldClockController", "[handleWatchCheckLatestModify] --> watch time=" + time + " ,phone time=" + jA);
            if (time > jA) {
                this.b = true;
                f();
            } else {
                this.b = false;
                h();
            }
        } catch (InvalidProtocolBufferException e) {
            o75.b("ThirdWorldClockController", "[handleWatchCheckLatestModify] --> " + e.getMessage());
        }
    }

    public final void d(MessageEvent messageEvent) {
        try {
            ClockMsg.ClockCityListResponse.ClockCityInfo from = ClockMsg.ClockCityListResponse.ClockCityInfo.parseFrom(messageEvent.getData());
            List<WorldClockCityData> listJ = WorldClockRepository.a.j(from.getClockCityId());
            o75.c("ThirdWorldClockController", "handleWatchDelete: cityId=" + from.getClockCityId());
            j();
            WorldClockMainApi.h(listJ);
        } catch (Exception e) {
            o75.b("ThirdWorldClockController", "[handleWatchDelete] --> " + e.getMessage());
        }
    }

    public final void e(MessageEvent messageEvent) {
        try {
            ClockMsg.ClockCityListResponse from = ClockMsg.ClockCityListResponse.parseFrom(messageEvent.getData());
            if (!this.b) {
                o75.d("ThirdWorldClockController", "[handleWatchSyncDataToPhone] --> receive cid=17 without pending cid=16 request");
            }
            i(from);
            this.b = false;
        } catch (InvalidProtocolBufferException e) {
            o75.b("ThirdWorldClockController", "[handleWatchSyncDataToPhone] --> " + e.getMessage());
        }
    }

    public final void f() {
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, 16, ClockMsg.ClockCommand.newBuilder().build().toByteArray()));
    }

    public void g(int i, MessageEvent messageEvent) {
        if (messageEvent == null) {
            o75.b("ThirdWorldClockController", "[onMessageReceived] --> messageEvent is null");
            return;
        }
        if (13 == i) {
            d(messageEvent);
            return;
        }
        if (14 == i) {
            b(messageEvent);
        } else if (15 == i) {
            c(messageEvent);
        } else if (17 == i) {
            e(messageEvent);
        }
    }

    public final void h() {
        try {
            List<WorldClockCityData> listD = WorldClockRepository.a.d();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < listD.size(); i++) {
                WorldClockCityData worldClockCityData = listD.get(i);
                int utcOffsetSeconds = worldClockCityData.getUtcOffsetSeconds();
                String timezoneId = worldClockCityData.getTimezoneId();
                if (!TextUtils.isEmpty(timezoneId)) {
                    utcOffsetSeconds = TimeZone.getTimeZone(timezoneId).getOffset(System.currentTimeMillis()) / 1000;
                }
                arrayList.add(ClockMsg.ClockCityListResponse.ClockCityInfo.newBuilder().setClockCityId(worldClockCityData.getCityId()).setClockName(worldClockCityData.getCityName()).setClockTimezone(worldClockCityData.getTimezoneId()).setClockSortPos(i).setClockOffset(utcOffsetSeconds).build());
            }
            lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, 11, ClockMsg.ClockCityListResponse.newBuilder().addAllClockCityList(arrayList).build().toByteArray()));
        } catch (Exception e) {
            o75.b("ThirdWorldClockController", "[sendLocalDataToWatch] --> " + e.getMessage());
        }
    }

    public final void i(ClockMsg.ClockCityListResponse clockCityListResponse) {
        if (clockCityListResponse == null) {
            o75.b("ThirdWorldClockController", "[syncDataFromWatch] --> response is null");
            return;
        }
        List<ClockMsg.ClockCityListResponse.ClockCityInfo> clockCityListList = clockCityListResponse.getClockCityListList();
        ArrayList arrayList = new ArrayList();
        Iterator<ClockMsg.ClockCityListResponse.ClockCityInfo> it = clockCityListList.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        arrayList.sort(Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.ebn
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((WorldClockCityData) obj).getSortPos();
            }
        }));
        WorldClockRepository.a.l(arrayList);
        j();
        WorldClockMainApi.h(arrayList);
    }

    public final void j() {
        pa3.b(this.a, System.currentTimeMillis());
    }
}
