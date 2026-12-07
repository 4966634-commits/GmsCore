package com.heytap.health.watch.commonsync;

import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.userevent.UserEventProto$UserEvent;
import com.heytap.health.protocol.userevent.UserEventProto$UserEventList;
import com.heytap.health.protocol.userevent.UserEventProto$UserEventResult;
import com.heytap.health.protocol.userevent.UserEventProto$UserEventResultList;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g66;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

@Route(path = "/user_event/control")
/* loaded from: classes2.dex */
public final class DeviceUserEvent$DeviceUserEventHandler extends DMIMessageHandler {

    public class a extends yv0<z2h<UserDeviceInfo>> {
        public final /* synthetic */ MessageEvent i;

        public a(MessageEvent messageEvent) {
            this.i = messageEvent;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(z2h<UserDeviceInfo> z2hVar) {
            UserDeviceInfo userDeviceInfoB = z2hVar.b();
            if (userDeviceInfoB != null) {
                DeviceUserEvent$DeviceUserEventHandler.this.p4(userDeviceInfoB, this.i);
            }
        }
    }

    public class b implements d {
        public final /* synthetic */ MessageEvent a;
        public final /* synthetic */ UserDeviceInfo b;

        public b(MessageEvent messageEvent, UserDeviceInfo userDeviceInfo) {
            this.a = messageEvent;
            this.b = userDeviceInfo;
        }

        @Override // com.heytap.health.watch.commonsync.DeviceUserEvent$DeviceUserEventHandler.d
        public void a() {
            DeviceUserEvent$DeviceUserEventHandler.this.m4(this.a, this.b);
        }

        @Override // com.heytap.health.watch.commonsync.DeviceUserEvent$DeviceUserEventHandler.d
        public void b(boolean z) {
            if (z) {
                DeviceUserEvent$DeviceUserEventHandler.this.m4(this.a, this.b);
            } else {
                DeviceUserEvent$DeviceUserEventHandler.this.q4(this.a, this.b);
            }
        }
    }

    public class c extends yv0<CommonBackBean> {
        public final /* synthetic */ d i;

        public c(d dVar) {
            this.i = dVar;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.o("DeviceUserEvent", "getExperience errorCode:" + commonBackBean.getErrorCode());
            if (commonBackBean.getErrorCode() != 0) {
                d dVar = this.i;
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
            }
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (bwa.a(arrayList)) {
                f2b.o("DeviceUserEvent", "getExperience empty");
                d dVar2 = this.i;
                if (dVar2 != null) {
                    dVar2.b(true);
                    return;
                }
                return;
            }
            boolean zEquals = TextUtils.equals(((UserPreference) arrayList.get(0)).getValue(), "1");
            f2b.o("DeviceUserEvent", "getExperience:" + zEquals);
            d dVar3 = this.i;
            if (dVar3 != null) {
                dVar3.b(zEquals);
            }
        }
    }

    public interface d {
        void a();

        void b(boolean z);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        f2b.c("DeviceUserEvent", "onMessageReceived(), messageEvent = " + messageEvent);
        if (1 == messageEvent.getCommandId()) {
            lo4.managerApi.l(str).n().subscribe(new a(messageEvent));
        }
    }

