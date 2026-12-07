package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/jl3;", "", "", "providerId", "", "widgetName", "providerTitle", "", "isTitle", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "d", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class jl3 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int providerId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String widgetName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String providerTitle;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isTitle;

    public jl3(int i, @NotNull String widgetName, @NotNull String providerTitle, boolean z) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(providerTitle, "providerTitle");
        this.providerId = i;
        this.widgetName = widgetName;
        this.providerTitle = providerTitle;
        this.isTitle = z;
    }

    /* renamed from: a, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getProviderTitle() {
        return this.providerTitle;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getWidgetName() {
        return this.widgetName;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsTitle() {
        return this.isTitle;
    }
}
