package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002*%B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\nJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\"2\u0006\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/q1a;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "mattingKey", "Ljava/io/File;", "j", "(Ljava/lang/String;)Ljava/io/File;", "k", "", "expectedW", "expectedH", "Lcom/oplus/aiunit/vision/q1a$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;II)Lcom/oplus/aiunit/vision/q1a$b;", "", "coords", "Landroid/graphics/Bitmap;", "personBitmap", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/util/List;Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/q1a$b;", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", "maxEntries", "e", "(I)V", "d", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "file", "Lkotlin/Pair;", "c", "(Ljava/io/File;)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "g", "()Ljava/io/File;", "cacheRoot", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageMattingDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageMattingDiskCache.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/cache/ImageMattingDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,183:1\n1#2:184\n1869#3,2:185\n1056#3:190\n3829#4:187\n4344#4,2:188\n*S KotlinDebug\n*F\n+ 1 ImageMattingDiskCache.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/cache/ImageMattingDiskCache\n*L\n99#1:185,2\n116#1:190\n111#1:187\n111#1:188,2\n*E\n"})
/* loaded from: classes2.dex */
public final class q1a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @Nullable
    public static volatile q1a d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/q1a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/q1a;", "c", "(Landroid/content/Context;)Lcom/oplus/aiunit/vision/q1a;", "", "contentHash", "", "inputW", "inputH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;II)Ljava/lang/String;", "Ljava/io/File;", "file", "d", "(Ljava/io/File;)Ljava/lang/String;", "Ljava/io/InputStream;", "input", "b", "(Ljava/io/InputStream;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "CACHE_DIR_NAME", "MASK_FILE_NAME", "PERSON_FILE_NAME", "MAX_ENTRIES", "I", "HASH_BUFFER_SIZE", "SHA_256", "instance", "Lcom/oplus/aiunit/vision/q1a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageMattingDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageMattingDiskCache.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/cache/ImageMattingDiskCache$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.q1a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String a(@Nullable String contentHash, int inputW, int inputH) {
            if (contentHash == null || StringsKt.isBlank(contentHash) || inputW <= 0 || inputH <= 0) {
                return null;
            }
            return contentHash + "_" + inputW + "x" + inputH;
        }

        public final String b(InputStream input) throws NoSuchAlgorithmException, IOException {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = input.read(bArr);
                if (i == -1) {
                    return k96.a(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
            }
        }

        @NotNull
        public final q1a c(@NotNull Context context) {
            q1a q1aVar;
            Intrinsics.checkNotNullParameter(context, "context");
            q1a q1aVar2 = q1a.d;
            if (q1aVar2 != null) {
                return q1aVar2;
            }
            synchronized (this) {
                q1aVar = q1a.d;
                if (q1aVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    q1aVar = new q1a(applicationContext, null);
                    q1a.d = q1aVar;
                }
            }
            return q1aVar;
        }

        @Nullable
        public final String d(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.isFile()) {
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    String strB = q1a.INSTANCE.b(fileInputStream);
                    CloseableKt.closeFinally(fileInputStream, null);
                    return strB;
                } finally {
                }
            } catch (Exception e) {
                yr6.a.f("ImageMattingDiskCache", "hashFile failed path=" + file.getAbsolutePath() + " err=" + e.getMessage());
                return null;
            }
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/q1a$b;", "", "Ljava/io/File;", "maskFile", "personFile", "<init>", "(Ljava/io/File;Ljava/io/File;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.q1a$b, reason: from toString */
    public static final /* data */ class Hit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File maskFile;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final File personFile;

        public Hit(@NotNull File maskFile, @NotNull File personFile) {
            Intrinsics.checkNotNullParameter(maskFile, "maskFile");
            Intrinsics.checkNotNullParameter(personFile, "personFile");
            this.maskFile = maskFile;
            this.personFile = personFile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final File getMaskFile() {
            return this.maskFile;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final File getPersonFile() {
            return this.personFile;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return Intrinsics.areEqual(this.maskFile, hit.maskFile) && Intrinsics.areEqual(this.personFile, hit.personFile);
        }

        public int hashCode() {
            return (this.maskFile.hashCode() * 31) + this.personFile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Hit(maskFile=" + this.maskFile + ", personFile=" + this.personFile + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ImageMattingDiskCache.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/cache/ImageMattingDiskCache\n*L\n1#1,328:1\n116#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
        }
    }

    public /* synthetic */ q1a(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static /* synthetic */ void f(q1a q1aVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        q1aVar.e(i);
    }

    public final Pair<Integer, Integer> c(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i = options.outWidth;
        if (i <= 0 || options.outHeight <= 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(options.outHeight));
    }

    public final File d(String mattingKey) {
        return new File(g(), mattingKey);
    }

    public final synchronized void e(int maxEntries) {
        List<File> listH = h();
        if (listH.size() <= maxEntries) {
            return;
        }
        for (File file : CollectionsKt.take(listH, listH.size() - maxEntries)) {
            yr6.a.d("ImageMattingDiskCache", "evict key=" + file.getName());
            FilesKt.deleteRecursively(file);
        }
    }

    public final File g() {
        File file = new File(this.appContext.getCacheDir(), "dof");
        file.mkdirs();
        return file;
    }

    public final List<File> h() {
        List<File> listSortedWith;
        File fileG = g();
        if (!fileG.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = fileG.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isDirectory() && e74.a.a(new File(file, "mask.txt").getAbsolutePath())) {
                    File file2 = new File(file, "person.png");
                    if (file2.isFile() && file2.length() > 0) {
                        arrayList.add(file);
                    }
                }
            }
            listSortedWith = CollectionsKt.sortedWith(arrayList, new c());
        } else {
            listSortedWith = null;
        }
        return listSortedWith == null ? CollectionsKt.emptyList() : listSortedWith;
    }

    @Nullable
    public final Hit i(@NotNull String mattingKey, int expectedW, int expectedH) {
        Pair<Integer, Integer> pairC;
        Intrinsics.checkNotNullParameter(mattingKey, "mattingKey");
        if (!StringsKt.isBlank(mattingKey) && expectedW > 0 && expectedH > 0) {
            File fileJ = j(mattingKey);
            File fileK = k(mattingKey);
            if (!e74.a.a(fileJ.getAbsolutePath()) || !fileK.isFile() || fileK.length() <= 0 || (pairC = c(fileK)) == null) {
                return null;
            }
            if (pairC.getFirst().intValue() == expectedW && pairC.getSecond().intValue() == expectedH) {
                m(mattingKey);
                return new Hit(fileJ, fileK);
            }
            yr6.a.f("ImageMattingDiskCache", "lookup size mismatch keyPrefix=" + StringsKt.take(mattingKey, 12) + " cached=" + pairC.getFirst() + "x" + pairC.getSecond() + " expected=" + expectedW + "x" + expectedH);
        }
        return null;
    }

    @NotNull
    public final File j(@NotNull String mattingKey) {
        Intrinsics.checkNotNullParameter(mattingKey, "mattingKey");
        return new File(d(mattingKey), "mask.txt");
    }

    @NotNull
    public final File k(@NotNull String mattingKey) {
        Intrinsics.checkNotNullParameter(mattingKey, "mattingKey");
        return new File(d(mattingKey), "person.png");
    }

    @Nullable
    public final Hit l(@NotNull String mattingKey, @NotNull List<? extends List<Integer>> coords, @NotNull Bitmap personBitmap) {
        Object objM4889constructorimpl;
        File fileD;
        File file;
        File file2;
        e74 e74Var;
        Intrinsics.checkNotNullParameter(mattingKey, "mattingKey");
        Intrinsics.checkNotNullParameter(coords, "coords");
        Intrinsics.checkNotNullParameter(personBitmap, "personBitmap");
        if (StringsKt.isBlank(mattingKey) || coords.isEmpty() || personBitmap.isRecycled() || personBitmap.getWidth() <= 0 || personBitmap.getHeight() <= 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            fileD = d(mattingKey);
            fileD.mkdirs();
            file = new File(fileD, "mask.txt");
            file2 = new File(fileD, "person.png");
            e74Var = e74.a;
            e74Var.b(file, coords);
            in1.L(personBitmap, file2.getAbsolutePath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (e74Var.a(file.getAbsolutePath()) && file2.isFile() && file2.length() > 0) {
            m(mattingKey);
            f(this, 0, 1, null);
            objM4889constructorimpl = Result.m4889constructorimpl(new Hit(file, file2));
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                yr6.a.c("ImageMattingDiskCache", "put failed keyPrefix=" + StringsKt.take(mattingKey, 12) + " err=" + thM4892exceptionOrNullimpl.getMessage());
            }
            return (Hit) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        }
        FilesKt.deleteRecursively(fileD);
        return null;
    }

    public final void m(@NotNull String mattingKey) {
        Intrinsics.checkNotNullParameter(mattingKey, "mattingKey");
        if (StringsKt.isBlank(mattingKey)) {
            return;
        }
        File fileD = d(mattingKey);
        if (fileD.isDirectory()) {
            fileD.setLastModified(System.currentTimeMillis());
        }
    }

    public q1a(Context context) {
        this.appContext = context;
    }
}
