package com.heytap.sports.record.details.cards;

import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.SlopeAxisConfig;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "rawMin", "rawMax", "Lcom/oplus/aiunit/vision/rgj;", "b", "(FF)Lcom/oplus/aiunit/vision/rgj;", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class i0 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final SlopeAxisConfig b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return new SlopeAxisConfig(0.0f, 0.0f, false, 7, null);
        }
        boolean z = f < 0.0f && f2 > 0.0f;
        if (Math.abs(f2 - f) < 1.0E-4f) {
            if (Math.abs(f) >= 1.0E-4f && f <= 0.0f && f < 0.0f) {
                return new SlopeAxisConfig(-10.0f, 0.0f, false, 4, null);
            }
            return new SlopeAxisConfig(0.0f, 40.0f, false, 4, null);
        }
        float fD = d(f);
        float fC = c(f2);
        if (fD > fC) {
            fC = fD;
            fD = fC;
        }
        float fCoerceIn = RangesKt.coerceIn(fD, -10.0f, 40.0f);
        float fCoerceIn2 = RangesKt.coerceIn(fC, -10.0f, 40.0f);
        if (fCoerceIn >= fCoerceIn2) {
            fCoerceIn2 = RangesKt.coerceAtMost(10.0f + fCoerceIn, 40.0f);
        }
        return new SlopeAxisConfig(fCoerceIn, fCoerceIn2, z);
    }

    public static final float c(float f) {
        if (Math.abs(f) < 1.0E-4f) {
            return 0.0f;
        }
        return ((float) Math.ceil(f / 10.0f)) * 10.0f;
    }

    public static final float d(float f) {
        if (Math.abs(f) < 1.0E-4f) {
            return 0.0f;
        }
        return ((float) Math.floor(f / 10.0f)) * 10.0f;
    }
}
