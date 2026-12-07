package com.heytap.facekit.api.common;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.api.common.StaticFrameResolver;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.converter.animation.d;
import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import com.oplus.aiunit.vision.r0h;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 82\u00020\u0001:\u000269B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0010J)\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 J3\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J3\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b#\u0010\"J/\u0010%\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b%\u0010&J3\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b'\u0010\"J1\u0010+\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100J!\u00101\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b3\u0010\bJ#\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b5\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/heytap/facekit/api/common/StaticFrameResolver;", "", "", "rootPath", "<init>", "(Ljava/lang/String;)V", "folder", "g", "(Ljava/lang/String;)Ljava/lang/String;", "logicalPath", "", "c", "(Ljava/lang/String;)Z", "explicit", "frameFolder", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "explicitFg", "fgFolder", CmcdData.OBJECT_TYPE_MANIFEST, "explicitComposite", "compositeFolder", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "segmentExplicit", "healthRoot", "", "segmentCount", "pngOnly", "q", "(Ljava/util/List;Ljava/lang/String;IZ)Ljava/util/List;", "o", "(Ljava/util/List;Ljava/lang/String;I)Ljava/util/List;", "n", "segmentIndex", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;IZ)Ljava/lang/String;", "r", "Lcom/heytap/facekit/api/common/StaticFrameResolver$FramePickMode;", "mode", "label", "f", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/facekit/api/common/StaticFrameResolver$FramePickMode;Ljava/lang/String;)Ljava/lang/String;", "path", "", "e", "(Ljava/lang/String;Lcom/heytap/facekit/api/common/StaticFrameResolver$FramePickMode;Ljava/lang/String;)V", "d", "(Ljava/lang/String;Lcom/heytap/facekit/api/common/StaticFrameResolver$FramePickMode;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "extension", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "FramePickMode", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticFrameResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticFrameResolver.kt\ncom/heytap/facekit/api/common/StaticFrameResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1#2:291\n1549#3:292\n1620#3,3:293\n1549#3:296\n1620#3,3:297\n1549#3:300\n1620#3,3:301\n1549#3:304\n1620#3,3:305\n1549#3:308\n1620#3,3:309\n766#3:312\n857#3,2:313\n1549#3:315\n1620#3,3:316\n766#3:319\n857#3,2:320\n*S KotlinDebug\n*F\n+ 1 StaticFrameResolver.kt\ncom/heytap/facekit/api/common/StaticFrameResolver\n*L\n95#1:292\n95#1:293,3\n113#1:296\n113#1:297,3\n133#1:300\n133#1:301,3\n175#1:304\n175#1:305,3\n241#1:308\n241#1:309,3\n242#1:312\n242#1:313,2\n265#1:315\n265#1:316,3\n266#1:319\n266#1:320,2\n*E\n"})
/* loaded from: classes8.dex */
public final class StaticFrameResolver {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String rootPath;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/facekit/api/common/StaticFrameResolver$FramePickMode;", "", "emptyHint", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getEmptyHint", "()Ljava/lang/String;", "ANY", "PNG_ONLY", "JPEG_ONLY", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum FramePickMode {
        ANY(""),
        PNG_ONLY(" PNG"),
        JPEG_ONLY(" JPEG");


        @NotNull
        private final String emptyHint;

        FramePickMode(String str) {
            this.emptyHint = str;
        }

