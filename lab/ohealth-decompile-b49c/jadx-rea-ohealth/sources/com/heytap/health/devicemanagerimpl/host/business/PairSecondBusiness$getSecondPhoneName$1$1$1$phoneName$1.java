package com.heytap.health.devicemanagerimpl.host.business;

import com.heytap.wearable.devicemanager.bean.second.PairSecond;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class PairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1 extends FunctionReferenceImpl implements Function1<byte[], PairSecond.PhoneName> {
    public static final PairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1 INSTANCE = new PairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1();

    public PairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1() {
        super(1, PairSecond.PhoneName.class, "parseFrom", "parseFrom([B)Lcom/heytap/wearable/devicemanager/bean/second/PairSecond$PhoneName;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final PairSecond.PhoneName invoke(byte[] bArr) {
        return PairSecond.PhoneName.parseFrom(bArr);
    }
}
