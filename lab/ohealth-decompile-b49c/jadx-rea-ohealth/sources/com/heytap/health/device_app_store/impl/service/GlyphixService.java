package com.heytap.health.device_app_store.impl.service;

import android.content.Context;
import android.icu.util.TimeZone;
import android.os.IInterface;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.glyphix.mas.Glyphix;
import com.glyphix.mas.GxMas;
import com.glyphix.mas.api.GxTime;
import com.glyphix.mas.callback.GlyphixResolver;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.device_app_store.impl.service.GlyphixService;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.l46;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.m6a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oq5;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vo9;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u000fB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u000eJ\u001d\u0010#\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J-\u0010-\u001a\u00020\f2\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020%2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100+H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\f2\u0006\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0007R\u0014\u00106\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010=\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010?\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u00105R\u0014\u0010A\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u00105R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010K¨\u0006M"}, d2 = {"Lcom/heytap/health/device_app_store/impl/service/GlyphixService;", "Lcom/oplus/aiunit/vision/vo9;", "Landroid/os/IInterface;", "Lcom/oplus/aiunit/vision/jp4$a;", "Lcom/glyphix/mas/GxMas$WriteCallback;", "Lcom/oplus/aiunit/vision/up4$a;", "<init>", "()V", "c", "()Landroid/os/IInterface;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "data", "", "write", "([B)I", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Function0;", "block", "B", "(Lkotlin/jvm/functions/Function0;)V", "Ljava/io/File;", "glyphixPath", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/content/Context;Ljava/io/File;)I", "src", "dest", "", "excludeNames", "r", "(Ljava/io/File;Ljava/io/File;Ljava/util/Set;)V", "dir", "reason", "q", "(Ljava/io/File;Ljava/lang/String;)V", "C", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "I", "SID", "k", "CID", CmcdData.STREAM_TYPE_LIVE, "SUCCESS", CmcdData.OBJECT_TYPE_MANIFEST, "GLYPHIX_BACKUP_DIR", "n", "GLYPHIX_SOURCE_TEMP", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "o", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "glyphixDispatcher", "Lkotlinx/coroutines/CompletableJob;", TtmlNode.TAG_P, "Lkotlinx/coroutines/CompletableJob;", "glyphixJob", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "glyphixScope", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GlyphixService implements vo9<IInterface>, jp4.a, GxMas.WriteCallback, up4.a {

    /* renamed from: l, reason: from kotlin metadata */
    public final int SUCCESS;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ExecutorCoroutineDispatcher glyphixDispatcher;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CompletableJob glyphixJob;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope glyphixScope;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "GlyphixService";

    /* renamed from: j, reason: from kotlin metadata */
    public final int SID = 102;

    /* renamed from: k, reason: from kotlin metadata */
    public final int CID = 1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String GLYPHIX_BACKUP_DIR = "glyphix_log_temp";

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String GLYPHIX_SOURCE_TEMP = "temp";

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/device_app_store/impl/service/GlyphixService$a;", "Lcom/oplus/aiunit/vision/l46;", "<init>", "()V", "Lcom/oplus/aiunit/vision/m6a;", "bean", "", "d", "(Lcom/oplus/aiunit/vision/m6a;)Z", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements l46 {
        @Override // com.oplus.aiunit.vision.l46, com.oplus.aiunit.vision.ze1
        @NotNull
        public Class<m6a> a() {
            return super.a();
        }

        @Override // com.oplus.aiunit.vision.n41
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(@NotNull m6a bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            return bean.a0() && bean.p1();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/device_app_store/impl/service/GlyphixService$b", "Lcom/glyphix/mas/callback/GlyphixResolver;", "Lorg/json/JSONObject;", "result", "", "onSuccess", "(Lorg/json/JSONObject;)Ljava/lang/Integer;", "onFailed", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements GlyphixResolver {
        public b() {
        }

        public static final Unit b(GlyphixService glyphixService) throws JSONException {
            glyphixService.C();
            return Unit.INSTANCE;
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject result) {
            f2b.c(GlyphixService.this.TAG, "onPeerConnected callback onFailed " + (result != null ? result.toString() : null));
            return Integer.valueOf(GlyphixService.this.SUCCESS);
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject result) {
            f2b.c(GlyphixService.this.TAG, "onPeerConnected callback onSuccess " + (result != null ? result.toString() : null));
            final GlyphixService glyphixService = GlyphixService.this;
            glyphixService.B(new Function0() { // from class: com.oplus.aiunit.vision.gg8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GlyphixService.b.b(glyphixService);
                }
            });
            return Integer.valueOf(GlyphixService.this.SUCCESS);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/device_app_store/impl/service/GlyphixService$c", "Lcom/glyphix/mas/callback/GlyphixResolver;", "Lorg/json/JSONObject;", "result", "", "onSuccess", "(Lorg/json/JSONObject;)Ljava/lang/Integer;", "onFailed", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements GlyphixResolver {
        public c() {
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject result) {
            f2b.c(GlyphixService.this.TAG, "onPeerDisconnected callback onFailed " + (result != null ? result.toString() : null));
            return Integer.valueOf(GlyphixService.this.SUCCESS);
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject result) {
            f2b.c(GlyphixService.this.TAG, "onPeerDisconnected callback onSuccess " + (result != null ? result.toString() : null));
            return Integer.valueOf(GlyphixService.this.SUCCESS);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/device_app_store/impl/service/GlyphixService$d", "Lcom/glyphix/mas/callback/GlyphixResolver;", "Lorg/json/JSONObject;", "result", "", "onSuccess", "(Lorg/json/JSONObject;)Ljava/lang/Integer;", "onFailed", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements GlyphixResolver {
        public d() {
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onFailed(JSONObject result) {
            f2b.c(GlyphixService.this.TAG, "syncTime onFailed " + (result != null ? result.toString() : null));
            return Integer.valueOf(GlyphixService.this.SUCCESS);
        }

        @Override // com.glyphix.mas.callback.GlyphixResolver
        public Integer onSuccess(JSONObject result) {
            f2b.c(GlyphixService.this.TAG, "syncTime onSuccess " + (result != null ? result.toString() : null));
            return Integer.valueOf(GlyphixService.this.SUCCESS);
        }
    }

    public GlyphixService() {
        ExecutorService executorServiceE = iw8.e("Glyphix");
        Intrinsics.checkNotNullExpressionValue(executorServiceE, "newSingleThreadExecutor(...)");
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(executorServiceE);
        this.glyphixDispatcher = executorCoroutineDispatcherFrom;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.glyphixJob = completableJobSupervisorJob$default;
        this.glyphixScope = CoroutineScopeKt.CoroutineScope(executorCoroutineDispatcherFrom.plus(completableJobSupervisorJob$default).plus(new CoroutineName("GlyphixService")));
    }

    public static final Unit t(GlyphixService glyphixService, Context context) {
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.e(glyphixService.SID, glyphixService.CID, glyphixService);
        d26Var.nodeApi.h(glyphixService);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        glyphixService.s(applicationContext);
        return Unit.INSTANCE;
    }

    public static final Unit u(GlyphixService glyphixService, Throwable th) {
        Job.DefaultImpls.cancel$default((Job) glyphixService.glyphixJob, (CancellationException) null, 1, (Object) null);
        glyphixService.glyphixDispatcher.close();
        return Unit.INSTANCE;
    }

    public static final Unit v(byte[] bArr) {
        Glyphix.readData(bArr);
        return Unit.INSTANCE;
    }

    public static final boolean w(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.a0() && applyInfo.p1();
    }

    public static final Unit x(GlyphixService glyphixService) throws JSONException {
        Glyphix.linkStatusChange(true, glyphixService.new b());
        return Unit.INSTANCE;
    }

    public static final boolean y(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.a0() && applyInfo.p1();
    }

    public static final Unit z(GlyphixService glyphixService) throws JSONException {
        Glyphix.linkStatusChange(false, glyphixService.new c());
        return Unit.INSTANCE;
    }

    public final int A(Context context, File glyphixPath) {
        File parentFile = glyphixPath.getParentFile();
        if (parentFile == null && (parentFile = context.getExternalCacheDir()) == null) {
            parentFile = context.getCacheDir();
        }
        File file = new File(parentFile, this.GLYPHIX_BACKUP_DIR);
        q(file, "clear backup");
        if (glyphixPath.exists()) {
            r(glyphixPath, file, SetsKt.setOf((Object[]) new String[]{this.GLYPHIX_SOURCE_TEMP, this.GLYPHIX_BACKUP_DIR}));
            f2b.o(this.TAG, "recoverGlyphixPath backup to " + file.getAbsolutePath());
        }
        q(glyphixPath, "delete source");
        if (!glyphixPath.mkdirs() && !glyphixPath.exists()) {
            f2b.g(this.TAG, "recoverGlyphixPath recreate failed: " + glyphixPath.getAbsolutePath());
        }
        int iInit = Glyphix.init(context, glyphixPath.getAbsolutePath());
        if (iInit == this.SUCCESS && file.exists()) {
            File file2 = new File(glyphixPath, this.GLYPHIX_SOURCE_TEMP);
            q(file2, "clear source temp");
            r(file, file2, SetsKt.emptySet());
            f2b.o(this.TAG, "recoverGlyphixPath restore to " + file2.getAbsolutePath());
            q(file, "drop backup after restore");
        }
        return iInit;
    }

    public final void B(Function0<Unit> block) {
        BuildersKt__Builders_commonKt.launch$default(this.glyphixScope, null, null, new GlyphixService$runOnGlyphix$1(block, null), 3, null);
    }

    public final void C() throws JSONException {
        GxTime.sync(Long.valueOf(System.currentTimeMillis() / 1000), Integer.valueOf(TimeZone.getDefault().getRawOffset() / 60000), new d());
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o(this.TAG, "onDestroy");
        BuildersKt__Builders_commonKt.launch$default(this.glyphixScope, null, null, new GlyphixService$onDestroy$destroyJob$1(this, null), 3, null).invokeOnCompletion(new Function1() { // from class: com.oplus.aiunit.vision.eg8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GlyphixService.u(this.i, (Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        B(new Function0() { // from class: com.oplus.aiunit.vision.bg8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GlyphixService.t(this.i, context);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    public IInterface c() {
        Intrinsics.checkNotNull(null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.c(this.TAG, "onMessageReceived " + d7b.a(mac) + " " + event);
        final byte[] data = event.getData();
        B(new Function0() { // from class: com.oplus.aiunit.vision.fg8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GlyphixService.v(data);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (((Boolean) ur5.d(node.getNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.cg8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GlyphixService.w((uv5) obj));
            }
        })).booleanValue()) {
            B(new Function0() { // from class: com.oplus.aiunit.vision.dg8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GlyphixService.x(this.i);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (((Boolean) ur5.d(node.getNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.zf8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GlyphixService.y((uv5) obj));
            }
        })).booleanValue()) {
            B(new Function0() { // from class: com.oplus.aiunit.vision.ag8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GlyphixService.z(this.i);
                }
            });
        }
    }

    public final void q(File dir, String reason) {
        if (dir.exists() && !FilesKt.deleteRecursively(dir)) {
            f2b.g(this.TAG, "clearDirectoryQuietly " + reason + " failed: " + dir.getAbsolutePath());
        }
    }

    public final void r(File src, File dest, Set<String> excludeNames) {
        if (src.exists()) {
            try {
                if (!dest.exists() && !dest.mkdirs()) {
                    f2b.g(this.TAG, "copyDirContentsOnce mkdirs failed: " + dest.getAbsolutePath());
                    return;
                }
                File[] fileArrListFiles = src.listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                for (File file : fileArrListFiles) {
                    if (!excludeNames.contains(file.getName())) {
                        File file2 = new File(dest, file.getName());
                        if (file.isDirectory()) {
                            Intrinsics.checkNotNull(file);
                            FilesKt.copyRecursively$default(file, file2, true, null, 4, null);
                        } else {
                            Intrinsics.checkNotNull(file);
                            FilesKt.copyTo$default(file, file2, true, 0, 4, null);
                        }
                    }
                }
            } catch (Exception e) {
                f2b.h(this.TAG, "copyDirContentsOnce failed src=" + src.getAbsolutePath() + " dest=" + dest.getAbsolutePath(), e);
            }
        }
    }

    public final void s(Context context) {
        File fileA = oq5.a();
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        int iInit = Glyphix.init(context, fileA.getAbsolutePath());
        f2b.o(this.TAG, "onCreate init " + iInit);
        if (iInit != this.SUCCESS) {
            Intrinsics.checkNotNull(fileA);
            int iA = A(context, fileA);
            f2b.o(this.TAG, "onCreate retry init " + iA);
        }
        Glyphix.setWriteCallback(this);
        Glyphix.enableLogLevel(ml0.p() ? Glyphix.MasLogLevel.WARN : Glyphix.MasLogLevel.INFO, Boolean.FALSE);
    }

    @Override // com.glyphix.mas.GxMas.WriteCallback
    public int write(@Nullable byte[] data) {
        lo4.devicePrimary.messageApi.a(lo4.managerApi.getCurrActiveMac(), new MessageEvent(this.SID, this.CID, data));
        return this.SUCCESS;
    }
}
