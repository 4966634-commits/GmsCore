package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.adobe.xmp.XMPException;
import com.oplus.aiunit.vision.PrimaryXmpInfo;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n !*\u0004\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/kia;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/gia;", "jpegSection", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/j0q;", "Lcom/oplus/aiunit/vision/sxe;", "g", "(Lcom/oplus/aiunit/vision/gia;)Lkotlin/Pair;", "", "data", "", "f", "([B)Z", "xmpMeta", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/j0q;)Lkotlin/Pair;", CmcdData.STREAMING_FORMAT_HLS, "d", "(Lcom/oplus/aiunit/vision/j0q;)Z", "e", "", "structIndex", "Lcom/oplus/aiunit/vision/sxe$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/j0q;I)Lcom/oplus/aiunit/vision/sxe$b;", "c", "(Lcom/oplus/aiunit/vision/gia;)Lcom/oplus/aiunit/vision/j0q;", "b", "([B)I", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class kia {

    @NotNull
    public static final kia a = new kia();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Logger logger = Logger.getLogger("JpegXmpParser");

    static {
        try {
            k0q.a().b("http://ns.google.com/photos/1.0/camera/", "GCamera");
            k0q.a().b("http://ns.oplus.com/photos/1.0/camera/", "OpCamera");
            k0q.a().b("http://ns.google.com/photos/1.0/container/", "Container");
            k0q.a().b("http://ns.google.com/photos/1.0/container/item/", "Item");
            k0q.a().b("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm");
        } catch (XMPException unused) {
            logger.warning("JpegXmpParser, [init] failed xmp registerNamespace");
        }
    }

    public final PrimaryXmpInfo.b a(j0q xmpMeta, int structIndex) throws XMPException, NumberFormatException {
        String value;
        String value2;
        String value3;
        String value4;
        PrimaryXmpInfo.b bVar = new PrimaryXmpInfo.b(null, null, 0, 0, 15, null);
        f1q f1qVar = f1q.a;
        u0q u0qVarB = xmpMeta.B("http://ns.google.com/photos/1.0/container/", f1qVar.a(structIndex), "http://ns.google.com/photos/1.0/container/item/", "Item:Mime");
        String str = "";
        if (u0qVarB == null || (value = u0qVarB.getValue()) == null) {
            value = "";
        }
        bVar.e(value);
        u0q u0qVarB2 = xmpMeta.B("http://ns.google.com/photos/1.0/container/", f1qVar.a(structIndex), "http://ns.google.com/photos/1.0/container/item/", "Item:Semantic");
        if (u0qVarB2 != null && (value4 = u0qVarB2.getValue()) != null) {
            str = value4;
        }
        bVar.g(str);
        u0q u0qVarB3 = xmpMeta.B("http://ns.google.com/photos/1.0/container/", f1qVar.a(structIndex), "http://ns.google.com/photos/1.0/container/item/", "Item:Length");
        int i = 0;
        bVar.d((u0qVarB3 == null || (value2 = u0qVarB3.getValue()) == null) ? 0 : Integer.parseInt(value2));
        u0q u0qVarB4 = xmpMeta.B("http://ns.google.com/photos/1.0/container/", f1qVar.a(structIndex), "http://ns.google.com/photos/1.0/container/item/", "Item:Padding");
        if (u0qVarB4 != null && (value3 = u0qVarB4.getValue()) != null) {
            i = Integer.parseInt(value3);
        }
        bVar.f(i);
        return bVar;
    }

    public final int b(byte[] data) {
        int length = data.length - 1;
        if (1 <= length) {
            while (true) {
                int i = length - 1;
                if (data[length] == ((byte) 62) && data[length - 1] != ((byte) 63)) {
                    return length + 1;
                }
                if (1 > i) {
                    break;
                }
                length = i;
            }
        }
        return data.length;
    }

    public final j0q c(Section jpegSection) {
        if (!f(jpegSection.a())) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            int iB = a.b(jpegSection.a()) - 29;
            byte[] bArr = new byte[iB];
            System.arraycopy(jpegSection.a(), 29, bArr, 0, iB);
            return k0q.b(bArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl == null) {
                return null;
            }
            logger.warning(Intrinsics.stringPlus("JpegXmpParser, [getXmpMeta] failed:", thM4892exceptionOrNullimpl.getMessage()));
            return null;
        }
    }

    public final boolean d(j0q xmpMeta) {
        return xmpMeta.W("http://ns.google.com/photos/1.0/camera/", "GCamera:MicroVideoVersion") != null;
    }

    public final boolean e(j0q xmpMeta) {
        return xmpMeta.W("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhoto") != null;
    }

    public final boolean f(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length < 29) {
            return false;
        }
        try {
            byte[] bArr = new byte[29];
            System.arraycopy(data, 0, bArr, 0, 29);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
            return Intrinsics.areEqual(new String(bArr, charsetForName), "http://ns.adobe.com/xap/1.0/\u0000");
        } catch (UnsupportedEncodingException e) {
            logger.warning(Intrinsics.stringPlus("isXmpSection error, ", e));
            return false;
        }
    }

    @Nullable
    public final Pair<j0q, PrimaryXmpInfo> g(@NotNull Section jpegSection) {
        Intrinsics.checkNotNullParameter(jpegSection, "jpegSection");
        j0q j0qVarC = c(jpegSection);
        if (j0qVarC == null) {
            return null;
        }
        if (d(j0qVarC)) {
            return h(j0qVarC);
        }
        if (e(j0qVarC)) {
            return i(j0qVarC);
        }
        PrimaryXmpInfo primaryXmpInfo = new PrimaryXmpInfo();
        int iT = j0qVarC.T("http://ns.google.com/photos/1.0/container/", "Container:Directory");
        if (iT > 0) {
            primaryXmpInfo.p(new ArrayList());
            int i = 0;
            while (i < iT) {
                int i2 = i + 1;
                List<PrimaryXmpInfo.b> listA = primaryXmpInfo.a();
                if (listA != null) {
                    listA.add(a(j0qVarC, i));
                }
                i = i2;
            }
        }
        return new Pair<>(j0qVarC, primaryXmpInfo);
    }

    public final Pair<j0q, PrimaryXmpInfo> h(j0q xmpMeta) {
        return null;
    }

    public final Pair<j0q, PrimaryXmpInfo> i(j0q xmpMeta) throws XMPException, NumberFormatException {
        String value;
        String value2;
        String value3;
        String value4;
        String value5;
        Boolean boolValueOf;
        long j;
        String value6;
        String value7;
        Long lValueOf;
        int i;
        String value8;
        String value9;
        String value10;
        String value11;
        PrimaryXmpInfo primaryXmpInfo = new PrimaryXmpInfo();
        primaryXmpInfo.r(2);
        u0q u0qVarW = xmpMeta.W("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhoto");
        int i2 = (u0qVarW == null || (value = u0qVarW.getValue()) == null) ? 0 : Integer.parseInt(value);
        u0q u0qVarW2 = xmpMeta.W("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhotoVersion");
        String str = "";
        if (u0qVarW2 != null && (value11 = u0qVarW2.getValue()) != null) {
            str = value11;
        }
        u0q u0qVarW3 = xmpMeta.W("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhotoPresentationTimestampUs");
        long j2 = 0;
        long j3 = (u0qVarW3 == null || (value2 = u0qVarW3.getValue()) == null) ? 0L : Long.parseLong(value2);
        u0q u0qVarW4 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoPrimaryPresentationTimestampUs");
        long j4 = -1;
        if (u0qVarW4 != null && (value10 = u0qVarW4.getValue()) != null) {
            j4 = Long.parseLong(value10);
        }
        u0q u0qVarW5 = xmpMeta.W("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm:Version");
        String value12 = u0qVarW5 == null ? null : u0qVarW5.getValue();
        u0q u0qVarW6 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoOwner");
        String value13 = u0qVarW6 == null ? null : u0qVarW6.getValue();
        u0q u0qVarW7 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:OLivePhotoVersion");
        int i3 = (u0qVarW7 == null || (value3 = u0qVarW7.getValue()) == null) ? 0 : Integer.parseInt(value3);
        u0q u0qVarW8 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:VideoLength");
        if (u0qVarW8 != null && (value9 = u0qVarW8.getValue()) != null) {
            j2 = Long.parseLong(value9);
        }
        u0q u0qVarW9 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoEnable");
        Boolean boolValueOf2 = (u0qVarW9 == null || (value4 = u0qVarW9.getValue()) == null) ? null : Boolean.valueOf(Boolean.parseBoolean(value4));
        u0q u0qVarW10 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoSoundEnable");
        if (u0qVarW10 == null || (value5 = u0qVarW10.getValue()) == null) {
            j = j2;
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(value5));
            j = j2;
        }
        u0q u0qVarW11 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoVideoStart");
        Long lValueOf2 = (u0qVarW11 == null || (value6 = u0qVarW11.getValue()) == null) ? null : Long.valueOf(Long.parseLong(value6));
        u0q u0qVarW12 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoVideoEnd");
        if (u0qVarW12 == null || (value7 = u0qVarW12.getValue()) == null) {
            i = i3;
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(Long.parseLong(value7));
            i = i3;
        }
        u0q u0qVarW13 = xmpMeta.W("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoEditorFlag");
        Integer numValueOf = (u0qVarW13 == null || (value8 = u0qVarW13.getValue()) == null) ? null : Integer.valueOf(Integer.parseInt(value8));
        primaryXmpInfo.v(value13);
        primaryXmpInfo.t(boolValueOf2);
        primaryXmpInfo.B(boolValueOf);
        primaryXmpInfo.s(numValueOf);
        primaryXmpInfo.A(lValueOf2);
        primaryXmpInfo.z(lValueOf);
        primaryXmpInfo.u(i2);
        primaryXmpInfo.y(str);
        primaryXmpInfo.w(j3);
        primaryXmpInfo.x(j4);
        primaryXmpInfo.q(value12);
        primaryXmpInfo.C(i);
        primaryXmpInfo.D(j);
        int iT = xmpMeta.T("http://ns.google.com/photos/1.0/container/", "Container:Directory");
        if (iT > 0) {
            primaryXmpInfo.p(new ArrayList());
            int i4 = 0;
            while (i4 < iT) {
                int i5 = i4 + 1;
                List<PrimaryXmpInfo.b> listA = primaryXmpInfo.a();
                if (listA != null) {
                    listA.add(a(xmpMeta, i4));
                }
                i4 = i5;
            }
        }
        return new Pair<>(xmpMeta, primaryXmpInfo);
    }
}
