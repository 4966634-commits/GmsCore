package com.oplus.aiunit.vision;

import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/y5a;", "", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/oplus/aiunit/vision/bxc;", "converter", "", "b", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/bxc;)V", "Lcom/oplus/aiunit/vision/no2;", DBTableConstants.BreathRateTable.CONFIG, "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/bxc;Lcom/oplus/aiunit/vision/no2;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "tag", "", "", "Ljava/util/Map;", "lastTimeMap", "Lcom/oplus/aiunit/vision/no2;", "", "d", "Ljava/util/List;", "supportApps", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class y5a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_IncomingCall";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Long> lastTimeMap = new LinkedHashMap();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CallConfig config = new CallConfig(null, false, 0, 7, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> supportApps = CollectionsKt.listOf((Object[]) new String[]{"jp.naver.line.android", "com.tencent.mm", "com.whatsapp", "com.facebook.orca", "com.alibaba.android.rimet", "com.viber.voip", "com.zing.zalo"});

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/y5a$a", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements jp4.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            f2b.o(y5a.this.tag, "sendIncomingCallMessage: " + success);
        }
    }

    public final void b(@NotNull HealthNotificationBean hnb, @NotNull bxc converter) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(converter, "converter");
        if ((hnb.getOrigin() instanceof StatusBarNotification) && this.supportApps.contains(hnb.getPackageName())) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            String str = ((StatusBarNotification) origin).getNotification().category;
            f2b.o(this.tag, "distinguish: " + hnb.getPackageName() + " " + hnb.getFlags() + " " + hnb.getChannelId() + " " + str);
            if (Intrinsics.areEqual(str, this.config.getCategory())) {
                c(hnb, converter, this.config);
            }
        }
    }

    public final void c(HealthNotificationBean hnb, bxc converter, CallConfig config) {
        com.heytap.health.watch.notification.impl.whitelist.a aVar = com.heytap.health.watch.notification.impl.whitelist.a.a;
        boolean zL = aVar.l("main_switch");
        f2b.o(this.tag, "sendIncomingCallMessage: mainSwitch=" + zL);
        if (zL) {
            boolean zL2 = aVar.l(hnb.getPackageName());
            f2b.o(this.tag, "sendIncomingCallMessage: package=" + zL2);
            if (zL2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.lastTimeMap.get(hnb.getPackageName());
                if (jCurrentTimeMillis - (l != null ? l.longValue() : 0L) <= 800) {
                    f2b.o(this.tag, "sendIncomingCallMessage: double, ignore");
                    return;
                }
                this.lastTimeMap.put(hnb.getPackageName(), Long.valueOf(jCurrentTimeMillis));
                MessageEvent messageEventE = converter.e(hnb, config);
                if (messageEventE != null) {
                    lo4.deviceMultiple.messageApi.i(lo4.managerApi.m(), messageEventE, new a());
                }
            }
        }
    }
}
