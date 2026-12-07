package com.heytap.health.data_migration.protocol.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/data_migration/protocol/bean/ExchangeMY;", "", "k", "", "<init>", "(Ljava/lang/String;)V", "getK", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class ExchangeMY {

    @NotNull
    private final String k;

    public ExchangeMY(@NotNull String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        this.k = k;
    }

    public static /* synthetic */ ExchangeMY copy$default(ExchangeMY exchangeMY, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeMY.k;
        }
        return exchangeMY.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getK() {
        return this.k;
    }

    @NotNull
    public final ExchangeMY copy(@NotNull String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        return new ExchangeMY(k);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExchangeMY) && Intrinsics.areEqual(this.k, ((ExchangeMY) other).k);
    }

    @NotNull
    public final String getK() {
        return this.k;
    }

    public int hashCode() {
        return this.k.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExchangeMY(k=" + this.k + ")";
    }
}
