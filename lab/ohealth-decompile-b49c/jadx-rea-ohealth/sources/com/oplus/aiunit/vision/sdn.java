package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonsync.service.CommonSyncMainApi;
import com.heytap.wearable.devicemanager.bean.PreferenceProvider;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.zone.ZoneOffsetTransition;
import java.time.zone.ZoneRules;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003J1\u0010\u001f\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/sdn;", "", "<init>", "()V", "", "syncType", "", "f", "(I)V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "commandId", "c", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "", "syncResult", "g", "(IZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "messageEvent", "d", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "b", "", "zoneIdStr", "Ljava/util/ArrayList;", "Lcom/heytap/wearable/devicemanager/bean/PreferenceProvider$city_saving_offset;", "Lkotlin/collections/ArrayList;", "list", "e", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class sdn {
    public final void a() {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        PreferenceProvider.req_update_sys_time_t req_update_sys_time_tVarBuild = PreferenceProvider.req_update_sys_time_t.newBuilder().setTime((int) (System.currentTimeMillis() / 1000)).setTimezone((timeZone.getOffset(System.currentTimeMillis()) / 1000) / 60).setTimezoneId(timeZone.getID()).build();
        byte[] byteArray = req_update_sys_time_tVarBuild.toByteArray();
        f2b.o("TimeHandler", "[dealAskSync] --> " + req_update_sys_time_tVarBuild);
        lo4.devicePrimary.messageApi.b(new MessageEvent(1, 114, byteArray));
    }

    public final void b() {
        try {
            ArrayList<PreferenceProvider.city_saving_offset> arrayList = new ArrayList<>();
            PreferenceProvider.city_list_saving_info.Builder builderNewBuilder = PreferenceProvider.city_list_saving_info.newBuilder();
            e(TimeZone.getDefault().getID(), arrayList);
            builderNewBuilder.addAllCity(arrayList);
            PreferenceProvider.city_list_saving_info city_list_saving_infoVarBuild = builderNewBuilder.build();
            f2b.o("TimeHandler", "[dealLocalZoneTransition] --> " + city_list_saving_infoVarBuild);
            lo4.devicePrimary.messageApi.b(new MessageEvent(1, 135, city_list_saving_infoVarBuild.toByteArray()));
        } catch (Exception e) {
            f2b.o("TimeHandler", "[dealLocalZoneTransition] --> err=" + e.getMessage());
        }
    }

    public abstract void c(@Nullable MessageEvent event, int commandId);

    public final void d(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        try {
            PreferenceProvider.city_info from = PreferenceProvider.city_info.parseFrom(messageEvent.getData());
            PreferenceProvider.city_list_saving_info.Builder builderNewBuilder = PreferenceProvider.city_list_saving_info.newBuilder();
            ArrayList<PreferenceProvider.city_saving_offset> arrayList = new ArrayList<>();
            Iterator<String> it = from.getZoneIdList().iterator();
            while (it.hasNext()) {
                e(it.next(), arrayList);
            }
            builderNewBuilder.addAllCity(arrayList);
            PreferenceProvider.city_list_saving_info city_list_saving_infoVarBuild = builderNewBuilder.build();
            f2b.o("TimeHandler", "[dealZoneTransition] --> " + city_list_saving_infoVarBuild);
            lo4.devicePrimary.messageApi.b(new MessageEvent(1, 128, city_list_saving_infoVarBuild.toByteArray()));
        } catch (Exception e) {
            f2b.o("TimeHandler", "[dealZoneTransition] --> err=" + e.getMessage());
        }
    }

    public final void e(String zoneIdStr, ArrayList<PreferenceProvider.city_saving_offset> list) {
        try {
            ZoneId zoneId = TimeZone.getTimeZone(zoneIdStr).toZoneId();
            ZoneRules rules = zoneId.getRules();
            ZoneOffsetTransition zoneOffsetTransitionNextTransition = rules.nextTransition(Instant.now(Clock.system(zoneId)));
            PreferenceProvider.city_saving_offset.Builder builderNewBuilder = PreferenceProvider.city_saving_offset.newBuilder();
            builderNewBuilder.setZoneId(zoneIdStr);
            if (zoneOffsetTransitionNextTransition == null) {
                builderNewBuilder.setTransition(0);
            } else {
                builderNewBuilder.setTransition((int) zoneOffsetTransitionNextTransition.toEpochSecond());
                builderNewBuilder.setTransitionOffset((int) zoneOffsetTransitionNextTransition.getDuration().getSeconds());
                builderNewBuilder.setTransitionEnd((int) rules.nextTransition(Instant.ofEpochSecond(zoneOffsetTransitionNextTransition.toEpochSecond())).toEpochSecond());
            }
            builderNewBuilder.setCurOffset(rules.getOffset(Instant.now(Clock.system(zoneId))).getTotalSeconds());
            list.add(builderNewBuilder.build());
        } catch (Exception e) {
            f2b.o("TimeHandler", "[dealLocalZoneTransition] --> " + e.getMessage());
        }
    }

    public abstract void f(int syncType);

    public final void g(int commandId, boolean syncResult) {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (c0f.c(contextA)) {
            p75.b("TimeHandler", "[sendOOBEBroadcast] notify oobe sync status ,commandId = " + commandId + " syncResult = " + syncResult);
            CommonSyncMainApi.INSTANCE.a(commandId, syncResult);
        }
    }

    public final void h() {
        f2b.o("TimeHandler", "[syncTimeInterval] --> requestSyncTime");
        f(1);
    }

    public final void i() {
        f2b.o("TimeHandler", "[syncTimeOnDeviceConnected] --> requestSyncTime");
        f(1);
    }
}
