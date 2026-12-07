package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0019\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/znc;", "", "<init>", "()V", "", "fileName", "", "c", "(Ljava/lang/String;)Z", "limitFileName", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "maxBytes", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;I)Ljava/lang/String;", "value", "e", "(Ljava/lang/String;)I", "src", "limit", "b", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "Ljava/nio/charset/Charset;", "UTF_8", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class znc {

    @NotNull
    public static final znc a = new znc();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Charset UTF_8 = StandardCharsets.UTF_8;

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final String a(@Nullable String fileName, int maxBytes) {
        if (fileName == null || fileName.length() == 0 || maxBytes <= 0) {
            return "";
        }
        znc zncVar = a;
        if (zncVar.e(fileName) <= maxBytes) {
            return fileName;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) fileName, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0 || iLastIndexOf$default >= fileName.length() - 1) {
            return zncVar.b(fileName, maxBytes);
        }
        String strSubstring = fileName.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = fileName.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        int iE = zncVar.e(strSubstring);
        if (iE >= maxBytes) {
            return zncVar.b(fileName, maxBytes);
        }
        return zncVar.b(strSubstring2, maxBytes - iE) + strSubstring;
    }

    @JvmStatic
    public static final boolean c(@Nullable String fileName) {
        if (fileName != null && fileName.length() != 0) {
            Charset UTF_82 = UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
            byte[] bytes = fileName.getBytes(UTF_82);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length > 100) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    @NotNull
    public static final String d(@Nullable String fileName, @Nullable String limitFileName) {
        if (fileName == null) {
            fileName = "";
        }
        if (limitFileName == null) {
            limitFileName = "";
        }
        return c(fileName) ? limitFileName : fileName;
    }

    public final String b(String src, int limit) {
        if (src.length() == 0 || limit <= 0) {
            return "";
        }
        if (e(src) <= limit) {
            return src;
        }
        int iCodePointCount = src.codePointCount(0, src.length());
        while (iCodePointCount > 0) {
            iCodePointCount--;
            String strSubstring = src.substring(0, src.offsetByCodePoints(0, iCodePointCount));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (e(strSubstring) <= limit) {
                return strSubstring;
            }
        }
        return "";
    }

    public final int e(String value) {
        Charset UTF_82 = UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
        byte[] bytes = value.getBytes(UTF_82);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes.length;
    }
}
