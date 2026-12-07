package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/zve;", "", "", "previewPath", "Ljava/io/File;", "packageDir", "", "perShareDir", "Lcom/oplus/aiunit/vision/w0n;", "session", "<init>", "(Ljava/lang/String;Ljava/io/File;ZLcom/oplus/aiunit/vision/w0n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Ljava/io/File;", "()Ljava/io/File;", "Z", "()Z", "d", "Lcom/oplus/aiunit/vision/w0n;", "()Lcom/oplus/aiunit/vision/w0n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.zve, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PreparedShare {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final File packageDir;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean perShareDir;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateSharePreSignSession session;

    public PreparedShare(@Nullable String str, @NotNull File packageDir, boolean z, @NotNull TemplateSharePreSignSession session) {
        Intrinsics.checkNotNullParameter(packageDir, "packageDir");
        Intrinsics.checkNotNullParameter(session, "session");
        this.previewPath = str;
        this.packageDir = packageDir;
        this.perShareDir = z;
        this.session = session;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final File getPackageDir() {
        return this.packageDir;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getPerShareDir() {
        return this.perShareDir;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TemplateSharePreSignSession getSession() {
        return this.session;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreparedShare)) {
            return false;
        }
        PreparedShare preparedShare = (PreparedShare) other;
        return Intrinsics.areEqual(this.previewPath, preparedShare.previewPath) && Intrinsics.areEqual(this.packageDir, preparedShare.packageDir) && this.perShareDir == preparedShare.perShareDir && Intrinsics.areEqual(this.session, preparedShare.session);
    }

    public int hashCode() {
        String str = this.previewPath;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.packageDir.hashCode()) * 31) + Boolean.hashCode(this.perShareDir)) * 31) + this.session.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreparedShare(previewPath=" + this.previewPath + ", packageDir=" + this.packageDir + ", perShareDir=" + this.perShareDir + ", session=" + this.session + ")";
    }
}
