package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class qlr extends yws {
    public final String a;
    public final Class b;

    public /* synthetic */ qlr(String str, Class cls, byte[] bArr) {
        this.a = str;
        this.b = cls;
    }

    @Override // com.oplus.aiunit.vision.yws
    public final String a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.yws
    public final Class b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yws) {
            yws ywsVar = (yws) obj;
            if (this.a.equals(ywsVar.a()) && this.b.equals(ywsVar.b())) {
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
        StringBuilder sb = new StringBuilder(str.length() + 27 + length + 1);
        sb.append("RpcSpec{path=");
        sb.append(str);
        sb.append(", payloadType=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
