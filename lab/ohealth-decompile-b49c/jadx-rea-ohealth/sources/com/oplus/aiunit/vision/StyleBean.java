package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0011R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u001f\u0010\u0011R$\u0010&\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\r\u0010$\"\u0004\b\"\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/crl;", "", "", "wfUnique", "", "wfCategory", "wfName", "", "isCurrent", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "setWfUnique", "(Ljava/lang/String;)V", "b", "c", "setWfName", "Z", "e", "()Z", "setCurrent", "(Z)V", "Ljava/lang/Integer;", "getWfCategory", "()Ljava/lang/Integer;", "setWfCategory", "(Ljava/lang/Integer;)V", "g", "previewUrl", "Landroid/graphics/drawable/Drawable;", "f", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;)V", "previewDrawable", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.crl, reason: from toString */
/* loaded from: classes2.dex */
public final class StyleBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String wfUnique;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public String wfName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public boolean isCurrent;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public Integer wfCategory;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public String previewUrl;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public Drawable previewDrawable;

    public StyleBean(@NotNull String wfUnique, int i, @NotNull String wfName, boolean z) {
        Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
        Intrinsics.checkNotNullParameter(wfName, "wfName");
        this.wfUnique = wfUnique;
        this.wfName = wfName;
        this.isCurrent = z;
        this.wfCategory = Integer.valueOf(i);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Drawable getPreviewDrawable() {
        return this.previewDrawable;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getWfName() {
        return this.wfName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getWfUnique() {
        return this.wfUnique;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    public final void f(@Nullable Drawable drawable) {
        this.previewDrawable = drawable;
    }

    public final void g(@Nullable String str) {
        this.previewUrl = str;
    }

    @NotNull
    public String toString() {
        return "StyleBean(wfUnique='" + this.wfUnique + "', wfName='" + this.wfName + "', isCurrent=" + this.isCurrent + ", wfCategory=" + this.wfCategory + ", previewUrl=" + this.previewUrl + ", previewDrawable=" + this.previewDrawable + ")";
    }
}
