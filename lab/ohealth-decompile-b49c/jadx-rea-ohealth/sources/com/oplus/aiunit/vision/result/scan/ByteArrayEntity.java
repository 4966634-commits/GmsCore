package com.oplus.aiunit.vision.result.scan;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "", "byteArray", "", "width", "", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "([BII)V", "getByteArray", "()[B", "getHeight", "()I", "getWidth", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class ByteArrayEntity {

    @NotNull
    public final byte[] a;
    public final int b;
    public final int c;

    @JvmOverloads
    public ByteArrayEntity(@NotNull byte[] byteArray, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        this.a = byteArray;
        this.b = i;
        this.c = i2;
    }

    public static /* synthetic */ ByteArrayEntity copy$default(ByteArrayEntity byteArrayEntity, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bArr = byteArrayEntity.a;
        }
        if ((i3 & 2) != 0) {
            i = byteArrayEntity.b;
        }
        if ((i3 & 4) != 0) {
            i2 = byteArrayEntity.c;
        }
        return byteArrayEntity.copy(bArr, i, i2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final byte[] getA() {
        return this.a;
    }

    /* renamed from: component2, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: component3, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @NotNull
    public final ByteArrayEntity copy(@NotNull byte[] byteArray, int width, int height) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        return new ByteArrayEntity(byteArray, width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ByteArrayEntity)) {
            return false;
        }
        ByteArrayEntity byteArrayEntity = (ByteArrayEntity) other;
        return Intrinsics.areEqual(this.a, byteArrayEntity.a) && this.b == byteArrayEntity.b && this.c == byteArrayEntity.c;
    }

    @NotNull
    public final byte[] getByteArray() {
        return this.a;
    }

    public final int getHeight() {
        return this.c;
    }

    public final int getWidth() {
        return this.b;
    }

    public int hashCode() {
        return Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (Arrays.hashCode(this.a) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "Entity(size: " + this.a.length + ", width: " + this.b + ", height: " + this.c + ')';
    }
}
