package com.heytap.httpdns.env;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.HttpDnsCore;
import com.oplus.aiunit.vision.er9;
import com.oplus.aiunit.vision.jk8;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.nve;
import com.oplus.aiunit.vision.xc9;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R#\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b\u001d\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b\"\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b)\u00103¨\u00064"}, d2 = {"Lcom/heytap/httpdns/env/DeviceResource;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "Landroid/content/SharedPreferences;", "spConfig", "Lcom/oplus/aiunit/vision/er9;", "deviceInfo", "Ljava/util/concurrent/ExecutorService;", "ioExecutor", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;Landroid/content/SharedPreferences;Lcom/oplus/aiunit/vision/er9;Ljava/util/concurrent/ExecutorService;)V", "", "k", "()Ljava/lang/String;", "key", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "host", "j", "(Ljava/lang/String;)Ljava/lang/String;", "", "g", "()J", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTAG", "TAG", "Lcom/oplus/aiunit/vision/xc9;", "b", "Lkotlin/Lazy;", "c", "()Lcom/oplus/aiunit/vision/xc9;", "headerCache", "Landroid/content/Context;", "()Landroid/content/Context;", "d", "Lcom/oplus/aiunit/vision/n2b;", "e", "()Lcom/oplus/aiunit/vision/n2b;", "Landroid/content/SharedPreferences;", "f", "()Landroid/content/SharedPreferences;", "Lcom/oplus/aiunit/vision/er9;", "()Lcom/oplus/aiunit/vision/er9;", "Ljava/util/concurrent/ExecutorService;", "()Ljava/util/concurrent/ExecutorService;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DeviceResource {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy headerCache;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final n2b logger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences spConfig;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final er9 deviceInfo;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService ioExecutor;

    public DeviceResource(@NotNull Context context, @NotNull n2b logger, @NotNull SharedPreferences spConfig, @NotNull er9 deviceInfo, @NotNull ExecutorService ioExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(spConfig, "spConfig");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(ioExecutor, "ioExecutor");
        this.context = context;
        this.logger = logger;
        this.spConfig = spConfig;
        this.deviceInfo = deviceInfo;
        this.ioExecutor = ioExecutor;
        this.TAG = "DeviceResource";
        if (deviceInfo != null) {
            deviceInfo.b(new Function0<String>() { // from class: com.heytap.httpdns.env.DeviceResource.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final String invoke() {
                    return DeviceResource.this.k();
                }
            });
        }
        this.headerCache = LazyKt.lazy(new Function0<xc9<String>>() { // from class: com.heytap.httpdns.env.DeviceResource$headerCache$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final xc9<String> invoke() {
                return HttpDnsCore.p.a(this.this$0.getIoExecutor());
            }
        });
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final er9 getDeviceInfo() {
        return this.deviceInfo;
    }

    public final xc9<String> c() {
        return (xc9) this.headerCache.getValue();
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ExecutorService getIoExecutor() {
        return this.ioExecutor;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final n2b getLogger() {
        return this.logger;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SharedPreferences getSpConfig() {
        return this.spConfig;
    }

    public final long g() {
        return this.spConfig.getLong(jk8.INSTANCE.a(), 0L);
    }

    public final long h(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return this.spConfig.getLong(jk8.INSTANCE.b() + host, 0L);
    }

    public final void i(@Nullable String key) {
        mtb<String> mtbVarA;
        if (key == null || key.length() == 0) {
            return;
        }
        n2b.b(this.logger, this.TAG, "saveTapGslbKey value:" + key, null, null, 12, null);
        if (Intrinsics.areEqual(key, k())) {
            return;
        }
        xc9<String> xc9VarC = c();
        if (xc9VarC != null && (mtbVarA = xc9VarC.a()) != null) {
            mtbVarA.a("TAP-GSLB-KEY", CollectionsKt.listOf(key));
        }
        SharedPreferences.Editor editorEdit = this.spConfig.edit();
        if (editorEdit != null) {
            editorEdit.putString("TAP-GSLB-KEY", key);
            editorEdit.commit();
        }
    }

    @NotNull
    public final String j(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        StringBuilder sb = new StringBuilder();
        sb.append(h(host));
        sb.append(AbstractJsonLexerKt.COMMA);
        sb.append(g());
        return sb.toString();
    }

    @NotNull
    public final String k() {
        nve<String> nveVarB;
        nve<String> nveVarA;
        xc9<String> xc9VarC = c();
        List<String> list = (xc9VarC == null || (nveVarB = xc9VarC.b(new Function0<List<? extends String>>() { // from class: com.heytap.httpdns.env.DeviceResource$tapGslbKey$list$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends String> invoke() {
                List<? extends String> listListOf;
                String string = this.this$0.getSpConfig().getString("TAP-GSLB-KEY", null);
                return (string == null || (listListOf = CollectionsKt.listOf(string)) == null) ? CollectionsKt.emptyList() : listListOf;
            }
        })) == null || (nveVarA = nveVarB.a("TAP-GSLB-KEY")) == null) ? null : nveVarA.get("TAP-GSLB-KEY");
        List<String> list2 = list;
        return (list2 == null || list2.isEmpty()) ? "" : list.get(0);
    }
}
