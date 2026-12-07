package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 $*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000fB1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\u001f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/e45;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/oplus/aiunit/vision/d45;", "Lcom/oplus/aiunit/vision/mtb;", "cacheCore", "Lkotlin/Function0;", "", "queryAction", "Ljava/util/concurrent/ExecutorService;", "executor", "<init>", "(Lcom/oplus/aiunit/vision/mtb;Lkotlin/jvm/functions/Function0;Ljava/util/concurrent/ExecutorService;)V", "", "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/d45;", "get", "()Ljava/util/List;", "", "d", "()Z", "Ljava/lang/String;", "memCacheKey", "", "b", "Lkotlin/jvm/functions/Function0;", "dropAction", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "expireAction", "Lcom/oplus/aiunit/vision/mtb;", "e", "f", "Ljava/util/concurrent/ExecutorService;", CmcdData.STREAMING_FORMAT_HLS, "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class e45<T> implements d45<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public String memCacheKey;

    /* renamed from: b, reason: from kotlin metadata */
    public Function0<Unit> dropAction;

    /* renamed from: c, reason: from kotlin metadata */
    public Function1<? super List<? extends T>, Boolean> expireAction;

    /* renamed from: d, reason: from kotlin metadata */
    public final mtb<T> cacheCore;

    /* renamed from: e, reason: from kotlin metadata */
    public final Function0<List<T>> queryAction;

    /* renamed from: f, reason: from kotlin metadata */
    public final ExecutorService executor;
    public static final String g = "DatabaseCacheLoaderImpl";

    /* JADX WARN: Multi-variable type inference failed */
    public e45(@NotNull mtb<T> cacheCore, @NotNull Function0<? extends List<? extends T>> queryAction, @NotNull ExecutorService executor) {
        Intrinsics.checkNotNullParameter(cacheCore, "cacheCore");
        Intrinsics.checkNotNullParameter(queryAction, "queryAction");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.cacheCore = cacheCore;
        this.queryAction = queryAction;
        this.executor = executor;
        this.memCacheKey = "";
    }

    @Override // com.oplus.aiunit.vision.d45
    @NotNull
    public d45<T> a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.memCacheKey = key;
        return this;
    }

    public final boolean d() {
        return this.memCacheKey.length() > 0;
    }

    @Override // com.oplus.aiunit.vision.hd8
    @NotNull
    public List<T> get() {
        Function1<? super List<? extends T>, Boolean> function1 = this.expireAction;
        if (function1 != null && function1.invoke(this.cacheCore.get(this.memCacheKey)).booleanValue()) {
            Function0<Unit> function0 = this.dropAction;
            if (function0 != null) {
                function0.invoke();
            }
            if (d()) {
                this.cacheCore.remove(this.memCacheKey);
            }
            return CollectionsKt.emptyList();
        }
        if (d() && this.cacheCore.b(this.memCacheKey)) {
            return this.cacheCore.get(this.memCacheKey);
        }
        List<T> listInvoke = this.queryAction.invoke();
        if (d() && !listInvoke.isEmpty()) {
            this.cacheCore.a(this.memCacheKey, listInvoke);
        }
        return listInvoke;
    }
}
