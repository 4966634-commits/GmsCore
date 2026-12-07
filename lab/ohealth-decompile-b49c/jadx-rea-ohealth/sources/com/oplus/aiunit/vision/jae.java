package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\n\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0013\u0010)\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0011\u0010/\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b$\u0010.R\u0013\u00103\u001a\u0004\u0018\u0001008G¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b4\u0010'R\u0011\u00107\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b6\u0010#R\u0013\u00109\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b8\u0010\u0013¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/jae;", "", "Lokio/ByteString;", "bytes", "<init>", "(Lokio/ByteString;)V", "", "child", "q", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/jae;", "o", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/jae;", "", "normalize", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/jae;Z)Lcom/oplus/aiunit/vision/jae;", Vo2MaxRecord.MeasurementMethod.OTHER, "n", CmcdData.STREAM_TYPE_LIVE, "()Lcom/oplus/aiunit/vision/jae;", "Ljava/io/File;", "r", "()Ljava/io/File;", "Ljava/nio/file/Path;", "u", "()Ljava/nio/file/Path;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/jae;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lokio/ByteString;", "c", "()Lokio/ByteString;", "f", "root", "", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "segmentsBytes", "()Z", "isAbsolute", "", "B", "()Ljava/lang/Character;", "volumeLetter", "k", "nameBytes", "j", "name", CmcdData.OBJECT_TYPE_MANIFEST, "parent", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/Path\n+ 2 Path.kt\nokio/internal/-Path\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n45#2,3:133\n53#2,28:136\n59#2,22:168\n112#2:190\n117#2:191\n122#2,6:192\n139#2,5:198\n149#2:203\n154#2,25:204\n194#2:229\n199#2,11:230\n204#2,6:241\n199#2,11:247\n204#2,6:258\n228#2,36:264\n268#2:300\n282#2:301\n287#2:302\n292#2:303\n297#2:304\n1549#3:164\n1620#3,3:165\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/Path\n*L\n44#1:133,3\n47#1:136,28\n50#1:168,22\n53#1:190\n56#1:191\n60#1:192,6\n64#1:198,5\n68#1:203\n72#1:204,25\n75#1:229\n78#1:230,11\n81#1:241,6\n87#1:247,11\n90#1:258,6\n95#1:264,36\n97#1:300\n104#1:301\n106#1:302\n108#1:303\n110#1:304\n47#1:164\n47#1:165,3\n*E\n"})
/* loaded from: classes12.dex */
public final class jae implements Comparable<jae> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final String k;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ByteString bytes;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/jae$a;", "", "<init>", "()V", "", "", "normalize", "Lcom/oplus/aiunit/vision/jae;", "b", "(Ljava/lang/String;Z)Lcom/oplus/aiunit/vision/jae;", "Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Z)Lcom/oplus/aiunit/vision/jae;", "Ljava/nio/file/Path;", "c", "(Ljava/nio/file/Path;Z)Lcom/oplus/aiunit/vision/jae;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jae$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ jae d(Companion companion, File file, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.a(file, z);
        }

        public static /* synthetic */ jae e(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.b(str, z);
        }

        public static /* synthetic */ jae f(Companion companion, Path path, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.c(path, z);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final jae a(@NotNull File file, boolean z) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            return b(string, z);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final jae b(@NotNull String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return c.k(str, z);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final jae c(@NotNull Path path, boolean z) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return b(path.toString(), z);
        }

        public Companion() {
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        k = separator;
    }

    public jae(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.bytes = bytes;
    }

    @JvmName(name = "volumeLetter")
    @Nullable
    public final Character B() {
        if (ByteString.indexOf$default(getBytes(), c.a, 0, 2, (Object) null) != -1 || getBytes().size() < 2 || getBytes().getByte(1) != 58) {
            return null;
        }
        char c = (char) getBytes().getByte(0);
        if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
            return null;
        }
        return Character.valueOf(c);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull jae other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return getBytes().compareTo(other.getBytes());
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ByteString getBytes() {
        return this.bytes;
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof jae) && Intrinsics.areEqual(((jae) other).getBytes(), getBytes());
    }

    @Nullable
    public final jae f() {
        int iO = c.o(this);
        if (iO == -1) {
            return null;
        }
        return new jae(getBytes().substring(0, iO));
    }

    @NotNull
    public final List<ByteString> h() {
        ArrayList arrayList = new ArrayList();
        int iO = c.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < getBytes().size() && getBytes().getByte(iO) == 92) {
            iO++;
        }
        int size = getBytes().size();
        int i = iO;
        while (iO < size) {
            if (getBytes().getByte(iO) == 47 || getBytes().getByte(iO) == 92) {
                arrayList.add(getBytes().substring(i, iO));
                i = iO + 1;
            }
            iO++;
        }
        if (i < getBytes().size()) {
            arrayList.add(getBytes().substring(i, getBytes().size()));
        }
        return arrayList;
    }

    public int hashCode() {
        return getBytes().hashCode();
    }

    public final boolean i() {
        return c.o(this) != -1;
    }

    @JvmName(name = "name")
    @NotNull
    public final String j() {
        return k().utf8();
    }

    @JvmName(name = "nameBytes")
    @NotNull
    public final ByteString k() {
        int iL = c.l(this);
        return iL != -1 ? ByteString.substring$default(getBytes(), iL + 1, 0, 2, null) : (B() == null || getBytes().size() != 2) ? getBytes() : ByteString.EMPTY;
    }

    @NotNull
    public final jae l() {
        return INSTANCE.b(toString(), true);
    }

    @JvmName(name = "parent")
    @Nullable
    public final jae m() {
        if (Intrinsics.areEqual(getBytes(), c.d) || Intrinsics.areEqual(getBytes(), c.a) || Intrinsics.areEqual(getBytes(), c.b) || c.n(this)) {
            return null;
        }
        int iL = c.l(this);
        if (iL == 2 && B() != null) {
            if (getBytes().size() == 3) {
                return null;
            }
            return new jae(ByteString.substring$default(getBytes(), 0, 3, 1, null));
        }
        if (iL == 1 && getBytes().startsWith(c.b)) {
            return null;
        }
        if (iL != -1 || B() == null) {
            return iL == -1 ? new jae(c.d) : iL == 0 ? new jae(ByteString.substring$default(getBytes(), 0, 1, 1, null)) : new jae(ByteString.substring$default(getBytes(), 0, iL, 1, null));
        }
        if (getBytes().size() == 2) {
            return null;
        }
        return new jae(ByteString.substring$default(getBytes(), 0, 2, 1, null));
    }

    @NotNull
    public final jae n(@NotNull jae other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(f(), other.f())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<ByteString> listH = h();
        List<ByteString> listH2 = other.h();
        int iMin = Math.min(listH.size(), listH2.size());
        int i = 0;
        while (i < iMin && Intrinsics.areEqual(listH.get(i), listH2.get(i))) {
            i++;
        }
        if (i == iMin && getBytes().size() == other.getBytes().size()) {
            return Companion.e(INSTANCE, ".", false, 1, null);
        }
        if (listH2.subList(i, listH2.size()).indexOf(c.e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        l22 l22Var = new l22();
        ByteString byteStringM = c.m(other);
        if (byteStringM == null && (byteStringM = c.m(this)) == null) {
            byteStringM = c.s(k);
        }
        int size = listH2.size();
        for (int i2 = i; i2 < size; i2++) {
            l22Var.E(c.e);
            l22Var.E(byteStringM);
        }
        int size2 = listH.size();
        while (i < size2) {
            l22Var.E(listH.get(i));
            l22Var.E(byteStringM);
            i++;
        }
        return c.q(l22Var, false);
    }

    @JvmName(name = "resolve")
    @NotNull
    public final jae o(@NotNull jae child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return c.j(this, child, false);
    }

    @NotNull
    public final jae p(@NotNull jae child, boolean normalize) {
        Intrinsics.checkNotNullParameter(child, "child");
        return c.j(this, child, normalize);
    }

    @JvmName(name = "resolve")
    @NotNull
    public final jae q(@NotNull String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return c.j(this, c.q(new l22().P(child), false), false);
    }

    @NotNull
    public final File r() {
        return new File(toString());
    }

    @NotNull
    public String toString() {
        return getBytes().utf8();
    }

    @NotNull
    public final Path u() {
        Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(toString())");
        return path;
    }
}
