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

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ove;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/nve;", "Lcom/oplus/aiunit/vision/mtb;", "cacheCore", "Lkotlin/Function0;", "", "requestAction", "Ljava/util/concurrent/ExecutorService;", "executor", "<init>", "(Lcom/oplus/aiunit/vision/mtb;Lkotlin/jvm/functions/Function0;Ljava/util/concurrent/ExecutorService;)V", "", "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/nve;", "get", "(Ljava/lang/String;)Ljava/util/List;", "", "b", "()Z", "Ljava/lang/String;", "memCacheKey", "Lcom/oplus/aiunit/vision/mtb;", "c", "Lkotlin/jvm/functions/Function0;", "d", "Ljava/util/concurrent/ExecutorService;", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "setExecutor", "(Ljava/util/concurrent/ExecutorService;)V", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ove<T> implements nve<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public String memCacheKey;

    /* renamed from: b, reason: from kotlin metadata */
    public final mtb<T> cacheCore;

    /* renamed from: c, reason: from kotlin metadata */
    public final Function0<List<T>> requestAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ExecutorService executor;

    /* JADX WARN: Multi-variable type inference failed */
    public ove(@NotNull mtb<T> cacheCore, @NotNull Function0<? extends List<? extends T>> requestAction, @NotNull ExecutorService executor) {
        Intrinsics.checkNotNullParameter(cacheCore, "cacheCore");
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.cacheCore = cacheCore;
        this.requestAction = requestAction;
        this.executor = executor;
        this.memCacheKey = "";
    }

    @Override // com.oplus.aiunit.vision.nve
    @NotNull
    public nve<T> a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.memCacheKey = key;
        return this;
    }

    public final boolean b() {
        return this.memCacheKey.length() > 0;
    }

    @Override // com.oplus.aiunit.vision.nve
    @NotNull
    public List<T> get(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (b() && this.cacheCore.b(this.memCacheKey)) {
            return this.cacheCore.get(this.memCacheKey);
        }
        if (!b() || this.cacheCore.b(this.memCacheKey)) {
            return CollectionsKt.emptyList();
        }
        List<T> listInvoke = this.requestAction.invoke();
        List<T> list = listInvoke;
        if (list != null && !list.isEmpty()) {
            this.cacheCore.a(this.memCacheKey, listInvoke);
        }
        return this.cacheCore.get(this.memCacheKey);
    }
}
