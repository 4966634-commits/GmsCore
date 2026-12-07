package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\tB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/skb;", "Lcom/oplus/aiunit/vision/at9;", "", "widgetId", "<init>", "(I)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "I", "getWidgetId", "()I", "setWidgetId", "Lcom/oplus/aiunit/vision/vq8;", "b", "()Lcom/oplus/aiunit/vision/vq8;", TtmlNode.TAG_HEAD, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class skb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType c = WatchFaceWidgetType.MINUTE_MOVE;

    @NotNull
    public static final byte[] d = {-1, -1, 1, 27, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 4, 0, 0, 0, 6, 0, 2, 0, 6, 0, 4, 0, 6, 0, 6, 0, 6, 0, 6, 0, 4, 0, 6, 0, 2, 0, 6, 0, 0, 0, 6, 0, -2, -1, 6, 0, -4, -1, 6, 0, -6, -1, 4, 0, -6, -1, 2, 0, -6, -1, 0, 0, -6, -1, -2, -1, -6, -1, -4, -1, -6, -1, -6, -1, -6, -1, -6, -1, -4, -1, -6, -1, -2, -1, -6, -1, 0, 0, -6, -1, 2, 0, -6, -1, 4, 0, -6, -1, 6, 0, -4, -1, 4, 0, -2, -1, 2, 0};

    /* renamed from: a, reason: from kotlin metadata */
    public int widgetId;

    public skb(int i) {
        this.widgetId = i;
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        b().b(writer);
        writer.d(d);
    }

    @NotNull
    public Header b() {
        return new Header(c.getValue(), 0, 0, 140, this.widgetId, 0, 0, 0, 0);
    }
}
