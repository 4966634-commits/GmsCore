package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
public final class ear extends qts {
    public final String a;
    public final ImmutableList b;
    public final ImmutableList c;
    public final ImmutableList d;

    public /* synthetic */ ear(String str, boolean z, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, byte[] bArr) {
        this.a = str;
        this.b = immutableList;
        this.c = immutableList2;
        this.d = immutableList3;
    }

    @Override // com.oplus.aiunit.vision.qts
    public final String a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.qts
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qts
    public final ImmutableList c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.qts
    public final ImmutableList d() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.qts
    public final ImmutableList e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qts) {
            qts qtsVar = (qts) obj;
            if (this.a.equals(qtsVar.a())) {
                qtsVar.b();
                if (this.b.equals(qtsVar.c()) && this.c.equals(qtsVar.d()) && this.d.equals(qtsVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ 1237) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        return this.d.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.b.toString();
        int length = string.length();
        String string2 = this.c.toString();
        int length2 = string2.length();
        String string3 = this.d.toString();
        int length3 = string3.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 59 + length + 15 + length2 + 21 + length3 + 1);
        sb.append("FeatureSpec{featureName=");
        sb.append(str);
        sb.append(", isLeSupported=false, allRpcSpecs=");
        sb.append(string);
        sb.append(", allDataSpecs=");
        sb.append(string2);
        sb.append(", allCapabilitySpecs=");
        sb.append(string3);
        sb.append("}");
        return sb.toString();
    }
}
