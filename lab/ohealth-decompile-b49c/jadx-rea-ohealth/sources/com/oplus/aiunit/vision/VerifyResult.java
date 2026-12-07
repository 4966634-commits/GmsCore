package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/qbo;", "", "", "success", "", "ticket", "isCancel", "<init>", "(ZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "Ljava/lang/String;", "getTicket", "c", "account_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qbo, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class VerifyResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean success;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String ticket;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isCancel;

    public VerifyResult(boolean z, @NotNull String ticket, boolean z2) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        this.success = z;
        this.ticket = ticket;
        this.isCancel = z2;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsCancel() {
        return this.isCancel;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyResult)) {
            return false;
        }
        VerifyResult verifyResult = (VerifyResult) other;
        return this.success == verifyResult.success && Intrinsics.areEqual(this.ticket, verifyResult.ticket) && this.isCancel == verifyResult.isCancel;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.success) * 31) + this.ticket.hashCode()) * 31) + Boolean.hashCode(this.isCancel);
    }

    @NotNull
    public String toString() {
        return "VerifyResult(success=" + this.success + ", ticket=" + this.ticket + ", isCancel=" + this.isCancel + ")";
    }
}
