package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public final class a0f {

    @Nullable
    public final ErrorCode a;

    @Nullable
    public final Bitmap b;

    @Nullable
    public final String c;

    public a0f() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final ErrorCode a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0f)) {
            return false;
        }
        a0f a0fVar = (a0f) obj;
        return this.a == a0fVar.a && Intrinsics.areEqual(this.b, a0fVar.b) && Intrinsics.areEqual(this.c, a0fVar.c);
    }

    public int hashCode() {
        ErrorCode errorCode = this.a;
        int iHashCode = (errorCode == null ? 0 : errorCode.hashCode()) * 31;
        Bitmap bitmap = this.b;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProcessResult(code=" + this.a + ", bitmap=" + this.b + ", jsonString=" + this.c + ")";
    }

    public a0f(@Nullable ErrorCode errorCode, @Nullable Bitmap bitmap, @Nullable String str) {
        this.a = errorCode;
        this.b = bitmap;
        this.c = str;
    }

    public /* synthetic */ a0f(ErrorCode errorCode, Bitmap bitmap, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : errorCode, (i & 2) != 0 ? null : bitmap, (i & 4) != 0 ? null : str);
    }
}
