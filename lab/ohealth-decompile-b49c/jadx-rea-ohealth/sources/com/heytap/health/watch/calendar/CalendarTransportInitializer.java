package com.heytap.health.watch.calendar;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.calendar.manager.CalSyncDispatcher;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/calendar/CalendarTransportInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configProcess", "()I", "", "init", "configPriority", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalendarTransportInitializer extends y6a {

    @NotNull
    public static final String TAG = "CalHealth.CalendarTransportInitializer";

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        f2b.o(TAG, "CalendarTransportInitializer init");
        lo4.devicePrimary.messageApi.c(18, "/calendar/CalendarMessageReceiver");
        CalSyncDispatcher.a.h();
    }
}
