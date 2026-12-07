package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes7.dex */
public final class fse {

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fse)) {
            return false;
        }
        fse fseVar = (fse) obj;
        return Intrinsics.areEqual(this.a, fseVar.a) && Intrinsics.areEqual(this.b, fseVar.b);
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PreUploadRspData(objId=" + this.a + ", bucketName=" + this.b + ")";
    }
}
