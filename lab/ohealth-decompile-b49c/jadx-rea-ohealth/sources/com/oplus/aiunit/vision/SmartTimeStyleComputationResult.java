package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/khj;", "", "", "sessionId", "", "Lcom/oplus/aiunit/vision/g2n;", "items", "Lcom/oplus/aiunit/vision/jhj;", "imageUpdates", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleContract.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/SmartTimeStyleComputationResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1563#2:143\n1634#2,3:144\n*S KotlinDebug\n*F\n+ 1 TemplateSmartTimeStyleContract.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/SmartTimeStyleComputationResult\n*L\n126#1:143\n126#1:144,3\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.khj, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SmartTimeStyleComputationResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateTimeRenderItem> items;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SmartTimeImageUpdate> imageUpdates;

    public SmartTimeStyleComputationResult(@NotNull String sessionId, @NotNull List<TemplateTimeRenderItem> items, @NotNull List<SmartTimeImageUpdate> imageUpdates) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(imageUpdates, "imageUpdates");
        this.sessionId = sessionId;
        this.items = items;
        this.imageUpdates = imageUpdates;
    }

    @NotNull
    public final List<SmartTimeImageUpdate> a() {
        return this.imageUpdates;
    }

    @NotNull
    public final List<TemplateTimeRenderItem> b() {
        return this.items;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartTimeStyleComputationResult)) {
            return false;
        }
        SmartTimeStyleComputationResult smartTimeStyleComputationResult = (SmartTimeStyleComputationResult) other;
        return Intrinsics.areEqual(this.sessionId, smartTimeStyleComputationResult.sessionId) && Intrinsics.areEqual(this.items, smartTimeStyleComputationResult.items) && Intrinsics.areEqual(this.imageUpdates, smartTimeStyleComputationResult.imageUpdates);
    }

    public int hashCode() {
        return (((this.sessionId.hashCode() * 31) + this.items.hashCode()) * 31) + this.imageUpdates.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartTimeStyleComputationResult(sessionId=" + this.sessionId + ", items=" + this.items + ", imageUpdates=" + this.imageUpdates + ")";
    }
}
