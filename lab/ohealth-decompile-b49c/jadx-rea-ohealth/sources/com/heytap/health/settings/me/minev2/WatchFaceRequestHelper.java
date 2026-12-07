package com.heytap.health.settings.me.minev2;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.bgd;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.zkd;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001b\u0012J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper;", "Lcom/oplus/aiunit/vision/vr5;", "Lcom/oplus/aiunit/vision/zkd;", "Lcom/oplus/aiunit/vision/bgd;", "listener", "", "removeOnPreviewChangedListener", "(Lcom/oplus/aiunit/vision/bgd;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "", IDeviceEvent.FLAG_MAC, "", "oobeFinish", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a;", "j", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a;", "wfRequestFlag", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WatchFaceRequestHelper implements vr5, zkd {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public a wfRequestFlag;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a;", "", "<init>", "()V", "c", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a$a;", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a$b;", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a$c;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a$a;", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.settings.me.minev2.WatchFaceRequestHelper$a$a, reason: collision with other inner class name */
        public static final class C0374a extends a {

            @NotNull
            public static final C0374a a = new C0374a();

            public C0374a() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Cache";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a$b;", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ForceUpdate";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a$c;", "Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Init";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/health/settings/me/minev2/WatchFaceRequestHelper$b;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CoroutineScope {

        @NotNull
        public static final b j = new b();
        public final /* synthetic */ CoroutineScope i;

        public b() {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            this.i = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from(executorServiceNewSingleThreadExecutor));
        }

        @Override // kotlinx.coroutines.CoroutineScope
        @NotNull
        public CoroutineContext getCoroutineContext() {
            return this.i.getCoroutineContext();
        }
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(b.j, null, null, new WatchFaceRequestHelper$notifyConnectionState$1(this, info, state, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.zkd
    public void a(@Nullable String mac, boolean oobeFinish) {
        BuildersKt__Builders_commonKt.launch$default(b.j, null, null, new WatchFaceRequestHelper$oobeStatueEvent$1(this, mac, oobeFinish, null), 3, null);
    }

    public final void removeOnPreviewChangedListener(@NotNull bgd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
