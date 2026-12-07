package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001!B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\b*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u0012*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b#\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/tkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", TypedValues.CycleType.S_WAVE_OFFSET, "jump", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;II)V", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "f", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "Lkotlinx/serialization/json/JsonObject;", "", "key", "default", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "g", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "d", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "e", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "c", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getOffset", "()I", "setOffset", "(I)V", "getJump", "setJump", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetPic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetPic.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
/* loaded from: classes8.dex */
public final class tkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType g = WatchFaceWidgetType.STATIC_PIC;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Position position;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Align align;

    /* renamed from: d, reason: from kotlin metadata */
    public int offset;

    /* renamed from: e, reason: from kotlin metadata */
    public int jump;

    public tkb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, int i2) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(align, "align");
        this.header = header;
        this.position = position;
        this.align = align;
        this.offset = i;
        this.jump = i2;
    }

    private final int b(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int c(tkb tkbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return tkbVar.b(jsonObject, str, i);
    }

    private final int f(JsonPrimitive value) {
        if (value == null) {
            return 0;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(value);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(value.getContent());
        if (intOrNull2 != null) {
            return intOrNull2.intValue();
        }
        return 0;
    }

    private final String g(JsonObject jsonObject, String str) {
        return eb1.h(jsonObject, str);
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.f(this.offset);
        writer.f(this.jump);
    }

    public void d(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iA = rkb.a.a(b(jsonObject, "align", 65535));
        int iB = b(jsonObject, "widget_type", g.getValue());
        int iB2 = b(jsonObject, "type", 0);
        Object obj = jsonObject.get("id");
        int iF = f(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        Object obj2 = jsonObject.get("widget_id");
        this.header = new Header(iB, iB2, 0, 40, iF, f(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null), b(jsonObject, "color_id", 0), 0, 0);
        this.position = new Position(c(this, jsonObject, "x", 0, 2, null), c(this, jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, b(jsonObject, "alian_obj", 0));
        Object obj3 = jsonObject.get("jump_txt");
        this.jump = e(obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null);
        String strG = g(jsonObject, "img_path");
        if (strG == null) {
            strG = "";
        }
        this.offset = g3a.e(context.getImagePool(), strG, c(this, jsonObject, "img_format", 0, 2, null), context.getEncodingMode(), 0, 8, null);
    }

    public final int e(JsonPrimitive value) {
        if (value == null) {
            return 0;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(value);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(value.getContent());
        if (intOrNull2 != null) {
            return intOrNull2.intValue();
        }
        return 0;
    }

    public /* synthetic */ tkb(Header header, Position position, Align align, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new Header(g.getValue(), 0, 0, 40, 0, 0, 0, 0, 0, 502, null) : header, (i3 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i3 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2);
    }
}