    public final void m4(MessageEvent messageEvent, UserDeviceInfo userDeviceInfo) {
        f2b.c("DeviceUserEvent", "doReport(), deviceInfo = " + userDeviceInfo);
        HashMap map = new HashMap(4);
        if (userDeviceInfo != null) {
            map.put("device_model", userDeviceInfo.getModel());
            map.put("device_sku", userDeviceInfo.getSkuCode());
            map.put("device_sn", userDeviceInfo.getDeviceSn());
            if (g66.a(userDeviceInfo.getMac()).E0()) {
                map.put("device_soft_version", userDeviceInfo.getOtaVersion());
            } else {
                map.put("device_soft_version", userDeviceInfo.getFirmwareVersion());
            }
            if (!TextUtils.isEmpty(userDeviceInfo.getGuid())) {
                map.put("device_guid", userDeviceInfo.getGuid());
            }
        }
        try {
            UserEventProto$UserEventResultList.Builder builderNewBuilder = UserEventProto$UserEventResultList.newBuilder();
            for (UserEventProto$UserEvent userEventProto$UserEvent : UserEventProto$UserEventList.parseFrom(messageEvent.getData()).getEventList()) {
                HashMap map2 = new HashMap(userEventProto$UserEvent.getValuesMap());
                map2.putAll(map);
                map2.put("device_event_time", Long.valueOf(userEventProto$UserEvent.getUtcTimeMs()));
                u1o.i(userEventProto$UserEvent.getEventCategory(), userEventProto$UserEvent.getEventName(), map2);
                builderNewBuilder.addEvent(UserEventProto$UserEventResult.newBuilder().setUtcTimeMs(userEventProto$UserEvent.getUtcTimeMs()).setSuccess(true));
                f2b.c("DeviceUserEvent", "doReport(), userEvent = " + userEventProto$UserEvent);
            }
            lo4.devicePrimary.messageApi.b(new MessageEvent(30, 1, builderNewBuilder.build().toByteArray()));
        } catch (InvalidProtocolBufferException e) {
            f2b.g("DeviceUserEvent", "doReport(): " + e.getMessage());
        }
    }

    public final int n4(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            Matcher matcher = Pattern.compile("[a-zA-Z].\\d{2}_\\d{4}").matcher(str);
            if (matcher.find()) {
                int iStart = matcher.start();
                String[] strArrSplit = str.substring(iStart, (matcher.end() - iStart) + iStart).split("_");
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue() | (Integer.valueOf(strArrSplit[0].split("\\.")[1]).intValue() << 16);
                f2b.c("DeviceUserEvent", "version:" + ((iIntValue >> 16) & 65535) + " " + (iIntValue & 65535));
                return iIntValue;
            }
        } catch (Exception e) {
            f2b.g("DeviceUserEvent", "getFirmwareVersion error:" + e.getMessage());
        }
        return 0;
    }

    public final void o4(String str, d dVar) {
        SportHealthDataAPI.getInstance().getUserPreference(hnh.l().t(bm.a().getSsoid()), str + "/" + SportHealthSetting.EXPERIENCE_PLAN).D0(pz8.a()).subscribe(new c(dVar));
    }

    public final void p4(UserDeviceInfo userDeviceInfo, MessageEvent messageEvent) {
        if (((Boolean) ur5.e(userDeviceInfo.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.d66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DeviceModel deviceModel = (DeviceModel) obj;
                return Boolean.valueOf(deviceModel.I7() || deviceModel.M());
            }
        })).booleanValue()) {
            m4(messageEvent, userDeviceInfo);
            return;
        }
        int iN4 = n4(userDeviceInfo.getFirmwareVersion());
        if (iN4 > 131258 || iN4 == 0) {
            m4(messageEvent, userDeviceInfo);
        } else {
            o4(userDeviceInfo.getMac(), new b(messageEvent, userDeviceInfo));
        }
    }

    public final void q4(MessageEvent messageEvent, UserDeviceInfo userDeviceInfo) {
        try {
            UserEventProto$UserEventResultList.Builder builderNewBuilder = UserEventProto$UserEventResultList.newBuilder();
            for (UserEventProto$UserEvent userEventProto$UserEvent : UserEventProto$UserEventList.parseFrom(messageEvent.getData()).getEventList()) {
                builderNewBuilder.addEvent(UserEventProto$UserEventResult.newBuilder().setUtcTimeMs(userEventProto$UserEvent.getUtcTimeMs()).setSuccess(true));
                f2b.c("DeviceUserEvent", "userExperienceCloseReport(), userEvent = " + userEventProto$UserEvent);
            }
            lo4.devicePrimary.messageApi.b(new MessageEvent(30, 1, builderNewBuilder.build().toByteArray()));
        } catch (Exception e) {
            f2b.g("DeviceUserEvent", "userExperienceCloseReport error:" + e.getMessage());
        }
    }
}
