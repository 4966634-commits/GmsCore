package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k96;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 <2\u00020\u0001:\u00017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010*\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b1\u0010\u0010J\u0017\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u001a¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "videoKey", "", "lastAccessAt", "", "u", "(Ljava/lang/String;J)V", "Landroid/net/Uri;", "uri", "k", "(Landroid/net/Uri;)Ljava/lang/String;", "d", "Lkotlin/Triple;", "", "q", "(Landroid/net/Uri;)Lkotlin/Triple;", "column", "o", "(Landroid/net/Uri;Ljava/lang/String;)J", "", "Ljava/io/File;", "n", "()Ljava/util/List;", "dir", TtmlNode.TAG_P, "(Ljava/io/File;)J", "file", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/io/File;)Z", "r", "(Landroid/net/Uri;)Ljava/io/File;", "Lcom/oplus/aiunit/vision/s98;", "mode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;)Ljava/io/File;", "sourceFile", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;Ljava/io/File;)V", "t", "(Ljava/lang/String;)V", "e", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "g", "(Ljava/io/File;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "()V", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "j", "()Ljava/io/File;", "cacheRoot", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoMattingCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoMattingCache.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 FusionMode.kt\ncom/heytap/health/video/model/FusionMode$Companion\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,470:1\n1#2:471\n13472#3:472\n3829#3:474\n4344#3,2:475\n13473#3:477\n3829#3:478\n4344#3:479\n4345#3:481\n39#4:473\n39#4:480\n43#4,3:485\n42#4,5:488\n1056#5:482\n1869#5,2:483\n774#5:493\n865#5,2:494\n*S KotlinDebug\n*F\n+ 1 TemplateVideoMattingCache.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache\n*L\n238#1:472\n262#1:474\n262#1:475,2\n238#1:477\n343#1:478\n343#1:479\n343#1:481\n250#1:473\n346#1:480\n371#1:485,3\n371#1:488,5\n359#1:482\n361#1:483,2\n373#1:493\n373#1:494,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoMattingCache {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @Nullable
    public static volatile TemplateVideoMattingCache d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0017R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0017R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0017R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u0017R\u0014\u0010)\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020(8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/s98;", "mode", "", "e", "(Lcom/oplus/aiunit/vision/s98;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;", "f", "(Landroid/content/Context;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;", "Ljava/io/InputStream;", "input", "algorithm", "c", "(Ljava/io/InputStream;Ljava/lang/String;)Ljava/lang/String;", ResourcesUtil.ResourceType.RAW, "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "CACHE_DIR_NAME", "MASK_FILE_NAME", "FUSED_FILE_NAME", "FUSED_DEPTH_FILE_NAME", "FUSED_OUTLINE_FILE_NAME", "FUSED_DEPTH_OUTLINE_FILE_NAME", "STROKE_MASK_FILE_NAME", "COVER_MASK_FILE_NAME", "COVER_FRAME_FILE_NAME", "COVER_STROKE_META_FILE_NAME", "BLACK_SOURCE_VIDEO_FILE_NAME", "LEGACY_SBS_FILE_NAME", "META_FILE_NAME", "KEY_LAST_ACCESS", "KEY_VIDEO_KEY", "SHA_256", "", "HASH_BUFFER_SIZE", "I", "MAX_ENTRIES", "instance", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateVideoMattingCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoMattingCache.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,470:1\n1#2:471\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String c(InputStream input, String algorithm) throws NoSuchAlgorithmException, IOException {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = input.read(bArr);
                if (i == -1) {
                    return k96.a(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
            }
        }

        public final String d(String raw, String algorithm) throws NoSuchAlgorithmException {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
            byte[] bytes = raw.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return k96.a(messageDigest.digest(bytes));
        }

        @NotNull
        public final String e(@NotNull s98 mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (Intrinsics.areEqual(mode, s98.c.c)) {
                return "fused_depth.mp4";
            }
            if (Intrinsics.areEqual(mode, s98.d.c)) {
                return "fused_outline.mp4";
            }
            if (Intrinsics.areEqual(mode, s98.b.c)) {
                return "fused_depth_outline.mp4";
            }
            if (Intrinsics.areEqual(mode, s98.e.c)) {
                return "fused_video.mp4";
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final TemplateVideoMattingCache f(@NotNull Context context) {
            TemplateVideoMattingCache templateVideoMattingCache;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            TemplateVideoMattingCache templateVideoMattingCache2 = TemplateVideoMattingCache.d;
            if (templateVideoMattingCache2 != null) {
                return templateVideoMattingCache2;
            }
            synchronized (this) {
                templateVideoMattingCache = TemplateVideoMattingCache.d;
                if (templateVideoMattingCache == null) {
                    Intrinsics.checkNotNull(applicationContext);
                    templateVideoMattingCache = new TemplateVideoMattingCache(applicationContext, null);
                    TemplateVideoMattingCache.d = templateVideoMattingCache;
                }
            }
            return templateVideoMattingCache;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateVideoMattingCache.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache\n*L\n1#1,328:1\n359#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(TemplateVideoMattingCache.this.p((File) t)), Long.valueOf(TemplateVideoMattingCache.this.p((File) t2)));
        }
    }

    public /* synthetic */ TemplateVideoMattingCache(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public final String d(Uri uri) throws IOException {
        long jO = o(uri, "_size");
        Triple<Long, Integer, Integer> tripleQ = q(uri);
        long jLongValue = tripleQ.component1().longValue();
        int iIntValue = tripleQ.component2().intValue();
        int iIntValue2 = tripleQ.component3().intValue();
        if (jO <= 0 && jLongValue <= 0 && iIntValue <= 0 && iIntValue2 <= 0) {
            return null;
        }
        return INSTANCE.d("v1|size=" + jO + "|dur=" + jLongValue + "|w=" + iIntValue + "|h=" + iIntValue2, MessageDigestAlgorithms.SHA_256);
    }

    @Nullable
    public final Object e(@NotNull Uri uri, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateVideoMattingCache$computeVideoKey$2(this, uri, null), continuation);
    }

    @Nullable
    public final String f(@NotNull Uri uri) throws IOException {
        String strG;
        Intrinsics.checkNotNullParameter(uri, "uri");
        File fileR = r(uri);
        if (fileR != null && (strG = g(fileR)) != null) {
            return strG;
        }
        String strK = k(uri);
        if (strK != null && !StringsKt.isBlank(strK)) {
            hnp.a("TemplateVideoMattingCache", "computeVideoKey content sha256=" + strK);
            return strK;
        }
        String strD = d(uri);
        if (strD != null) {
            hnp.g("TemplateVideoMattingCache", "computeVideoKey fallback fingerprint=" + strD);
        }
        return strD;
    }

    @Nullable
    public final String g(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.isFile()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strC = INSTANCE.c(fileInputStream, MessageDigestAlgorithms.SHA_256);
                CloseableKt.closeFinally(fileInputStream, null);
                return strC;
            } finally {
            }
        } catch (Exception e) {
            hnp.g("TemplateVideoMattingCache", "computeVideoKeyFromFile failed path=" + file.getAbsolutePath() + " " + e.getMessage());
            return null;
        }
    }

    public final synchronized void h() {
        List<File> listN = n();
        if (listN.size() <= 10) {
            return;
        }
        for (File file : CollectionsKt.take(CollectionsKt.sortedWith(listN, new b()), listN.size() - 10)) {
            FilesKt.deleteRecursively(file);
            hnp.d("TemplateVideoMattingCache", "evict cache dir=" + file.getName());
        }
    }

    @NotNull
    public final File i(@NotNull String videoKey, @NotNull s98 mode) {
        Intrinsics.checkNotNullParameter(videoKey, "videoKey");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new File(new File(j(), videoKey), INSTANCE.e(mode));
    }

    public final File j() {
        File file = new File(this.appContext.getExternalFilesDir(null), "watchface_template_matting");
        file.mkdirs();
        return file;
    }

    public final String k(Uri uri) throws FileNotFoundException {
        try {
            InputStream inputStreamOpenInputStream = this.appContext.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                String strC = INSTANCE.c(inputStreamOpenInputStream, MessageDigestAlgorithms.SHA_256);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                return strC;
            } finally {
            }
        } catch (Exception e) {
            hnp.g("TemplateVideoMattingCache", "hashUriContent failed uri=" + uri + " " + e.getMessage());
            return null;
        }
    }

    public final void l(@NotNull String videoKey, @NotNull s98 mode, @NotNull File sourceFile) {
        Intrinsics.checkNotNullParameter(videoKey, "videoKey");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        if (StringsKt.isBlank(videoKey)) {
            return;
        }
        File fileI = i(videoKey, mode);
        File parentFile = fileI.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (!Intrinsics.areEqual(sourceFile.getAbsolutePath(), fileI.getAbsolutePath())) {
            FilesKt.copyTo$default(sourceFile, fileI, true, 0, 4, null);
        }
        if (Intrinsics.areEqual(mode, s98.c.c)) {
            File file = new File(fileI.getParentFile(), "fused_video.mp4");
            if (!Intrinsics.areEqual(sourceFile.getAbsolutePath(), file.getAbsolutePath())) {
                FilesKt.copyTo$default(sourceFile, file, true, 0, 4, null);
            }
        }
        t(videoKey);
        h();
    }

    public final boolean m(File file) {
        return file.exists() && file.length() >= 512;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<File> n() {
        File[] fileArrListFiles = j().listFiles();
        if (fileArrListFiles == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                if (!m(new File(file, "mask_video.mp4"))) {
                    s98.Companion companion = s98.INSTANCE;
                    s98.c cVar = s98.c.c;
                    Companion companion2 = INSTANCE;
                    if (m(new File(file, companion2.e(cVar))) || m(new File(file, companion2.e(s98.d.c))) || m(new File(file, companion2.e(s98.b.c))) || m(new File(file, "fused_video.mp4")) || m(new File(file, "stroke_mask_video.mp4"))) {
                        arrayList.add(file);
                    }
                }
            }
        }
        return arrayList;
    }

    public final long o(Uri uri, String column) {
        try {
            Cursor cursorQuery = this.appContext.getContentResolver().query(uri, new String[]{column}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    if (!cursor2.moveToFirst()) {
                        CloseableKt.closeFinally(cursor, null);
                        return 0L;
                    }
                    int columnIndex = cursor2.getColumnIndex(column);
                    long j = columnIndex < 0 ? 0L : cursor2.getLong(columnIndex);
                    CloseableKt.closeFinally(cursor, null);
                    return j;
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public final long p(File dir) {
        File file = new File(dir, "meta.json");
        Long lValueOf = null;
        if (file.exists()) {
            try {
                return new JSONObject(FilesKt.readText$default(file, null, 1, null)).optLong("lastAccessAt", dir.lastModified());
            } catch (Exception unused) {
                return dir.lastModified();
            }
        }
        File file2 = new File(dir, "mask_video.mp4");
        s98.Companion companion = s98.INSTANCE;
        s98.c cVar = s98.c.c;
        Companion companion2 = INSTANCE;
        List listPlus = CollectionsKt.plus((Collection<? extends File>) CollectionsKt.listOf(new File(dir, companion2.e(cVar)), new File(dir, companion2.e(s98.d.c)), new File(dir, companion2.e(s98.b.c))), new File(dir, "fused_video.mp4"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (((File) obj).exists()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((File) it.next()).lastModified());
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((File) it.next()).lastModified());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        }
        return lValueOf != null ? lValueOf.longValue() : file2.exists() ? file2.lastModified() : dir.lastModified();
    }

    public final Triple<Long, Integer, Integer> q(Uri uri) throws IOException {
        Triple<Long, Integer, Integer> triple;
        Integer intOrNull;
        Integer intOrNull2;
        Long longOrNull;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(this.appContext, uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                long jLongValue = (strExtractMetadata == null || (longOrNull = StringsKt.toLongOrNull(strExtractMetadata)) == null) ? 0L : longOrNull.longValue();
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                int iIntValue = (strExtractMetadata2 == null || (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata2)) == null) ? 0 : intOrNull2.intValue();
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                triple = new Triple<>(Long.valueOf(jLongValue), Integer.valueOf(iIntValue), Integer.valueOf((strExtractMetadata3 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull.intValue()));
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
                throw th;
            }
        } catch (Exception e) {
            hnp.g("TemplateVideoMattingCache", "readVideoMetadata failed uri=" + uri + " " + e.getMessage());
            triple = new Triple<>(0L, 0, 0);
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Exception unused2) {
        }
        return triple;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File r(Uri uri) {
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path != null) {
                if (StringsKt.isBlank(path)) {
                    path = null;
                }
                if (path != null) {
                    File file = new File(path);
                    if (file.isFile()) {
                        return file;
                    }
                }
            }
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme == null || StringsKt.isBlank(scheme)) {
            String path2 = uri.getPath();
            if (path2 == null) {
                path2 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(path2, "toString(...)");
                if (StringsKt.startsWith$default(path2, "/", false, 2, (Object) null)) {
                    File file2 = new File(path2);
                    if (file2.isFile()) {
                        return file2;
                    }
                }
            } else {
                if (StringsKt.isBlank(path2)) {
                    path2 = null;
                }
                if (path2 == null) {
                }
                if (StringsKt.startsWith$default(path2, "/", false, 2, (Object) null)) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x013a A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0002, B:6:0x000f, B:8:0x0014, B:10:0x001c, B:59:0x014f, B:13:0x0024, B:15:0x0038, B:16:0x0055, B:18:0x006e, B:20:0x007f, B:23:0x0091, B:30:0x00a6, B:31:0x00c8, B:34:0x00d7, B:36:0x00dd, B:38:0x00e6, B:40:0x00ee, B:42:0x00f7, B:43:0x00fa, B:44:0x00fc, B:55:0x0135, B:58:0x0143, B:47:0x0108, B:48:0x0116, B:50:0x011c, B:56:0x013a, B:57:0x013f, B:60:0x0152), top: B:65:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void s() {
        long jLastModified;
        Long l;
        try {
            File fileJ = j();
            fileJ.mkdirs();
            File[] fileArrListFiles = fileJ.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        File file2 = new File(file, "mask_video.mp4");
                        File file3 = new File(file, "portrait_sbs.mp4");
                        if (file3.exists()) {
                            file3.delete();
                            hnp.d("TemplateVideoMattingCache", "coldStart remove legacy SBS key=" + file.getName());
                        }
                        boolean zM = m(file2);
                        s98.Companion companion = s98.INSTANCE;
                        s98.c cVar = s98.c.c;
                        Companion companion2 = INSTANCE;
                        boolean z = m(new File(file, companion2.e(cVar))) || m(new File(file, companion2.e(s98.d.c))) || m(new File(file, companion2.e(s98.b.c))) || m(new File(file, "fused_video.mp4"));
                        if (!zM && !z) {
                            Intrinsics.checkNotNull(file);
                            FilesKt.deleteRecursively(file);
                            hnp.d("TemplateVideoMattingCache", "coldStart remove invalid cache dir=" + file.getName());
                        } else if (!new File(file, "meta.json").exists()) {
                            if (z) {
                                File[] fileArrListFiles2 = file.listFiles();
                                if (fileArrListFiles2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (File file4 : fileArrListFiles2) {
                                        if (file4.isFile()) {
                                            Intrinsics.checkNotNull(file4);
                                            if (m(file4)) {
                                                arrayList.add(file4);
                                            }
                                        }
                                    }
                                    Iterator it = arrayList.iterator();
                                    if (it.hasNext()) {
                                        Long lValueOf = Long.valueOf(((File) it.next()).lastModified());
                                        while (it.hasNext()) {
                                            Long lValueOf2 = Long.valueOf(((File) it.next()).lastModified());
                                            if (lValueOf.compareTo(lValueOf2) < 0) {
                                                lValueOf = lValueOf2;
                                            }
                                        }
                                        l = lValueOf;
                                    } else {
                                        l = null;
                                    }
                                    jLastModified = l != null ? l.longValue() : file.lastModified();
                                }
                            } else {
                                jLastModified = file2.lastModified();
                            }
                            String name = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            u(name, jLastModified);
                        }
                    } else {
                        file.delete();
                    }
                }
            }
            h();
            hnp.d("TemplateVideoMattingCache", "coldStart cache entries=" + n().size());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void t(@NotNull String videoKey) {
        Intrinsics.checkNotNullParameter(videoKey, "videoKey");
        if (StringsKt.isBlank(videoKey)) {
            return;
        }
        u(videoKey, System.currentTimeMillis());
    }

    public final void u(String videoKey, long lastAccessAt) {
        File file = new File(new File(j(), videoKey), "meta.json");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String string = new JSONObject().put("lastAccessAt", lastAccessAt).put("videoKey", videoKey).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
    }

    public TemplateVideoMattingCache(Context context) {
        this.appContext = context;
        s();
    }
}
