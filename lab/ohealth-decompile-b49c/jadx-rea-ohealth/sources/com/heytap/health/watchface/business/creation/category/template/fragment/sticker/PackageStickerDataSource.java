package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.StickerCategory;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.ffl;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wrc;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/PackageStickerDataSource;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/mel;", "e", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetZip", "", "d", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractedDir", "f", "(Ljava/io/File;)Ljava/util/List;", "zipFile", "targetDirectory", "Ljava/nio/charset/Charset;", "charset", "", "g", "(Ljava/io/File;Ljava/io/File;Ljava/nio/charset/Charset;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/PackageStickerDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,399:1\n1#2:400\n*E\n"})
/* loaded from: classes2.dex */
public final class PackageStickerDataSource {

    @NotNull
    public static final Charset b;

    static {
        Charset charsetForName = Charset.forName("GBK");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        b = charsetForName;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Continuation<? super File> continuation) {
        PackageStickerDataSource$ensureExtractedDir$1 packageStickerDataSource$ensureExtractedDir$1;
        File file;
        File file2;
        if (continuation instanceof PackageStickerDataSource$ensureExtractedDir$1) {
            packageStickerDataSource$ensureExtractedDir$1 = (PackageStickerDataSource$ensureExtractedDir$1) continuation;
            int i = packageStickerDataSource$ensureExtractedDir$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                packageStickerDataSource$ensureExtractedDir$1.label = i - Integer.MIN_VALUE;
            } else {
                packageStickerDataSource$ensureExtractedDir$1 = new PackageStickerDataSource$ensureExtractedDir$1(this, continuation);
            }
        }
        Object objD = packageStickerDataSource$ensureExtractedDir$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = packageStickerDataSource$ensureExtractedDir$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            File file3 = new File(ufl.d, "StickerCache");
            File file4 = new File(file3, "packages");
            File file5 = new File(file3, "extracted");
            if (!file4.exists()) {
                file4.mkdirs();
            }
            if (!file5.exists()) {
                file5.mkdirs();
            }
            File file6 = new File(file4, "stickers_1.zip");
            File file7 = new File(file5, "stickers_1.zip");
            packageStickerDataSource$ensureExtractedDir$1.L$0 = SpillingKt.nullOutSpilledVariable(file3);
            packageStickerDataSource$ensureExtractedDir$1.L$1 = SpillingKt.nullOutSpilledVariable(file4);
            packageStickerDataSource$ensureExtractedDir$1.L$2 = SpillingKt.nullOutSpilledVariable(file5);
            packageStickerDataSource$ensureExtractedDir$1.L$3 = file6;
            packageStickerDataSource$ensureExtractedDir$1.L$4 = file7;
            packageStickerDataSource$ensureExtractedDir$1.label = 1;
            objD = d(file6, packageStickerDataSource$ensureExtractedDir$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
            file = file6;
            file2 = file7;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = (File) packageStickerDataSource$ensureExtractedDir$1.L$4;
            file = (File) packageStickerDataSource$ensureExtractedDir$1.L$3;
            ResultKt.throwOnFailure(objD);
        }
        if (((Boolean) objD).booleanValue()) {
            try {
                if (file2.exists()) {
                    hp7.i(file2);
                }
                file2.mkdirs();
                g(file, file2, b);
                if (file.exists() && !file.delete()) {
                    hnp.g("PackageStickerDS", "delete zip failed: " + file.getAbsolutePath());
                }
                hnp.d("PackageStickerDS", "sticker package extracted: " + file2.getAbsolutePath());
            } catch (Exception e) {
                hnp.b("PackageStickerDS", "update sticker package failed: " + e.getMessage());
            }
        }
        if (file2.exists()) {
            return file2;
        }
        hnp.g("PackageStickerDS", "no extracted sticker package found");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(File file, Continuation<? super Boolean> continuation) {
        PackageStickerDataSource$fetchPackage$1 packageStickerDataSource$fetchPackage$1;
        Object objM4889constructorimpl;
        if (continuation instanceof PackageStickerDataSource$fetchPackage$1) {
            packageStickerDataSource$fetchPackage$1 = (PackageStickerDataSource$fetchPackage$1) continuation;
            int i = packageStickerDataSource$fetchPackage$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                packageStickerDataSource$fetchPackage$1.label = i - Integer.MIN_VALUE;
            } else {
                packageStickerDataSource$fetchPackage$1 = new PackageStickerDataSource$fetchPackage$1(this, continuation);
            }
        }
        Object objD = packageStickerDataSource$fetchPackage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = packageStickerDataSource$fetchPackage$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objD);
                Proto.DeviceInfo deviceInfoC = rc8.a.c();
                if (deviceInfoC == null || !wrc.e()) {
                    hnp.g("PackageStickerDS", "sticker zip download skipped: no device info or network");
                    return Boxing.boxBoolean(false);
                }
                Result.Companion companion = Result.INSTANCE;
                ffl fflVar = ffl.a;
                File parentFile = file.getParentFile();
                String absolutePath = parentFile != null ? parentFile.getAbsolutePath() : null;
                if (absolutePath == null) {
                    absolutePath = "";
                }
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                packageStickerDataSource$fetchPackage$1.L$0 = file;
                packageStickerDataSource$fetchPackage$1.L$1 = SpillingKt.nullOutSpilledVariable(deviceInfoC);
                packageStickerDataSource$fetchPackage$1.L$2 = SpillingKt.nullOutSpilledVariable(this);
                packageStickerDataSource$fetchPackage$1.I$0 = 0;
                packageStickerDataSource$fetchPackage$1.label = 1;
                objD = fflVar.d(deviceInfoC, absolutePath, name, packageStickerDataSource$fetchPackage$1);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) packageStickerDataSource$fetchPackage$1.L$0;
                ResultKt.throwOnFailure(objD);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(((Boolean) objD).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = boolBoxBoolean;
        }
        if (!((Boolean) objM4889constructorimpl).booleanValue() || !file.isFile() || file.length() <= 0) {
            hnp.g("PackageStickerDS", "sticker zip download unavailable");
            return Boxing.boxBoolean(false);
        }
        hnp.d("PackageStickerDS", "sticker zip downloaded -> " + file.getAbsolutePath());
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(@NotNull Context context, @NotNull Continuation<? super List<StickerCategory>> continuation) {
        PackageStickerDataSource$loadCategories$1 packageStickerDataSource$loadCategories$1;
        if (continuation instanceof PackageStickerDataSource$loadCategories$1) {
            packageStickerDataSource$loadCategories$1 = (PackageStickerDataSource$loadCategories$1) continuation;
            int i = packageStickerDataSource$loadCategories$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                packageStickerDataSource$loadCategories$1.label = i - Integer.MIN_VALUE;
            } else {
                packageStickerDataSource$loadCategories$1 = new PackageStickerDataSource$loadCategories$1(this, continuation);
            }
        }
        Object objC = packageStickerDataSource$loadCategories$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = packageStickerDataSource$loadCategories$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            packageStickerDataSource$loadCategories$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            packageStickerDataSource$loadCategories$1.label = 1;
            objC = c(packageStickerDataSource$loadCategories$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        File file = (File) objC;
        return file == null ? CollectionsKt.emptyList() : f(file);
    }

    public final List<StickerCategory> f(File extractedDir) {
        Object objM4889constructorimpl;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = extractedDir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                String name = file.getName();
                File[] fileArrListFiles2 = file.listFiles();
                if (fileArrListFiles2 == null) {
                    fileArrListFiles2 = new File[0];
                }
                for (File file2 : fileArrListFiles2) {
                    if (file2.isFile()) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(file2.getAbsolutePath()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                            objM4889constructorimpl = null;
                        }
                        Bitmap bitmap = (Bitmap) objM4889constructorimpl;
                        if (bitmap != null) {
                            String str = name + "_" + file2.getName();
                            String path = file2.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            arrayList.add(new StickerSnapshot(str, path, bitmap, 0.0f, 0.0f, 0.0f, 0.0f, 120, null));
                        }
                    }
                }
            }
        }
        return arrayList.isEmpty() ? CollectionsKt.emptyList() : CollectionsKt.listOf(new StickerCategory(w0h.j(R$string.watch_face_sticker_package), arrayList));
    }

    public final void g(File zipFile, File targetDirectory, Charset charset) {
        File parentFile;
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(zipFile)), charset);
        try {
            byte[] bArr = new byte[8192];
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (true) {
                if (nextEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return;
                }
                File file = new File(targetDirectory, nextEntry.getName());
                String canonicalPath = file.getCanonicalPath();
                String canonicalPath2 = targetDirectory.getCanonicalPath();
                Intrinsics.checkNotNull(canonicalPath);
                Intrinsics.checkNotNull(canonicalPath2);
                if (!StringsKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, (Object) null)) {
                    throw new SecurityException("Zip Path Security Exception, filePath=" + canonicalPath + " targetPath=" + canonicalPath2);
                }
                parentFile = nextEntry.isDirectory() ? file : file.getParentFile();
                if (parentFile == null || (!parentFile.isDirectory() && !parentFile.mkdirs())) {
                    break;
                }
                if (!nextEntry.isDirectory()) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        for (int i = zipInputStream.read(bArr); i != -1; i = zipInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                    } finally {
                    }
                }
                zipInputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
            throw new IllegalStateException("Failed to ensure directory: " + (parentFile != null ? parentFile.getAbsolutePath() : null));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }
}
