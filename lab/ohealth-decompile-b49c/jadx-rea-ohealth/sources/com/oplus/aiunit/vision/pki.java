package com.oplus.aiunit.vision;

import android.view.View;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0017\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/pki;", "", "Lcom/oplus/aiunit/vision/z2b;", "dataType", "Landroid/view/View;", "view", "", "deviceTitle", "deviceContent", "<init>", "(Lcom/oplus/aiunit/vision/z2b;Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/z2b;", "()Lcom/oplus/aiunit/vision/z2b;", "b", "Landroid/view/View;", "d", "()Landroid/view/View;", "c", "Ljava/lang/String;", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class pki {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final z2b dataType;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String deviceTitle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String deviceContent;

    public pki(@NotNull z2b dataType, @NotNull View view, @NotNull String deviceTitle, @NotNull String deviceContent) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(deviceTitle, "deviceTitle");
        Intrinsics.checkNotNullParameter(deviceContent, "deviceContent");
        this.dataType = dataType;
        this.view = view;
        this.deviceTitle = deviceTitle;
        this.deviceContent = deviceContent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final z2b getDataType() {
        return this.dataType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDeviceContent() {
        return this.deviceContent;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDeviceTitle() {
        return this.deviceTitle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof pki)) {
            return false;
        }
        pki pkiVar = (pki) other;
        return Intrinsics.areEqual(this.dataType, pkiVar.dataType) && Intrinsics.areEqual(this.view, pkiVar.view) && Intrinsics.areEqual(this.deviceTitle, pkiVar.deviceTitle) && Intrinsics.areEqual(this.deviceContent, pkiVar.deviceContent);
    }

    public int hashCode() {
        return (((((this.dataType.hashCode() * 31) + this.view.hashCode()) * 31) + this.deviceTitle.hashCode()) * 31) + this.deviceContent.hashCode();
    }

    @NotNull
    public String toString() {
        return this.dataType + Consistents.CONTACT_DOS + this.deviceTitle;
    }
}
