package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.oplus.aiunit.vision.q6l;

/* loaded from: classes4.dex */
public final class vx0 extends q6l.c {
    public final String a;
    public final String b;
    public final boolean c;

    public vx0(String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.b = str2;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.q6l.c
    public boolean b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.q6l.c
    public String c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.q6l.c
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q6l.c) {
            q6l.c cVar = (q6l.c) obj;
            if (this.a.equals(cVar.d()) && this.b.equals(cVar.c()) && this.c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.c ? zzfjm.zzp : 1237) ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "OsData{osRelease=" + this.a + ", osCodeName=" + this.b + ", isRooted=" + this.c + "}";
    }
}
