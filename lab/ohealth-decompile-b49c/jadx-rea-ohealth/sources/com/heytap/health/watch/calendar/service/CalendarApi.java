package com.heytap.health.watch.calendar.service;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.aidl.ICalendarSyncListener;
import com.heytap.health.watch.calendar.manager.CalSyncDispatcher;
import com.heytap.health.watch.calendar.service.CalendarApi;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.vo9;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watch/calendar/service/CalendarApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/watch/calendar/aidl/ICalendarSync;", "<init>", "()V", "Lcom/heytap/health/watch/calendar/aidl/ICalendarSync$Stub;", "g", "()Lcom/heytap/health/watch/calendar/aidl/ICalendarSync$Stub;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/os/RemoteCallbackList;", "Lcom/heytap/health/watch/calendar/aidl/ICalendarSyncListener;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/os/RemoteCallbackList;", "mCallbackList", "j", "Lkotlin/Lazy;", "f", "mBinder", "k", "Companion", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalendarApi implements vo9<ICalendarSync> {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<ICalendarSyncListener> mCallbackList = new RemoteCallbackList<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pl2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalendarApi.h(this.i);
        }
    });

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watch/calendar/service/CalendarApi$Companion;", "", "<init>", "()V", "Lcom/heytap/health/watch/calendar/aidl/ICalendarSync;", "b", "()Lcom/heytap/health/watch/calendar/aidl/ICalendarSync;", "", "f", "", "errorCode", "d", "(I)V", "", "TAG", "Ljava/lang/String;", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final ICalendarSync c(IBinder iBinder) {
            return ICalendarSync.Stub.asInterface(iBinder);
        }

        public static /* synthetic */ void e(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            companion.d(i);
        }

        @JvmStatic
        @Nullable
        public final ICalendarSync b() {
            return (ICalendarSync) ClientManager.getInstance().getBuildService("api_provider_calendar", new ClientManager.a() { // from class: com.oplus.aiunit.vision.ql2
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return CalendarApi.Companion.c(iBinder);
                }
            });
        }

        @JvmStatic
        public final void d(int errorCode) {
            BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalendarApi$Companion$onSyncFail$1(errorCode, null), 3, null);
            CalSyncDispatcher.a.p();
        }

        @JvmStatic
        public final void f() {
            BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalendarApi$Companion$onSyncSuccess$1(null), 3, null);
            CalSyncDispatcher.a.p();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.watch.calendar.service.CalendarApi$mBinder$2$1] */
    public static final CalendarApi$mBinder$2$1 h(final CalendarApi calendarApi) {
        return new ICalendarSync.Stub() { // from class: com.heytap.health.watch.calendar.service.CalendarApi$mBinder$2$1
            private final void onSyncing() {
                try {
                    int iBeginBroadcast = this.this$0.mCallbackList.beginBroadcast();
                    f2b.o("CalHealth.CalendarApi", "onSyncing listener count " + iBeginBroadcast);
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        ((ICalendarSyncListener) this.this$0.mCallbackList.getBroadcastItem(i)).onSyncing();
                    }
                    this.this$0.mCallbackList.finishBroadcast();
                } catch (Exception e) {
                    f2b.g("CalHealth.CalendarApi", "onSyncing:" + e.getMessage());
                }
            }

            @Override // com.heytap.health.watch.calendar.aidl.ICalendarSync
            public void addSyncListener(ICalendarSyncListener listener) {
                if (listener != null) {
                    this.this$0.mCallbackList.register(listener);
                    if (CalSyncDispatcher.a.i()) {
                        onSyncing();
                    }
                }
            }

            @Override // com.heytap.health.watch.calendar.aidl.ICalendarSync
            public void onAction(int action) {
                f2b.o("CalHealth.CalendarApi", "onAction action " + action);
                if (action == 1) {
                    CalSyncDispatcher.a.n();
                    return;
                }
                if (action == 2) {
                    CalSyncDispatcher.a.o();
                    return;
                }
                if (action == 3) {
                    CalSyncDispatcher.a.l();
                    return;
                }
                if (action == 4) {
                    onSyncing();
                    return;
                }
                if (action != 5) {
                    return;
                }
                try {
                    int iBeginBroadcast = this.this$0.mCallbackList.beginBroadcast();
                    f2b.o("CalHealth.CalendarApi", "CMD_SYNC_SUCCESS listener count " + iBeginBroadcast);
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        ((ICalendarSyncListener) this.this$0.mCallbackList.getBroadcastItem(i)).onSyncSuccess();
                    }
                    this.this$0.mCallbackList.finishBroadcast();
                } catch (Exception e) {
                    f2b.g("CalHealth.CalendarApi", "CMD_SYNC_SUCCESS:" + e.getMessage());
                }
            }

            @Override // com.heytap.health.watch.calendar.aidl.ICalendarSync
            public void onSyncFail(int errorCode) {
                try {
                    int iBeginBroadcast = this.this$0.mCallbackList.beginBroadcast();
                    f2b.o("CalHealth.CalendarApi", "onSyncFail listener count " + iBeginBroadcast + " errorCode " + errorCode);
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        ((ICalendarSyncListener) this.this$0.mCallbackList.getBroadcastItem(i)).onSyncFail(errorCode);
                    }
                    this.this$0.mCallbackList.finishBroadcast();
                } catch (Exception e) {
                    f2b.g("CalHealth.CalendarApi", "onSyncFail:" + e.getMessage());
                }
            }

            @Override // com.heytap.health.watch.calendar.aidl.ICalendarSync
            public void removeSyncListener(ICalendarSyncListener listener) {
                if (listener != null) {
                    this.this$0.mCallbackList.unregister(listener);
                }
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

    public final ICalendarSync.Stub f() {
        return (ICalendarSync.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ICalendarSync.Stub c() {
        return f();
    }
}
