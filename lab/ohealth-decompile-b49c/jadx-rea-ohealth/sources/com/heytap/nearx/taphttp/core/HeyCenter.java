package com.heytap.nearx.taphttp.core;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.DnsIndex;
import com.oplus.aiunit.vision.DnsRequest;
import com.oplus.aiunit.vision.aw9;
import com.oplus.aiunit.vision.cq9;
import com.oplus.aiunit.vision.emf;
import com.oplus.aiunit.vision.fmf;
import com.oplus.aiunit.vision.fwp;
import com.oplus.aiunit.vision.gb6;
import com.oplus.aiunit.vision.kt9;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.pv9;
import com.oplus.aiunit.vision.wc9;
import com.oplus.aiunit.vision.y85;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\r\u0018\u0000 (2\u00020\u0001:\u0001+B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f¢\u0006\u0004\b#\u0010$JQ\u0010(\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u001b2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f¢\u0006\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0011048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0011048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00105R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0015088\u0006¢\u0006\f\n\u0004\b\u0019\u00109\u001a\u0004\b:\u0010;R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0018088\u0006¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\b=\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010D¨\u0006E"}, d2 = {"Lcom/heytap/nearx/taphttp/core/HeyCenter;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;)V", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "impl", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Class;Ljava/lang/Object;)V", "f", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/cq9;", "interceptor", "c", "(Lcom/oplus/aiunit/vision/cq9;)V", "Lcom/oplus/aiunit/vision/pv9;", "d", "(Lcom/oplus/aiunit/vision/pv9;)V", "Lcom/oplus/aiunit/vision/aw9;", "e", "(Lcom/oplus/aiunit/vision/aw9;)V", "", "hostName", "", "port", "Lkotlin/Function1;", "", "Lokhttp3/httpdns/IpInfo;", "localDns", "j", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "isRetryRequest", "originalUrl", "k", "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wc9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/wc9;", "runtimeComponents", "Lcom/oplus/aiunit/vision/gb6;", "b", "Lcom/oplus/aiunit/vision/gb6;", "eventDispatcher", "", "Ljava/util/List;", "commonInterceptors", "lookupInterceptors", "", "Ljava/util/Set;", "getReqHeaderInterceptors", "()Ljava/util/Set;", "reqHeaderInterceptors", "getRspHeaderInterceptors", "rspHeaderInterceptors", "g", "Landroid/content/Context;", "()Landroid/content/Context;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/n2b;", "()Lcom/oplus/aiunit/vision/n2b;", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class HeyCenter {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy runtimeComponents;

    /* renamed from: b, reason: from kotlin metadata */
    public final gb6 eventDispatcher;

    /* renamed from: c, reason: from kotlin metadata */
    public final List<cq9> commonInterceptors;

    /* renamed from: d, reason: from kotlin metadata */
    public final List<cq9> lookupInterceptors;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<pv9> reqHeaderInterceptors;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<aw9> rspHeaderInterceptors;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final n2b logger;

    /* renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy i = LazyKt.lazy(new Function0<ThreadPoolExecutor>() { // from class: com.heytap.nearx.taphttp.core.HeyCenter$Companion$IOExcPool$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ThreadPoolExecutor invoke() {
            return new ThreadPoolExecutor(2, 10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
    });
    public static final Lazy j = LazyKt.lazy(new Function0<wc9>() { // from class: com.heytap.nearx.taphttp.core.HeyCenter$Companion$serviceCenter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final wc9 invoke() {
            return new wc9();
        }
    });

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/nearx/taphttp/core/HeyCenter$a;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "impl", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Class;Ljava/lang/Object;)V", "c", "(Ljava/lang/Class;)Ljava/lang/Object;", "Ljava/util/concurrent/ThreadPoolExecutor;", "IOExcPool$delegate", "Lkotlin/Lazy;", "b", "()Ljava/util/concurrent/ThreadPoolExecutor;", "IOExcPool", "Lcom/oplus/aiunit/vision/wc9;", "serviceCenter$delegate", "d", "()Lcom/oplus/aiunit/vision/wc9;", "serviceCenter", "common_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.taphttp.core.HeyCenter$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final <T> void a(@NotNull Class<T> clazz, T impl) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            d().b(clazz, impl);
        }

        @NotNull
        public final ThreadPoolExecutor b() {
            return (ThreadPoolExecutor) HeyCenter.i.getValue();
        }

        @Nullable
        public final <T> T c(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return (T) d().a(clazz);
        }

        public final wc9 d() {
            return (wc9) HeyCenter.j.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HeyCenter(@NotNull Context context, @NotNull n2b logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.logger = logger;
        this.runtimeComponents = LazyKt.lazy(new Function0<wc9>() { // from class: com.heytap.nearx.taphttp.core.HeyCenter$runtimeComponents$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final wc9 invoke() {
                return new wc9();
            }
        });
        gb6 gb6Var = new gb6(logger);
        this.eventDispatcher = gb6Var;
        this.commonInterceptors = new ArrayList();
        this.lookupInterceptors = new ArrayList();
        this.reqHeaderInterceptors = new LinkedHashSet();
        this.rspHeaderInterceptors = new LinkedHashSet();
        l(kt9.class, gb6Var);
    }

    public final void c(@NotNull cq9 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (this.lookupInterceptors.contains(interceptor)) {
            return;
        }
        this.lookupInterceptors.add(interceptor);
    }

    public final void d(@NotNull pv9 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.reqHeaderInterceptors.add(interceptor);
    }

    public final void e(@NotNull aw9 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.rspHeaderInterceptors.add(interceptor);
    }

    @Nullable
    public final <T> T f(@NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) i().a(clazz);
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final n2b getLogger() {
        return this.logger;
    }

    public final wc9 i() {
        return (wc9) this.runtimeComponents.getValue();
    }

    @NotNull
    public final List<IpInfo> j(@NotNull String hostName, @Nullable Integer port, @NotNull Function1<? super String, ? extends List<IpInfo>> localDns) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(localDns, "localDns");
        return k(hostName, port, false, null, localDns);
    }

    @NotNull
    public final List<IpInfo> k(@NotNull String hostName, @Nullable Integer port, boolean isRetryRequest, @Nullable String originalUrl, @NotNull Function1<? super String, ? extends List<IpInfo>> localDns) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(localDns, "localDns");
        ArrayList arrayList = new ArrayList();
        CollectionsKt.addAll(arrayList, this.commonInterceptors);
        CollectionsKt.addAll(arrayList, this.eventDispatcher.b());
        arrayList.add(new fwp(this.logger));
        CollectionsKt.addAll(arrayList, this.lookupInterceptors);
        arrayList.add(new fmf(localDns, this.logger));
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        boolean z = false;
        DnsRequest qg6Var = new DnsRequest(str, new DnsIndex(hostName, port, null, null, null, 28, defaultConstructorMarker), y85.c(originalUrl), z, 9, defaultConstructorMarker);
        qg6Var.g(isRetryRequest);
        return new emf(arrayList, qg6Var, 0).a(qg6Var).i();
    }

    public final <T> void l(@NotNull Class<T> clazz, T impl) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        i().b(clazz, impl);
    }
}
