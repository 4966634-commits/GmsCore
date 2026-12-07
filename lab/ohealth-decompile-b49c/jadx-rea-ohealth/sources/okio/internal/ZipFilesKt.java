package okio.internal;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.cn7;
import com.oplus.aiunit.vision.jae;
import com.oplus.aiunit.vision.s1q;
import com.oplus.aiunit.vision.sm7;
import com.oplus.aiunit.vision.t1q;
import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.xn7;
import com.oplus.aiunit.vision.y22;
import com.oplus.aiunit.vision.zy6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001f\u001a\u00020\u001d*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u001d*\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010%\u001a\u00020#*\u00020\u00102\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010'\u001a\u0004\u0018\u00010#*\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b'\u0010&\u001a!\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+\"\u0018\u0010/\u001a\u00020,*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/jae;", "zipPath", "Lcom/oplus/aiunit/vision/xn7;", "fileSystem", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/s1q;", "", "predicate", "Lcom/oplus/aiunit/vision/t1q;", "d", "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/xn7;Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/t1q;", "", "entries", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/y22;", "e", "(Lcom/oplus/aiunit/vision/y22;)Lcom/oplus/aiunit/vision/s1q;", "Lcom/oplus/aiunit/vision/zy6;", "f", "(Lcom/oplus/aiunit/vision/y22;)Lcom/oplus/aiunit/vision/zy6;", "regularRecord", "j", "(Lcom/oplus/aiunit/vision/y22;Lcom/oplus/aiunit/vision/zy6;)Lcom/oplus/aiunit/vision/zy6;", "", "extraSize", "Lkotlin/Function2;", "", "", "block", "g", "(Lcom/oplus/aiunit/vision/y22;ILkotlin/jvm/functions/Function2;)V", "k", "(Lcom/oplus/aiunit/vision/y22;)V", "Lcom/oplus/aiunit/vision/cn7;", "basicMetadata", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/y22;Lcom/oplus/aiunit/vision/cn7;)Lcom/oplus/aiunit/vision/cn7;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "date", "time", "b", "(II)Ljava/lang/Long;", "", "c", "(I)Ljava/lang/String;", "hex", "okio"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,459:1\n1045#2:460\n*S KotlinDebug\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n156#1:460\n*E\n"})
/* loaded from: classes12.dex */
public final class ZipFilesKt {

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n1#1,328:1\n156#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((s1q) t).getCanonicalPath(), ((s1q) t2).getCanonicalPath());
        }
    }

    public static final Map<jae, s1q> a(List<s1q> list) {
        jae jaeVarE = jae.Companion.e(jae.INSTANCE, "/", false, 1, null);
        Map<jae, s1q> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(jaeVarE, new s1q(jaeVarE, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null)));
        for (s1q s1qVar : CollectionsKt.sortedWith(list, new a())) {
            if (mapMutableMapOf.put(s1qVar.getCanonicalPath(), s1qVar) == null) {
                while (true) {
                    jae jaeVarM = s1qVar.getCanonicalPath().m();
                    if (jaeVarM != null) {
                        s1q s1qVar2 = mapMutableMapOf.get(jaeVarM);
                        if (s1qVar2 != null) {
                            s1qVar2.b().add(s1qVar.getCanonicalPath());
                            break;
                        }
                        s1q s1qVar3 = new s1q(jaeVarM, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null);
                        mapMutableMapOf.put(jaeVarM, s1qVar3);
                        s1qVar3.b().add(s1qVar.getCanonicalPath());
                        s1qVar = s1qVar3;
                    }
                }
            }
        }
        return mapMutableMapOf;
    }

    public static final Long b(int i, int i2) {
        if (i2 == -1) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i >> 9) & 127) + 1980, ((i >> 5) & 15) - 1, i & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (i2 & 31) << 1);
        return Long.valueOf(gregorianCalendar.getTime().getTime());
    }

    public static final String c(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("0x");
        String string = Integer.toString(i, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }

    /* JADX WARN: Finally extract failed */
    @NotNull
    public static final t1q d(@NotNull jae zipPath, @NotNull xn7 fileSystem, @NotNull Function1<? super s1q, Boolean> predicate) throws IOException {
        y22 y22VarD;
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        sm7 sm7VarL = fileSystem.l(zipPath);
        try {
            long size = sm7VarL.size() - 22;
            if (size < 0) {
                throw new IOException("not a zip: size=" + sm7VarL.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                y22 y22VarD2 = xed.d(sm7VarL.p0(size));
                try {
                    if (y22VarD2.h0() == 101010256) {
                        zy6 zy6VarF = f(y22VarD2);
                        String strQ = y22VarD2.q(zy6VarF.getCommentByteCount());
                        y22VarD2.close();
                        long j = size - 20;
                        if (j > 0) {
                            y22VarD = xed.d(sm7VarL.p0(j));
                            try {
                                if (y22VarD.h0() == 117853008) {
                                    int iH0 = y22VarD.h0();
                                    long jN = y22VarD.n();
                                    if (y22VarD.h0() != 1 || iH0 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    y22VarD = xed.d(sm7VarL.p0(jN));
                                    try {
                                        int iH02 = y22VarD.h0();
                                        if (iH02 != 101075792) {
                                            throw new IOException("bad zip: expected " + c(101075792) + " but was " + c(iH02));
                                        }
                                        zy6VarF = j(y22VarD, zy6VarF);
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(y22VarD, null);
                                    } finally {
                                    }
                                }
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(y22VarD, null);
                            } finally {
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        y22VarD = xed.d(sm7VarL.p0(zy6VarF.getCentralDirectoryOffset()));
                        try {
                            long entryCount = zy6VarF.getEntryCount();
                            for (long j2 = 0; j2 < entryCount; j2++) {
                                s1q s1qVarE = e(y22VarD);
                                if (s1qVarE.getOffset() >= zy6VarF.getCentralDirectoryOffset()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (predicate.invoke(s1qVarE).booleanValue()) {
                                    arrayList.add(s1qVarE);
                                }
                            }
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(y22VarD, null);
                            t1q t1qVar = new t1q(zipPath, fileSystem, a(arrayList), strQ);
                            CloseableKt.closeFinally(sm7VarL, null);
                            return t1qVar;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    y22VarD2.close();
                    size--;
                } finally {
                    y22VarD2.close();
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } finally {
        }
    }

    @NotNull
    public static final s1q e(@NotNull final y22 y22Var) throws IOException {
        Intrinsics.checkNotNullParameter(y22Var, "<this>");
        int iH0 = y22Var.h0();
        if (iH0 != 33639248) {
            throw new IOException("bad zip: expected " + c(33639248) + " but was " + c(iH0));
        }
        y22Var.skip(4L);
        short sM = y22Var.m();
        int i = sM & UShort.MAX_VALUE;
        if ((sM & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i));
        }
        int iM = y22Var.m() & UShort.MAX_VALUE;
        Long lB = b(y22Var.m() & UShort.MAX_VALUE, y22Var.m() & UShort.MAX_VALUE);
        long jH0 = y22Var.h0() & 4294967295L;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = y22Var.h0() & 4294967295L;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = y22Var.h0() & 4294967295L;
        int iM2 = y22Var.m() & UShort.MAX_VALUE;
        int iM3 = y22Var.m() & UShort.MAX_VALUE;
        int iM4 = y22Var.m() & UShort.MAX_VALUE;
        y22Var.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = y22Var.h0() & 4294967295L;
        String strQ = y22Var.q(iM2);
        if (StringsKt.contains$default((CharSequence) strQ, (char) 0, false, 2, (Object) null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        final long j = longRef2.element == 4294967295L ? 8 : 0L;
        if (longRef.element == 4294967295L) {
            j += 8;
        }
        if (longRef3.element == 4294967295L) {
            j += 8;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        g(y22Var, iM3, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt$readEntry$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) throws IOException {
                invoke(num.intValue(), l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2, long j2) throws IOException {
                if (i2 == 1) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        throw new IOException("bad zip: zip64 extra repeated");
                    }
                    booleanRef2.element = true;
                    if (j2 < j) {
                        throw new IOException("bad zip: zip64 extra too short");
                    }
                    Ref.LongRef longRef4 = longRef2;
                    long jN = longRef4.element;
                    if (jN == 4294967295L) {
                        jN = y22Var.n();
                    }
                    longRef4.element = jN;
                    Ref.LongRef longRef5 = longRef;
                    longRef5.element = longRef5.element == 4294967295L ? y22Var.n() : 0L;
                    Ref.LongRef longRef6 = longRef3;
                    longRef6.element = longRef6.element == 4294967295L ? y22Var.n() : 0L;
                }
            }
        });
        if (j <= 0 || booleanRef.element) {
            return new s1q(jae.Companion.e(jae.INSTANCE, "/", false, 1, null).q(strQ), StringsKt.endsWith$default(strQ, "/", false, 2, (Object) null), y22Var.q(iM4), jH0, longRef.element, longRef2.element, iM, lB, longRef3.element);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    public static final zy6 f(y22 y22Var) throws IOException {
        int iM = y22Var.m() & UShort.MAX_VALUE;
        int iM2 = y22Var.m() & UShort.MAX_VALUE;
        long jM = y22Var.m() & UShort.MAX_VALUE;
        if (jM != (y22Var.m() & UShort.MAX_VALUE) || iM != 0 || iM2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        y22Var.skip(4L);
        return new zy6(jM, 4294967295L & y22Var.h0(), y22Var.m() & UShort.MAX_VALUE);
    }

    public static final void g(y22 y22Var, int i, Function2<? super Integer, ? super Long, Unit> function2) throws IOException {
        long j = i;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iM = y22Var.m() & UShort.MAX_VALUE;
            long jM = y22Var.m() & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            long j2 = j - 4;
            if (j2 < jM) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            y22Var.a0(jM);
            long size = y22Var.getBuffer().getSize();
            function2.invoke(Integer.valueOf(iM), Long.valueOf(jM));
            long size2 = (y22Var.getBuffer().getSize() + jM) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iM);
            }
            if (size2 > 0) {
                y22Var.getBuffer().skip(size2);
            }
            j = j2 - jM;
        }
    }

    @NotNull
    public static final cn7 h(@NotNull y22 y22Var, @NotNull cn7 basicMetadata) throws IOException {
        Intrinsics.checkNotNullParameter(y22Var, "<this>");
        Intrinsics.checkNotNullParameter(basicMetadata, "basicMetadata");
        cn7 cn7VarI = i(y22Var, basicMetadata);
        Intrinsics.checkNotNull(cn7VarI);
        return cn7VarI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final cn7 i(final y22 y22Var, cn7 cn7Var) throws IOException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = cn7Var != null ? cn7Var.getLastModifiedAtMillis() : 0;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        int iH0 = y22Var.h0();
        if (iH0 != 67324752) {
            throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(iH0));
        }
        y22Var.skip(2L);
        short sM = y22Var.m();
        int i = sM & UShort.MAX_VALUE;
        if ((sM & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i));
        }
        y22Var.skip(18L);
        long jM = y22Var.m() & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        int iM = y22Var.m() & UShort.MAX_VALUE;
        y22Var.skip(jM);
        if (cn7Var == null) {
            y22Var.skip(iM);
            return null;
        }
        g(y22Var, iM, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt$readOrSkipLocalHeader$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) throws IOException {
                invoke(num.intValue(), l.longValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r10v9, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Long] */
            public final void invoke(int i2, long j) throws IOException {
                if (i2 == 21589) {
                    if (j < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    byte b = y22Var.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    y22 y22Var2 = y22Var;
                    long j2 = z ? 5L : 1L;
                    if (z2) {
                        j2 += 4;
                    }
                    if (z3) {
                        j2 += 4;
                    }
                    if (j < j2) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z) {
                        objectRef.element = Long.valueOf(y22Var2.h0() * 1000);
                    }
                    if (z2) {
                        objectRef2.element = Long.valueOf(y22Var.h0() * 1000);
                    }
                    if (z3) {
                        objectRef3.element = Long.valueOf(y22Var.h0() * 1000);
                    }
                }
            }
        });
        return new cn7(cn7Var.getIsRegularFile(), cn7Var.getIsDirectory(), null, cn7Var.getSize(), (Long) objectRef3.element, (Long) objectRef.element, (Long) objectRef2.element, null, 128, null);
    }

    public static final zy6 j(y22 y22Var, zy6 zy6Var) throws IOException {
        y22Var.skip(12L);
        int iH0 = y22Var.h0();
        int iH02 = y22Var.h0();
        long jN = y22Var.n();
        if (jN != y22Var.n() || iH0 != 0 || iH02 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        y22Var.skip(8L);
        return new zy6(jN, y22Var.n(), zy6Var.getCommentByteCount());
    }

    public static final void k(@NotNull y22 y22Var) {
        Intrinsics.checkNotNullParameter(y22Var, "<this>");
        i(y22Var, null);
    }
}
