package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
public final class u4r extends vqs {
    public String a;
    public ImmutableList b;
    public ImmutableList c;
    public ImmutableList d;
    public byte e;

    @Override // com.oplus.aiunit.vision.vqs
    public final vqs a(String str) {
        this.a = str;
        return this;
    }

    @Override // com.oplus.aiunit.vision.vqs
    public final vqs b(boolean z) {
        this.e = (byte) 1;
        return this;
    }

    @Override // com.oplus.aiunit.vision.vqs
    public final vqs c(yws... ywsVarArr) {
        this.b = ImmutableList.copyOf(ywsVarArr);
        return this;
    }

    @Override // com.oplus.aiunit.vision.vqs
    public final vqs d(eos... eosVarArr) {
        this.c = ImmutableList.copyOf(eosVarArr);
        return this;
    }

    @Override // com.oplus.aiunit.vision.vqs
    public final vqs e(zbs... zbsVarArr) {
        this.d = ImmutableList.copyOf(zbsVarArr);
        return this;
    }

    @Override // com.oplus.aiunit.vision.vqs
    public final qts f() {
        String str;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        ImmutableList immutableList3;
        if (this.e == 1 && (str = this.a) != null && (immutableList = this.b) != null && (immutableList2 = this.c) != null && (immutableList3 = this.d) != null) {
            return new ear(str, false, immutableList, immutableList2, immutableList3, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" featureName");
        }
        if (this.e == 0) {
            sb.append(" isLeSupported");
        }
        if (this.b == null) {
            sb.append(" allRpcSpecs");
        }
        if (this.c == null) {
            sb.append(" allDataSpecs");
        }
        if (this.d == null) {
            sb.append(" allCapabilitySpecs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
