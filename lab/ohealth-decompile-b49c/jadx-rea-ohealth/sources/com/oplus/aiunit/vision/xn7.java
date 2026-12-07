package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jae;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal.FileSystem;
import okio.internal.ResourceFileSystem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b&\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\nH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b#\u0010 J\u001f\u0010&\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\nH&¢\u0006\u0004\b(\u0010 J\u0015\u0010)\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\"¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/xn7;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/jae;", "path", "Lcom/oplus/aiunit/vision/cn7;", "j", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/cn7;", "k", "", "g", "(Lcom/oplus/aiunit/vision/jae;)Z", "dir", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/jae;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "file", "Lcom/oplus/aiunit/vision/sm7;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/sm7;", "mustCreate", "mustExist", "n", "(Lcom/oplus/aiunit/vision/jae;ZZ)Lcom/oplus/aiunit/vision/sm7;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/ztj;", "o", "(Lcom/oplus/aiunit/vision/jae;)Lcom/oplus/aiunit/vision/ztj;", "", "d", "(Lcom/oplus/aiunit/vision/jae;Z)V", "c", "(Lcom/oplus/aiunit/vision/jae;)V", "b", "source", TypedValues.AttributesType.S_TARGET, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/jae;Lcom/oplus/aiunit/vision/jae;)V", "f", "e", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,165:1\n52#2,21:166\n52#2,21:187\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n67#1:166,21\n81#1:187,21\n*E\n"})
/* loaded from: classes12.dex */
public abstract class xn7 {

    @JvmField
    @NotNull
    public static final xn7 b;

    @JvmField
    @NotNull
    public static final jae c;

    @JvmField
    @NotNull
    public static final xn7 d;

    static {
        xn7 gjaVar;
        try {
            Class.forName("java.nio.file.Files");
            gjaVar = new jtc();
        } catch (ClassNotFoundException unused) {
            gjaVar = new gja();
        }
        b = gjaVar;
        jae.Companion companion = jae.INSTANCE;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(\"java.io.tmpdir\")");
        c = jae.Companion.e(companion, property, false, 1, null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "ResourceFileSystem::class.java.classLoader");
        d = new ResourceFileSystem(classLoader, false);
    }

    public abstract void a(@NotNull jae source, @NotNull jae target) throws IOException;

    public final void b(@NotNull jae dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        FileSystem.b(this, dir, mustCreate);
    }

    public final void c(@NotNull jae dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        d(dir, false);
    }

    public abstract void d(@NotNull jae dir, boolean mustCreate) throws IOException;

    public final void e(@NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        f(path, false);
    }

    public abstract void f(@NotNull jae path, boolean mustExist) throws IOException;

    public final boolean g(@NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        return FileSystem.c(this, path);
    }

    @NotNull
    public abstract List<jae> h(@NotNull jae dir) throws IOException;

    @Nullable
    public abstract List<jae> i(@NotNull jae dir);

    @NotNull
    public final cn7 j(@NotNull jae path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        return FileSystem.d(this, path);
    }

    @Nullable
    public abstract cn7 k(@NotNull jae path) throws IOException;

    @NotNull
    public abstract sm7 l(@NotNull jae file) throws IOException;

    @NotNull
    public final sm7 m(@NotNull jae file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        return n(file, false, false);
    }

    @NotNull
    public abstract sm7 n(@NotNull jae file, boolean mustCreate, boolean mustExist) throws IOException;

    @NotNull
    public abstract ztj o(@NotNull jae file) throws IOException;
}
