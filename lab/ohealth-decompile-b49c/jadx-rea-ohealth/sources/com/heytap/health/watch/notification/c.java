package com.heytap.health.watch.notification;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.notification.INotificationAidl;
import com.heytap.health.watch.notification.c;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watch/notification/c;", "", "<init>", "()V", "", "packageName", "", "status", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback;", "callback", "", "f", "(Ljava/lang/String;ZLcom/heytap/health/watch/notification/INotificationBooleanCallback;)V", "e", "Lcom/heytap/health/watch/notification/INotificationDataCallback;", "d", "(Ljava/lang/String;Lcom/heytap/health/watch/notification/INotificationDataCallback;)V", "b", "(Lcom/heytap/health/watch/notification/INotificationDataCallback;)V", "Landroid/os/Bundle;", "data", "g", "(Landroid/os/Bundle;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/notification/c$a;", "c", "(Lcom/heytap/health/watch/notification/c$a;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class c {

    @NotNull
    public static final c a = new c();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/notification/c$a;", "", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@Nullable INotificationAidl service);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/c$b", "Lcom/heytap/health/watch/notification/c$a;", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements a {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.heytap.health.watch.notification.c.a
        public void a(INotificationAidl service) {
            if (service != null) {
                try {
                    service.dismissFluidByPackage(this.a);
                } catch (RemoteException e) {
                    f2b.g("NTF_TransportApis", "[dismissFluidByPackage] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/c$c", "Lcom/heytap/health/watch/notification/c$a;", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.c$c, reason: collision with other inner class name */
    public static final class C0414c implements a {
        public final /* synthetic */ INotificationDataCallback a;

        public C0414c(INotificationDataCallback iNotificationDataCallback) {
            this.a = iNotificationDataCallback;
        }

        @Override // com.heytap.health.watch.notification.c.a
        public void a(INotificationAidl service) {
            if (service != null) {
                try {
                    service.getAllSwitches(this.a);
                } catch (RemoteException e) {
                    f2b.g("NTF_TransportApis", "[getAllSwitches] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ a i;

        public d(a aVar) {
            this.i = aVar;
        }

        public static final INotificationAidl c(IBinder iBinder) {
            return INotificationAidl.Stub.asInterface(iBinder);
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.i.a((INotificationAidl) ClientManager.getInstance().getBuildService("notification_transport_aidl", new ClientManager.a() { // from class: com.oplus.aiunit.vision.s0d
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return c.d.c(iBinder);
                }
            }));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public static final e<T> i = new e<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.v("NTF_TransportApis", "getService: " + it.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/c$f", "Lcom/heytap/health/watch/notification/c$a;", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements a {
        public final /* synthetic */ String a;
        public final /* synthetic */ INotificationDataCallback b;

        public f(String str, INotificationDataCallback iNotificationDataCallback) {
            this.a = str;
            this.b = iNotificationDataCallback;
        }

        @Override // com.heytap.health.watch.notification.c.a
        public void a(INotificationAidl service) {
            if (service != null) {
                try {
                    service.getSwitch(this.a, this.b);
                } catch (RemoteException e) {
                    f2b.g("NTF_TransportApis", "[getSwitch] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/c$g", "Lcom/heytap/health/watch/notification/c$a;", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements a {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ INotificationBooleanCallback c;

        public g(String str, boolean z, INotificationBooleanCallback iNotificationBooleanCallback) {
            this.a = str;
            this.b = z;
            this.c = iNotificationBooleanCallback;
        }

        @Override // com.heytap.health.watch.notification.c.a
        public void a(INotificationAidl service) {
            if (service != null) {
                try {
                    service.setSwitchStatus(this.a, this.b, this.c);
                } catch (RemoteException e) {
                    f2b.g("NTF_TransportApis", "[setSwitchStatus] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/c$h", "Lcom/heytap/health/watch/notification/c$a;", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements a {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ INotificationBooleanCallback c;

        public h(String str, boolean z, INotificationBooleanCallback iNotificationBooleanCallback) {
            this.a = str;
            this.b = z;
            this.c = iNotificationBooleanCallback;
        }

        @Override // com.heytap.health.watch.notification.c.a
        public void a(INotificationAidl service) {
            if (service != null) {
                try {
                    service.setSwitchStatusWithSync(this.a, this.b, this.c);
                } catch (RemoteException e) {
                    f2b.g("NTF_TransportApis", "[setSwitchStatusWithSync] --> " + e.getMessage());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/c$i", "Lcom/heytap/health/watch/notification/c$a;", "Lcom/heytap/health/watch/notification/INotificationAidl;", NotificationCompat.CATEGORY_SERVICE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/INotificationAidl;)V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i implements a {
        public final /* synthetic */ Bundle a;

        public i(Bundle bundle) {
            this.a = bundle;
        }

        @Override // com.heytap.health.watch.notification.c.a
        public void a(INotificationAidl service) {
            if (service != null) {
                try {
                    service.syncData(this.a);
                } catch (RemoteException e) {
                    f2b.g("NTF_TransportApis", "[syncData] --> " + e.getMessage());
                }
            }
        }
    }

    public final void a(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        c(new b(packageName));
    }

    public final void b(@NotNull INotificationDataCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        c(new C0414c(callback));
    }

    @SuppressLint({"CheckResult"})
    public final void c(a callback) {
        ocd.d0(Boolean.TRUE).D0(mqh.d()).h0(mqh.d()).b(new d(callback), e.i);
    }

    public final void d(@NotNull String packageName, @NotNull INotificationDataCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c(new f(packageName, callback));
    }

    public final void e(@NotNull String packageName, boolean status, @NotNull INotificationBooleanCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c(new g(packageName, status, callback));
    }

    public final void f(@NotNull String packageName, boolean status, @NotNull INotificationBooleanCallback callback) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c(new h(packageName, status, callback));
    }

    public final void g(@NotNull Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
        c(new i(data));
    }
}
