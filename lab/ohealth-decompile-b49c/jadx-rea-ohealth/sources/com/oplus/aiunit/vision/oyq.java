package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.protogen.App;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
public final class oyq extends eos {
    public final String a;
    public final Class b;
    public final ImmutableList c;
    public final ImmutableList d;
    public final f98 e;
    public final sks f;
    public final int g;

    public /* synthetic */ oyq(String str, boolean z, Class cls, int i, boolean z2, ImmutableList immutableList, ImmutableList immutableList2, App app, f98 f98Var, sks sksVar, byte[] bArr) {
        this.a = str;
        this.b = cls;
        this.g = i;
        this.c = immutableList;
        this.d = immutableList2;
        this.e = f98Var;
        this.f = sksVar;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final String a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final Class c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final boolean d() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final ImmutableList e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eos) {
            eos eosVar = (eos) obj;
            if (this.a.equals(eosVar.a())) {
                eosVar.b();
                if (this.b.equals(eosVar.c()) && this.g == eosVar.j()) {
                    eosVar.d();
                    if (this.c.equals(eosVar.e()) && this.d.equals(eosVar.f())) {
                        eosVar.g();
                        f98 f98Var = this.e;
                        if (f98Var != null ? f98Var.equals(eosVar.h()) : eosVar.h() == null) {
                            sks sksVar = this.f;
                            if (sksVar != null ? sksVar.equals(eosVar.i()) : eosVar.i() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final ImmutableList f() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final App g() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final f98 h() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ 1237) * 1000003) ^ this.b.hashCode()) * 1000003) ^ com.google.android.gms.internal.wear_companion.zzo.zza(this.g)) * 1000003) ^ 1237) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        f98 f98Var = this.e;
        int iHashCode2 = ((iHashCode * (-721379959)) ^ (f98Var == null ? 0 : f98Var.hashCode())) * 1000003;
        sks sksVar = this.f;
        return iHashCode2 ^ (sksVar != null ? sksVar.hashCode() : 0);
    }

    @Override // com.oplus.aiunit.vision.eos
    public final sks i() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.eos
    public final int j() {
        return this.g;
    }

    public final String toString() {
        String string = this.b.toString();
        int length = string.length();
        String string$ar$edu = com.google.android.gms.internal.wear_companion.zzo.toString$ar$edu(this.g);
        int length2 = string$ar$edu.length();
        String string2 = this.c.toString();
        int length3 = string2.length();
        String string3 = this.d.toString();
        int length4 = string3.length();
        sks sksVar = this.f;
        String strValueOf = String.valueOf(this.e);
        String strValueOf2 = String.valueOf(sksVar);
        int length5 = strValueOf.length();
        int length6 = strValueOf2.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 48 + length + 19 + length2 + 44 + length3 + 10 + length4 + 39 + length5 + 21 + length6 + 1);
        sb.append("DataSpec{path=");
        sb.append(str);
        sb.append(", isPathPrefix=false, payloadType=");
        sb.append(string);
        sb.append(", autoSyncSchedule=");
        sb.append(string$ar$edu);
        sb.append(", isOnDemandRefreshSupported=false, readers=");
        sb.append(string2);
        sb.append(", writers=");
        sb.append(string3);
        sb.append(", legacyCreator=null, toBytesConverter=");
        sb.append(strValueOf);
        sb.append(", fromBytesConverter=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
