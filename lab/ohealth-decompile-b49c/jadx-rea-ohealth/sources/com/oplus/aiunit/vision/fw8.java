package com.oplus.aiunit.vision;

import androidx.annotation.Size;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR \u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u000b\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\rR \u0010\u0015\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\rR \u0010\u0018\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0016\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/fw8;", "", "<init>", "()V", "", "coroutineName", "Lkotlin/coroutines/CoroutineContext;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lkotlin/coroutines/CoroutineContext;", "c", "b", "Lkotlin/coroutines/CoroutineContext;", "d", "()Lkotlin/coroutines/CoroutineContext;", "getDefault$annotations", "Default", "f", "getMain$annotations", "Main", "e", "getIO$annotations", "IO", "getUnconfined", "getUnconfined$annotations", "Unconfined", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class fw8 {

    @NotNull
    public static final fw8 a = new fw8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineContext Default = Dispatchers.getDefault().plus(new Coroutine("KD"));

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineContext Main = Dispatchers.getMain().plus(new Coroutine("KM"));

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineContext IO = Dispatchers.getIO().plus(new Coroutine("KO"));

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineContext Unconfined = Dispatchers.getUnconfined().plus(new Coroutine("KU"));

    @NotNull
    public final CoroutineContext a(@Size(max = 12) @NotNull String coroutineName) {
        Intrinsics.checkNotNullParameter(coroutineName, "coroutineName");
        return Dispatchers.getDefault().plus(new Coroutine("KD")).plus(new CoroutineName(coroutineName));
    }

    @NotNull
    public final CoroutineContext b(@Size(max = 12) @NotNull String coroutineName) {
        Intrinsics.checkNotNullParameter(coroutineName, "coroutineName");
        return Dispatchers.getIO().plus(new Coroutine("KO")).plus(new CoroutineName(coroutineName));
    }

    @NotNull
    public final CoroutineContext c(@Size(max = 12) @NotNull String coroutineName) {
        Intrinsics.checkNotNullParameter(coroutineName, "coroutineName");
        return Dispatchers.getMain().plus(new Coroutine("KM")).plus(new CoroutineName(coroutineName));
    }

    @NotNull
    public final CoroutineContext d() {
        return Default;
    }

    @NotNull
    public final CoroutineContext e() {
        return IO;
    }

    @NotNull
    public final CoroutineContext f() {
        return Main;
    }
}
