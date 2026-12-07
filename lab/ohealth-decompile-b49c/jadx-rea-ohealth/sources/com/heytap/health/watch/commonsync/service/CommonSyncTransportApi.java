package com.heytap.health.watch.commonsync.service;

import android.content.Context;
import android.os.IBinder;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonsync.aidl.ICommonSyncTransport;
import com.heytap.health.watch.commonsync.service.CommonSyncTransportApi;
import com.oplus.aiunit.vision.bvn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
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
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0004R\u001b\u0010\u0011\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/commonsync/service/CommonSyncTransportApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncTransport;", "<init>", "()V", "Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncTransport$Stub;", "g", "()Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncTransport$Stub;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "f", "mBinder", "j", "Companion", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CommonSyncTransportApi implements vo9<ICommonSyncTransport> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hj3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonSyncTransportApi.h(this.i);
        }
    });

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/commonsync/service/CommonSyncTransportApi$Companion;", "", "<init>", "()V", "Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncTransport;", "b", "()Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncTransport;", "", "d", "e", "", "isTimeZoneChange", "", "syncType", "g", "(ZI)V", "f", "", "TAG", "Ljava/lang/String;", "THREAD_NAME", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final ICommonSyncTransport c(IBinder iBinder) {
            return ICommonSyncTransport.Stub.asInterface(iBinder);
        }

        @JvmStatic
        @Nullable
        public final ICommonSyncTransport b() {
            return (ICommonSyncTransport) ClientManager.getInstance().getBuildService("api_provider_common_sync", new ClientManager.a() { // from class: com.oplus.aiunit.vision.ij3
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return CommonSyncTransportApi.Companion.c(iBinder);
                }
            });
        }

        @JvmStatic
        public final void d() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("C_SyncTrans")), null, null, new CommonSyncTransportApi$Companion$onActionTimeChanged$1(null), 3, null);
        }

        @JvmStatic
        public final void e() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("C_SyncTrans")), null, null, new CommonSyncTransportApi$Companion$onActionTimeZoneChanged$1(null), 3, null);
        }

        @JvmStatic
        public final void f() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("C_SyncTrans")), null, null, new CommonSyncTransportApi$Companion$onLocaleChanged$1(null), 3, null);
        }

        @JvmStatic
        public final void g(boolean isTimeZoneChange, int syncType) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("C_SyncTrans")), null, null, new CommonSyncTransportApi$Companion$onTimeChangedFromOOBE$1(isTimeZoneChange, syncType, null), 3, null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.watch.commonsync.service.CommonSyncTransportApi$mBinder$2$1] */
    public static final CommonSyncTransportApi$mBinder$2$1 h(final CommonSyncTransportApi commonSyncTransportApi) {
        return new ICommonSyncTransport.Stub() { // from class: com.heytap.health.watch.commonsync.service.CommonSyncTransportApi$mBinder$2$1
            @Override // com.heytap.health.watch.commonsync.aidl.ICommonSyncTransport
            public void onActionTimeChanged() throws InterruptedException {
                f2b.o("CommonSyncTransportApi", "onActionTimeChanged");
                this.this$0.i();
                bvn.a.r(1);
            }

            @Override // com.heytap.health.watch.commonsync.aidl.ICommonSyncTransport
            public void onActionTimeZoneChanged() throws InterruptedException {
                f2b.o("CommonSyncTransportApi", "onActionTimeZoneChanged");
                this.this$0.i();
                bvn.a.r(1);
            }

            @Override // com.heytap.health.watch.commonsync.aidl.ICommonSyncTransport
            public void onLocaleChanged() {
                bvn.a.q();
            }

            @Override // com.heytap.health.watch.commonsync.aidl.ICommonSyncTransport
            public void onTimeChangedFromOOBE(boolean isTimeZoneChange, int syncType) {
                f2b.o("CommonSyncTransportApi", "onTimeChangedFromOOBE --> oobe time sync start,  timezone=" + isTimeZoneChange + ", syncType=" + syncType);
                bvn.a.r(syncType);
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

    public final ICommonSyncTransport.Stub f() {
        return (ICommonSyncTransport.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ICommonSyncTransport.Stub c() {
        return f();
    }

    public final void i() throws InterruptedException {
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            f2b.g("CommonSyncTransportApi", "[sleep] --> " + e.getMessage());
        }
    }
}
