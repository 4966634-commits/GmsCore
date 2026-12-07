package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.common.StaticFrameResolver;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import com.oplus.aiunit.vision.cpp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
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

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b.\b\u0000\u0018\u0000 l2\u00020\u0001:\u0001ABw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J;\u0010,\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010+\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b,\u0010-J(\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u000f2\u0006\u00100\u001a\u00020/H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020\b2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020'2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010R\u001a\u0004\bW\u0010T\"\u0004\bX\u0010VR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010R\u001a\u0004\bY\u0010T\"\u0004\bZ\u0010VR\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010R\u001a\u0004\b[\u0010T\"\u0004\b\\\u0010VR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010R\u001a\u0004\b]\u0010T\"\u0004\b^\u0010VR\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010R\u001a\u0004\b_\u0010T\"\u0004\b`\u0010VR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006m"}, d2 = {"Lcom/oplus/aiunit/vision/zkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "tag", "periodMs", "repeat", "reserved", "vjaDataOffset", "vjaDataSize", "", "reservedExt", "Lcom/oplus/aiunit/vision/cpp;", "healthState", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;IIIIII[BLcom/oplus/aiunit/vision/cpp;)V", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "fps", "jpegQuality", "Lcom/oplus/aiunit/vision/ix6;", "context", "d", "(Lkotlinx/serialization/json/JsonObject;IILcom/oplus/aiunit/vision/ix6;)[B", "table", "c", "(Lkotlinx/serialization/json/JsonObject;IILcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/cpp;)[B", "", "folder", "", "g", "(Ljava/lang/String;)Ljava/util/List;", TypedValues.AttributesType.S_TARGET, "magic", "", "j", "([BI)V", "frameFolder", "tailFrameAbsPath", "e", "(Ljava/lang/String;IILcom/oplus/aiunit/vision/ix6;Ljava/lang/String;)[B", "blob", "Lcom/oplus/aiunit/vision/te0;", "pool", "Lkotlin/UInt;", "b", "([BLcom/oplus/aiunit/vision/te0;)I", "Lkotlinx/serialization/json/JsonPrimitive;", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonPrimitive;)I", "", "click", "wfEnter", "f", "(ZZ)I", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getTag", "()I", "setTag", "(I)V", "getPeriodMs", "setPeriodMs", "getRepeat", "setRepeat", "getReserved", "setReserved", "getVjaDataOffset", "setVjaDataOffset", "getVjaDataSize", "setVjaDataSize", "[B", "getReservedExt", "()[B", "setReservedExt", "([B)V", "k", "Lcom/oplus/aiunit/vision/cpp;", "getHealthState", "()Lcom/oplus/aiunit/vision/cpp;", "setHealthState", "(Lcom/oplus/aiunit/vision/cpp;)V", CmcdData.STREAM_TYPE_LIVE, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetVjaAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetVjaAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetVjaAnimation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,398:1\n1#2:399\n766#3:400\n857#3:401\n1747#3,3:402\n858#3:405\n*S KotlinDebug\n*F\n+ 1 McuWidgetVjaAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetVjaAnimation\n*L\n255#1:400\n255#1:401\n256#1:402,3\n255#1:405\n*E\n"})
/* loaded from: classes8.dex */
public final class zkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType m = WatchFaceWidgetType.VJA_ANIMATION;

    @NotNull
    public static final List<String> n = CollectionsKt.listOf((Object[]) new String[]{".jpg", ".jpeg"});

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
    public int vjaDataOffset;

    /* renamed from: i, reason: from kotlin metadata */
    public int vjaDataSize;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public byte[] reservedExt;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public cpp healthState;

    public zkb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, int i2, int i3, int i4, int i5, int i6, @NotNull byte[] reservedExt, @Nullable cpp cppVar) {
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
        this.vjaDataOffset = i5;
        this.vjaDataSize = i6;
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
        String errorMessage;
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(folder);
        if (listResultC.getErrorMessage() != null) {
            if (StringsKt.startsWith$default(listResultC.getErrorMessage(), "目录不存在", false, 2, (Object) null)) {
                errorMessage = "帧目录不存在: " + folder;
            } else if (StringsKt.startsWith$default(listResultC.getErrorMessage(), "目录中没有可用帧", false, 2, (Object) null)) {
                errorMessage = "健康段帧目录无效: " + folder;
            } else {
                errorMessage = listResultC.getErrorMessage();
            }
            throw new IllegalStateException(errorMessage);
        }
        List<String> listB = listResultC.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            String str = (String) obj;
            List<String> list = n;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt.endsWith(str, (String) it.next(), true)) {
                        arrayList.add(obj);
                        break;
                    }
                }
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
            throw new IllegalStateException("McuWidgetVjaAnimation reservedExt size mismatch, expect=32 actual=" + this.reservedExt.length);
        }
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.f(this.tag);
        writer.c(this.periodMs);
        writer.c(this.repeat);
        writer.h(this.reserved);
        writer.f(this.vjaDataOffset);
        writer.f(this.vjaDataSize);
        writer.d(this.reservedExt);
        cpp cppVar = this.healthState;
        if (cppVar != null) {
            cppVar.c(writer);
        }
    }

    public final byte[] c(JsonObject jsonObject, int fps, int jpegQuality, EncodingContext context, cpp table) {
        String string = StringsKt.trim((CharSequence) eb1.i(jsonObject, "health_root", "")).toString();
        if (string.length() == 0) {
            throw new IllegalStateException("McuWidgetVjaAnimation.load 失败：health_root 不能为空");
        }
        String strI = eb1.i(jsonObject, "health_end_values", "");
        cpp.Companion companion = cpp.INSTANCE;
        List<Integer> listB = companion.b(companion.c(strI));
        String strTrimEnd = StringsKt.trimEnd(r0h.a.e(context.getPackageResourceRoot(), string), '/', AbstractJsonLexerKt.STRING_ESC);
        List<String> listR = StaticFrameResolver.INSTANCE.a(context.getPackageResourceRoot()).r(j09.a.b(jsonObject, "health_static_frames"), string, listB.size());
        ArrayList arrayList = new ArrayList(listB.size());
        ArrayList arrayList2 = new ArrayList(listB.size());
        int size = listB.size();
        for (int i = 0; i < size; i++) {
            String str = strTrimEnd + "/" + i;
            List<String> listG = g(str);
            if (listG.isEmpty()) {
                throw new IllegalStateException("健康段 " + i + " 帧目录无效: " + str);
            }
            table.b(i, listG.size() + 1, listB.get(i).intValue());
            arrayList.add(str);
            arrayList2.add(r0h.a.e(context.getPackageResourceRoot(), listR.get(i)));
        }
        com.heytap.facekit.converter.animation.d dVar = new com.heytap.facekit.converter.animation.d();
        dVar.l(fps);
        dVar.n(jpegQuality);
        String strD = dVar.d(arrayList, arrayList2);
        if (strD == null) {
            return dVar.getPayload();
        }
        throw new IllegalStateException("VjaPack.buildMultiState 失败: " + strD);
    }

    public final byte[] d(JsonObject jsonObject, int fps, int jpegQuality, EncodingContext context) {
        String string = StringsKt.trim((CharSequence) eb1.i(jsonObject, "frame_folder", "")).toString();
        if (string.length() == 0) {
            throw new IllegalStateException("McuWidgetVjaAnimation.load 失败：frame_folder 不能为空");
        }
        StaticFrameResolver staticFrameResolverA = StaticFrameResolver.INSTANCE.a(context.getPackageResourceRoot());
        String strI = eb1.i(jsonObject, "static_frame", "");
        if (strI.length() <= 0) {
            strI = null;
        }
        return e(string, fps, jpegQuality, context, r0h.a.e(context.getPackageResourceRoot(), staticFrameResolverA.t(strI, string)));
    }

    public final byte[] e(String frameFolder, int fps, int jpegQuality, EncodingContext context, String tailFrameAbsPath) {
        com.heytap.facekit.converter.animation.d dVar = new com.heytap.facekit.converter.animation.d();
        dVar.m(r0h.a.e(context.getPackageResourceRoot(), frameFolder));
        dVar.l(fps);
        dVar.n(jpegQuality);
        String strC = dVar.c(tailFrameAbsPath);
        if (strC != null) {
            throw new IllegalStateException("VjaPack.build 失败: " + strC);
        }
        String strE = dVar.e();
        if (strE.length() > 0) {
            new ud7("McuWidgetVjaAnimation", "load", "frame_folder=" + frameFolder).a("VjaPack 转换摘要: " + strE);
        }
        return dVar.getPayload();
    }

    public void h(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        zkb zkbVar;
        byte[] bArrD;
        cpp cppVar;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iF = eb1.f(jsonObject, "bound_type", 0);
        boolean zA = cpp.INSTANCE.a(iF);
        int iF2 = eb1.f(jsonObject, "fps", 30);
        int iF3 = eb1.f(jsonObject, "jpeg_quality", 85);
        int iF4 = eb1.f(jsonObject, "loop", 1);
        if (zA) {
            cppVar = new cpp();
            zkbVar = this;
            bArrD = zkbVar.c(jsonObject, iF2, iF3, context, cppVar);
        } else {
            zkbVar = this;
            bArrD = zkbVar.d(jsonObject, iF2, iF3, context);
            cppVar = null;
        }
        int iB = zkbVar.b(bArrD, context.getAnimationBlobPool());
        int i = iF2 > 0 ? ((iF2 / 2) + 1000) / iF2 : 255;
        int i2 = i > 255 ? 255 : i;
        int i3 = iF4 != 0 ? 1 : 255;
        int iA = rkb.a.a(eb1.f(jsonObject, "align", 21));
        int iF5 = eb1.f(jsonObject, "alian_obj", 0);
        boolean zB = eb1.b(jsonObject, "tag_click", true);
        boolean zB2 = eb1.b(jsonObject, "tag_wf_enter", true);
        int i4 = zA ? 172 : 80;
        int value = m.getValue();
        Object obj = jsonObject.get("id");
        zkbVar.header = new Header(value, iF, 0, i4, zkbVar.i(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null), 0, 0, 0, 0, 484, null);
        zkbVar.position = new Position(eb1.g(jsonObject, "x", 0, 2, null), eb1.g(jsonObject, "y", 0, 2, null));
        zkbVar.align = new Align(iA, iF5);
        zkbVar.tag = zkbVar.f(zB, zB2);
        zkbVar.periodMs = i2;
        zkbVar.repeat = i3;
        zkbVar.reserved = 0;
        zkbVar.vjaDataOffset = iB;
        zkbVar.vjaDataSize = bArrD.length;
        byte[] bArr = new byte[32];
        if (zA) {
            zkbVar.j(bArr, 1212501076);
        }
        zkbVar.reservedExt = bArr;
        zkbVar.healthState = cppVar;
    }

    public /* synthetic */ zkb(Header header, Position position, Align align, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr, cpp cppVar, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Header(m.getValue(), 0, 0, 80, 0, 0, 0, 0, 0, 502, null) : header, (i7 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i7 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? 0 : i4, (i7 & 128) != 0 ? 0 : i5, (i7 & 256) == 0 ? i6 : 0, (i7 & 512) != 0 ? new byte[32] : bArr, (i7 & 1024) != 0 ? null : cppVar);
    }
}
