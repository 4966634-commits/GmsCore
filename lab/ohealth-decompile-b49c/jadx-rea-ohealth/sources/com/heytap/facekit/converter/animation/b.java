package com.heytap.facekit.converter.animation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.facekit.converter.animation.AnimationFrameLister;
import com.heytap.facekit.platform.Lz4Compressor;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.alb;
import com.oplus.aiunit.vision.f3a;
import com.oplus.aiunit.vision.jqe;
import com.oplus.aiunit.vision.ujb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000 62\u00020\u0001:\u0001?B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0018\u001a\u0004\u0018\u00010\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u0004\u0018\u00010\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u0010*J'\u00106\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000bH\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;JE\u0010?\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b?\u0010@J'\u0010C\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010ER\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010FR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010HR\u0016\u0010J\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010IR\u0016\u0010K\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010HR\u0016\u0010L\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010HR\u0016\u0010M\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010H¨\u0006N"}, d2 = {"Lcom/heytap/facekit/converter/animation/b;", "", "Lcom/oplus/aiunit/vision/f3a;", "imagePixelDecoder", "<init>", "(Lcom/oplus/aiunit/vision/f3a;)V", "", "path", "", "o", "(Ljava/lang/String;)V", "", "fps", "n", "(I)V", "tailFrameAbsPath", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()[B", "", "segmentFolders", "tailFrameAbsPaths", "d", "(Ljava/util/List;ILjava/util/List;)Ljava/lang/String;", "paths", "", "iframeIndices", "j", "(Ljava/util/List;Ljava/util/Set;)Ljava/lang/String;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, TtmlNode.TAG_P, "(II)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ujb;", "image", "expectedBytes", "k", "(Lcom/oplus/aiunit/vision/ujb;I)[B", "rgba4444", "c", "([B)[B", "current", "previous", "e", "([B[B)[B", "type", ResourcesUtil.ResourceType.RAW, "f", "(I[B)[B", "g", TypedValues.CycleType.S_WAVE_OFFSET, Name.LENGTH, CmcdData.STREAMING_FORMAT_HLS, "([BII)[B", "folder", "Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/heytap/facekit/converter/animation/AnimationFrameLister$a;", "designWidth", "designHeight", "framePayloads", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIIILjava/util/List;)[B", TypedValues.AttributesType.S_TARGET, "value", CmcdData.OBJECT_TYPE_MANIFEST, "([BII)V", "Lcom/oplus/aiunit/vision/f3a;", "Ljava/lang/String;", "frameFolder", "I", "[B", "payload", "totalFrameCount", "totalWidth", "totalHeight", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPdaPack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PdaPack.kt\ncom/heytap/facekit/converter/animation/PdaPack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,423:1\n766#2:424\n857#2,2:425\n*S KotlinDebug\n*F\n+ 1 PdaPack.kt\ncom/heytap/facekit/converter/animation/PdaPack\n*L\n323#1:424\n323#1:425,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final int[] i = {0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5};

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final f3a imagePixelDecoder;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String frameFolder;

    /* renamed from: c, reason: from kotlin metadata */
    public int fps;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public byte[] payload;

    /* renamed from: e, reason: from kotlin metadata */
    public int totalFrameCount;

    /* renamed from: f, reason: from kotlin metadata */
    public int totalWidth;

    /* renamed from: g, reason: from kotlin metadata */
    public int totalHeight;

    public b(@NotNull f3a imagePixelDecoder) {
        Intrinsics.checkNotNullParameter(imagePixelDecoder, "imagePixelDecoder");
        this.imagePixelDecoder = imagePixelDecoder;
        this.frameFolder = "";
        this.fps = 30;
        this.payload = new byte[0];
    }

    public final byte[] a(int width, int height, int designWidth, int designHeight, int fps, List<byte[]> framePayloads) {
        jqe.INSTANCE.a(fps);
        if (framePayloads.isEmpty()) {
            throw new IllegalArgumentException("PDA 帧不能为空");
        }
        alb albVar = new alb(null, 1, null);
        int size = framePayloads.size() * 8;
        byte[] bArr = new byte[size];
        int size2 = framePayloads.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            byte[] bArr2 = framePayloads.get(i3);
            if (bArr2.length == 0) {
                throw new IllegalStateException("PDA 帧打包失败: index=" + i3);
            }
            int i4 = i3 * 8;
            m(bArr, i4, albVar.a());
            m(bArr, i4 + 4, bArr2.length);
            albVar.d(bArr2);
        }
        byte[] bArrB = albVar.b();
        alb albVar2 = new alb(null, 1, null);
        while (i2 < bArrB.length) {
            int iMin = Math.min(262144, bArrB.length - i2);
            byte[] bArrH = h(bArrB, i2, iMin);
            if (bArrH.length == 0) {
                throw new IllegalStateException("分块 LZ4 压缩失败(offset=" + i2 + " len=" + iMin + ")");
            }
            albVar2.f(bArrH.length);
            albVar2.d(bArrH);
            i2 += iMin;
        }
        int length = size + bArrB.length;
        byte[] bArrB2 = albVar2.b();
        alb albVar3 = new alb(null, 1, null);
        albVar3.f(1094996048);
        albVar3.h(2);
        albVar3.h(width);
        albVar3.h(height);
        albVar3.h(framePayloads.size());
        albVar3.c(fps);
        albVar3.c(6);
        albVar3.c(1);
        albVar3.c(1);
        albVar3.f(length);
        albVar3.f(bArrB2.length);
        albVar3.h(designWidth);
        albVar3.h(designHeight);
        albVar3.g(32 - albVar3.a());
        albVar3.d(bArr);
        albVar3.d(bArrB2);
        return albVar3.b();
    }

    @Nullable
    public final String b(@Nullable String tailFrameAbsPath) {
        String message;
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        this.totalWidth = 0;
        this.totalHeight = 0;
        AnimationFrameLister.ListResult listResultL = l(this.frameFolder);
        if (listResultL.getErrorMessage() != null) {
            return listResultL.getErrorMessage();
        }
        List<String> listB = listResultL.b();
        if (listB.isEmpty()) {
            return "目录中没有 PNG 帧: " + this.frameFolder;
        }
        if (listB.size() > 10000) {
            return "帧数过多(" + listB.size() + ")，上限 10000";
        }
        if (tailFrameAbsPath != null) {
            listB = CollectionsKt.plus((Collection<? extends String>) listB, tailFrameAbsPath);
        }
        if (listB.size() > 10000) {
            return "帧数过多(" + listB.size() + ")，上限 10000";
        }
        try {
            return j(listB, SetsKt.setOf(0));
        } catch (IllegalArgumentException e) {
            this.payload = new byte[0];
            message = e.getMessage();
            if (message == null) {
                return "PDA 打包失败";
            }
            return message;
        } catch (IllegalStateException e2) {
            this.payload = new byte[0];
            message = e2.getMessage();
            if (message == null) {
                return "PDA 打包失败";
            }
            return message;
        }
    }

    public final byte[] c(byte[] rgba4444) {
        return f(1, rgba4444);
    }

    @Nullable
    public final String d(@NotNull List<String> segmentFolders, int fps, @NotNull List<String> tailFrameAbsPaths) {
        String message;
        Intrinsics.checkNotNullParameter(segmentFolders, "segmentFolders");
        Intrinsics.checkNotNullParameter(tailFrameAbsPaths, "tailFrameAbsPaths");
        this.payload = new byte[0];
        this.totalFrameCount = 0;
        this.totalWidth = 0;
        this.totalHeight = 0;
        jqe.INSTANCE.a(fps);
        this.fps = fps;
        if (segmentFolders.isEmpty()) {
            return "PDA 健康多段素材为空";
        }
        ArrayList arrayList = new ArrayList();
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        int i2 = 0;
        for (String str : segmentFolders) {
            int i3 = i2 + 1;
            AnimationFrameLister.ListResult listResultL = l(str);
            if (listResultL.getErrorMessage() != null) {
                return listResultL.getErrorMessage();
            }
            List<String> listB = listResultL.b();
            if (listB.isEmpty()) {
                return "PDA 段帧目录为空: " + str;
            }
            linkedHashSet.add(Integer.valueOf(arrayList.size()));
            arrayList.addAll(listB);
            if (i2 < tailFrameAbsPaths.size()) {
                arrayList.add(tailFrameAbsPaths.get(i2));
            }
            i2 = i3;
        }
        if (arrayList.isEmpty()) {
            return "PDA 健康多段素材为空";
        }
        if (arrayList.size() > 10000) {
            return "帧数过多(" + arrayList.size() + ")，上限 10000";
        }
        try {
            return j(arrayList, linkedHashSet);
        } catch (IllegalArgumentException e) {
            this.payload = new byte[0];
            message = e.getMessage();
            if (message == null) {
                return "PDA 打包失败";
            }
            return message;
        } catch (IllegalStateException e2) {
            this.payload = new byte[0];
            message = e2.getMessage();
            if (message == null) {
                return "PDA 打包失败";
            }
            return message;
        }
    }

    public final byte[] e(byte[] current, byte[] previous) {
        if (current.length == 0 || current.length != previous.length) {
            return new byte[0];
        }
        byte[] bArr = new byte[current.length];
        int length = current.length;
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = (byte) (current[i2] ^ previous[i2]);
        }
        return f(2, bArr);
    }

    public final byte[] f(int type, byte[] raw) {
        byte[] bArrG = g(raw);
        alb albVar = new alb(null, 1, null);
        albVar.c(type);
        albVar.f(raw.length);
        albVar.f(bArrG.length);
        if (bArrG.length != 0) {
            raw = bArrG;
        }
        albVar.d(raw);
        return albVar.b();
    }

    public final byte[] g(byte[] raw) {
        if (raw.length == 0) {
            return new byte[0];
        }
        try {
            return Lz4Compressor.a.a(raw, 1);
        } catch (IllegalArgumentException unused) {
            return new byte[0];
        } catch (IllegalStateException unused2) {
            return new byte[0];
        }
    }

    public final byte[] h(byte[] raw, int offset, int length) {
        byte[] bArr = new byte[length];
        ArraysKt.copyInto$default(raw, bArr, 0, offset, offset + length, 2, (Object) null);
        try {
            return Lz4Compressor.a.a(bArr, 1);
        } catch (IllegalArgumentException unused) {
            return new byte[0];
        } catch (IllegalStateException unused2) {
            return new byte[0];
        }
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final byte[] getPayload() {
        return this.payload;
    }

    public final String j(List<String> paths, Set<Integer> iframeIndices) {
        int i2 = 0;
        int width = 0;
        int i3 = 0;
        for (String str : paths) {
            ujb ujbVarB = this.imagePixelDecoder.b(str);
            if (ujbVarB == null) {
                return "无法读取 PNG: " + str;
            }
            if (width == 0 && i3 == 0) {
                width = ujbVarB.getWidth();
                i3 = ujbVarB.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
                String strP = p(width, i3);
                if (strP != null) {
                    return strP;
                }
            } else if (ujbVarB.getWidth() != width || ujbVarB.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String() != i3) {
                return "帧尺寸不一致: " + str;
            }
            if (ujbVarB.getPixelData().length < width * i3 * 4) {
                return "RGBA4444 转换失败: " + str;
            }
        }
        ArrayList arrayList = new ArrayList(paths.size());
        byte[] bArr = new byte[0];
        int size = paths.size();
        while (i2 < size) {
            String str2 = paths.get(i2);
            ujb ujbVarB2 = this.imagePixelDecoder.b(str2);
            if (ujbVarB2 == null) {
                return "无法读取 PNG: " + str2;
            }
            byte[] bArrK = k(ujbVarB2, width * i3 * 4);
            byte[] bArrC = iframeIndices.contains(Integer.valueOf(i2)) ? c(bArrK) : e(bArrK, bArr);
            if (bArrC.length == 0) {
                throw new IllegalStateException("PDA 帧打包失败: index=" + i2);
            }
            arrayList.add(bArrC);
            i2++;
            bArr = bArrK;
        }
        this.payload = a(width, i3, width, i3, this.fps, arrayList);
        this.totalFrameCount = paths.size();
        this.totalWidth = width;
        this.totalHeight = i3;
        return null;
    }

    public final byte[] k(ujb image, int expectedBytes) {
        byte[] pixelData = image.getPixelData();
        int width = image.getWidth();
        byte[] bArr = new byte[expectedBytes / 2];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < expectedBytes) {
            int i5 = i[(((i3 / width) & 3) * 4) + ((i3 % width) & 3)];
            int i6 = pixelData[i2] & 255;
            int i7 = pixelData[i2 + 1] & 255;
            int i8 = pixelData[i2 + 2] & 255;
            int i9 = pixelData[i2 + 3] & 255;
            int iMin = (Math.min(15, (i8 + i5) >>> 4) << 4) | (Math.min(15, (i6 + i5) >>> 4) << 12) | (Math.min(15, (i7 + i5) >>> 4) << 8) | (i9 >>> 4);
            bArr[i4] = (byte) (iMin & 255);
            bArr[i4 + 1] = (byte) ((iMin >>> 8) & 255);
            i2 += 4;
            i4 += 2;
            i3++;
        }
        return bArr;
    }

    public final AnimationFrameLister.ListResult l(String folder) {
        AnimationFrameLister.ListResult listResultC = AnimationFrameLister.a.c(folder);
        if (listResultC.getErrorMessage() != null) {
            return new AnimationFrameLister.ListResult(CollectionsKt.emptyList(), StringsKt.startsWith$default(listResultC.getErrorMessage(), "目录不存在", false, 2, (Object) null) ? listResultC.getErrorMessage() : "目录中没有 PNG 帧: " + folder);
        }
        List<String> listB = listResultC.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (StringsKt.endsWith((String) obj, ".png", true)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return new AnimationFrameLister.ListResult(arrayList, null);
        }
        return new AnimationFrameLister.ListResult(CollectionsKt.emptyList(), "目录中没有 PNG 帧: " + folder);
    }

    public final void m(byte[] target, int offset, int value) {
        target[offset] = (byte) (value & 255);
        target[offset + 1] = (byte) ((value >>> 8) & 255);
        target[offset + 2] = (byte) ((value >>> 16) & 255);
        target[offset + 3] = (byte) ((value >>> 24) & 255);
    }

    public final void n(int fps) {
        jqe.INSTANCE.a(fps);
        this.fps = fps;
    }

    public final void o(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.frameFolder = path;
    }

    public final String p(int width, int height) {
        if (width > 0 && height > 0 && width <= 2048 && height <= 2048) {
            return null;
        }
        return "帧尺寸非法(" + width + "x" + height + ")，上限 2048";
    }

    public /* synthetic */ b(f3a f3aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new f3a() : f3aVar);
    }
}
