package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
public final class ghq extends zbs {
    public final String a;
    public final ImmutableList b;

    public ghq(String str, ImmutableList immutableList) {
        this.a = str;
        if (immutableList == null) {
            throw new NullPointerException("Null advertisers");
        }
        this.b = immutableList;
    }

    @Override // com.oplus.aiunit.vision.zbs
    public final String a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.zbs
    public final ImmutableList b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zbs) {
            zbs zbsVar = (zbs) obj;
            if (this.a.equals(zbsVar.a()) && this.b.equals(zbsVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        return this.b.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.b.toString();
        int length = string.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 40 + length + 1);
        sb.append("CapabilitySpec{capability=");
        sb.append(str);
        sb.append(", advertisers=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
