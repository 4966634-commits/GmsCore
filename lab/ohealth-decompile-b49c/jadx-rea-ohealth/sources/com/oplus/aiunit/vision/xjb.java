package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\tB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/xjb;", "", "Lcom/oplus/aiunit/vision/zjb;", TtmlNode.TAG_HEAD, "", "widgetData", "imageData", "<init>", "(Lcom/oplus/aiunit/vision/zjb;[B[B)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "b", "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/zjb;", "getHead", "()Lcom/oplus/aiunit/vision/zjb;", "[B", "getWidgetData", "c", "getImageData", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class xjb {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final McuBinStyleHead head;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final byte[] widgetData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final byte[] imageData;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/xjb$a;", "", "<init>", "()V", "", "widgetCount", "", "widgetData", "imageData", "styleIndex", "fontNum", "Lcom/oplus/aiunit/vision/xjb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I[B[BII)Lcom/oplus/aiunit/vision/xjb;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.xjb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final xjb a(int widgetCount, @NotNull byte[] widgetData, @NotNull byte[] imageData, int styleIndex, int fontNum) {
            Intrinsics.checkNotNullParameter(widgetData, "widgetData");
            Intrinsics.checkNotNullParameter(imageData, "imageData");
            return new xjb(new McuBinStyleHead(0, widgetCount, widgetData.length, imageData.length, styleIndex, fontNum, 1, null), widgetData, imageData);
        }

        public Companion() {
        }
    }

    public xjb(@NotNull McuBinStyleHead head, @NotNull byte[] widgetData, @NotNull byte[] imageData) {
        Intrinsics.checkNotNullParameter(head, "head");
        Intrinsics.checkNotNullParameter(widgetData, "widgetData");
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        this.head = head;
        this.widgetData = widgetData;
        this.imageData = imageData;
    }

    @NotNull
    public final byte[] a() {
        alb albVar = new alb(null, 1, null);
        b(albVar);
        return albVar.b();
    }

    public final void b(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.head.a(writer);
        writer.d(this.widgetData);
        writer.d(this.imageData);
    }
}
