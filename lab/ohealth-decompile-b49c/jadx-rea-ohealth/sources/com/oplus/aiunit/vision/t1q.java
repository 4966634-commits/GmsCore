package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.jae;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal.ZipFilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000  2\u00020\u0001:\u0001)B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020$2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010&J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00100R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00103¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/t1q;", "Lcom/oplus/aiunit/vision/xn7;", "Lcom/oplus/aiunit/vision/jae;", "zipPath", "fileSystem", "", "Lcom/oplus/aiunit/vision/s1q;", "entries", "", "comment", "<init>", "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/xn7;Ljava/util/Map;Ljava/lang/String;)V", "dir", "", "throwOnFailure", "", "q", "(Lcom/oplus/aiunit/vision/jae;Z)Ljava/util/List;", "path", "Lcom/oplus/aiunit/vision/cn7;", "k", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/cn7;", "file", "Lcom/oplus/aiunit/vision/sm7;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/sm7;", "mustCreate", "mustExist", "n", "(Lcom/oplus/aiunit/vision/jae;ZZ)Lcom/oplus/aiunit/vision/sm7;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/jae;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/ztj;", "o", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/ztj;", "", "d", "(Lcom/oplus/aiunit/vision/jae;Z)V", "source", TypedValues.AttributesType.S_TARGET, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/jae;)V", "f", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/jae;", "e", "Lcom/oplus/aiunit/vision/jae;", "Lcom/oplus/aiunit/vision/xn7;", "g", "Ljava/util/Map;", "Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,174:1\n52#2,21:175\n52#2,21:196\n*S KotlinDebug\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n*L\n102#1:175,21\n131#1:196,21\n*E\n"})
/* loaded from: classes12.dex */
public final class t1q extends xn7 {

    @Deprecated
    @NotNull
    public static final jae j = jae.Companion.e(jae.INSTANCE, "/", false, 1, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final jae zipPath;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final xn7 fileSystem;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<jae, s1q> entries;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final String comment;

    public t1q(@NotNull jae zipPath, @NotNull xn7 fileSystem, @NotNull Map<jae, s1q> entries, @Nullable String str) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.zipPath = zipPath;
        this.fileSystem = fileSystem;
        this.entries = entries;
        this.comment = str;
    }

    private final List<jae> q(jae dir, boolean throwOnFailure) throws IOException {
        s1q s1qVar = this.entries.get(p(dir));
        if (s1qVar != null) {
            return CollectionsKt.toList(s1qVar.b());
        }
        if (!throwOnFailure) {
            return null;
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void a(@NotNull jae source, @NotNull jae target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void d(@NotNull jae dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void f(@NotNull jae path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public List<jae> h(@NotNull jae dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<jae> listQ = q(dir, true);
        Intrinsics.checkNotNull(listQ);
        return listQ;
    }

    @Override // com.oplus.aiunit.vision.xn7
    @Nullable
    public List<jae> i(@NotNull jae dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return q(dir, false);
    }

    @Override // com.oplus.aiunit.vision.xn7
    @Nullable
    public cn7 k(@NotNull jae path) throws Throwable {
        y22 y22VarD;
        Intrinsics.checkNotNullParameter(path, "path");
        s1q s1qVar = this.entries.get(p(path));
        Throwable th = null;
        if (s1qVar == null) {
            return null;
        }
        cn7 cn7Var = new cn7(!s1qVar.getIsDirectory(), s1qVar.getIsDirectory(), null, s1qVar.getIsDirectory() ? null : Long.valueOf(s1qVar.getSize()), null, s1qVar.getLastModifiedAtMillis(), null, null, 128, null);
        if (s1qVar.getOffset() == -1) {
            return cn7Var;
        }
        sm7 sm7VarL = this.fileSystem.l(this.zipPath);
        try {
            y22VarD = xed.d(sm7VarL.p0(s1qVar.getOffset()));
            if (sm7VarL != null) {
                try {
                    sm7VarL.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (sm7VarL != null) {
                try {
                    sm7VarL.close();
                } catch (Throwable th4) {
                    ExceptionsKt.addSuppressed(th3, th4);
                }
            }
            th = th3;
            y22VarD = null;
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(y22VarD);
        return ZipFilesKt.h(y22VarD, cn7Var);
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public sm7 l(@NotNull jae file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public sm7 n(@NotNull jae file, boolean mustCreate, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public ztj o(@NotNull jae file) throws Throwable {
        y22 y22VarD;
        Intrinsics.checkNotNullParameter(file, "file");
        s1q s1qVar = this.entries.get(p(file));
        if (s1qVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        sm7 sm7VarL = this.fileSystem.l(this.zipPath);
        Throwable th = null;
        try {
            y22VarD = xed.d(sm7VarL.p0(s1qVar.getOffset()));
            if (sm7VarL != null) {
                try {
                    sm7VarL.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (sm7VarL != null) {
                try {
                    sm7VarL.close();
                } catch (Throwable th4) {
                    ExceptionsKt.addSuppressed(th3, th4);
                }
            }
            y22VarD = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(y22VarD);
        ZipFilesKt.k(y22VarD);
        return s1qVar.getCompressionMethod() == 0 ? new tv7(y22VarD, s1qVar.getSize(), true) : new tv7(new j6a(new tv7(y22VarD, s1qVar.getCompressedSize(), true), new Inflater(true)), s1qVar.getSize(), false);
    }

    public final jae p(jae path) {
        return j.p(path, true);
    }
}
