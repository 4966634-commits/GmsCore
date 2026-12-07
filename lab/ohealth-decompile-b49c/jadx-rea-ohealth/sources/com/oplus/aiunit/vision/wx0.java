package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import com.oplus.aiunit.vision.eun;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class wx0 extends eun {
    public final String a;
    public final byte[] b;
    public final Priority c;

    public static final class b extends eun.a {
        public String a;
        public byte[] b;
        public Priority c;

        @Override // com.oplus.aiunit.vision.eun.a
        public eun a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new wx0(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.eun.a
        public eun.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.eun.a
        public eun.a c(@Nullable byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // com.oplus.aiunit.vision.eun.a
        public eun.a d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = priority;
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.eun
    public String b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.eun
    @Nullable
    public byte[] c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.eun
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Priority d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eun) {
            eun eunVar = (eun) obj;
            if (this.a.equals(eunVar.b())) {
                if (Arrays.equals(this.b, eunVar instanceof wx0 ? ((wx0) eunVar).b : eunVar.c()) && this.c.equals(eunVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public wx0(String str, @Nullable byte[] bArr, Priority priority) {
        this.a = str;
        this.b = bArr;
        this.c = priority;
    }
}
