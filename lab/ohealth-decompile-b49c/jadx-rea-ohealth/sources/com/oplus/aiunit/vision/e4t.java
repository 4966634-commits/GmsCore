package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class e4t extends j4t {
    public String a;
    public boolean b;
    public int c;
    public byte d;

    @Override // com.oplus.aiunit.vision.j4t
    public final j4t a(boolean z) {
        this.b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // com.oplus.aiunit.vision.j4t
    public final j4t b(int i) {
        this.c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // com.oplus.aiunit.vision.j4t
    public final k4t c() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new g4t(str, this.b, this.c, null);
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

    public final j4t d(String str) {
        this.a = str;
        return this;
    }
}
