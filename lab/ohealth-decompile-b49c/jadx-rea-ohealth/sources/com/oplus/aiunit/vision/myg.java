package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0000\u0018\u0000 )*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0014B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 R#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/myg;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/lyg;", "Lcom/oplus/aiunit/vision/mtb;", "cacheCore", "Lkotlin/Function0;", "", "requestAction", "Ljava/util/concurrent/ExecutorService;", "executor", "<init>", "(Lcom/oplus/aiunit/vision/mtb;Lkotlin/jvm/functions/Function0;Ljava/util/concurrent/ExecutorService;)V", "", "d", "()Z", "expireAction", "b", "(Lkotlin/jvm/functions/Function0;)Lcom/oplus/aiunit/vision/lyg;", "", "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lyg;", "", "c", "()V", "get", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "memCacheKey", "Lcom/oplus/aiunit/vision/mtb;", "getCacheCore", "()Lcom/oplus/aiunit/vision/mtb;", "getRequestAction", "()Lkotlin/jvm/functions/Function0;", "e", "Ljava/util/concurrent/ExecutorService;", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "setExecutor", "(Ljava/util/concurrent/ExecutorService;)V", "g", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class myg<T> implements lyg<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public Function0<Boolean> expireAction;

    /* renamed from: b, reason: from kotlin metadata */
    public String memCacheKey;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final mtb<T> cacheCore;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<List<T>> requestAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public ExecutorService executor;
    public static final String f = "requestCache";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "run"}, k = 3, mv = {1, 4, 0})
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            myg.this.get();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public myg(@NotNull mtb<T> cacheCore, @NotNull Function0<? extends List<? extends T>> requestAction, @NotNull ExecutorService executor) {
        Intrinsics.checkNotNullParameter(cacheCore, "cacheCore");
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.cacheCore = cacheCore;
        this.requestAction = requestAction;
        this.executor = executor;
        this.memCacheKey = "";
    }

    private final boolean d() {
        return this.memCacheKey.length() > 0;
    }

    @Override // com.oplus.aiunit.vision.lyg
    @NotNull
    public lyg<T> a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.memCacheKey = key;
        return this;
    }

    @Override // com.oplus.aiunit.vision.lyg
    @NotNull
    public lyg<T> b(@NotNull Function0<Boolean> expireAction) {
        Intrinsics.checkNotNullParameter(expireAction, "expireAction");
        this.expireAction = expireAction;
        return this;
    }

    @Override // com.oplus.aiunit.vision.hd8
    public void c() {
        this.executor.execute(new b());
    }

    @Override // com.oplus.aiunit.vision.hd8
    @NotNull
    public List<T> get() {
        Function0<Boolean> function0 = this.expireAction;
        if (function0 != null && function0.invoke().booleanValue()) {
            List<T> listInvoke = this.requestAction.invoke();
            if (d() && !listInvoke.isEmpty()) {
                this.cacheCore.a(this.memCacheKey, listInvoke);
            }
            return this.cacheCore.get(this.memCacheKey);
        }
        if (d() && this.cacheCore.b(this.memCacheKey)) {
            return this.cacheCore.get(this.memCacheKey);
        }
        if (!d() || this.cacheCore.b(this.memCacheKey)) {
            return CollectionsKt.emptyList();
        }
        List<T> listInvoke2 = this.requestAction.invoke();
        if (d() && !listInvoke2.isEmpty()) {
            this.cacheCore.a(this.memCacheKey, listInvoke2);
        }
        return this.cacheCore.get(this.memCacheKey);
    }
}
