package com.airbnb.lottie.compose;

import androidx.compose.runtime.State;
import com.oplus.aiunit.vision.e5b;
import com.oplus.aiunit.vision.i5b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
final class LottieDynamicPropertiesKt$rememberLottieDynamicProperty$2$1 extends Lambda implements Function1<i5b<Object>, Object> {
    final /* synthetic */ State<Function1<i5b<Object>, Object>> $callbackState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LottieDynamicPropertiesKt$rememberLottieDynamicProperty$2$1(State<? extends Function1<? super i5b<Object>, Object>> state) {
        super(1);
        this.$callbackState$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(@NotNull i5b<Object> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return e5b.c(this.$callbackState$delegate).invoke(it);
    }
}
