package com.heytap.health.video.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.opengl.Matrix;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001=\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002/,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00172\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b!\u0010 J\u001d\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J5\u0010,\u001a\u00020&2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-JE\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020&2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J!\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u0004\u0018\u0001072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u00109R\u0014\u0010<\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010>R@\u0010D\u001a.\u0012\u0004\u0012\u000201\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001070A0@j\u0016\u0012\u0004\u0012\u000201\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001070A`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010C¨\u0006E"}, d2 = {"Lcom/heytap/health/video/render/VideoOrientation;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", TtmlNode.TAG_P, "(Landroid/content/Context;Landroid/net/Uri;)V", "", "degrees", "f", "(I)I", "Landroid/media/MediaFormat;", "format", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/media/MediaFormat;)I", "videoWidth", "videoHeight", "unappliedRotationDegrees", "containerRotationDegrees", "Lkotlin/Pair;", CmcdData.STREAM_TYPE_LIVE, "(IIII)Lkotlin/Pair;", "", "g", "", CmcdData.OBJECT_TYPE_MANIFEST, "(I)Z", "o", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "k", "j", "(Landroid/content/Context;Landroid/net/Uri;)I", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "out", "c", "(Landroid/graphics/SurfaceTexture;[F)V", "viewWidthPx", "viewHeightPx", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFIII)[F", "surfaceTransform", "b", "([FFFIII[F)V", "Lcom/heytap/health/video/render/VideoOrientation$a;", "e", "(Landroid/net/Uri;)Lcom/heytap/health/video/render/VideoOrientation$a;", "Ljava/io/File;", "d", "(Landroid/net/Uri;)Ljava/io/File;", "Lcom/heytap/health/video/render/VideoOrientation$b;", "n", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/heytap/health/video/render/VideoOrientation$b;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/Object;", "metadataLock", "com/heytap/health/video/render/VideoOrientation$metadataCache$1", "Lcom/heytap/health/video/render/VideoOrientation$metadataCache$1;", "metadataCache", "Ljava/util/HashMap;", "Ljava/util/concurrent/CompletableFuture;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "metadataInflight", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoOrientation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoOrientation.kt\ncom/heytap/health/video/render/VideoOrientation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,260:1\n1#2:261\n*E\n"})
/* loaded from: classes10.dex */
public final class VideoOrientation {

    @NotNull
    public static final VideoOrientation a = new VideoOrientation();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object metadataLock = new Object();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final VideoOrientation$metadataCache$1 metadataCache = new VideoOrientation$metadataCache$1();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<MetadataCacheKey, CompletableFuture<StoredVideoMeta>> metadataInflight = new HashMap<>();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/video/render/VideoOrientation$a;", "", "Landroid/net/Uri;", "uri", "", Name.LENGTH, "lastModified", "<init>", "(Landroid/net/Uri;JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "b", "J", "getLength", "()J", "c", "getLastModified", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.render.VideoOrientation$a, reason: from toString */
    public static final /* data */ class MetadataCacheKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long length;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long lastModified;

        public MetadataCacheKey(@NotNull Uri uri, long j, long j2) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.length = j;
            this.lastModified = j2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetadataCacheKey)) {
                return false;
            }
            MetadataCacheKey metadataCacheKey = (MetadataCacheKey) other;
            return Intrinsics.areEqual(this.uri, metadataCacheKey.uri) && this.length == metadataCacheKey.length && this.lastModified == metadataCacheKey.lastModified;
        }

        public int hashCode() {
            return (((this.uri.hashCode() * 31) + Long.hashCode(this.length)) * 31) + Long.hashCode(this.lastModified);
        }

        @NotNull
        public String toString() {
            return "MetadataCacheKey(uri=" + this.uri + ", length=" + this.length + ", lastModified=" + this.lastModified + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/video/render/VideoOrientation$b;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.render.VideoOrientation$b, reason: from toString */
    public static final /* data */ class StoredVideoMeta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int rotationDegrees;

        public StoredVideoMeta(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            this.rotationDegrees = i3;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: b, reason: from getter */
        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        /* renamed from: c, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoredVideoMeta)) {
                return false;
            }
            StoredVideoMeta storedVideoMeta = (StoredVideoMeta) other;
            return this.width == storedVideoMeta.width && this.height == storedVideoMeta.height && this.rotationDegrees == storedVideoMeta.rotationDegrees;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.rotationDegrees);
        }

        @NotNull
        public String toString() {
            return "StoredVideoMeta(width=" + this.width + ", height=" + this.height + ", rotationDegrees=" + this.rotationDegrees + ")";
        }
    }

    @NotNull
    public final float[] a(float viewWidthPx, float viewHeightPx, int videoWidth, int videoHeight, int unappliedRotationDegrees) {
        float f;
        float f2;
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        if (viewWidthPx > 0.0f && viewHeightPx > 0.0f && videoWidth > 0 && videoHeight > 0) {
            float f3 = viewWidthPx / viewHeightPx;
            float f4 = videoWidth / videoHeight;
            if (f3 > f4) {
                f2 = f4 / f3;
                f = 1.0f;
            } else {
                f = f3 / f4;
                f2 = 1.0f;
            }
            Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
            Matrix.scaleM(fArr, 0, f, f2, 1.0f);
            if (unappliedRotationDegrees != 0) {
                Matrix.rotateM(fArr, 0, unappliedRotationDegrees, 0.0f, 0.0f, 1.0f);
            }
            Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        }
        return fArr;
    }

    public final void b(@NotNull float[] surfaceTransform, float viewWidthPx, float viewHeightPx, int videoWidth, int videoHeight, int unappliedRotationDegrees, @NotNull float[] out) {
        Intrinsics.checkNotNullParameter(surfaceTransform, "surfaceTransform");
        Intrinsics.checkNotNullParameter(out, "out");
        Matrix.multiplyMM(out, 0, surfaceTransform, 0, a(viewWidthPx, viewHeightPx, videoWidth, videoHeight, unappliedRotationDegrees), 0);
    }

    public final void c(@NotNull SurfaceTexture surfaceTexture, @NotNull float[] out) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Intrinsics.checkNotNullParameter(out, "out");
        surfaceTexture.getTransformMatrix(out);
    }

    public final File d(Uri uri) {
        String path;
        if (StringsKt.equals("file", uri.getScheme(), true) && (path = uri.getPath()) != null) {
            if (path.length() <= 0) {
                path = null;
            }
            if (path != null) {
                File file = new File(path);
                if (file.isFile()) {
                    return file;
                }
                return null;
            }
        }
        return null;
    }

    public final MetadataCacheKey e(Uri uri) {
        File fileD = d(uri);
        return fileD == null ? new MetadataCacheKey(uri, -1L, -1L) : new MetadataCacheKey(uri, fileD.length(), fileD.lastModified());
    }

    public final int f(int degrees) {
        return ((degrees % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
    }

    @NotNull
    public final Pair<Float, Float> g(int videoWidth, int videoHeight, int unappliedRotationDegrees, int containerRotationDegrees) {
        Float fValueOf = Float.valueOf(0.0f);
        if (videoWidth <= 1 || videoHeight <= 1) {
            return TuplesKt.to(fValueOf, fValueOf);
        }
        Pair<Integer, Integer> pairL = l(videoWidth, videoHeight, unappliedRotationDegrees, containerRotationDegrees);
        int iIntValue = pairL.component1().intValue();
        int iIntValue2 = pairL.component2().intValue();
        return (iIntValue <= 0 || iIntValue2 <= 0) ? TuplesKt.to(fValueOf, fValueOf) : TuplesKt.to(Float.valueOf(1.0f / iIntValue), Float.valueOf(1.0f / iIntValue2));
    }

    public final StoredVideoMeta h(Context context, Uri uri) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                if (strExtractMetadata == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata)) == null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        mediaMetadataRetriever.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        return null;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                        return null;
                    }
                }
                int iIntValue = intOrNull.intValue();
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata2 == null || (intOrNull2 = StringsKt.toIntOrNull(strExtractMetadata2)) == null) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        mediaMetadataRetriever.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        return null;
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th2));
                        return null;
                    }
                }
                int iIntValue2 = intOrNull2.intValue();
                if (iIntValue > 0 && iIntValue2 > 0) {
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                    StoredVideoMeta storedVideoMeta = new StoredVideoMeta(iIntValue, iIntValue2, f((strExtractMetadata3 == null || (intOrNull3 = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull3.intValue()));
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        mediaMetadataRetriever.release();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th3));
                    }
                    return storedVideoMeta;
                }
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    mediaMetadataRetriever.release();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                    return null;
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th4));
                    return null;
                }
            } catch (Throwable th5) {
                Result.Companion companion9 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th5));
                return null;
            }
        } catch (Exception unused) {
            Result.Companion companion10 = Result.INSTANCE;
            mediaMetadataRetriever.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th6) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                mediaMetadataRetriever.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th7) {
                Result.Companion companion12 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th7));
            }
            throw th6;
        }
    }

    public final int i(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format.containsKey("rotation-degrees")) {
            return f(format.getInteger("rotation-degrees"));
        }
        return 0;
    }

    public final int j(@NotNull Context context, @NotNull Uri uri) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        StoredVideoMeta storedVideoMetaN = n(context, uri);
        if (storedVideoMetaN != null) {
            return storedVideoMetaN.getRotationDegrees();
        }
        return 0;
    }

    @Nullable
    public final Pair<Integer, Integer> k(@NotNull Context context, @NotNull Uri uri) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        StoredVideoMeta storedVideoMetaN = n(context, uri);
        if (storedVideoMetaN == null) {
            return null;
        }
        int rotationDegrees = storedVideoMetaN.getRotationDegrees();
        return l(storedVideoMetaN.getWidth(), storedVideoMetaN.getHeight(), rotationDegrees, rotationDegrees);
    }

    @NotNull
    public final Pair<Integer, Integer> l(int videoWidth, int videoHeight, int unappliedRotationDegrees, int containerRotationDegrees) {
        if (videoWidth <= 0 || videoHeight <= 0) {
            return TuplesKt.to(1, 1);
        }
        int iF = f(unappliedRotationDegrees);
        Pair pair = (iF == 90 || iF == 270) ? TuplesKt.to(Integer.valueOf(videoHeight), Integer.valueOf(videoWidth)) : TuplesKt.to(Integer.valueOf(videoWidth), Integer.valueOf(videoHeight));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        int iF2 = f(containerRotationDegrees);
        return (iF2 == 90 || iF2 == 270) ? TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(RangesKt.coerceAtLeast(iIntValue2 / 2, 1))) : TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(iIntValue / 2, 1)), Integer.valueOf(iIntValue2));
    }

    public final boolean m(int containerRotationDegrees) {
        int iF = f(containerRotationDegrees);
        return iF == 90 || iF == 270;
    }

    public final StoredVideoMeta n(Context context, Uri uri) throws Throwable {
        Pair pair;
        StoredVideoMeta storedVideoMetaH;
        MetadataCacheKey metadataCacheKeyE = e(uri);
        Object obj = metadataLock;
        synchronized (obj) {
            try {
                VideoOrientation$metadataCache$1 videoOrientation$metadataCache$1 = metadataCache;
                StoredVideoMeta storedVideoMeta = (StoredVideoMeta) videoOrientation$metadataCache$1.get((Object) metadataCacheKeyE);
                if (storedVideoMeta != null) {
                    return storedVideoMeta;
                }
                HashMap<MetadataCacheKey, CompletableFuture<StoredVideoMeta>> map = metadataInflight;
                CompletableFuture<StoredVideoMeta> completableFuture = map.get(metadataCacheKeyE);
                if (completableFuture != null) {
                    pair = TuplesKt.to(completableFuture, Boolean.FALSE);
                } else {
                    CompletableFuture<StoredVideoMeta> completableFuture2 = new CompletableFuture<>();
                    map.put(metadataCacheKeyE, completableFuture2);
                    pair = TuplesKt.to(completableFuture2, Boolean.TRUE);
                }
                CompletableFuture completableFuture3 = (CompletableFuture) pair.component1();
                if (!((Boolean) pair.component2()).booleanValue()) {
                    return (StoredVideoMeta) completableFuture3.get();
                }
                try {
                    storedVideoMetaH = h(context, uri);
                    if (storedVideoMetaH != null) {
                        try {
                            if (Intrinsics.areEqual(e(uri), metadataCacheKeyE)) {
                                synchronized (obj) {
                                    videoOrientation$metadataCache$1.put(metadataCacheKeyE, storedVideoMetaH);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            synchronized (metadataLock) {
                                metadataInflight.remove(metadataCacheKeyE);
                            }
                            completableFuture3.complete(storedVideoMetaH);
                            throw th;
                        }
                    }
                    synchronized (obj) {
                        map.remove(metadataCacheKeyE);
                    }
                    completableFuture3.complete(storedVideoMetaH);
                    return storedVideoMetaH;
                } catch (Throwable th2) {
                    th = th2;
                    storedVideoMetaH = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Nullable
    public final Pair<Integer, Integer> o(@NotNull Context context, @NotNull Uri uri) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        StoredVideoMeta storedVideoMetaN = n(context, uri);
        if (storedVideoMetaN == null) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(storedVideoMetaN.getWidth()), Integer.valueOf(storedVideoMetaN.getHeight()));
    }

    public final void p(@NotNull Context context, @NotNull Uri uri) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        n(context, uri);
    }
}
