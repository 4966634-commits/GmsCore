package com.heytap.health.watch.calendar;

import android.app.Application;
import android.os.RemoteException;
import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.calendar.CalendarMainInitializer;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.receiver.CalendarPermissionReceiver;
import com.heytap.health.watch.calendar.service.CalendarApi;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.zde;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watch/calendar/CalendarMainInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configProcess", "()I", "", "init", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarMainInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarMainInitializer.kt\ncom/heytap/health/watch/calendar/CalendarMainInitializer\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,51:1\n379#2,6:52\n*S KotlinDebug\n*F\n+ 1 CalendarMainInitializer.kt\ncom/heytap/health/watch/calendar/CalendarMainInitializer\n*L\n45#1:52,6\n*E\n"})
/* loaded from: classes2.dex */
public final class CalendarMainInitializer extends y6a {

    @NotNull
    private static final String TAG = "CalHealth.MainInit";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1() {
        if (!lo4.managerApi.isCurrentConnected()) {
            f2b.o(TAG, "onPermMsgChanged() no connect");
            return;
        }
        el2 el2Var = el2.a;
        try {
            ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
            if (iCalendarSyncB != null) {
                iCalendarSyncB.onAction(2);
            }
        } catch (RemoteException e) {
            f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        f2b.o(TAG, "CalendarMainInitializer init");
        CalendarPermissionReceiver.Companion companion = CalendarPermissionReceiver.INSTANCE;
        Application mApplication = this.mApplication;
        Intrinsics.checkNotNullExpressionValue(mApplication, "mApplication");
        companion.a(mApplication);
        if (zde.j(11, "android.permission.READ_CALENDAR") && zde.j(11, "android.permission.WRITE_CALENDAR")) {
            ThreadUtils.doInBackground("CalendarMainInit", new Runnable() { // from class: com.oplus.aiunit.vision.wl2
                @Override // java.lang.Runnable
                public final void run() {
                    CalendarMainInitializer.init$lambda$1();
                }
            });
        }
    }
}
