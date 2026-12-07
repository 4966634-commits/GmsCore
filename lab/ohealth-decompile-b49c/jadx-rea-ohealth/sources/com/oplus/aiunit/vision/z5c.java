package com.oplus.aiunit.vision;

import com.heytap.health.watch.calendar.proto.Proto;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes2.dex */
public class z5c {

    public static class a {
        public static final z5c a = new z5c();
    }

    public static z5c b() {
        return a.a;
    }

    public void c(Proto.CalendarInfo calendarInfo) {
        if (calendarInfo == null || !lo4.managerApi.isCurrentConnected()) {
            f2b.o("CalHealth.MSC", "sendCalendarMessage:device is not connected.");
            return;
        }
        f2b.c("CalHealth.MSC", "sendCalendarInfoMessage info=" + calendarInfo);
        MessageEvent messageEvent = new MessageEvent(18, calendarInfo.getCommandId(), calendarInfo.toByteArray());
        f2b.o("CalHealth.MSC", "messageEvent cid=" + messageEvent.getCommandId());
        h(messageEvent, new jp4.b() { // from class: com.oplus.aiunit.vision.x5c
            @Override // com.oplus.aiunit.vision.jp4.b
            public final void a(boolean z, int i) {
                f2b.o("CalHealth.MSC", "sendCalendarInfoMessage status:" + i);
            }
        });
    }

    public void d() {
        if (lo4.managerApi.isCurrentConnected()) {
            f2b.o("CalHealth.MSC", "sendClearWatchData");
            Proto.CommandClearInfo commandClearInfoBuild = Proto.CommandClearInfo.newBuilder().setRequestTime(System.currentTimeMillis()).build();
            f2b.c("CalHealth.MSC", "sendClearWatchData commandClearInfo " + commandClearInfoBuild);
            g(new MessageEvent(18, 29, commandClearInfoBuild.toByteArray()));
        }
    }

    public void e() {
        if (lo4.managerApi.isCurrentConnected()) {
            f2b.o("CalHealth.MSC", "sendPhoneRequestEnd");
            Proto.CommandSyncInfo commandSyncInfoBuild = Proto.CommandSyncInfo.newBuilder().setSyncFlag(0).setRequestTime(System.currentTimeMillis()).build();
            f2b.c("CalHealth.MSC", "sendPhoneRequestEnd commandSyncInfo " + commandSyncInfoBuild);
            g(new MessageEvent(18, 27, commandSyncInfoBuild.toByteArray()));
        }
    }

    public void f(int i) {
        if (lo4.managerApi.isCurrentConnected()) {
            f2b.o("CalHealth.MSC", "sendPhoneRequestSync syncFlag is " + i);
            Proto.CommandSyncInfo commandSyncInfoBuild = Proto.CommandSyncInfo.newBuilder().setSyncFlag(i).setRequestTime(System.currentTimeMillis()).build();
            f2b.c("CalHealth.MSC", "CommandSyncInfo commandSyncInfo" + commandSyncInfoBuild);
            g(new MessageEvent(18, 26, commandSyncInfoBuild.toByteArray()));
        }
    }

    public final void g(MessageEvent messageEvent) {
        f2b.o("CalHealth.MSC", "sendReallyMessage " + messageEvent);
        lo4.devicePrimary.messageApi.b(messageEvent);
    }

    public final void h(MessageEvent messageEvent, jp4.b bVar) {
        f2b.o("CalHealth.MSC", "sendReallyMessage " + messageEvent);
        lo4.devicePrimary.messageApi.d(messageEvent, bVar);
    }

    public void i(int i) {
        if (lo4.managerApi.isCurrentConnected()) {
            f2b.o("CalHealth.MSC", "sendWatchSynFlag syncFlag is " + i);
            Proto.CommandSyncInfo commandSyncInfoBuild = Proto.CommandSyncInfo.newBuilder().setSyncFlag(i).setRequestTime(System.currentTimeMillis()).build();
            f2b.c("CalHealth.MSC", "sendWatchSynFlag commandSyncInfo " + commandSyncInfoBuild);
            g(new MessageEvent(18, 23, commandSyncInfoBuild.toByteArray()));
        }
    }

    public z5c() {
    }
}
