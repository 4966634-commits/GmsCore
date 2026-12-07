package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\u000b\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\b*\u00020\u00032\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0010\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0003H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "saveDirPath", "widgetId", "Lcom/oplus/aiunit/vision/nsh;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/nsh;", "fileName", "Lkotlin/Function1;", "Ljava/io/File;", "", "block", "b", "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/io/File;", "slotKey", "g", "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;)Ljava/io/File;", "f", "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "c", "(Lcom/oplus/aiunit/vision/nsh;)Ljava/lang/String;", "path", "e", "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nsh;)V", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScopedFileStoreEditorExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopedFileStoreEditorExt.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/ScopedFileStoreEditorExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,62:1\n1#2:63\n13472#3,2:64\n*S KotlinDebug\n*F\n+ 1 ScopedFileStoreEditorExt.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/ScopedFileStoreEditorExtKt\n*L\n56#1:64,2\n*E\n"})
/* loaded from: classes2.dex */
public final class osh {
    public static final void a(@NotNull nsh nshVar) {
        File[] fileArrListFiles;
        Object objM4889constructorimpl;
        boolean zDelete;
        Intrinsics.checkNotNullParameter(nshVar, "<this>");
        File file = new File(nshVar.getRoot(), "edit");
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (file2.isDirectory()) {
                        Intrinsics.checkNotNull(file2);
                        zDelete = FilesKt.deleteRecursively(file2);
                    } else {
                        zDelete = file2.delete();
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(zDelete));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    yr6.a.f("EditorFileStore", "discardEditing failed: " + file2.getName() + " " + thM4892exceptionOrNullimpl.getMessage());
                }
            }
        }
    }

    @NotNull
    public static final File b(@NotNull nsh nshVar, @NotNull String fileName, @NotNull Function1<? super File, Unit> block) {
        Intrinsics.checkNotNullParameter(nshVar, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(block, "block");
        return nshVar.a("edit", fileName, block);
    }

    @NotNull
    public static final String c(@NotNull nsh nshVar) {
        Intrinsics.checkNotNullParameter(nshVar, "<this>");
        File file = new File(nshVar.getRoot(), "edit");
        file.mkdirs();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @NotNull
    public static final nsh d(@NotNull String saveDirPath, @Nullable String str) {
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        bt6 bt6Var = bt6.a;
        return new nsh(bt6Var.b(saveDirPath, bt6Var.f(str)));
    }

    @Nullable
    public static final String e(@NotNull nsh nshVar, @Nullable String str) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(nshVar, "<this>");
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(new File(str).getCanonicalFile());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
                File file = (File) objM4889constructorimpl;
                try {
                    objM4889constructorimpl2 = Result.m4889constructorimpl(new File(nshVar.getRoot(), "edit").getCanonicalFile());
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                if (thM4892exceptionOrNullimpl2 != null) {
                    yr6.a.f("EditorFileStore", "promoteFromEditToRoot editDir resolve failed: " + thM4892exceptionOrNullimpl2.getMessage());
                    return str;
                }
                if (!Intrinsics.areEqual(file.getParentFile(), (File) objM4889constructorimpl2) || !file.isFile()) {
                    return str;
                }
                File file2 = new File(nshVar.getRoot(), file.getName());
                if (file2.exists() && !file2.delete()) {
                    yr6.a.f("EditorFileStore", "promoteFromEditToRoot delete dest failed: " + file2.getName());
                    return str;
                }
                if (file.renameTo(file2)) {
                    return file2.getAbsolutePath();
                }
                yr6.a.f("EditorFileStore", "promoteFromEditToRoot rename failed: " + file.getName());
                return str;
            }
            yr6.a.f("EditorFileStore", "promoteFromEditToRoot invalid path: " + str + " " + thM4892exceptionOrNullimpl.getMessage());
        }
        return str;
    }

    public static final void f(@NotNull nsh nshVar, @NotNull String fileName, @NotNull Function1<? super File, Unit> block) {
        Intrinsics.checkNotNullParameter(nshVar, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(block, "block");
        nshVar.a("", fileName, block);
    }

    @NotNull
    public static final File g(@NotNull nsh nshVar, @NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(nshVar, "<this>");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return bt6.a.e(nshVar.getRoot(), slotKey);
    }
}
