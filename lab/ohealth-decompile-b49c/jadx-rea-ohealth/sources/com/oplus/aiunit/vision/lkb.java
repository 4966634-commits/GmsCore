package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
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
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b3\b\u0000\u0018\u0000 R2\u00020\u0001:\u0001\u001dB9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010-\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\"\u00109\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010-\u001a\u0004\b7\u0010/\"\u0004\b8\u00101R\"\u0010=\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010-\u001a\u0004\b;\u0010/\"\u0004\b<\u00101R\"\u0010A\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010-\u001a\u0004\b?\u0010/\"\u0004\b@\u00101R\"\u0010E\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010-\u001a\u0004\bC\u0010/\"\u0004\bD\u00101R\"\u0010I\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010-\u001a\u0004\bG\u0010/\"\u0004\bH\u00101R\"\u0010M\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010-\u001a\u0004\bK\u0010/\"\u0004\bL\u00101R\"\u0010Q\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010-\u001a\u0004\bO\u0010/\"\u0004\bP\u00101¨\u0006S"}, d2 = {"Lcom/oplus/aiunit/vision/lkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/qm0;", "area", "", "type", "color", "tran", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/qm0;III)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "value", Name.LENGTH, "", "e", "(Lcom/oplus/aiunit/vision/alb;Ljava/lang/String;I)V", "Lkotlinx/serialization/json/JsonPrimitive;", "c", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "version", "", "d", "(I)[B", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/qm0;", "getArea", "()Lcom/oplus/aiunit/vision/qm0;", "setArea", "(Lcom/oplus/aiunit/vision/qm0;)V", "I", "getType", "()I", "setType", "(I)V", "getColor", "setColor", "getTran", "setTran", "f", "getProviderId", "setProviderId", "providerId", "g", "getBgColor", "setBgColor", "bgColor", CmcdData.STREAMING_FORMAT_HLS, "getTextColor", "setTextColor", "textColor", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getFontSize", "setFontSize", TtmlNode.ATTR_TTS_FONT_SIZE, "j", "getIconSize", "setIconSize", "iconSize", "k", "getSpaceSize", "setSpaceSize", "spaceSize", CmcdData.STREAM_TYPE_LIVE, "getRawColor", "setRawColor", "rawColor", CmcdData.OBJECT_TYPE_MANIFEST, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetEditWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetEditWidget.kt\ncom/heytap/facekit/mcuWidget/McuWidgetEditWidget\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
/* loaded from: classes8.dex */
public final class lkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType n = WatchFaceWidgetType.EDIT_WIDGET;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Area area;

    /* renamed from: c, reason: from kotlin metadata */
    public int type;

    /* renamed from: d, reason: from kotlin metadata */
    public int color;

    /* renamed from: e, reason: from kotlin metadata */
    public int tran;

    /* renamed from: f, reason: from kotlin metadata */
    public int providerId;

    /* renamed from: g, reason: from kotlin metadata */
    public int bgColor;

    /* renamed from: h, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: i, reason: from kotlin metadata */
    public int fontSize;

    /* renamed from: j, reason: from kotlin metadata */
    public int iconSize;

    /* renamed from: k, reason: from kotlin metadata */
    public int spaceSize;

    /* renamed from: l, reason: from kotlin metadata */
    public int rawColor;

    public lkb() {
        this(null, null, 0, 0, 0, 31, null);
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.header.b(writer);
        this.area.c(writer);
        writer.h(this.type);
        writer.g(2);
        writer.f(this.color);
        writer.f(this.tran);
        writer.g(8);
    }

    public void b(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int value = n.getValue();
        Object obj = jsonObject.get("id");
        int iC = c(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        Object obj2 = jsonObject.get("widget_id");
        this.header = new Header(value, 0, 0, 52, iC, c(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null), 0, 0, 0);
        this.area = new Area(eb1.g(jsonObject, "x", 0, 2, null), eb1.g(jsonObject, "y", 0, 2, null), eb1.g(jsonObject, "w", 0, 2, null), eb1.g(jsonObject, CmcdData.STREAMING_FORMAT_HLS, 0, 2, null));
        this.type = eb1.g(jsonObject, "edit_widget_mProviderMode", 0, 2, null);
        int iG = eb1.g(jsonObject, "color", 0, 2, null);
        this.rawColor = iG;
        this.color = iG == 0 ? 0 : -1;
        this.tran = eb1.g(jsonObject, "alpha", 0, 2, null);
        this.providerId = eb1.g(jsonObject, "edit_widget_mProviderId", 0, 2, null);
        this.bgColor = eb1.g(jsonObject, "edit_widget_bg", 0, 2, null);
        this.textColor = eb1.f(jsonObject, "edit_widget_text_color", -1);
        this.fontSize = eb1.g(jsonObject, "edit_widget_font_size", 0, 2, null);
        this.iconSize = eb1.g(jsonObject, "edit_widget_icon_size", 0, 2, null);
        this.spaceSize = eb1.g(jsonObject, "edit_widget_space_size", 0, 2, null);
    }

    public final int c(JsonPrimitive value) {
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

    @NotNull
    public final byte[] d(int version) {
        if (version != 2) {
            throw new IllegalArgumentException("unsupported editwidget config version=" + version + ", only 2 (config_5)");
        }
        EditWidgetDataEntry editWidgetDataEntryA = us6.a.a(this.providerId);
        String uuidDomestic = editWidgetDataEntryA != null ? editWidgetDataEntryA.getUuidDomestic() : null;
        if (uuidDomestic == null) {
            uuidDomestic = "";
        }
        int i = (editWidgetDataEntryA == null || !editWidgetDataEntryA.getClickEn()) ? 0 : 1;
        alb albVar = new alb(null, 1, null);
        e(albVar, uuidDomestic, 32);
        albVar.h(this.area.getX());
        albVar.h(this.area.getY());
        albVar.h(this.header.getEditWidgetId());
        albVar.h(this.type);
        albVar.f(-1);
        albVar.c(this.rawColor != 0 ? 0 : 1);
        albVar.c(i);
        albVar.g(2);
        albVar.f(this.bgColor);
        albVar.f(this.textColor);
        albVar.f(this.fontSize);
        albVar.f(this.iconSize);
        albVar.f(this.spaceSize);
        albVar.f(0);
        byte[] bArrB = albVar.b();
        if (bArrB.length == 72) {
            return bArrB;
        }
        throw new IllegalStateException("McuWidgetEditWidget config byte size mismatch, expect=72 actual=" + bArrB.length);
    }

    public final void e(alb writer, String value, int length) {
        byte[] bArrEncodeToByteArray = StringsKt.encodeToByteArray(value);
        int iMin = Math.min(bArrEncodeToByteArray.length, length);
        writer.e(bArrEncodeToByteArray, 0, iMin);
        writer.g(length - iMin);
    }

    public lkb(@NotNull Header header, @NotNull Area area, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(area, "area");
        this.header = header;
        this.area = area;
        this.type = i;
        this.color = i2;
        this.tran = i3;
        this.textColor = -1;
    }

    public /* synthetic */ lkb(Header header, Area area, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? new Header(n.getValue(), 0, 0, 52, 0, 0, 0, 0, 0, 502, null) : header, (i4 & 2) != 0 ? new Area(0, 0, 0, 0, 15, null) : area, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3);
    }
}
