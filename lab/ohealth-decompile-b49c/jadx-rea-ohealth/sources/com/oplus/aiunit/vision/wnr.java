package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.common.base.Optional;

/* loaded from: classes3.dex */
public final class wnr extends str {
    public final Context a;
    public final hxl<Optional<kqr>> b;

    public wnr(Context context, hxl<Optional<kqr>> hxlVar) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.a = context;
        this.b = hxlVar;
    }

    @Override // com.oplus.aiunit.vision.str
    public final Context a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.str
    public final hxl<Optional<kqr>> b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        hxl<Optional<kqr>> hxlVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof str) {
            str strVar = (str) obj;
            if (this.a.equals(strVar.a()) && ((hxlVar = this.b) != null ? hxlVar.equals(strVar.b()) : strVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        hxl<Optional<kqr>> hxlVar = this.b;
        return (hxlVar == null ? 0 : hxlVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "FlagsContext{context=" + String.valueOf(this.a) + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }
}
