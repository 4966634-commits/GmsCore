package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.common.StaticFrameResolver;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import com.oplus.aiunit.vision.cpp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b.\b\u0000\u0018\u0000 k2\u00020\u0001:\u0001@Bw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010(J3\u0010+\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b+\u0010,J(\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020&2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010Q\u001a\u0004\bV\u0010S\"\u0004\bW\u0010UR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010Q\u001a\u0004\bZ\u0010S\"\u0004\b[\u0010UR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010UR\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010Q\u001a\u0004\b^\u0010S\"\u0004\b_\u0010UR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010j\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006l"}, d2 = {"Lcom/oplus/aiunit/vision/wkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "tag", "periodMs", "repeat", "reserved", "pdaDataOffset", "pdaDataSize", "", "reservedExt", "Lcom/oplus/aiunit/vision/cpp;", "healthState", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;IIIIII[BLcom/oplus/aiunit/vision/cpp;)V", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "fps", "Lcom/oplus/aiunit/vision/ix6;", "context", "d", "(Lkotlinx/serialization/json/JsonObject;ILcom/oplus/aiunit/vision/ix6;)[B", "table", "c", "(Lkotlinx/serialization/json/JsonObject;ILcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/cpp;)[B", "", "folder", "", "g", "(Ljava/lang/String;)Ljava/util/List;", TypedValues.AttributesType.S_TARGET, "magic", "", "j", "([BI)V", "frameFolder", "tailFrameAbsPath", "e", "(Ljava/lang/String;ILcom/oplus/aiunit/vision/ix6;Ljava/lang/String;)[B", "blob", "Lcom/oplus/aiunit/vision/te0;", "pool", "Lkotlin/UInt;", "b", "([BLcom/oplus/aiunit/vision/te0;)I", "Lkotlinx/serialization/json/JsonPrimitive;", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonPrimitive;)I", "", "click", "wfEnter", "f", "(ZZ)I", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getTag", "()I", "setTag", "(I)V", "getPeriodMs", "setPeriodMs", "getRepeat", "setRepeat", "getReserved", "setReserved", "getPdaDataOffset", "setPdaDataOffset", "getPdaDataSize", "setPdaDataSize", "[B", "getReservedExt", "()[B", "setReservedExt", "([B)V", "k", "Lcom/oplus/aiunit/vision/cpp;", "getHealthState", "()Lcom/oplus/aiunit/vision/cpp;", "setHealthState", "(Lcom/oplus/aiunit/vision/cpp;)V", CmcdData.STREAM_TYPE_LIVE, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetPngDeltaAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetPngDeltaAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPngDeltaAnimation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n1#2:311\n766#3:312\n857#3,2:313\n*S KotlinDebug\n*F\n+ 1 McuWidgetPngDeltaAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPngDeltaAnimation\n*L\n210#1:312\n210#1:313,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType m = WatchFaceWidgetType.PNG_DELTA_ANIMATION;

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
    public int tag;

    /* renamed from: e, reason: from kotlin metadata */
    public int periodMs;

    /* renamed from: f, reason: from kotlin metadata */
    public int repeat;

    /* renamed from: g, reason: from kotlin metadata */
    public int reserved;

    /* renamed from: h, reason: from kotlin metadata */
    public int pdaDataOffset;

    /* renamed from: i, reason: from kotlin metadata */
    public int pdaDataSize;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public byte[] reservedExt;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public cpp healthState;

    public wkb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, int i2, int i3, int i4, int i5, int i6, @NotNull byte[] reservedExt, @Nullable cpp cppVar) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(reservedExt, "reservedExt");
        this.header = header;
        this.position = position;
        this.align = align;
        this.tag = i;
        this.periodMs = i2;
        this.repeat = i3;
        this.reserved = i4;
        this.pdaDataOffset = i5;
        this.pdaDataSize = i6;
        this.reservedExt = reservedExt;
        this.healthState = cppVar;
    }

    private final int b(byte[] blob, te0 pool) {
        int iA = pool.a(blob);
        if (iA != -1) {
            return iA;
        }
        throw new IllegalStateException("AnimationBlobPool.append 返回失败哨兵，blob 字节数=" + blob.length);
    }

    private final int f(boolean click, boolean wfEnter) {
        return wfEnter ? (click ? 1 : 0) | 2 : click ? 1 : 0;
    }

    private final List<String> g(String folder) {
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(folder);
        if (listResultC.getErrorMessage() != null) {
            throw new IllegalStateException(listResultC.getErrorMessage());
        }
        List<String> listB = listResultC.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (StringsKt.endsWith((String) obj, ".png", true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final int i(JsonPrimitive value) {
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

    private final void j(byte[] target, int magic) {
        target[0] = (byte) (magic & 255);
        target[1] = (byte) ((magic >> 8) & 255);
        target[2] = (byte) ((magic >> 16) & 255);
        target[3] = (byte) ((magic >>> 24) & 255);
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.reservedExt.length != 32) {
            throw new IllegalStateException("McuWidgetPngDeltaAnimation reservedExt size mismatch, expect=32 actual=" + this.reservedExt.length);
        }
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.f(this.tag);
        writer.c(this.periodMs);
        writer.c(this.repeat);
        writer.h(this.reserved);
        writer.f(this.pdaDataOffset);
        writer.f(this.pdaDataSize);
        writer.d(this.reservedExt);
        cpp cppVar = this.healthState;
        if (cppVar != null) {
            cppVar.c(writer);
        }
    }

    public final byte[] c(JsonObject jsonObject, int fps, EncodingContext context, cpp table) {
        String string = StringsKt.trim((CharSequence) eb1.i(jsonObject, "health_root", "")).toString();
        if (string.length() == 0) {
            throw new IllegalStateException("McuWidgetPngDeltaAnimation.load 失败：health_root 不能为空");
        }
        String strI = eb1.i(jsonObject, "health_end_values", "");
        cpp.Companion companion = cpp.INSTANCE;
        List<Integer> listB = companion.b(companion.c(strI));
        String strTrimEnd = StringsKt.trimEnd(r0h.a.e(context.getPackageResourceRoot(), string), '/', AbstractJsonLexerKt.STRING_ESC);
        List<String> listQ = StaticFrameResolver.INSTANCE.a(context.getPackageResourceRoot()).q(j09.a.b(jsonObject, "health_static_frames"), string, listB.size(), true);
        ArrayList arrayList = new ArrayList(listB.size());
        ArrayList arrayList2 = new ArrayList(listB.size());
        int size = listB.size();
        for (int i = 0; i < size; i++) {
            String str = strTrimEnd + "/" + i;
            List<String> listG = g(str);
            if (listG.isEmpty()) {
                throw new IllegalStateException("健康段 " + i + " 素材无效：需 " + i + "/ 内 PNG 帧数 > 0");
            }
            table.b(i, listG.size() + 1, listB.get(i).intValue());
            arrayList.add(str);
            arrayList2.add(r0h.a.e(context.getPackageResourceRoot(), listQ.get(i)));
        }
        com.heytap.facekit.converter.animation.b bVar = new com.heytap.facekit.converter.animation.b(null, 1, null);
        String strD = bVar.d(arrayList, fps, arrayList2);
        if (strD == null) {
            return bVar.getPayload();
        }
        throw new IllegalStateException("PdaPack.buildMultiState 失败: " + strD);
    }

    public final byte[] d(JsonObject jsonObject, int fps, EncodingContext context) {
        String string = StringsKt.trim((CharSequence) eb1.i(jsonObject, "frame_folder", "")).toString();
        if (string.length() == 0) {
            throw new IllegalStateException("McuWidgetPngDeltaAnimation.load 失败：frame_folder 不能为空");
        }
        StaticFrameResolver staticFrameResolverA = StaticFrameResolver.INSTANCE.a(context.getPackageResourceRoot());
        String strI = eb1.i(jsonObject, "static_frame", "");
        if (strI.length() <= 0) {
            strI = null;
        }
        return e(string, fps, context, r0h.a.e(context.getPackageResourceRoot(), staticFrameResolverA.s(strI, string)));
    }

    public final byte[] e(String frameFolder, int fps, EncodingContext context, String tailFrameAbsPath) {
        com.heytap.facekit.converter.animation.b bVar = new com.heytap.facekit.converter.animation.b(null, 1, null);
        bVar.o(r0h.a.e(context.getPackageResourceRoot(), frameFolder));
        bVar.n(fps);
        String strB = bVar.b(tailFrameAbsPath);
        if (strB == null) {
            return bVar.getPayload();
        }
        throw new IllegalStateException("PdaPack.build 失败: " + strB);
    }

    public void h(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        byte[] bArrD;
        cpp cppVar;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iF = eb1.f(jsonObject, "bound_type", 0);
        boolean zA = cpp.INSTANCE.a(iF);
        int iF2 = eb1.f(jsonObject, "fps", 30);
        jqe.INSTANCE.a(iF2);
        int iF3 = eb1.f(jsonObject, "loop", 1);
        if (zA) {
            cppVar = new cpp();
            bArrD = c(jsonObject, iF2, context, cppVar);
        } else {
            bArrD = d(jsonObject, iF2, context);
            cppVar = null;
        }
        int iB = b(bArrD, context.getAnimationBlobPool());
        int iA = rkb.a.a(eb1.f(jsonObject, "align", 21));
        int iF4 = eb1.f(jsonObject, "alian_obj", 0);
        boolean zB = eb1.b(jsonObject, "tag_click", true);
        boolean zB2 = eb1.b(jsonObject, "tag_wf_enter", true);
        int i = iF2 > 0 ? ((iF2 / 2) + 1000) / iF2 : 255;
        int i2 = zA ? 172 : 80;
        int value = m.getValue();
        Object obj = jsonObject.get("id");
        byte[] bArr = bArrD;
        cpp cppVar2 = cppVar;
        this.header = new Header(value, iF, 0, i2, i(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null), 0, 0, 0, 0, 484, null);
        this.position = new Position(eb1.g(jsonObject, "x", 0, 2, null), eb1.g(jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, iF4);
        this.tag = f(zB, zB2);
        int i3 = i;
        if (i3 > 255) {
            i3 = 255;
        }
        this.periodMs = i3;
        this.repeat = iF3 == 0 ? 255 : 1;
        this.reserved = 0;
        this.pdaDataOffset = iB;
        this.pdaDataSize = bArr.length;
        byte[] bArr2 = new byte[32];
        if (zA) {
            j(bArr2, 1212501076);
        }
        this.reservedExt = bArr2;
        this.healthState = cppVar2;
    }

    public /* synthetic */ wkb(Header header, Position position, Align align, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr, cpp cppVar, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Header(m.getValue(), 0, 0, 80, 0, 0, 0, 0, 0, 502, null) : header, (i7 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i7 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? 0 : i4, (i7 & 128) != 0 ? 0 : i5, (i7 & 256) == 0 ? i6 : 0, (i7 & 512) != 0 ? new byte[32] : bArr, (i7 & 1024) != 0 ? null : cppVar);
    }
}
