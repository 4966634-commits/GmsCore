package com.heytap.health.device.ota;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.ota.IOTASyncMain;
import com.heytap.health.device.ota.OTAUpdateMainApi;
import com.oplus.aiunit.vision.bt;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u001b\u0010\u0011\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/device/ota/OTAUpdateMainApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/device/ota/IOTASyncMain;", "<init>", "()V", "Lcom/heytap/health/device/ota/IOTASyncMain$Stub;", "f", "()Lcom/heytap/health/device/ota/IOTASyncMain$Stub;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "e", "mBinder", "j", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTAUpdateMainApi implements vo9<IOTASyncMain> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g8d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OTAUpdateMainApi.g();
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/device/ota/OTAUpdateMainApi$a;", "", "<init>", "()V", "Lcom/heytap/health/device/ota/IOTASyncMain;", "b", "()Lcom/heytap/health/device/ota/IOTASyncMain;", "", "d", "", "TAG", "Ljava/lang/String;", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.ota.OTAUpdateMainApi$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final IOTASyncMain c(IBinder iBinder) {
            return IOTASyncMain.Stub.asInterface(iBinder);
        }

        @JvmStatic
        @Nullable
        public final IOTASyncMain b() {
            return (IOTASyncMain) ClientManager.getInstance().getBuildService("api_provider_ota_main", new ClientManager.a() { // from class: com.oplus.aiunit.vision.h8d
                @Override // com.oplus.health.apiprovider.ClientManager.a
                public final Object a(IBinder iBinder) {
                    return OTAUpdateMainApi.Companion.c(iBinder);
                }
            });
        }

        @JvmStatic
        public final void d() {
            try {
                IOTASyncMain iOTASyncMainB = b();
                if (iOTASyncMainB != null) {
                    iOTASyncMainB.onProgressClick();
                }
            } catch (RemoteException e) {
                f2b.g("OTAUpdateMainApi", "onProgressClick " + e.getMessage());
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.device.ota.OTAUpdateMainApi$mBinder$2$1] */
    public static final OTAUpdateMainApi$mBinder$2$1 g() {
        return new IOTASyncMain.Stub() { // from class: com.heytap.health.device.ota.OTAUpdateMainApi$mBinder$2$1
            @Override // com.heytap.health.device.ota.IOTASyncMain
            public void onProgressClick() {
                Activity activityN = bt.j().n();
                if (activityN instanceof OTAUpdateActivity) {
                    ((OTAUpdateActivity) activityN).ub();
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

    public final IOTASyncMain.Stub e() {
        return (IOTASyncMain.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public IOTASyncMain.Stub c() {
        return e();
    }
}
