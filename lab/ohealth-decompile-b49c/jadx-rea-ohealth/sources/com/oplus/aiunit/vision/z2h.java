package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/z2h;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlin/Result;", "result", "<init>", "(Ljava/lang/Object;)V", "b", "()Ljava/lang/Object;", "default", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;)Ljava/lang/Object;", "c", "Ljava/lang/Object;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class z2h<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object result;

    public z2h(@NotNull Object obj) {
        this.result = obj;
    }

    public final T a(T t) {
        T t2 = (T) this.result;
        return Result.m4895isFailureimpl(t2) ? t : t2;
    }

    @Nullable
    public final T b() {
        T t = (T) this.result;
        if (Result.m4895isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public final T c() throws Exception {
        T t = (T) this.result;
        ResultKt.throwOnFailure(t);
        return t;
    }
}
