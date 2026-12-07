package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.hca;

/* loaded from: classes4.dex */
public final class hx0 extends hca.a {
    public final String a;
    public final String b;
    public final String c;

    public hx0(String str, @Nullable String str2, @Nullable String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.oplus.aiunit.vision.hca.a
    @NonNull
    public String c() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.hca.a
    @Nullable
    public String d() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.hca.a
    @Nullable
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof hca.a) {
            hca.a aVar = (hca.a) obj;
            if (this.a.equals(aVar.c()) && ((str = this.b) != null ? str.equals(aVar.e()) : aVar.e() == null) && ((str2 = this.c) != null ? str2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.a + ", firebaseInstallationId=" + this.b + ", firebaseAuthenticationToken=" + this.c + "}";
    }
}
