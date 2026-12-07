package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u0013B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ujb;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "format", "", "pixelData", "", "premul", "<init>", "(III[BZ)V", "f", "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "g", "(Lcom/oplus/aiunit/vision/alb;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "e", "()I", "b", "c", "d", "[B", "Z", "()Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ujb {

    /* renamed from: a, reason: from kotlin metadata */
    public final int width;

    /* renamed from: b, reason: from kotlin metadata */
    public final int height;

    /* renamed from: c, reason: from kotlin metadata */
    public final int format;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final byte[] pixelData;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean premul;

    public ujb(int i, int i2, int i3, @NotNull byte[] pixelData, boolean z) {
        Intrinsics.checkNotNullParameter(pixelData, "pixelData");
        this.width = i;
        this.height = i2;
        this.format = i3;
        this.pixelData = pixelData;
        this.premul = z;
    }

    /* renamed from: a, reason: from getter */
    public final int getFormat() {
        return this.format;
    }

    /* renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final byte[] getPixelData() {
        return this.pixelData;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getPremul() {
        return this.premul;
    }

    /* renamed from: e, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    @NotNull
    public final byte[] f() {
        alb albVar = new alb(null, 1, null);
        g(albVar);
        return albVar.b();
    }

    public final void g(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.h(this.width);
        writer.h(this.height);
        writer.h(this.format);
        writer.h(this.premul ? 1 : 0);
        writer.f(this.pixelData.length);
        writer.d(this.pixelData);
    }

    public /* synthetic */ ujb(int i, int i2, int i3, byte[] bArr, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, bArr, (i4 & 16) != 0 ? false : z);
    }
}