        @NotNull
        public final String getEmptyHint() {
            return this.emptyHint;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/facekit/api/common/StaticFrameResolver$a;", "", "<init>", "()V", "", "rootPath", "Lcom/heytap/facekit/api/common/StaticFrameResolver;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/facekit/api/common/StaticFrameResolver;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.api.common.StaticFrameResolver$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StaticFrameResolver a(@NotNull String rootPath) {
            Intrinsics.checkNotNullParameter(rootPath, "rootPath");
            return new StaticFrameResolver(rootPath);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FramePickMode.values().length];
            try {
                iArr[FramePickMode.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FramePickMode.PNG_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FramePickMode.JPEG_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public StaticFrameResolver(@NotNull String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        this.rootPath = rootPath;
    }

    public static final int i(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    public static final int k(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    public final boolean c(@NotNull String logicalPath) {
        Intrinsics.checkNotNullParameter(logicalPath, "logicalPath");
        if (StringsKt.isBlank(logicalPath)) {
            return false;
        }
        String strE = r0h.a.e(this.rootPath, logicalPath);
        if (StringsKt.isBlank(strE)) {
            return false;
        }
        return PlatformFileIO_androidKt.f(strE);
    }

    public final String d(String folder, FramePickMode mode) {
        int i = b.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return j(folder, null);
        }
        if (i == 2) {
            return j(folder, ".png");
        }
        if (i == 3) {
            return h(folder);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void e(String path, FramePickMode mode, String label) {
        int i = b.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 2) {
            if (StringsKt.endsWith(path, ".png", true)) {
                return;
            }
            throw new IllegalStateException("静态帧解析失败: " + label + " 须为 png: " + path);
        }
        if (i == 3 && !d.INSTANCE.a(path)) {
            throw new IllegalStateException("静态帧解析失败: " + label + " 须为 jpg/jpeg: " + path);
        }
    }

    public final String f(String explicit, String folder, FramePickMode mode, String label) {
        if (explicit != null && explicit.length() != 0) {
            e(explicit, mode, label);
            return explicit;
        }
        String strD = d(folder, mode);
        if (strD != null) {
            return strD;
        }
        throw new IllegalStateException("静态帧解析失败: " + label + ", folder=" + folder + " 目录无可用" + mode.getEmptyHint() + "帧");
    }

    @Nullable
    public String g(@NotNull String folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        return j(folder, null);
    }

    public final String h(String folder) {
        Object objM4889constructorimpl;
        r0h r0hVar = r0h.a;
        String strB = r0hVar.b(folder);
        if (strB.length() == 0) {
            return null;
        }
        String strD = r0hVar.d(this.rootPath, folder);
        if (strD.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(PlatformFileIO_androidKt.g(strD));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        List listEmptyList = (List) objM4889constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default((String) it.next(), '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (d.INSTANCE.a((String) obj)) {
                arrayList2.add(obj);
            }
        }
        final StaticFrameResolver$resolveFirstJpegFrame$3 staticFrameResolver$resolveFirstJpegFrame$3 = new Function2<String, String, Integer>() { // from class: com.heytap.facekit.api.common.StaticFrameResolver$resolveFirstJpegFrame$3
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final Integer invoke(String lhs, String rhs) {
                AnimationFrameLister animationFrameLister = AnimationFrameLister.a;
                Intrinsics.checkNotNullExpressionValue(lhs, "lhs");
                Intrinsics.checkNotNullExpressionValue(rhs, "rhs");
                return Integer.valueOf(animationFrameLister.e(lhs, rhs) ? -1 : animationFrameLister.e(rhs, lhs) ? 1 : 0);
            }
        };
        String str = (String) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.oplus.aiunit.vision.h6l
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return StaticFrameResolver.i(staticFrameResolver$resolveFirstJpegFrame$3, obj2, obj3);
            }
        }));
        if (str == null) {
            return null;
        }
        return strB + "/" + str;
    }

    public final String j(String folder, String extension) {
        Object objM4889constructorimpl;
        r0h r0hVar = r0h.a;
        String strB = r0hVar.b(folder);
        if (strB.length() == 0) {
            return null;
        }
        String strD = r0hVar.d(this.rootPath, folder);
        if (strD.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(PlatformFileIO_androidKt.g(strD));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        List listEmptyList = (List) objM4889constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default((String) it.next(), '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (extension == null || StringsKt.endsWith(str, extension, true)) {
                arrayList2.add(obj);
            }
        }
        final StaticFrameResolver$resolveFromFolder$3 staticFrameResolver$resolveFromFolder$3 = new Function2<String, String, Integer>() { // from class: com.heytap.facekit.api.common.StaticFrameResolver$resolveFromFolder$3
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final Integer invoke(String lhs, String rhs) {
                AnimationFrameLister animationFrameLister = AnimationFrameLister.a;
                Intrinsics.checkNotNullExpressionValue(lhs, "lhs");
                Intrinsics.checkNotNullExpressionValue(rhs, "rhs");
                return Integer.valueOf(animationFrameLister.e(lhs, rhs) ? -1 : animationFrameLister.e(rhs, lhs) ? 1 : 0);
            }
        };
        String str2 = (String) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.oplus.aiunit.vision.g6l
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return StaticFrameResolver.k(staticFrameResolver$resolveFromFolder$3, obj2, obj3);
            }
        }));
        if (str2 == null) {
            return null;
        }
        return strB + "/" + str2;
    }

    @Nullable
    public final String l(@Nullable String explicitComposite, @NotNull String compositeFolder, @NotNull String fgFolder) {
        Intrinsics.checkNotNullParameter(compositeFolder, "compositeFolder");
        Intrinsics.checkNotNullParameter(fgFolder, "fgFolder");
        if (explicitComposite != null && explicitComposite.length() != 0) {
            return explicitComposite;
        }
        if (compositeFolder.length() == 0) {
            compositeFolder = fgFolder;
        }
        if (compositeFolder.length() == 0) {
            return null;
        }
        return g(compositeFolder);
    }

    @NotNull
    public final String m(@Nullable String explicitFg, @NotNull String fgFolder) {
        Intrinsics.checkNotNullParameter(fgFolder, "fgFolder");
        return f(explicitFg, fgFolder, FramePickMode.ANY, "fs fgStaticFrame");
    }

    @NotNull
    public final List<String> n(@NotNull List<String> segmentExplicit, @NotNull String healthRoot, int segmentCount) {
        Intrinsics.checkNotNullParameter(segmentExplicit, "segmentExplicit");
        Intrinsics.checkNotNullParameter(healthRoot, "healthRoot");
        IntRange intRangeUntil = RangesKt.until(0, segmentCount);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            String str = (String) CollectionsKt.getOrNull(segmentExplicit, iNextInt);
            if (str == null || str.length() == 0) {
                String str2 = healthRoot + "/" + iNextInt + "/composite";
                String str3 = healthRoot + "/" + iNextInt + "/fg";
                String strG = g(str2);
                if (strG == null) {
                    String strG2 = g(str3);
                    if (strG2 == null) {
                        throw new IllegalStateException("静态帧解析失败: health FS 段 " + iNextInt + " composite 目录无可用帧: " + str2);
                    }
                    str = strG2;
                } else {
                    str = strG;
                }
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    @NotNull
    public final List<String> o(@NotNull List<String> segmentExplicit, @NotNull String healthRoot, int segmentCount) {
        Intrinsics.checkNotNullParameter(segmentExplicit, "segmentExplicit");
        Intrinsics.checkNotNullParameter(healthRoot, "healthRoot");
        IntRange intRangeUntil = RangesKt.until(0, segmentCount);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            String str = (String) CollectionsKt.getOrNull(segmentExplicit, iNextInt);
            if (str == null || str.length() == 0) {
                String str2 = healthRoot + "/" + iNextInt + "/fg";
                String strG = g(str2);
                if (strG == null) {
                    throw new IllegalStateException("静态帧解析失败: health FS 段 " + iNextInt + " fg 目录无可用帧: " + str2);
                }
                str = strG;
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    @NotNull
    public final String p(@Nullable String explicit, @NotNull String healthRoot, int segmentIndex, boolean pngOnly) {
        Intrinsics.checkNotNullParameter(healthRoot, "healthRoot");
        FramePickMode framePickMode = pngOnly ? FramePickMode.PNG_ONLY : FramePickMode.ANY;
        if (explicit != null && explicit.length() != 0) {
            e(explicit, framePickMode, "health 段 " + segmentIndex + " static");
            return explicit;
        }
        String str = healthRoot + "/" + segmentIndex;
        String strD = d(str, framePickMode);
        if (strD != null) {
            return strD;
        }
        throw new IllegalStateException("静态帧解析失败: health 段 " + segmentIndex + " 目录无可用" + framePickMode.getEmptyHint() + "帧: " + str);
    }

    @NotNull
    public final List<String> q(@NotNull List<String> segmentExplicit, @NotNull String healthRoot, int segmentCount, boolean pngOnly) {
        Intrinsics.checkNotNullParameter(segmentExplicit, "segmentExplicit");
        Intrinsics.checkNotNullParameter(healthRoot, "healthRoot");
        IntRange intRangeUntil = RangesKt.until(0, segmentCount);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(p((String) CollectionsKt.getOrNull(segmentExplicit, iNextInt), healthRoot, iNextInt, pngOnly));
        }
        return arrayList;
    }

    @NotNull
    public final List<String> r(@NotNull List<String> segmentExplicit, @NotNull String healthRoot, int segmentCount) {
        Intrinsics.checkNotNullParameter(segmentExplicit, "segmentExplicit");
        Intrinsics.checkNotNullParameter(healthRoot, "healthRoot");
        IntRange intRangeUntil = RangesKt.until(0, segmentCount);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            String str = (String) CollectionsKt.getOrNull(segmentExplicit, iNextInt);
            if (str == null || str.length() == 0) {
                String str2 = healthRoot + "/" + iNextInt;
                String strD = d(str2, FramePickMode.JPEG_ONLY);
                if (strD == null) {
                    throw new IllegalStateException("静态帧解析失败: health 段 " + iNextInt + " 目录无可用 JPEG 帧: " + str2);
                }
                str = strD;
            } else {
                e(str, FramePickMode.JPEG_ONLY, "health VJA 段 " + iNextInt + " static");
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    @NotNull
    public final String s(@Nullable String explicit, @NotNull String frameFolder) {
        Intrinsics.checkNotNullParameter(frameFolder, "frameFolder");
        return f(explicit, frameFolder, FramePickMode.PNG_ONLY, "pda staticFrame");
    }

    @NotNull
    public final String t(@Nullable String explicit, @NotNull String frameFolder) {
        Intrinsics.checkNotNullParameter(frameFolder, "frameFolder");
        return f(explicit, frameFolder, FramePickMode.JPEG_ONLY, "vja staticFrame");
    }
}
