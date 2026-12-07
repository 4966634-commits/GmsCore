package com.heytap.sports.record.details.cards;

import com.heytap.databaseengine.model.PhysicalFitness;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class CardioCapacityCard$onUserInfo$2 extends FunctionReferenceImpl implements Function1<PhysicalFitness, Unit> {
    public CardioCapacityCard$onUserInfo$2(Object obj) {
        super(1, obj, CardioCapacityCard.class, "onVO2Max", "onVO2Max(Lcom/heytap/databaseengine/model/PhysicalFitness;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhysicalFitness physicalFitness) {
        invoke2(physicalFitness);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PhysicalFitness physicalFitness) {
        ((CardioCapacityCard) this.receiver).K(physicalFitness);
    }
}
