package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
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

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\b\u0000\u0018\u0000 D2\u00020\u0001:\u0001\"BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\b*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u00106\"\u0004\b=\u00108R\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u00106\"\u0004\b@\u00108R\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\bB\u00106\"\u0004\bC\u00108¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/xkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "rx", "ry", "startAngle", "endAngle", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;IIIII)V", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "e", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "Lkotlinx/serialization/json/JsonObject;", "", "key", "default", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "d", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "c", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getRx", "()I", "setRx", "(I)V", "getRy", "setRy", "f", "getStartAngle", "setStartAngle", "g", "getEndAngle", "setEndAngle", CmcdData.STREAMING_FORMAT_HLS, "getOffset", "setOffset", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetRotatePic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetRotatePic.kt\ncom/heytap/facekit/mcuWidget/McuWidgetRotatePic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
/* loaded from: classes8.dex */
public final class xkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType j = WatchFaceWidgetType.ROTATION_PIC;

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
    public int rx;

    /* renamed from: e, reason: from kotlin metadata */
    public int ry;

    /* renamed from: f, reason: from kotlin metadata */
    public int startAngle;

    /* renamed from: g, reason: from kotlin metadata */
    public int endAngle;

    /* renamed from: h, reason: from kotlin metadata */
    public int offset;

    public xkb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(align, "align");
        this.header = header;
        this.position = position;
        this.align = align;
        this.rx = i;
        this.ry = i2;
        this.startAngle = i3;
        this.endAngle = i4;
        this.offset = i5;
    }

    private final int b(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int c(xkb xkbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return xkbVar.b(jsonObject, str, i);
    }

    private final int e(JsonPrimitive value) {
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

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.h(this.rx);
        writer.h(this.ry);
        writer.h(this.startAngle);
        writer.h(this.endAngle);
        writer.f(this.offset);
    }

    public void d(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iA = rkb.a.a(b(jsonObject, "align", 65535));
        Object obj = jsonObject.get("id");
        int iE = e(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        Object obj2 = jsonObject.get("widget_id");
        int iE2 = e(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null);
        int iC = c(this, jsonObject, "img_format", 0, 2, null);
        String strI = eb1.i(jsonObject, "img_path", "");
        int iE3 = strI.length() > 0 ? g3a.e(context.getImagePool(), strI, iC, context.getEncodingMode(), 0, 8, null) : 0;
        this.header = new Header(b(jsonObject, "widget_type", j.getValue()), b(jsonObject, "type", 0), b(jsonObject, DBTableConstants.PhysicalFitnessTable.TYPE_ID, 0), 44, iE, iE2, b(jsonObject, "color_id", 0), 0, 0);
        this.position = new Position(c(this, jsonObject, "x", 0, 2, null), c(this, jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, b(jsonObject, "alian_obj", 0));
        this.rx = c(this, jsonObject, "rx", 0, 2, null);
        this.ry = c(this, jsonObject, "ry", 0, 2, null);
        this.startAngle = c(this, jsonObject, "start_angle", 0, 2, null);
        this.endAngle = c(this, jsonObject, "end_angle", 0, 2, null);
        this.offset = iE3;
    }

    public /* synthetic */ xkb(Header header, Position position, Align align, int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new Header(j.getValue(), 0, 0, 44, 0, 0, 0, 0, 0, 502, null) : header, (i6 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i6 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i6 & 8) != 0 ? 0 : i, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? 0 : i3, (i6 & 64) != 0 ? LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE : i4, (i6 & 128) != 0 ? 0 : i5);
    }
}
