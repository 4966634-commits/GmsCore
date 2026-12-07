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
import kotlin.Pair;
import kotlin.TuplesKt;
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

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b,\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001DBw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J7\u0010*\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J7\u0010,\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b,\u0010+J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001f0.2\u0006\u0010-\u001a\u00020\u001fH\u0002¢\u0006\u0004\b/\u00100J(\u00105\u001a\u0002042\u0006\u00101\u001a\u00020\u000f2\u0006\u00103\u001a\u000202H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010>\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020'2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010ER\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010U\u001a\u0004\bZ\u0010W\"\u0004\b[\u0010YR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010U\u001a\u0004\b\\\u0010W\"\u0004\b]\u0010YR\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010U\u001a\u0004\b^\u0010W\"\u0004\b_\u0010YR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010U\u001a\u0004\b`\u0010W\"\u0004\ba\u0010YR\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010U\u001a\u0004\bb\u0010W\"\u0004\bc\u0010YR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010m\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006n"}, d2 = {"Lcom/oplus/aiunit/vision/okb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "tag", "periodMs", "repeat", "reserved", "aniDataOffset", "aniDataSize", "", "reservedExt", "Lcom/oplus/aiunit/vision/cpp;", "healthState", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;IIIIII[BLcom/oplus/aiunit/vision/cpp;)V", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "fps", "Lcom/oplus/aiunit/vision/ix6;", "context", "f", "(Lkotlinx/serialization/json/JsonObject;ILcom/oplus/aiunit/vision/ix6;)[B", "table", "e", "(Lkotlinx/serialization/json/JsonObject;ILcom/oplus/aiunit/vision/ix6;Lcom/oplus/aiunit/vision/cpp;)[B", "", "compositeFolder", "fgFolder", "Lkotlin/Pair;", "k", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ix6;)Lkotlin/Pair;", TypedValues.AttributesType.S_TARGET, "magic", "", CmcdData.STREAM_TYPE_LIVE, "([BI)V", "c", "(Ljava/lang/String;Ljava/lang/String;ILcom/oplus/aiunit/vision/ix6;Lkotlinx/serialization/json/JsonObject;)[B", "d", "folder", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/util/List;", "blob", "Lcom/oplus/aiunit/vision/te0;", "pool", "Lkotlin/UInt;", "b", "([BLcom/oplus/aiunit/vision/te0;)I", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "j", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "", "click", "wfEnter", "g", "(ZZ)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getTag", "()I", "setTag", "(I)V", "getPeriodMs", "setPeriodMs", "getRepeat", "setRepeat", "getReserved", "setReserved", "getAniDataOffset", "setAniDataOffset", "getAniDataSize", "setAniDataSize", "[B", "getReservedExt", "()[B", "setReservedExt", "([B)V", "Lcom/oplus/aiunit/vision/cpp;", "getHealthState", "()Lcom/oplus/aiunit/vision/cpp;", "setHealthState", "(Lcom/oplus/aiunit/vision/cpp;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetFsAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetFsAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetFsAnimation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,470:1\n1#2:471\n*E\n"})
/* loaded from: classes8.dex */
public final class okb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType m = WatchFaceWidgetType.FS_ANIMATION;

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
    public int aniDataOffset;

    /* renamed from: i, reason: from kotlin metadata */
    public int aniDataSize;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public byte[] reservedExt;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public cpp healthState;

    public okb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, int i2, int i3, int i4, int i5, int i6, @NotNull byte[] reservedExt, @Nullable cpp cppVar) {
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
        this.aniDataOffset = i5;
        this.aniDataSize = i6;
        this.reservedExt = reservedExt;
        this.healthState = cppVar;
    }

    private final int j(JsonPrimitive value) {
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
        if (this.reservedExt.length != 32) {
            throw new IllegalStateException("McuWidgetFsAnimation reservedExt size mismatch, expect=32 actual=" + this.reservedExt.length);
        }
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.f(this.tag);
        writer.c(this.periodMs);
        writer.c(this.repeat);
        writer.h(this.reserved);
        writer.f(this.aniDataOffset);
        writer.f(this.aniDataSize);
        writer.d(this.reservedExt);
        cpp cppVar = this.healthState;
        if (cppVar != null) {
            cppVar.c(writer);
        }
    }

    public final int b(byte[] blob, te0 pool) {
        int iA = pool.a(blob);
        if (iA != -1) {
            return iA;
        }
        throw new IllegalStateException("AnimationBlobPool.append 返回失败哨兵，blob 字节数=" + blob.length);
    }

    public final byte[] c(String compositeFolder, String fgFolder, int fps, EncodingContext context, JsonObject jsonObject) {
        Pair<String, String> pairK = k(jsonObject, compositeFolder, fgFolder, context);
        com.heytap.facekit.converter.animation.a aVar = new com.heytap.facekit.converter.animation.a(null, 1, null);
        r0h r0hVar = r0h.a;
        aVar.w(r0hVar.e(context.getPackageResourceRoot(), compositeFolder));
        aVar.x(r0hVar.e(context.getPackageResourceRoot(), fgFolder));
        aVar.y(fps);
        String strH = aVar.h(pairK);
        if (strH == null) {
            return aVar.getPayload();
        }
        throw new IllegalStateException("AniPack.build 失败: " + strH);
    }

    public final byte[] d(String compositeFolder, String fgFolder, int fps, EncodingContext context, JsonObject jsonObject) {
        r0h r0hVar = r0h.a;
        String strE = r0hVar.e(context.getPackageResourceRoot(), compositeFolder);
        String strE2 = r0hVar.e(context.getPackageResourceRoot(), fgFolder);
        Pair<String, String> pairK = k(jsonObject, compositeFolder, fgFolder, context);
        com.heytap.facekit.converter.animation.a aVar = new com.heytap.facekit.converter.animation.a(null, 1, null);
        aVar.y(fps);
        try {
            String strK = aVar.k(CollectionsKt.listOf(TuplesKt.to(strE, strE2)), CollectionsKt.listOf(pairK));
            if (strK != null) {
                throw new IllegalStateException("AniPack.buildMultiStateAutoSplit 失败: " + strK);
            }
            if (!aVar.getValidatePass()) {
                ud7.d(new ud7("McuWidgetFsAnimation", "load", null, 4, null), "SplitBgFg validate 未通过（不阻断打包）:\n" + aVar.getValidateReport(), null, 2, null);
            }
            return aVar.getPayload();
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("AniPack.buildMultiStateAutoSplit 失败: " + e.getMessage(), e);
        }
    }

    public final byte[] e(JsonObject jsonObject, int fps, EncodingContext context, cpp table) {
        String string = StringsKt.trim((CharSequence) eb1.i(jsonObject, "health_root", "")).toString();
        if (string.length() == 0) {
            throw new IllegalStateException("McuWidgetFsAnimation.load 失败：health_root 不能为空");
        }
        boolean zB = eb1.b(jsonObject, "auto_split", false);
        String strI = eb1.i(jsonObject, "health_end_values", "");
        cpp.Companion companion = cpp.INSTANCE;
        List<Integer> listB = companion.b(companion.c(strI));
        String strTrimEnd = StringsKt.trimEnd(r0h.a.e(context.getPackageResourceRoot(), string), '/', AbstractJsonLexerKt.STRING_ESC);
        StaticFrameResolver staticFrameResolverA = StaticFrameResolver.INSTANCE.a(context.getPackageResourceRoot());
        j09 j09Var = j09.a;
        List<String> listB2 = j09Var.b(jsonObject, "health_composite_static_frames");
        List<String> listB3 = j09Var.b(jsonObject, "health_fg_static_frames");
        List<String> listN = staticFrameResolverA.n(listB2, string, listB.size());
        List<String> listO = staticFrameResolverA.o(listB3, string, listB.size());
        ArrayList arrayList = new ArrayList(listB.size());
        ArrayList arrayList2 = new ArrayList(listB.size());
        int size = listB.size();
        for (int i = 0; i < size; i++) {
            String str = strTrimEnd + "/" + i + "/composite";
            String str2 = strTrimEnd + "/" + i + "/fg";
            List<String> listH = h(str);
            List<String> listH2 = h(str2);
            if (listH.isEmpty() || listH.size() != listH2.size()) {
                throw new IllegalStateException("健康段 " + i + " 素材无效：需 " + i + "/composite 与 " + i + "/fg 帧数 > 0 且一致");
            }
            table.b(i, listH.size() + 1, listB.get(i).intValue());
            arrayList.add(TuplesKt.to(str, str2));
            r0h r0hVar = r0h.a;
            arrayList2.add(TuplesKt.to(r0hVar.e(context.getPackageResourceRoot(), listN.get(i)), r0hVar.e(context.getPackageResourceRoot(), listO.get(i))));
        }
        com.heytap.facekit.converter.animation.a aVar = new com.heytap.facekit.converter.animation.a(null, 1, null);
        aVar.y(fps);
        if (zB) {
            try {
                String strK = aVar.k(arrayList, arrayList2);
                if (strK != null) {
                    throw new IllegalStateException("AniPack.buildMultiStateAutoSplit 失败: " + strK);
                }
                if (!aVar.getValidatePass()) {
                    ud7.d(new ud7("McuWidgetFsAnimation", "load", null, 4, null), "SplitBgFg validate 未通过（不阻断打包）:\n" + aVar.getValidateReport(), null, 2, null);
                }
            } catch (IllegalArgumentException e) {
                throw new IllegalStateException("AniPack.buildMultiStateAutoSplit 失败: " + e.getMessage(), e);
            }
        } else {
            String strJ = aVar.j(arrayList, arrayList2);
            if (strJ != null) {
                throw new IllegalStateException("AniPack.buildMultiState 失败: " + strJ);
            }
        }
        return aVar.getPayload();
    }

    public final byte[] f(JsonObject jsonObject, int fps, EncodingContext context) {
        String string = StringsKt.trim((CharSequence) eb1.i(jsonObject, "composite_folder", "")).toString();
        String string2 = StringsKt.trim((CharSequence) eb1.i(jsonObject, "fg_folder", "")).toString();
        if (string.length() == 0 || string2.length() == 0) {
            throw new IllegalStateException("McuWidgetFsAnimation.load 失败：composite_folder / fg_folder 不能为空");
        }
        return eb1.b(jsonObject, "auto_split", false) ? d(string, string2, fps, context, jsonObject) : c(string, string2, fps, context, jsonObject);
    }

    public final int g(boolean click, boolean wfEnter) {
        return wfEnter ? (click ? 1 : 0) | 2 : click ? 1 : 0;
    }

    public final List<String> h(String folder) {
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(folder);
        if (listResultC.getErrorMessage() == null) {
            return listResultC.b();
        }
        throw new IllegalStateException(listResultC.getErrorMessage());
    }

    public void i(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        byte[] bArrF;
        cpp cppVar;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iF = eb1.f(jsonObject, "bound_type", 0);
        boolean zA = cpp.INSTANCE.a(iF);
        int iF2 = eb1.f(jsonObject, "fps", 28);
        int iF3 = eb1.f(jsonObject, "loop", 0);
        if (zA) {
            cppVar = new cpp();
            bArrF = e(jsonObject, iF2, context, cppVar);
        } else {
            bArrF = f(jsonObject, iF2, context);
            cppVar = null;
        }
        int iB = b(bArrF, context.getAnimationBlobPool());
        int i = iF2 > 0 ? ((iF2 / 2) + 1000) / iF2 : 255;
        if (i > 255) {
            i = 255;
        }
        int i2 = iF3 < 10 ? iF3 + 1 : 255;
        int iA = rkb.a.a(eb1.f(jsonObject, "align", 21));
        int iF4 = eb1.f(jsonObject, "alian_obj", 0);
        boolean zB = eb1.b(jsonObject, "tag_click", true);
        boolean zB2 = eb1.b(jsonObject, "tag_wf_enter", true);
        int i3 = zA ? 172 : 80;
        int value = m.getValue();
        Object obj = jsonObject.get("id");
        int iJ = j(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        cpp cppVar2 = cppVar;
        this.header = new Header(value, iF, 0, i3, iJ, 0, 0, 0, 0, 484, null);
        this.position = new Position(eb1.g(jsonObject, "x", 0, 2, null), eb1.g(jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, iF4);
        this.tag = g(zB, zB2);
        this.periodMs = i;
        this.repeat = i2;
        this.reserved = 0;
        this.aniDataOffset = iB;
        this.aniDataSize = bArrF.length;
        byte[] bArr = new byte[32];
        if (zA) {
            l(bArr, 1212501076);
        }
        this.reservedExt = bArr;
        this.healthState = cppVar2;
    }

    public final Pair<String, String> k(JsonObject jsonObject, String compositeFolder, String fgFolder, EncodingContext context) {
        StaticFrameResolver staticFrameResolverA = StaticFrameResolver.INSTANCE.a(context.getPackageResourceRoot());
        String strI = eb1.i(jsonObject, "composite_static_frame", "");
        if (strI.length() <= 0) {
            strI = null;
        }
        String strL = staticFrameResolverA.l(strI, compositeFolder, fgFolder);
        if (strL != null) {
            String strI2 = eb1.i(jsonObject, "fg_static_frame", "");
            String strM = staticFrameResolverA.m(strI2.length() > 0 ? strI2 : null, fgFolder);
            r0h r0hVar = r0h.a;
            return TuplesKt.to(r0hVar.e(context.getPackageResourceRoot(), strL), r0hVar.e(context.getPackageResourceRoot(), strM));
        }
        throw new IllegalStateException("Fs 静态帧解析失败: composite_static_frame, compositeFolder=" + compositeFolder);
    }

    public final void l(byte[] target, int magic) {
        target[0] = (byte) (magic & 255);
        target[1] = (byte) ((magic >> 8) & 255);
        target[2] = (byte) ((magic >> 16) & 255);
        target[3] = (byte) ((magic >>> 24) & 255);
    }

    public /* synthetic */ okb(Header header, Position position, Align align, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr, cpp cppVar, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Header(m.getValue(), 0, 0, 80, 0, 0, 0, 0, 0, 502, null) : header, (i7 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i7 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i7 & 8) != 0 ? 0 : i, (i7 & 16) != 0 ? 0 : i2, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? 0 : i4, (i7 & 128) != 0 ? 0 : i5, (i7 & 256) == 0 ? i6 : 0, (i7 & 512) != 0 ? new byte[32] : bArr, (i7 & 1024) != 0 ? null : cppVar);
    }
}
