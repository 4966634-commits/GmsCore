package com.heytap.sports.record.details.cards;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class BadmintonRacketSpeedIndexCard$SwingSpeedCard$yAxisMaxNumber$1$1 extends FunctionReferenceImpl implements Function1<Integer, Integer> {
    public BadmintonRacketSpeedIndexCard$SwingSpeedCard$yAxisMaxNumber$1$1(Object obj) {
        super(1, obj, BadmintonRacketSpeedIndexCard.class, "barColor", "barColor(I)I", 0);
    }

    public final Integer invoke(int i) {
        return Integer.valueOf(((BadmintonRacketSpeedIndexCard) this.receiver).O(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }
}
