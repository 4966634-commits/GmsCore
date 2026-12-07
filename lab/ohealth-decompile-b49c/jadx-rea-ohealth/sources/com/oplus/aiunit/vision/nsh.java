package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/nsh;", "", "Ljava/io/File;", "root", "<init>", "(Ljava/io/File;)V", "d", "()Ljava/io/File;", "", "dirName", "fileName", "Lkotlin/Function1;", "", "block", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/io/File;", "c", "(Ljava/lang/String;)Ljava/io/File;", "segment", "label", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/File;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScopedFileStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopedFileStore.kt\ncom/heytap/health/base/io/ScopedFileStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
/* loaded from: classes8.dex */
public final class nsh {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File root;

    public nsh(@NotNull File root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
    }

    @NotNull
    public final File a(@NotNull String dirName, @NotNull String fileName, @NotNull Function1<? super File, Unit> block) {
        Intrinsics.checkNotNullParameter(dirName, "dirName");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(block, "block");
        b(fileName, "fileName");
        File fileC = c(dirName);
        fileC.mkdirs();
        File file = new File(fileC, fileName);
        block.invoke(file);
        return file;
    }

    public final void b(String segment, String label) {
        if (StringsKt.isBlank(segment)) {
            throw new IllegalArgumentException((label + " must not be blank").toString());
        }
        if (StringsKt.contains$default((CharSequence) segment, (CharSequence) "..", false, 2, (Object) null)) {
            throw new IllegalArgumentException((label + " must not contain '..'").toString());
        }
        if (StringsKt.contains$default((CharSequence) segment, '/', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) segment, AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) {
            throw new IllegalArgumentException((label + " must not contain path separator").toString());
        }
    }

    public final File c(String dirName) {
        if (dirName.length() == 0 || Intrinsics.areEqual(dirName, ".")) {
            return this.root;
        }
        b(dirName, "dirName");
        return new File(this.root, dirName);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final File getRoot() {
        return this.root;
    }
}
