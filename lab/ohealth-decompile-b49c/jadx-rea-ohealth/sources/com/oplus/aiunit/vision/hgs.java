package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class hgs extends shs {
    public String a;
    public boolean b;
    public int c;
    public byte d;

    @Override // com.oplus.aiunit.vision.shs
    public final shs a(boolean z) {
        this.b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // com.oplus.aiunit.vision.shs
    public final shs b(int i) {
        this.c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // com.oplus.aiunit.vision.shs
    public final vhs c() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new hhs(str, this.b, this.c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" libraryName");
        }
        if ((this.d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final shs d(String str) {
        this.a = "vision-common";
        return this;
    }
}
