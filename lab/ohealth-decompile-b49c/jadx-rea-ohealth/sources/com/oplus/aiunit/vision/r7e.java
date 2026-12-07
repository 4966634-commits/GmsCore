package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/r7e;", "Lcom/oplus/aiunit/vision/c7;", "", "Lcom/oplus/aiunit/vision/n7e;", "param", "Lcom/oplus/aiunit/vision/rx9;", "update", "<init>", "(Lcom/oplus/aiunit/vision/n7e;Lcom/oplus/aiunit/vision/rx9;)V", "endValue", "Landroid/animation/ObjectAnimator;", "k", "([F)Landroid/animation/ObjectAnimator;", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class r7e extends c7<float[]> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7e(@NotNull Param<float[]> param, @NotNull rx9 update) {
        super(param, update);
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(update, "update");
    }

    @Override // com.oplus.aiunit.vision.ru9
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public ObjectAnimator a(@NotNull float[] endValue) {
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this, new s7e(), new py7(), h(), endValue);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfObject, "ofObject(...)");
        return objectAnimatorOfObject;
    }
}
