package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u001b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001e\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001d\"\u001a\u0010!\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u0012\u0004\b \u0010\u001d\"\u001a\u0010$\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\"\u0010\u001b\u0012\u0004\b#\u0010\u001d\"\u001a\u0010'\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b%\u0010\u001b\u0012\u0004\b&\u0010\u001d\"\u001a\u0010*\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b(\u0010\u001b\u0012\u0004\b)\u0010\u001d\"\u0018\u0010,\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0003\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/jae;", "", "o", "(Lcom/oplus/aiunit/vision/jae;)I", "", "n", "(Lcom/oplus/aiunit/vision/jae;)Z", "child", "normalize", "j", "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/jae;Z)Lcom/oplus/aiunit/vision/jae;", "", "k", "(Ljava/lang/String;Z)Lcom/oplus/aiunit/vision/jae;", "Lcom/oplus/aiunit/vision/l22;", "q", "(Lcom/oplus/aiunit/vision/l22;Z)Lcom/oplus/aiunit/vision/jae;", "Lokio/ByteString;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)Lokio/ByteString;", "", "r", "(B)Lokio/ByteString;", "slash", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/l22;Lokio/ByteString;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lokio/ByteString;", "getSLASH$annotations", "()V", "SLASH", "b", "getBACKSLASH$annotations", "BACKSLASH", "c", "getANY_SLASH$annotations", "ANY_SLASH", "d", "getDOT$annotations", "DOT", "e", "getDOT_DOT$annotations", "DOT_DOT", CmcdData.STREAM_TYPE_LIVE, "indexOfLastSlash", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/jae;)Lokio/ByteString;", "okio"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "-Path")
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/internal/-Path\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,406:1\n59#1,22:407\n209#1:433\n209#1:434\n1549#2:429\n1620#2,3:430\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/internal/-Path\n*L\n53#1:407,22\n199#1:433\n204#1:434\n53#1:429\n53#1:430,3\n*E\n"})
/* loaded from: classes12.dex */
public final class c {

    @NotNull
    public static final ByteString a;

    @NotNull
    public static final ByteString b;

    @NotNull
    public static final ByteString c;

    @NotNull
    public static final ByteString d;

