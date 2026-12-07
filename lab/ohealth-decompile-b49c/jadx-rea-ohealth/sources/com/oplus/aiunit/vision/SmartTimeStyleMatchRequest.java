package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b \u0010\u0011R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/mhj;", "", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "selectedImages", "Lcom/oplus/aiunit/vision/ten;", "candidateTimeStyles", "", "templateId", "", "canvasWidth", "canvasHeight", "editableWorkspaceRoot", "sessionId", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "c", "Ljava/lang/String;", "g", "d", "I", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mhj, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SmartTimeStyleMatchRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageItem> selectedImages;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TimeStyleChoice> candidateTimeStyles;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int canvasWidth;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int canvasHeight;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String editableWorkspaceRoot;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    public SmartTimeStyleMatchRequest(@NotNull List<TemplateImageItem> selectedImages, @NotNull List<TimeStyleChoice> candidateTimeStyles, @NotNull String templateId, int i, int i2, @Nullable String str, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(selectedImages, "selectedImages");
        Intrinsics.checkNotNullParameter(candidateTimeStyles, "candidateTimeStyles");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.selectedImages = selectedImages;
        this.candidateTimeStyles = candidateTimeStyles;
        this.templateId = templateId;
        this.canvasWidth = i;
        this.canvasHeight = i2;
        this.editableWorkspaceRoot = str;
        this.sessionId = sessionId;
    }

    @NotNull
    public final List<TimeStyleChoice> a() {
        return this.candidateTimeStyles;
    }

    /* renamed from: b, reason: from getter */
    public final int getCanvasHeight() {
        return this.canvasHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getCanvasWidth() {
        return this.canvasWidth;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getEditableWorkspaceRoot() {
        return this.editableWorkspaceRoot;
    }

    @NotNull
    public final List<TemplateImageItem> e() {
        return this.selectedImages;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartTimeStyleMatchRequest)) {
            return false;
        }
        SmartTimeStyleMatchRequest smartTimeStyleMatchRequest = (SmartTimeStyleMatchRequest) other;
        return Intrinsics.areEqual(this.selectedImages, smartTimeStyleMatchRequest.selectedImages) && Intrinsics.areEqual(this.candidateTimeStyles, smartTimeStyleMatchRequest.candidateTimeStyles) && Intrinsics.areEqual(this.templateId, smartTimeStyleMatchRequest.templateId) && this.canvasWidth == smartTimeStyleMatchRequest.canvasWidth && this.canvasHeight == smartTimeStyleMatchRequest.canvasHeight && Intrinsics.areEqual(this.editableWorkspaceRoot, smartTimeStyleMatchRequest.editableWorkspaceRoot) && Intrinsics.areEqual(this.sessionId, smartTimeStyleMatchRequest.sessionId);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.selectedImages.hashCode() * 31) + this.candidateTimeStyles.hashCode()) * 31) + this.templateId.hashCode()) * 31) + Integer.hashCode(this.canvasWidth)) * 31) + Integer.hashCode(this.canvasHeight)) * 31;
        String str = this.editableWorkspaceRoot;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.sessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartTimeStyleMatchRequest(selectedImages=" + this.selectedImages + ", candidateTimeStyles=" + this.candidateTimeStyles + ", templateId=" + this.templateId + ", canvasWidth=" + this.canvasWidth + ", canvasHeight=" + this.canvasHeight + ", editableWorkspaceRoot=" + this.editableWorkspaceRoot + ", sessionId=" + this.sessionId + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SmartTimeStyleMatchRequest(List list, List list2, String str, int i, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5 = (i3 & 32) != 0 ? null : str2;
        if ((i3 & 64) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str4 = string;
        } else {
            str4 = str3;
        }
        this(list, list2, str, i, i2, str5, str4);
    }
}
