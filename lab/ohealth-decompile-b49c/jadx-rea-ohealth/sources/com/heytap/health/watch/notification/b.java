package com.heytap.health.watch.notification;

import android.annotation.SuppressLint;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.notification.INotificationMainAidl;
import com.heytap.health.watch.notification.b;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/notification/b;", "", "<init>", "()V", "", "status", "", "e", "(Z)V", "d", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback;", "callback", "b", "(Lcom/heytap/health/watch/notification/INotificationBooleanCallback;)V", "c", "Lcom/heytap/health/watch/notification/b$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/b$a;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/notification/b$a;", "", "Lcom/heytap/health/watch/notification/INotificationMainAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationMainAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@Nullable INotificationMainAidl service);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.b$b, reason: collision with other inner class name */
    public static final class C0413b<T> implements a04 {
        public final /* synthetic */ a i;

        public C0413b(a aVar) {
            this.i = aVar;
        }

        public static final INotificationMainAidl c(IBinder iBinder) {
            return INotificationMainAidl.Stub.asInterface(iBinder);
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.i.a((INotificationMainAidl) ClientManager.getInstance().getBuildService("notification_main_aidl", new ClientManager.a() { // from class: com.oplus.aiunit.vision.tyc
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return b.C0413b.c(iBinder);
                }
            }));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public static final c<T> i = new c<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.v("NTF_TransportApis", "getService: " + it.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/b$d", "Lcom/heytap/health/watch/notification/b$a;", "Lcom/heytap/health/watch/notification/INotificationMainAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationMainAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements a {
        public final /* synthetic */ INotificationBooleanCallback a;

        public d(INotificationBooleanCallback iNotificationBooleanCallback) {
            this.a = iNotificationBooleanCallback;
        }

        @Override // com.heytap.health.watch.notification.b.a
        public void a(INotificationMainAidl service) {
            if (service != null) {
                try {
                    service.getWearOSNotificationListenerStatus(this.a);
                } catch (RemoteException e) {
                    f2b.g("NTF_MainApis", "[getWearOSNotificationListenerStatus] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/b$e", "Lcom/heytap/health/watch/notification/b$a;", "Lcom/heytap/health/watch/notification/INotificationMainAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationMainAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements a {
        public final /* synthetic */ INotificationBooleanCallback a;

        public e(INotificationBooleanCallback iNotificationBooleanCallback) {
            this.a = iNotificationBooleanCallback;
        }

        @Override // com.heytap.health.watch.notification.b.a
        public void a(INotificationMainAidl service) {
            if (service != null) {
                try {
                    service.requestWearOSNotificationListener(this.a);
                } catch (RemoteException e) {
                    f2b.g("NTF_MainApis", "[requestWearOSNotificationListener] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/b$f", "Lcom/heytap/health/watch/notification/b$a;", "Lcom/heytap/health/watch/notification/INotificationMainAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationMainAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements a {
        @Override // com.heytap.health.watch.notification.b.a
        public void a(INotificationMainAidl service) {
            if (service != null) {
                try {
                    service.syncWearOSSwitchesStatusToStub();
                } catch (RemoteException e) {
                    f2b.g("NTF_MainApis", "[syncWearOSSwitchesStatusToStub] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/b$g", "Lcom/heytap/health/watch/notification/b$a;", "Lcom/heytap/health/watch/notification/INotificationMainAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationMainAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements a {
        public final /* synthetic */ boolean a;

        public g(boolean z) {
            this.a = z;
        }

        @Override // com.heytap.health.watch.notification.b.a
        public void a(INotificationMainAidl service) {
            if (service != null) {
                try {
                    service.toggleWearOSNotificationListener(this.a);
                } catch (RemoteException e) {
                    f2b.g("NTF_MainApis", "[toggleWearOSNotificationListener] --> " + e.getMessage());
                }
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public final void a(a callback) {
        ocd.d0(Boolean.TRUE).D0(mqh.d()).h0(mqh.d()).b(new C0413b(callback), c.i);
    }

    public final void b(@NotNull INotificationBooleanCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        a(new d(callback));
    }

    public final void c(@NotNull INotificationBooleanCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        a(new e(callback));
    }

    public final void d() {
        a(new f());
    }

    public final void e(boolean status) {
        a(new g(status));
    }
}