    @NotNull
    public static final ByteString e;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        a = companion.d("/");
        b = companion.d("\\");
        c = companion.d("/\\");
        d = companion.d(".");
        e = companion.d("..");
    }

    @NotNull
    public static final jae j(@NotNull jae jaeVar, @NotNull jae child, boolean z) {
        Intrinsics.checkNotNullParameter(jaeVar, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.i() || child.B() != null) {
            return child;
        }
        ByteString byteStringM = m(jaeVar);
        if (byteStringM == null && (byteStringM = m(child)) == null) {
            byteStringM = s(jae.k);
        }
        l22 l22Var = new l22();
        l22Var.E(jaeVar.getBytes());
        if (l22Var.getSize() > 0) {
            l22Var.E(byteStringM);
        }
        l22Var.E(child.getBytes());
        return q(l22Var, z);
    }

    @NotNull
    public static final jae k(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return q(new l22().P(str), z);
    }

    public static final int l(jae jaeVar) {
        int iLastIndexOf$default = ByteString.lastIndexOf$default(jaeVar.getBytes(), a, 0, 2, (Object) null);
        return iLastIndexOf$default != -1 ? iLastIndexOf$default : ByteString.lastIndexOf$default(jaeVar.getBytes(), b, 0, 2, (Object) null);
    }

    public static final ByteString m(jae jaeVar) {
        ByteString bytes = jaeVar.getBytes();
        ByteString byteString = a;
        if (ByteString.indexOf$default(bytes, byteString, 0, 2, (Object) null) != -1) {
            return byteString;
        }
        ByteString bytes2 = jaeVar.getBytes();
        ByteString byteString2 = b;
        if (ByteString.indexOf$default(bytes2, byteString2, 0, 2, (Object) null) != -1) {
            return byteString2;
        }
        return null;
    }

    public static final boolean n(jae jaeVar) {
        return jaeVar.getBytes().endsWith(e) && (jaeVar.getBytes().size() == 2 || jaeVar.getBytes().rangeEquals(jaeVar.getBytes().size() + (-3), a, 0, 1) || jaeVar.getBytes().rangeEquals(jaeVar.getBytes().size() + (-3), b, 0, 1));
    }

    public static final int o(jae jaeVar) {
        if (jaeVar.getBytes().size() == 0) {
            return -1;
        }
        if (jaeVar.getBytes().getByte(0) == 47) {
            return 1;
        }
        if (jaeVar.getBytes().getByte(0) == 92) {
            if (jaeVar.getBytes().size() <= 2 || jaeVar.getBytes().getByte(1) != 92) {
                return 1;
            }
            int iIndexOf = jaeVar.getBytes().indexOf(b, 2);
            return iIndexOf == -1 ? jaeVar.getBytes().size() : iIndexOf;
        }
        if (jaeVar.getBytes().size() > 2 && jaeVar.getBytes().getByte(1) == 58 && jaeVar.getBytes().getByte(2) == 92) {
            char c2 = (char) jaeVar.getBytes().getByte(0);
            if ('a' <= c2 && c2 < '{') {
                return 3;
            }
            if ('A' <= c2 && c2 < '[') {
                return 3;
            }
        }
        return -1;
    }

    public static final boolean p(l22 l22Var, ByteString byteString) {
        if (!Intrinsics.areEqual(byteString, b) || l22Var.getSize() < 2 || l22Var.o0(1L) != 58) {
            return false;
        }
        char cO0 = (char) l22Var.o0(0L);
        if ('a' > cO0 || cO0 >= '{') {
            return 'A' <= cO0 && cO0 < '[';
        }
        return true;
    }

    @NotNull
    public static final jae q(@NotNull l22 l22Var, boolean z) throws EOFException {
        ByteString byteString;
        ByteString byteStringR;
        Intrinsics.checkNotNullParameter(l22Var, "<this>");
        l22 l22Var2 = new l22();
        ByteString byteStringR2 = null;
        int i = 0;
        while (true) {
            if (!l22Var.j(0L, a)) {
                byteString = b;
                if (!l22Var.j(0L, byteString)) {
                    break;
                }
            }
            byte b2 = l22Var.readByte();
            if (byteStringR2 == null) {
                byteStringR2 = r(b2);
            }
            i++;
        }
        boolean z2 = i >= 2 && Intrinsics.areEqual(byteStringR2, byteString);
        if (z2) {
            Intrinsics.checkNotNull(byteStringR2);
            l22Var2.E(byteStringR2);
            l22Var2.E(byteStringR2);
        } else if (i > 0) {
            Intrinsics.checkNotNull(byteStringR2);
            l22Var2.E(byteStringR2);
        } else {
            long jI = l22Var.i(c);
            if (byteStringR2 == null) {
                byteStringR2 = jI == -1 ? s(jae.k) : r(l22Var.o0(jI));
            }
            if (p(l22Var, byteStringR2)) {
                if (jI == 2) {
                    l22Var2.write(l22Var, 3L);
                } else {
                    l22Var2.write(l22Var, 2L);
                }
            }
        }
        boolean z3 = l22Var2.getSize() > 0;
        ArrayList arrayList = new ArrayList();
        while (!l22Var.c0()) {
            long jI2 = l22Var.i(c);
            if (jI2 == -1) {
                byteStringR = l22Var.A();
            } else {
                byteStringR = l22Var.r(jI2);
                l22Var.readByte();
            }
            ByteString byteString2 = e;
            if (Intrinsics.areEqual(byteStringR, byteString2)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || Intrinsics.areEqual(CollectionsKt.last((List) arrayList), byteString2)))) {
                        arrayList.add(byteStringR);
                    } else if (!z2 || arrayList.size() != 1) {
                        CollectionsKt.removeLastOrNull(arrayList);
                    }
                }
            } else if (!Intrinsics.areEqual(byteStringR, d) && !Intrinsics.areEqual(byteStringR, ByteString.EMPTY)) {
                arrayList.add(byteStringR);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                l22Var2.E(byteStringR2);
            }
            l22Var2.E((ByteString) arrayList.get(i2));
        }
        if (l22Var2.getSize() == 0) {
            l22Var2.E(d);
        }
        return new jae(l22Var2.A());
    }

    public static final ByteString r(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b2));
    }

    public static final ByteString s(String str) {
        if (Intrinsics.areEqual(str, "/")) {
            return a;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
