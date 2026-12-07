package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u000eJ*\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/sre;", "", "", "wasMainPlaying", "", "f", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "exportWidth", "exportHeight", "", "presentationTimeUs", "Landroid/graphics/Bitmap;", "d", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface sre {
    static /* synthetic */ Object a(sre sreVar, int i, int i2, long j, Continuation<? super Bitmap> continuation) {
        return null;
    }

    static /* synthetic */ Object c(sre sreVar, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object g(sre sreVar, boolean z, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object h(sre sreVar, int i, int i2, long j, Continuation<? super Bitmap> continuation) {
        return null;
    }

    @Nullable
    default Object b(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return h(this, i, i2, j, continuation);
    }

    @Nullable
    Object d(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation);

    @Nullable
    default Object e(int i, int i2, long j, @NotNull Continuation<? super Bitmap> continuation) {
        return a(this, i, i2, j, continuation);
    }

    @Nullable
    default Object f(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return g(this, z, continuation);
    }

    @Nullable
    default Object i(@NotNull Continuation<? super Unit> continuation) {
        return c(this, continuation);
    }
}
