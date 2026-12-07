package com.heytap.nearx.taphttp.statitics;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/Random;", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes8.dex */
final class StatRateHelper$sampleRandom$2 extends Lambda implements Function0<Random> {
    public static final StatRateHelper$sampleRandom$2 INSTANCE = new StatRateHelper$sampleRandom$2();

    public StatRateHelper$sampleRandom$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Random invoke() {
        return new Random();
    }
}
