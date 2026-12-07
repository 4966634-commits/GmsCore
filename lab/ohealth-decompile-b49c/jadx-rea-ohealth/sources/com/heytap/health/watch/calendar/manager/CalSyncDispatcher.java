package com.heytap.health.watch.calendar.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.ArraySet;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.health.watch.calendar.manager.CalSyncDispatcher;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fn2;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lm2;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.pp9;
import com.oplus.aiunit.vision.sl2;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.xv6;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/health/watch/calendar/manager/CalSyncDispatcher;", "", "<init>", "()V", "", TtmlNode.TAG_P, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", CmcdData.STREAMING_FORMAT_HLS, "k", "n", "o", CmcdData.STREAM_TYPE_LIVE, "", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/oplus/aiunit/vision/pp9;", "b", "Lcom/oplus/aiunit/vision/pp9;", "mCalSync", "Lkotlinx/coroutines/Job;", "c", "Lkotlinx/coroutines/Job;", "mCalChangeSyncJob", "d", "Ljava/lang/String;", "mLastConnectMac", "e", "Z", "mCalChangeDelaySync", "Lkotlin/Result;", "f", "Lkotlin/Lazy;", "g", "()Ljava/lang/Object;", "mLazyInitObserver", "Lcom/oplus/aiunit/vision/up4$b;", "Lcom/oplus/aiunit/vision/up4$b;", "mConnectListener", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalSyncDispatcher {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Job mCalChangeSyncJob;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static String mLastConnectMac;

    /* renamed from: e, reason: from kotlin metadata */
    public static boolean mCalChangeDelaySync;

    @NotNull
    public static final CalSyncDispatcher a = new CalSyncDispatcher();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static pp9 mCalSync = xv6.j;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mLazyInitObserver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fl2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalSyncDispatcher.j();
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final up4.b mConnectListener = new up4.b() { // from class: com.heytap.health.watch.calendar.manager.CalSyncDispatcher$mConnectListener$1
        @Override // com.oplus.aiunit.vision.up4.b
        public void J(Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalSyncDispatcher$mConnectListener$1$onNodeStatusChanged$1(node, nodeStatus, null), 3, null);
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.a.e);
            interests.add(mvc.e.e);
            interests.add(mvc.f.e);
            interests.add(mvc.d.e);
            interests.add(mvc.j.e);
        }
    };

    public static final Result j() {
        Object objM4889constructorimpl;
        f2b.o("CalHealth.CalSyncDispatcher", "lazy register ContentObserver");
        Context contextA = jf8.a();
        if (el2.n() && !fn2.e(contextA)) {
            contextA.getContentResolver().registerContentObserver(Uri.parse("content://com.coloros.calendar/events"), true, new lm2(new Handler(Looper.getMainLooper())));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            contextA.getContentResolver().registerContentObserver(Uri.parse("content://com.android.calendar/events"), true, new lm2(new Handler(Looper.getMainLooper())));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("CalHealth.CalSyncDispatcher", "lazy register fail " + thM4892exceptionOrNullimpl.getMessage());
        }
        return Result.m4888boximpl(objM4889constructorimpl);
    }

    public final Object g() {
        return ((Result) mLazyInitObserver.getValue()).getValue();
    }

    public final void h() {
        lo4.devicePrimary.nodeApi.b(mConnectListener);
        Context contextA = jf8.a();
        String absolutePath = contextA.getCacheDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        File file = new File(StringsKt.replace$default(absolutePath, "cache", "shared_prefs", false, 4, (Object) null), "device_data.xml");
        if (file.exists()) {
            sl2.d(contextA.getSharedPreferences("device_data", 0).getString(ProtocolEventManager.Event.MAC_ADDRESS, ""));
            f2b.o("CalHealth.CalSyncDispatcher", "delete sp file success = " + file.delete());
        }
    }

    public final boolean i() {
        return mCalSync.a();
    }

    public final void k() {
        mCalChangeDelaySync = false;
        Job job = mCalChangeSyncJob;
        if (job == null || (job != null && job.isCompleted())) {
            mCalChangeSyncJob = BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalSyncDispatcher$onCalChange$1(null), 3, null);
        } else {
            f2b.g("CalHealth.CalSyncDispatcher", "onCalChange mCalChangeSyncJob is not complete");
        }
    }

    public final void l() {
        f2b.o("CalHealth.CalSyncDispatcher", "onManagementSync");
        BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalSyncDispatcher$onManagementSync$1(null), 3, null);
    }

    public final void m(@NotNull String nodeId, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalSyncDispatcher$onMessageReceived$1(nodeId, messageEvent, null), 3, null);
    }

    public final void n() {
        f2b.o("CalHealth.CalSyncDispatcher", "onOOBEPermissionGranted");
        BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalSyncDispatcher$onOOBEPermissionGranted$1(null), 3, null);
    }

    public final void o() {
        f2b.o("CalHealth.CalSyncDispatcher", "onPermissionGranted");
        BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new CalSyncDispatcher$onPermissionGranted$1(null), 3, null);
    }

    public final void p() {
        f2b.o("CalHealth.CalSyncDispatcher", "onSyncComplete mCalChangeDelaySync " + mCalChangeDelaySync);
        if (mCalChangeDelaySync) {
            k();
        }
    }
}
