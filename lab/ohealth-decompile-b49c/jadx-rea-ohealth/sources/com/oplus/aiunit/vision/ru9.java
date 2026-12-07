package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/ru9;", ExifInterface.GPS_DIRECTION_TRUE, "", "endValue", "Landroid/animation/ObjectAnimator;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;)Landroid/animation/ObjectAnimator;", "Lkotlin/Function0;", "", "cb", "b", "(Lkotlin/jvm/functions/Function0;)V", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface ru9<T> {
    @NotNull
    ObjectAnimator a(T endValue);

    void b(@NotNull Function0<Unit> cb);
}
