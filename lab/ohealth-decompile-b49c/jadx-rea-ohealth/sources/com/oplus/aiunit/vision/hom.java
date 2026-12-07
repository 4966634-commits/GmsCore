package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/hom;", "", "<init>", "()V", "", "binPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Result;", "", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateBinLz4Compressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateBinLz4Compressor.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateBinLz4Compressor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
/* loaded from: classes2.dex */
public final class hom {

    @NotNull
    public static final hom a = new hom();

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String a(@NotNull String binPath) {
        String strM4889constructorimpl;
        byte[] bytes;
        byte[] bArrA;
        Intrinsics.checkNotNullParameter(binPath, "binPath");
        File file = new File(binPath);
        if (!file.isFile() || file.length() <= 0) {
            c("compress skip, bin missing or empty path=" + binPath);
            return binPath;
        }
        File file2 = new File(StringsKt.removeSuffix(binPath, (CharSequence) ".bin") + ".lz4");
        try {
            Result.Companion companion = Result.INSTANCE;
            bytes = FilesKt.readBytes(file);
            bArrA = k6b.a.a(bytes, 1);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (bArrA.length == 0) {
            throw new IllegalStateException("compressFast output empty");
        }
        FilesKt.writeBytes(file2, bArrA);
        if (!file2.isFile() || file2.length() <= 0) {
            throw new IllegalStateException("lz4 missing after write path=" + file2.getPath());
        }
        if (!file.delete() || file.exists()) {
            file2.delete();
            throw new IllegalStateException("delete original bin failed path=" + file.getPath());
        }
        b("compress ok binSize=" + bytes.length + " lz4Size=" + bArrA.length + " path=" + file2.getPath());
        strM4889constructorimpl = Result.m4889constructorimpl(file2.getAbsolutePath());
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(strM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            a.c("compress fail, fallback to bin path=" + binPath + ": " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (!Result.m4895isFailureimpl(strM4889constructorimpl)) {
            binPath = strM4889constructorimpl;
        }
        return binPath;
    }

    public final Object b(String msg) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.d("TemplateBinLz4", msg);
            return Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object c(String msg) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.g("TemplateBinLz4", msg);
            return Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }
}
