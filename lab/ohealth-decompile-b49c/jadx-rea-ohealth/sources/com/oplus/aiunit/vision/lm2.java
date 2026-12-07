package com.oplus.aiunit.vision;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.calendar.manager.CalSyncDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/lm2;", "Landroid/database/ContentObserver;", "Landroid/os/Handler;", "handler", "<init>", "(Landroid/os/Handler;)V", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarObserver.kt\ncom/heytap/health/watch/calendar/observer/CalendarObserver\n+ 2 CalendarObserver.kt\ncom/heytap/health/watch/calendar/observer/CalendarObserver$ensureDevice$1\n*L\n1#1,53:1\n38#1,7:54\n46#1,3:62\n40#2:61\n*S KotlinDebug\n*F\n+ 1 CalendarObserver.kt\ncom/heytap/health/watch/calendar/observer/CalendarObserver\n*L\n30#1:54,7\n30#1:62,3\n30#1:61\n*E\n"})
/* loaded from: classes2.dex */
public final class lm2 extends ContentObserver {
    public lm2(@Nullable Handler handler) {
        super(handler);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange, @Nullable Uri uri) {
        super.onChange(selfChange, uri);
        if (uri == null) {
            f2b.g("CalHealth.CalendarObserver", "[onChange] --> data change, uri is null");
            return;
        }
        f2b.o("CalHealth.CalendarObserver", "onChange data change, uri=" + uri);
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isCurrentConnected() || ip4Var.isStubModule()) {
            f2b.g("CalHealth.CalendarObserver", "ensureDevice unSupport");
        } else {
            CalSyncDispatcher.a.k();
        }
    }
}
