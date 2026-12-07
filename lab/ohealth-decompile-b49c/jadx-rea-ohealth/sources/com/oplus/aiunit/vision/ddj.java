package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0018\"\u0004\b\u001c\u0010\u001aR(\u0010#\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/ddj;", "Lcom/oplus/aiunit/vision/r51;", "Lcom/oplus/aiunit/vision/pki;", "singleDimenData", "<init>", "(Lcom/oplus/aiunit/vision/pki;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "g", "Lcom/oplus/aiunit/vision/pki;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/pki;", "Lcom/oplus/aiunit/vision/srg;", "b", "Lcom/oplus/aiunit/vision/srg;", "c", "()Lcom/oplus/aiunit/vision/srg;", "setFinalDateRange", "(Lcom/oplus/aiunit/vision/srg;)V", "finalDateRange", "", "value", "d", "()Ljava/lang/String;", "setDeviceContent", "(Ljava/lang/String;)V", "deviceContent", "setDeviceTitle", "deviceTitle", "Lcom/oplus/aiunit/vision/z2b;", "f", "()Lcom/oplus/aiunit/vision/z2b;", "setFinalVisibleType", "(Lcom/oplus/aiunit/vision/z2b;)V", "finalVisibleType", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ddj implements r51 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final pki singleDimenData;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public RelativeDateRange finalDateRange;

    public ddj(@NotNull pki singleDimenData) {
        Intrinsics.checkNotNullParameter(singleDimenData, "singleDimenData");
        this.singleDimenData = singleDimenData;
    }

    @Override // com.oplus.aiunit.vision.r51
    public boolean a() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    public String b() {
        return this.singleDimenData.getDeviceTitle();
    }

    @Override // com.oplus.aiunit.vision.r51
    @Nullable
    /* renamed from: c, reason: from getter */
    public RelativeDateRange getFinalDateRange() {
        return this.finalDateRange;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    public String d() {
        return this.singleDimenData.getDeviceContent();
    }

    @Override // com.oplus.aiunit.vision.r51
    @Nullable
    public z2b f() {
        return this.singleDimenData.getDataType();
    }

    @Override // com.oplus.aiunit.vision.r51
    public boolean g() {
        return true;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final pki getSingleDimenData() {
        return this.singleDimenData;
    }
}
