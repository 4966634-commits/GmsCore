package com.heytap.health.watch.commonsync.service;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonsync.aidl.ICommonSyncMain;
import com.heytap.health.watch.commonsync.messagehandler.timehandler.TimeSyncWorker;
import com.heytap.health.watch.commonsync.service.CommonSyncMainApi;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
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
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/commonsync/service/CommonSyncMainApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncMain;", "<init>", "()V", "f", "()Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncMain;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncMain$Stub;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/watch/commonsync/aidl/ICommonSyncMain$Stub;", "mBinder", "j", "Companion", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CommonSyncMainApi implements vo9<ICommonSyncMain> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gj3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonSyncMainApi.g();
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/commonsync/service/CommonSyncMainApi$Companion;", "", "<init>", "()V", "", CmcdConfiguration.KEY_CONTENT_ID, "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZ)V", "hasDevices", "b", "(Z)V", "", "TAG", "Ljava/lang/String;", "THREAD_NAME", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(int cid, boolean result) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("C_SyncMain")), null, null, new CommonSyncMainApi$Companion$oobeSyncFinish$1(cid, result, null), 3, null);
        }

        @JvmStatic
        public final void b(boolean hasDevices) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("C_SyncMain")), null, null, new CommonSyncMainApi$Companion$startTimeSyncWorker$1(hasDevices, null), 3, null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.watch.commonsync.service.CommonSyncMainApi$mBinder$2$1] */
    public static final CommonSyncMainApi$mBinder$2$1 g() {
        return new ICommonSyncMain.Stub() { // from class: com.heytap.health.watch.commonsync.service.CommonSyncMainApi$mBinder$2$1
            @Override // com.heytap.health.watch.commonsync.aidl.ICommonSyncMain
            public void oobeSyncFinish(int cid, boolean result) {
                f2b.o("CommonSyncMainApi", "oobeSyncFinish cid " + cid + " result " + result);
                Intent intent = new Intent("com.op.smartwear.public.wearable.RECEIVER");
                if (5 == cid) {
                    intent.putExtra("native_sync_action", "com.op.smartwear.native.time.RECEIVER");
                }
                intent.putExtra("native_sync_result", result);
                LocalBroadcastManager.getInstance(jf8.a()).sendBroadcast(intent);
            }

            @Override // com.heytap.health.watch.commonsync.aidl.ICommonSyncMain
            public void startTimeSyncWorker(boolean hasDevices) {
                TimeSyncWorker.i.b(hasDevices);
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

    public final ICommonSyncMain.Stub e() {
        return (ICommonSyncMain.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ICommonSyncMain c() {
        return e();
    }
}
