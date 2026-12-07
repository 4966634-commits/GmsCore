package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001JR\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fhj;", "", "Landroid/graphics/Bitmap;", "dofBitmap", "Lcom/oplus/aiunit/vision/bp5;", "result", "", "screenW", "screenH", "Lcom/oplus/aiunit/vision/v9b;", "bgMaskOpaqueBounds", "Landroid/graphics/RectF;", "timeRect", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/phj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/bp5;IILcom/oplus/aiunit/vision/v9b;Landroid/graphics/RectF;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface fhj {
    @Nullable
    Object a(@NotNull Bitmap bitmap, @NotNull DetectResult detectResult, int i, int i2, @Nullable MaskOpaqueBounds maskOpaqueBounds, @Nullable RectF rectF, @NotNull Continuation<? super Pair<DetectResult, SmartTransform>> continuation);
}
