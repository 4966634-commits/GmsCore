package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/job;", "", "", "saveDirPath", "Lcom/oplus/aiunit/vision/qnm;", "template", "widgetId", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Lcom/oplus/aiunit/vision/qnm;", "()Lcom/oplus/aiunit/vision/qnm;", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.job, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MediaEditSessionContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String saveDirPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final qnm template;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String widgetId;

    public MediaEditSessionContext(@NotNull String saveDirPath, @Nullable qnm qnmVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        this.saveDirPath = saveDirPath;
        this.template = qnmVar;
        this.widgetId = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSaveDirPath() {
        return this.saveDirPath;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final qnm getTemplate() {
        return this.template;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaEditSessionContext)) {
            return false;
        }
        MediaEditSessionContext mediaEditSessionContext = (MediaEditSessionContext) other;
        return Intrinsics.areEqual(this.saveDirPath, mediaEditSessionContext.saveDirPath) && Intrinsics.areEqual(this.template, mediaEditSessionContext.template) && Intrinsics.areEqual(this.widgetId, mediaEditSessionContext.widgetId);
    }

    public int hashCode() {
        int iHashCode = this.saveDirPath.hashCode() * 31;
        qnm qnmVar = this.template;
        int iHashCode2 = (iHashCode + (qnmVar == null ? 0 : qnmVar.hashCode())) * 31;
        String str = this.widgetId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaEditSessionContext(saveDirPath=" + this.saveDirPath + ", template=" + this.template + ", widgetId=" + this.widgetId + ")";
    }
}
