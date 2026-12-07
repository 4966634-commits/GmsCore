package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.fitness.data.DataType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public final class fv7 implements ii8 {
    public final Set<Scope> a;

    public static final class a {
        public final Set<Scope> a;

        public a() {
            this.a = new HashSet();
        }

        @RecentlyNonNull
        public final a a(int i) {
            ise.b(i == 0 || i == 1, "valid access types are FitnessOptions.ACCESS_READ or FitnessOptions.ACCESS_WRITE");
            if (i == 0) {
                this.a.add(new Scope("https://www.googleapis.com/auth/fitness.sleep.read"));
                return this;
            }
            if (i == 1) {
                this.a.add(new Scope("https://www.googleapis.com/auth/fitness.sleep.write"));
            }
            return this;
        }

        @RecentlyNonNull
        public final a b(@RecentlyNonNull DataType dataType, int i) {
            ise.b(i == 0 || i == 1, "valid access types are FitnessOptions.ACCESS_READ or FitnessOptions.ACCESS_WRITE");
            String strZzk = dataType.zzk();
            String strZzl = dataType.zzl();
            if (i == 0 && strZzk != null) {
                this.a.add(new Scope(strZzk));
                return this;
            }
            if (i == 1 && strZzl != null) {
                this.a.add(new Scope(strZzl));
            }
            return this;
        }

        @RecentlyNonNull
        public final fv7 c() {
            return new fv7(this);
        }
    }

    public fv7(a aVar) {
        this.a = aVar.a;
    }

    @RecentlyNonNull
    public static a c() {
        return new a();
    }

    @Override // com.oplus.aiunit.vision.ii8
    public final int a() {
        return 3;
    }

    @Override // com.oplus.aiunit.vision.ii8
    @RecentlyNonNull
    public final List<Scope> b() {
        return new ArrayList(this.a);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fv7) {
            return this.a.equals(((fv7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.a);
    }

    @Override // com.oplus.aiunit.vision.ii8
    @RecentlyNonNull
    public final Bundle toBundle() {
        return new Bundle();
    }
}
