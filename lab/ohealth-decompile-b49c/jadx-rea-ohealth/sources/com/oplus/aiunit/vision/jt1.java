package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/jt1;", "Lcom/oplus/aiunit/vision/vjm;", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class jt1 extends vjm {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt1(@NotNull Function0<Unit> onClick) {
        super(w0h.j(com.heytap.health.home.impl.R$string.home_tl_tag_blood_oxygen_low), 6, onClick);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
    }
}
