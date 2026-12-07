package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u001cJ\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\u001a*\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020\u001a*\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010)¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/gja;", "Lcom/oplus/aiunit/vision/xn7;", "<init>", "()V", "Lcom/oplus/aiunit/vision/jae;", "path", "Lcom/oplus/aiunit/vision/cn7;", "k", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/cn7;", "dir", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/jae;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "file", "Lcom/oplus/aiunit/vision/sm7;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/sm7;", "", "mustCreate", "mustExist", "n", "(Lcom/oplus/aiunit/vision/jae;ZZ)Lcom/oplus/aiunit/vision/sm7;", "Lcom/oplus/aiunit/vision/ztj;", "o", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/ztj;", "", "d", "(Lcom/oplus/aiunit/vision/jae;Z)V", "source", TypedValues.AttributesType.S_TARGET, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/jae;)V", "f", "", "toString", "()Ljava/lang/String;", "throwOnFailure", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/jae;Z)Ljava/util/List;", "r", "(Lcom/oplus/aiunit/vision/jae;)V", "q", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmSystemFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,158:1\n11670#2,3:159\n*S KotlinDebug\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n*L\n77#1:159,3\n*E\n"})
/* loaded from: classes12.dex */
public class gja extends xn7 {
    @Override // com.oplus.aiunit.vision.xn7
    public void a(@NotNull jae source, @NotNull jae target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.r().renameTo(target.r())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void d(@NotNull jae dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.r().mkdir()) {
            return;
        }
        cn7 cn7VarK = k(dir);
        if (cn7VarK == null || !cn7VarK.getIsDirectory()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (mustCreate) {
            throw new IOException(dir + " already exist.");
        }
    }

    @Override // com.oplus.aiunit.vision.xn7
    public void f(@NotNull jae path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileR = path.r();
        if (fileR.delete()) {
            return;
        }
        if (fileR.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (mustExist) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public List<jae> h(@NotNull jae dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<jae> listP = p(dir, true);
        Intrinsics.checkNotNull(listP);
        return listP;
    }

    @Override // com.oplus.aiunit.vision.xn7
    @Nullable
    public List<jae> i(@NotNull jae dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return p(dir, false);
    }

    @Override // com.oplus.aiunit.vision.xn7
    @Nullable
    public cn7 k(@NotNull jae path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File fileR = path.r();
        boolean zIsFile = fileR.isFile();
        boolean zIsDirectory = fileR.isDirectory();
        long jLastModified = fileR.lastModified();
        long length = fileR.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileR.exists()) {
            return null;
        }
        return new cn7(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public sm7 l(@NotNull jae file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new fja(false, new RandomAccessFile(file.r(), "r"));
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public sm7 n(@NotNull jae file, boolean mustCreate, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustCreate && mustExist) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (mustCreate) {
            q(file);
        }
        if (mustExist) {
            r(file);
        }
        return new fja(true, new RandomAccessFile(file.r(), "rw"));
    }

    @Override // com.oplus.aiunit.vision.xn7
    @NotNull
    public ztj o(@NotNull jae file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return xed.k(file.r());
    }

    public final List<jae> p(jae dir, boolean throwOnFailure) throws IOException {
        File fileR = dir.r();
        String[] list = fileR.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String it : list) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                arrayList.add(dir.q(it));
            }
            CollectionsKt.sort(arrayList);
            return arrayList;
        }
        if (!throwOnFailure) {
            return null;
        }
        if (fileR.exists()) {
            throw new IOException("failed to list " + dir);
        }
        throw new FileNotFoundException("no such file: " + dir);
    }

    public final void q(jae jaeVar) throws IOException {
        if (g(jaeVar)) {
            throw new IOException(jaeVar + " already exists.");
        }
    }

    public final void r(jae jaeVar) throws IOException {
        if (g(jaeVar)) {
            return;
        }
        throw new IOException(jaeVar + " doesn't exist.");
    }

    @NotNull
    public String toString() {
        return "JvmSystemFileSystem";
    }
}
