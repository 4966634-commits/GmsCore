package com.airbnb.lottie.compose;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.i5b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/i5b;", "it", "invoke", "(Lcom/oplus/aiunit/vision/i5b;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
/* loaded from: classes9.dex */
final class LottieDynamicProperty$1 extends Lambda implements Function1<i5b<Object>, Object> {
    final /* synthetic */ Object $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieDynamicProperty$1(Object obj) {
        super(1);
        this.$value = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(@NotNull i5b<Object> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this.$value;
    }
}
