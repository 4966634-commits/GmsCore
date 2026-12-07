package com.heytap.health.watch.calendar.service;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.calendar.aidl.ICalendarMainSync;
import com.heytap.health.watch.calendar.service.CalendarMainApi;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.vo9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/calendar/service/CalendarMainApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/watch/calendar/aidl/ICalendarMainSync;", "<init>", "()V", "f", "()Lcom/heytap/health/watch/calendar/aidl/ICalendarMainSync;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/calendar/aidl/ICalendarMainSync$Stub;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/watch/calendar/aidl/ICalendarMainSync$Stub;", "mBinder", "j", "Companion", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalendarMainApi implements vo9<ICalendarMainSync> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vl2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalendarMainApi.g();
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/calendar/service/CalendarMainApi$Companion;", "", "<init>", "()V", "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "", "TAG", "Ljava/lang/String;", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(boolean result) {
            BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalendarMainApi$Companion$oobeSyncFinish$1(result, null), 3, null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.watch.calendar.service.CalendarMainApi$mBinder$2$1] */
    public static final CalendarMainApi$mBinder$2$1 g() {
        return new ICalendarMainSync.Stub() { // from class: com.heytap.health.watch.calendar.service.CalendarMainApi$mBinder$2$1
            @Override // com.heytap.health.watch.calendar.aidl.ICalendarMainSync
            public void oobeSyncFinish(boolean result) {
                f2b.o("CalHealth.CalendarMainApi", "oobeSyncFinish result " + result);
                Intent intent = new Intent("com.op.smartwear.public.wearable.RECEIVER");
                intent.putExtra("native_sync_action", "com.op.smartwear.native.calendar.RECEIVER");
                intent.putExtra("native_sync_result", result);
                LocalBroadcastManager.getInstance(jf8.a()).sendBroadcast(intent);
            }
        };
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ICalendarMainSync.Stub e() {
        return (ICalendarMainSync.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ICalendarMainSync c() {
        return e();
    }
}
