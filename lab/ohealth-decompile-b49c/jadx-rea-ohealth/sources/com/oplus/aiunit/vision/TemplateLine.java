package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplatePoint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/zum;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;", TtmlNode.START, TtmlNode.END, "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.zum, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateLine {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName(TtmlNode.START)
    @NotNull
    private final TemplatePoint start;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName(TtmlNode.END)
    @NotNull
    private final TemplatePoint end;

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateLine() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TemplatePoint getEnd() {
        return this.end;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplatePoint getStart() {
        return this.start;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateLine)) {
            return false;
        }
        TemplateLine templateLine = (TemplateLine) other;
        return Intrinsics.areEqual(this.start, templateLine.start) && Intrinsics.areEqual(this.end, templateLine.end);
    }

    public int hashCode() {
        return (this.start.hashCode() * 31) + this.end.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateLine(start=" + this.start + ", end=" + this.end + ")";
    }

    public TemplateLine(@NotNull TemplatePoint start, @NotNull TemplatePoint end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.start = start;
        this.end = end;
    }

    public /* synthetic */ TemplateLine(TemplatePoint templatePoint, TemplatePoint templatePoint2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TemplatePoint(0, 0, 3, null) : templatePoint, (i & 2) != 0 ? new TemplatePoint(0, 0, 3, null) : templatePoint2);
    }
}
