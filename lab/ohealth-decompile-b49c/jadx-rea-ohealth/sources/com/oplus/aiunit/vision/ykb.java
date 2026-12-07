package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/ykb;", "Lcom/oplus/aiunit/vision/at9;", "", "widgetId", "<init>", "(I)V", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "c", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "I", "getWidgetId", "()I", "setWidgetId", "Lcom/oplus/aiunit/vision/vq8;", "b", "()Lcom/oplus/aiunit/vision/vq8;", TtmlNode.TAG_HEAD, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ykb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType c = WatchFaceWidgetType.STYLE_ANIM;

    /* renamed from: a, reason: from kotlin metadata */
    public int widgetId;

    public ykb(int i) {
        this.widgetId = i;
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        b().b(writer);
    }

    @NotNull
    public Header b() {
        return new Header(c.getValue(), 0, 0, 24, this.widgetId, 0, 0, 0, 0);
    }

    public void c(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        String content;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = jsonObject.get("id");
        Integer intOrNull = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
            intOrNull = StringsKt.toIntOrNull(content);
        }
        if (intOrNull != null) {
            this.widgetId = intOrNull.intValue();
        }
    }

    public /* synthetic */ ykb(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
