package com.heytap.health.watch.calendar.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.service.CalendarApi;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/calendar/receiver/CalendarPermissionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarPermissionReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarPermissionReceiver.kt\ncom/heytap/health/watch/calendar/receiver/CalendarPermissionReceiver\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,54:1\n371#2,2:55\n379#2,6:57\n374#2,3:63\n*S KotlinDebug\n*F\n+ 1 CalendarPermissionReceiver.kt\ncom/heytap/health/watch/calendar/receiver/CalendarPermissionReceiver\n*L\n33#1:55,2\n34#1:57,6\n33#1:63,3\n*E\n"})
/* loaded from: classes2.dex */
public final class CalendarPermissionReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/calendar/receiver/CalendarPermissionReceiver$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)V", "", "TAG", "Ljava/lang/String;", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.calendar.receiver.CalendarPermissionReceiver$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.op.smartwear.native.calendar.RECEIVER");
            LocalBroadcastManager.getInstance(context).registerReceiver(new CalendarPermissionReceiver(), intentFilter);
        }

        public Companion() {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual("com.op.smartwear.native.calendar.RECEIVER", intent.getAction())) {
            f2b.o("CalHealth.CPR", "OOBE BroadCast Receiver.");
            if (!el2.a.h()) {
                el2.l(false);
                return;
            }
            try {
                ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
                if (iCalendarSyncB != null) {
                    iCalendarSyncB.onAction(1);
                }
            } catch (RemoteException e) {
                f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
            }
        }
    }
}
