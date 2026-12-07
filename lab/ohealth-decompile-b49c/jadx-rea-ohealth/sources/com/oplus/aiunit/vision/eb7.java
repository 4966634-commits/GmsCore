package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.MainContentExportTrack;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.sa7;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003:\u0001\u0006B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/eb7;", "Lcom/oplus/aiunit/vision/ib7;", "R", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/eb7$a;", "Lcom/oplus/aiunit/vision/fb7;", "Lcom/oplus/aiunit/vision/gb7;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class eb7<R extends ib7> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0003\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/eb7$a;", "Lcom/oplus/aiunit/vision/ib7;", "R", "Lcom/oplus/aiunit/vision/eb7;", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "b", "Lcom/oplus/aiunit/vision/eb7$a$a;", "Lcom/oplus/aiunit/vision/eb7$a$b;", "Lcom/oplus/aiunit/vision/eb7$a$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a<R extends ib7> extends eb7<R> {

        @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00020\u0003:\u000230B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010/\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010&R\u0014\u00101\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010&R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010&R\u0014\u00109\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010&R\u0014\u0010;\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010&R\u0014\u0010?\u001a\u00020<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010&R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0014\u0010I\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010&R\u0014\u0010K\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010&\u0082\u0001\u0002LM¨\u0006N"}, d2 = {"Lcom/oplus/aiunit/vision/eb7$a$b;", "Lcom/oplus/aiunit/vision/ib7;", "R", "Lcom/oplus/aiunit/vision/eb7$a;", "<init>", "()V", "Landroid/net/Uri;", "u", "()Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/hpe;", "k", "()Lcom/oplus/aiunit/vision/hpe;", "presentationShape", "", CmcdData.OBJECT_TYPE_MANIFEST, "()I", "referenceLayoutWidthPx", CmcdData.STREAM_TYPE_LIVE, "referenceLayoutHeightPx", "Lcom/oplus/aiunit/vision/sre;", "j", "()Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "Lcom/oplus/aiunit/vision/sn5;", "e", "()Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "c", "()Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "", "r", "()Z", "staticBgPortraitVideoHybrid", "Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "()Landroid/graphics/Bitmap;", "slotForegroundMask", "o", "slotBackgroundMask", "q", "slotMaskExportEnabled", "b", "cutoutEnabled", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "cutoutColor", "t", "userMaskEffectEnabled", "d", "depthEffectEnabled", CmcdData.STREAMING_FORMAT_HLS, "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "w", "isFusedStage", "", "g", "()F", "maskThreshold", "f", "maskSoftness", "v", "wasMainPlaying", "n", "requiresVideoTimelineForExport", "Lcom/oplus/aiunit/vision/eb7$a$b$a;", "Lcom/oplus/aiunit/vision/eb7$a$b$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class b<R extends ib7> extends a<R> {

            @Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\bR\u001a\u0010&\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010\bR\u001a\u0010,\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001c\u00108\u001a\u0004\u0018\u0001038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001c\u0010=\u001a\u0004\u0018\u0001098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b$\u0010<R\u001c\u0010A\u001a\u0004\u0018\u00010>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010?\u001a\u0004\b\u001b\u0010@R\u001a\u0010E\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010J\u001a\u0004\u0018\u00010F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010L\u001a\u0004\u0018\u00010F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010G\u001a\u0004\bK\u0010IR\u001a\u0010O\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010B\u001a\u0004\bN\u0010DR\u001a\u0010P\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010B\u001a\u0004\b\u0015\u0010DR\u001a\u0010R\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010Q\u001a\u0004\b\u000f\u0010\u0005R\u001a\u0010T\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010B\u001a\u0004\bS\u0010DR\u001a\u0010U\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010B\u001a\u0004\b \u0010DR\u001a\u0010V\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010B\u001a\u0004\b4\u0010DR\u001a\u0010Z\u001a\u00020W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010X\u001a\u0004\b:\u0010YR\u001a\u0010\\\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\b[\u0010DR\u001a\u0010a\u001a\u00020]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b.\u0010`R\u001a\u0010b\u001a\u00020]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010_\u001a\u0004\b(\u0010`R\u001a\u0010d\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010B\u001a\u0004\b^\u0010DR\u001a\u0010e\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010B\u001a\u0004\bM\u0010DR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020g0f8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bh\u0010jR\u0017\u0010m\u001a\u00020l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bc\u0010o¨\u0006p"}, d2 = {"Lcom/oplus/aiunit/vision/eb7$a$b$b;", "Lcom/oplus/aiunit/vision/eb7$a$b;", "Lcom/oplus/aiunit/vision/ib7$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "u", "()Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/i9n;", "b", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/hpe;", "c", "Lcom/oplus/aiunit/vision/hpe;", "k", "()Lcom/oplus/aiunit/vision/hpe;", "presentationShape", "d", "I", CmcdData.OBJECT_TYPE_MANIFEST, "referenceLayoutWidthPx", "e", CmcdData.STREAM_TYPE_LIVE, "referenceLayoutHeightPx", "Lcom/oplus/aiunit/vision/qb7;", "f", "Lcom/oplus/aiunit/vision/qb7;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "g", "Lcom/oplus/aiunit/vision/hb7;", "y", "()Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/sre;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/sre;", "j", "()Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "Lcom/oplus/aiunit/vision/sn5;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/sn5;", "()Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "Lcom/oplus/aiunit/vision/qj5;", "()Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "Z", "r", "()Z", "staticBgPortraitVideoHybrid", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "()Landroid/graphics/Bitmap;", "slotForegroundMask", "o", "slotBackgroundMask", "n", "q", "slotMaskExportEnabled", "cutoutEnabled", "Ljava/lang/String;", "cutoutColor", "t", "userMaskEffectEnabled", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "w", "isFusedStage", "", "v", UserInfo.SEX_FEMALE, "()F", "maskThreshold", "maskSoftness", "x", "wasMainPlaying", "requiresVideoTimelineForExport", "", "Lcom/oplus/aiunit/vision/wyh;", "z", "Ljava/util/List;", "()Ljava/util/List;", "segments", "Lcom/oplus/aiunit/vision/sa7$a$b;", "output", "Lcom/oplus/aiunit/vision/sa7$a$b;", "()Lcom/oplus/aiunit/vision/sa7$a$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.eb7$a$b$b, reason: collision with other inner class name and from toString */
            public static final /* data */ class Video extends b<ib7.DepthVideo> {

                /* renamed from: a, reason: from kotlin metadata and from toString */
                @Nullable
                public final Uri videoUri;

                /* renamed from: b, reason: from kotlin metadata and from toString */
                @NotNull
                public final TextureWindowState textureWindowState;

                /* renamed from: c, reason: from kotlin metadata and from toString */
                @NotNull
                public final PlayerPresentationShapeSpec presentationShape;

                /* renamed from: d, reason: from kotlin metadata and from toString */
                public final int referenceLayoutWidthPx;

                /* renamed from: e, reason: from kotlin metadata and from toString */
                public final int referenceLayoutHeightPx;

                /* renamed from: f, reason: from kotlin metadata and from toString */
                @NotNull
                public final ExportTimeRange timeRange;

                /* renamed from: g, reason: from kotlin metadata and from toString */
                @NotNull
                public final ExportResolution resolution;

                /* renamed from: h, reason: from kotlin metadata and from toString */
                @Nullable
                public final sre portraitTopOverlayCompositor;

                /* renamed from: i, reason: from kotlin metadata and from toString */
                @Nullable
                public final DepthStaticLayerExportSource depthStaticLayerExportSource;

                /* renamed from: j, reason: from kotlin metadata and from toString */
                @Nullable
                public final DepthBackgroundExportSource depthBackgroundExportSource;

                /* renamed from: k, reason: from kotlin metadata and from toString */
                public final boolean staticBgPortraitVideoHybrid;

                /* renamed from: l, reason: from kotlin metadata and from toString */
                @Nullable
                public final Bitmap slotForegroundMask;

                /* renamed from: m, reason: from kotlin metadata and from toString */
                @Nullable
                public final Bitmap slotBackgroundMask;

                /* renamed from: n, reason: from kotlin metadata and from toString */
                public final boolean slotMaskExportEnabled;

                /* renamed from: o, reason: from kotlin metadata and from toString */
                public final boolean cutoutEnabled;

                /* renamed from: p, reason: from kotlin metadata and from toString */
                @NotNull
                public final String cutoutColor;

                /* renamed from: q, reason: from kotlin metadata and from toString */
                public final boolean userMaskEffectEnabled;

                /* renamed from: r, reason: from kotlin metadata and from toString */
                public final boolean depthEffectEnabled;

                /* renamed from: s, reason: from kotlin metadata and from toString */
                public final boolean outlineEffectEnabled;

                /* renamed from: t, reason: from kotlin metadata and from toString */
                @NotNull
                public final OutlineMaskParams outlineParams;

                /* renamed from: u, reason: from kotlin metadata and from toString */
                public final boolean isFusedStage;

                /* renamed from: v, reason: from kotlin metadata and from toString */
                public final float maskThreshold;

                /* renamed from: w, reason: from kotlin metadata and from toString */
                public final float maskSoftness;

                /* renamed from: x, reason: from kotlin metadata and from toString */
                public final boolean wasMainPlaying;

                /* renamed from: y, reason: from kotlin metadata and from toString */
                public final boolean requiresVideoTimelineForExport;

                /* renamed from: z, reason: from kotlin metadata and from toString */
                @NotNull
                public final List<SegmentRequest> segments;

                @NotNull
                /* renamed from: A, reason: from getter */
                public ExportTimeRange getTimeRange() {
                    return this.timeRange;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: a, reason: from getter */
                public String getCutoutColor() {
                    return this.cutoutColor;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: b, reason: from getter */
                public boolean getCutoutEnabled() {
                    return this.cutoutEnabled;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: c, reason: from getter */
                public DepthBackgroundExportSource getDepthBackgroundExportSource() {
                    return this.depthBackgroundExportSource;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: d, reason: from getter */
                public boolean getDepthEffectEnabled() {
                    return this.depthEffectEnabled;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: e, reason: from getter */
                public DepthStaticLayerExportSource getDepthStaticLayerExportSource() {
                    return this.depthStaticLayerExportSource;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Video)) {
                        return false;
                    }
                    Video video = (Video) other;
                    return Intrinsics.areEqual(this.videoUri, video.videoUri) && Intrinsics.areEqual(this.textureWindowState, video.textureWindowState) && Intrinsics.areEqual(this.presentationShape, video.presentationShape) && this.referenceLayoutWidthPx == video.referenceLayoutWidthPx && this.referenceLayoutHeightPx == video.referenceLayoutHeightPx && Intrinsics.areEqual(this.timeRange, video.timeRange) && Intrinsics.areEqual(this.resolution, video.resolution) && Intrinsics.areEqual(this.portraitTopOverlayCompositor, video.portraitTopOverlayCompositor) && Intrinsics.areEqual(this.depthStaticLayerExportSource, video.depthStaticLayerExportSource) && Intrinsics.areEqual(this.depthBackgroundExportSource, video.depthBackgroundExportSource) && this.staticBgPortraitVideoHybrid == video.staticBgPortraitVideoHybrid && Intrinsics.areEqual(this.slotForegroundMask, video.slotForegroundMask) && Intrinsics.areEqual(this.slotBackgroundMask, video.slotBackgroundMask) && this.slotMaskExportEnabled == video.slotMaskExportEnabled && this.cutoutEnabled == video.cutoutEnabled && Intrinsics.areEqual(this.cutoutColor, video.cutoutColor) && this.userMaskEffectEnabled == video.userMaskEffectEnabled && this.depthEffectEnabled == video.depthEffectEnabled && this.outlineEffectEnabled == video.outlineEffectEnabled && Intrinsics.areEqual(this.outlineParams, video.outlineParams) && this.isFusedStage == video.isFusedStage && Float.compare(this.maskThreshold, video.maskThreshold) == 0 && Float.compare(this.maskSoftness, video.maskSoftness) == 0 && this.wasMainPlaying == video.wasMainPlaying && this.requiresVideoTimelineForExport == video.requiresVideoTimelineForExport && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.segments, video.segments);
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: f, reason: from getter */
                public float getMaskSoftness() {
                    return this.maskSoftness;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: g, reason: from getter */
                public float getMaskThreshold() {
                    return this.maskThreshold;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: h, reason: from getter */
                public boolean getOutlineEffectEnabled() {
                    return this.outlineEffectEnabled;
                }

                public int hashCode() {
                    Uri uri = this.videoUri;
                    if (uri != null) {
                        uri.hashCode();
                    }
                    this.textureWindowState.hashCode();
                    this.presentationShape.hashCode();
                    Integer.hashCode(this.referenceLayoutWidthPx);
                    Integer.hashCode(this.referenceLayoutHeightPx);
                    this.timeRange.hashCode();
                    this.resolution.hashCode();
                    sre sreVar = this.portraitTopOverlayCompositor;
                    if (sreVar != null) {
                        sreVar.hashCode();
                    }
                    DepthStaticLayerExportSource depthStaticLayerExportSource = this.depthStaticLayerExportSource;
                    if (depthStaticLayerExportSource != null) {
                        depthStaticLayerExportSource.hashCode();
                    }
                    DepthBackgroundExportSource depthBackgroundExportSource = this.depthBackgroundExportSource;
                    if (depthBackgroundExportSource != null) {
                        depthBackgroundExportSource.hashCode();
                    }
                    Boolean.hashCode(this.staticBgPortraitVideoHybrid);
                    Bitmap bitmap = this.slotForegroundMask;
                    if (bitmap != null) {
                        bitmap.hashCode();
                    }
                    Bitmap bitmap2 = this.slotBackgroundMask;
                    if (bitmap2 != null) {
                        bitmap2.hashCode();
                    }
                    Boolean.hashCode(this.slotMaskExportEnabled);
                    Boolean.hashCode(this.cutoutEnabled);
                    this.cutoutColor.hashCode();
                    Boolean.hashCode(this.userMaskEffectEnabled);
                    Boolean.hashCode(this.depthEffectEnabled);
                    Boolean.hashCode(this.outlineEffectEnabled);
                    this.outlineParams.hashCode();
                    Boolean.hashCode(this.isFusedStage);
                    Float.hashCode(this.maskThreshold);
                    Float.hashCode(this.maskSoftness);
                    Boolean.hashCode(this.wasMainPlaying);
                    Boolean.hashCode(this.requiresVideoTimelineForExport);
                    throw null;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: i, reason: from getter */
                public OutlineMaskParams getOutlineParams() {
                    return this.outlineParams;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: j, reason: from getter */
                public sre getPortraitTopOverlayCompositor() {
                    return this.portraitTopOverlayCompositor;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: k, reason: from getter */
                public PlayerPresentationShapeSpec getPresentationShape() {
                    return this.presentationShape;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: l, reason: from getter */
                public int getReferenceLayoutHeightPx() {
                    return this.referenceLayoutHeightPx;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: m, reason: from getter */
                public int getReferenceLayoutWidthPx() {
                    return this.referenceLayoutWidthPx;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: n, reason: from getter */
                public boolean getRequiresVideoTimelineForExport() {
                    return this.requiresVideoTimelineForExport;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: o, reason: from getter */
                public Bitmap getSlotBackgroundMask() {
                    return this.slotBackgroundMask;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: p, reason: from getter */
                public Bitmap getSlotForegroundMask() {
                    return this.slotForegroundMask;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: q, reason: from getter */
                public boolean getSlotMaskExportEnabled() {
                    return this.slotMaskExportEnabled;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: r, reason: from getter */
                public boolean getStaticBgPortraitVideoHybrid() {
                    return this.staticBgPortraitVideoHybrid;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: s, reason: from getter */
                public TextureWindowState getTextureWindowState() {
                    return this.textureWindowState;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: t, reason: from getter */
                public boolean getUserMaskEffectEnabled() {
                    return this.userMaskEffectEnabled;
                }

                @NotNull
                public String toString() {
                    return "Video(videoUri=" + this.videoUri + ", textureWindowState=" + this.textureWindowState + ", presentationShape=" + this.presentationShape + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", portraitTopOverlayCompositor=" + this.portraitTopOverlayCompositor + ", depthStaticLayerExportSource=" + this.depthStaticLayerExportSource + ", depthBackgroundExportSource=" + this.depthBackgroundExportSource + ", staticBgPortraitVideoHybrid=" + this.staticBgPortraitVideoHybrid + ", slotForegroundMask=" + this.slotForegroundMask + ", slotBackgroundMask=" + this.slotBackgroundMask + ", slotMaskExportEnabled=" + this.slotMaskExportEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", cutoutColor=" + this.cutoutColor + ", userMaskEffectEnabled=" + this.userMaskEffectEnabled + ", depthEffectEnabled=" + this.depthEffectEnabled + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ", outlineParams=" + this.outlineParams + ", isFusedStage=" + this.isFusedStage + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", wasMainPlaying=" + this.wasMainPlaying + ", requiresVideoTimelineForExport=" + this.requiresVideoTimelineForExport + ", output=" + ((Object) null) + ", segments=" + this.segments + ")";
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: u, reason: from getter */
                public Uri getVideoUri() {
                    return this.videoUri;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: v, reason: from getter */
                public boolean getWasMainPlaying() {
                    return this.wasMainPlaying;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: w, reason: from getter */
                public boolean getIsFusedStage() {
                    return this.isFusedStage;
                }

                @NotNull
                public final sa7.a.b x() {
                    return null;
                }

                @NotNull
                /* renamed from: y, reason: from getter */
                public ExportResolution getResolution() {
                    return this.resolution;
                }

                @NotNull
                public final List<SegmentRequest> z() {
                    return this.segments;
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public abstract String getCutoutColor();

            /* renamed from: b */
            public abstract boolean getCutoutEnabled();

            @Nullable
            /* renamed from: c */
            public abstract DepthBackgroundExportSource getDepthBackgroundExportSource();

            /* renamed from: d */
            public abstract boolean getDepthEffectEnabled();

            @Nullable
            /* renamed from: e */
            public abstract DepthStaticLayerExportSource getDepthStaticLayerExportSource();

            /* renamed from: f */
            public abstract float getMaskSoftness();

            /* renamed from: g */
            public abstract float getMaskThreshold();

            /* renamed from: h */
            public abstract boolean getOutlineEffectEnabled();

            @NotNull
            /* renamed from: i */
            public abstract OutlineMaskParams getOutlineParams();

            @Nullable
            /* renamed from: j */
            public abstract sre getPortraitTopOverlayCompositor();

            @NotNull
            /* renamed from: k */
            public abstract PlayerPresentationShapeSpec getPresentationShape();

            /* renamed from: l */
            public abstract int getReferenceLayoutHeightPx();

            /* renamed from: m */
            public abstract int getReferenceLayoutWidthPx();

            /* renamed from: n */
            public abstract boolean getRequiresVideoTimelineForExport();

            @Nullable
            /* renamed from: o */
            public abstract Bitmap getSlotBackgroundMask();

            @Nullable
            /* renamed from: p */
            public abstract Bitmap getSlotForegroundMask();

            /* renamed from: q */
            public abstract boolean getSlotMaskExportEnabled();

            /* renamed from: r */
            public abstract boolean getStaticBgPortraitVideoHybrid();

            @NotNull
            /* renamed from: s */
            public abstract TextureWindowState getTextureWindowState();

            /* renamed from: t */
            public abstract boolean getUserMaskEffectEnabled();

            @Nullable
            /* renamed from: u */
            public abstract Uri getVideoUri();

            /* renamed from: v */
            public abstract boolean getWasMainPlaying();

            /* renamed from: w */
            public abstract boolean getIsFusedStage();

            public b() {
                super(null);
            }

            @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bB\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B½\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0016\u0012\b\b\u0002\u0010 \u001a\u00020\u0016\u0012\b\b\u0002\u0010!\u001a\u00020\u0016\u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010$\u001a\u00020\u0016\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010'\u001a\u00020%\u0012\b\b\u0002\u0010(\u001a\u00020\u0016\u0012\b\b\u0002\u0010)\u001a\u00020\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\b\b\u0002\u0010.\u001a\u00020\u0016\u0012\b\b\u0002\u0010/\u001a\u00020\u0016\u0012\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020100¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\u00020\u00162\b\u0010:\u001a\u0004\u0018\u000109HÖ\u0003¢\u0006\u0004\b;\u0010<R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u00108R\u001a\u0010\u000b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010J\u001a\u0004\bM\u00108R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bL\u0010\\R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010]\u001a\u0004\bE\u0010^R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010_\u001a\u0004\b`\u0010aR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010b\u001a\u0004\bc\u0010dR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010b\u001a\u0004\be\u0010dR\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010_\u001a\u0004\bg\u0010aR\u001a\u0010\u001c\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010_\u001a\u0004\bA\u0010aR\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010h\u001a\u0004\b=\u00106R\u001a\u0010\u001f\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010_\u001a\u0004\bi\u0010aR\u001a\u0010 \u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010_\u001a\u0004\bI\u0010aR\u001a\u0010!\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010_\u001a\u0004\bV\u0010aR\u001a\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bZ\u0010kR\u001a\u0010$\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010_\u001a\u0004\bl\u0010aR\u001a\u0010&\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bR\u0010oR\u001a\u0010'\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010n\u001a\u0004\bN\u0010oR\u001a\u0010(\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010_\u001a\u0004\bm\u0010aR\u001a\u0010)\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bq\u0010_\u001a\u0004\bf\u0010aR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\br\u0010tR\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bT\u0010u\u001a\u0004\bp\u0010vR\u0017\u0010.\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bw\u0010_\u001a\u0004\bq\u0010aR\u0017\u0010/\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bP\u0010_\u001a\u0004\bx\u0010aR\u001d\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bw\u0010z¨\u0006{"}, d2 = {"Lcom/oplus/aiunit/vision/eb7$a$b$a;", "Lcom/oplus/aiunit/vision/eb7$a$b;", "Lcom/oplus/aiunit/vision/ib7$a;", "Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/hpe;", "presentationShape", "", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "", "staticBgPortraitVideoHybrid", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "slotMaskExportEnabled", "cutoutEnabled", "", "cutoutColor", "userMaskEffectEnabled", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "isFusedStage", "", "maskThreshold", "maskSoftness", "wasMainPlaying", "requiresVideoTimelineForExport", "Lcom/oplus/aiunit/vision/sa7$a$a;", "output", "Lcom/oplus/aiunit/vision/ca7;", "encoding", "forceStaticSingleFrame", "timelineSingleFrame", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "<init>", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/hpe;IILcom/oplus/aiunit/vision/qb7;Lcom/oplus/aiunit/vision/hb7;Lcom/oplus/aiunit/vision/sre;Lcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZFFZZLcom/oplus/aiunit/vision/sa7$a$a;Lcom/oplus/aiunit/vision/ca7;ZZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "u", "()Landroid/net/Uri;", "b", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/i9n;", "c", "Lcom/oplus/aiunit/vision/hpe;", "k", "()Lcom/oplus/aiunit/vision/hpe;", "d", "I", CmcdData.OBJECT_TYPE_MANIFEST, "e", CmcdData.STREAM_TYPE_LIVE, "f", "Lcom/oplus/aiunit/vision/qb7;", "C", "()Lcom/oplus/aiunit/vision/qb7;", "g", "Lcom/oplus/aiunit/vision/hb7;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/hb7;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/sre;", "j", "()Lcom/oplus/aiunit/vision/sre;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/sn5;", "()Lcom/oplus/aiunit/vision/sn5;", "Lcom/oplus/aiunit/vision/qj5;", "()Lcom/oplus/aiunit/vision/qj5;", "Z", "r", "()Z", "Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "()Landroid/graphics/Bitmap;", "o", "n", "q", "Ljava/lang/String;", "t", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "w", "v", UserInfo.SEX_FEMALE, "()F", "x", "y", "z", "Lcom/oplus/aiunit/vision/sa7$a$a;", "()Lcom/oplus/aiunit/vision/sa7$a$a;", "Lcom/oplus/aiunit/vision/ca7;", "()Lcom/oplus/aiunit/vision/ca7;", "B", "D", "Ljava/util/List;", "()Ljava/util/List;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.eb7$a$b$a, reason: collision with other inner class name and from toString */
            public static final /* data */ class Sequence extends b<ib7.DepthSequence> {

                /* renamed from: A, reason: from kotlin metadata and from toString */
                @NotNull
                public final ExportEncodingSpec encoding;

                /* renamed from: B, reason: from kotlin metadata and from toString */
                public final boolean forceStaticSingleFrame;

                /* renamed from: C, reason: from kotlin metadata and from toString */
                public final boolean timelineSingleFrame;

                /* renamed from: D, reason: from kotlin metadata and from toString */
                @NotNull
                public final List<SegmentRequest> segments;

                /* renamed from: a, reason: from kotlin metadata and from toString */
                @Nullable
                public final Uri videoUri;

                /* renamed from: b, reason: from kotlin metadata and from toString */
                @NotNull
                public final TextureWindowState textureWindowState;

                /* renamed from: c, reason: from kotlin metadata and from toString */
                @NotNull
                public final PlayerPresentationShapeSpec presentationShape;

                /* renamed from: d, reason: from kotlin metadata and from toString */
                public final int referenceLayoutWidthPx;

                /* renamed from: e, reason: from kotlin metadata and from toString */
                public final int referenceLayoutHeightPx;

                /* renamed from: f, reason: from kotlin metadata and from toString */
                @NotNull
                public final ExportTimeRange timeRange;

                /* renamed from: g, reason: from kotlin metadata and from toString */
                @NotNull
                public final ExportResolution resolution;

                /* renamed from: h, reason: from kotlin metadata and from toString */
                @Nullable
                public final sre portraitTopOverlayCompositor;

                /* renamed from: i, reason: from kotlin metadata and from toString */
                @Nullable
                public final DepthStaticLayerExportSource depthStaticLayerExportSource;

                /* renamed from: j, reason: from kotlin metadata and from toString */
                @Nullable
                public final DepthBackgroundExportSource depthBackgroundExportSource;

                /* renamed from: k, reason: from kotlin metadata and from toString */
                public final boolean staticBgPortraitVideoHybrid;

                /* renamed from: l, reason: from kotlin metadata and from toString */
                @Nullable
                public final Bitmap slotForegroundMask;

                /* renamed from: m, reason: from kotlin metadata and from toString */
                @Nullable
                public final Bitmap slotBackgroundMask;

                /* renamed from: n, reason: from kotlin metadata and from toString */
                public final boolean slotMaskExportEnabled;

                /* renamed from: o, reason: from kotlin metadata and from toString */
                public final boolean cutoutEnabled;

                /* renamed from: p, reason: from kotlin metadata and from toString */
                @NotNull
                public final String cutoutColor;

                /* renamed from: q, reason: from kotlin metadata and from toString */
                public final boolean userMaskEffectEnabled;

                /* renamed from: r, reason: from kotlin metadata and from toString */
                public final boolean depthEffectEnabled;

                /* renamed from: s, reason: from kotlin metadata and from toString */
                public final boolean outlineEffectEnabled;

                /* renamed from: t, reason: from kotlin metadata and from toString */
                @NotNull
                public final OutlineMaskParams outlineParams;

                /* renamed from: u, reason: from kotlin metadata and from toString */
                public final boolean isFusedStage;

                /* renamed from: v, reason: from kotlin metadata and from toString */
                public final float maskThreshold;

                /* renamed from: w, reason: from kotlin metadata and from toString */
                public final float maskSoftness;

                /* renamed from: x, reason: from kotlin metadata and from toString */
                public final boolean wasMainPlaying;

                /* renamed from: y, reason: from kotlin metadata and from toString */
                public final boolean requiresVideoTimelineForExport;

                /* renamed from: z, reason: from kotlin metadata and from toString */
                @NotNull
                public final sa7.a.Sequence output;

                public /* synthetic */ Sequence(Uri uri, TextureWindowState textureWindowState, PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2, ExportTimeRange exportTimeRange, ExportResolution exportResolution, sre sreVar, DepthStaticLayerExportSource depthStaticLayerExportSource, DepthBackgroundExportSource depthBackgroundExportSource, boolean z, Bitmap bitmap, Bitmap bitmap2, boolean z2, boolean z3, String str, boolean z4, boolean z5, boolean z6, OutlineMaskParams outlineMaskParams, boolean z7, float f, float f2, boolean z8, boolean z9, sa7.a.Sequence sequence, ExportEncodingSpec exportEncodingSpec, boolean z10, boolean z11, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(uri, (i3 & 2) != 0 ? new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : textureWindowState, (i3 & 4) != 0 ? new PlayerPresentationShapeSpec(null, 0.0f, 3, null) : playerPresentationShapeSpec, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, exportTimeRange, exportResolution, (i3 & 128) != 0 ? null : sreVar, (i3 & 256) != 0 ? null : depthStaticLayerExportSource, (i3 & 512) != 0 ? null : depthBackgroundExportSource, (i3 & 1024) != 0 ? false : z, (i3 & 2048) != 0 ? null : bitmap, (i3 & 4096) != 0 ? null : bitmap2, (i3 & 8192) != 0 ? false : z2, (i3 & 16384) != 0 ? false : z3, (32768 & i3) != 0 ? "#00FF00" : str, (65536 & i3) != 0 ? false : z4, (131072 & i3) != 0 ? false : z5, (262144 & i3) != 0 ? false : z6, (524288 & i3) != 0 ? new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null) : outlineMaskParams, (1048576 & i3) != 0 ? false : z7, (2097152 & i3) != 0 ? 0.5f : f, (4194304 & i3) != 0 ? 0.08f : f2, (8388608 & i3) != 0 ? false : z8, (16777216 & i3) != 0 ? true : z9, sequence, (67108864 & i3) != 0 ? new ExportEncodingSpec(null, 0, null, 7, null) : exportEncodingSpec, (134217728 & i3) != 0 ? false : z10, (268435456 & i3) != 0 ? false : z11, (i3 & 536870912) != 0 ? CollectionsKt.emptyList() : list);
                }

                @NotNull
                /* renamed from: A, reason: from getter */
                public ExportResolution getResolution() {
                    return this.resolution;
                }

                @NotNull
                public final List<SegmentRequest> B() {
                    return this.segments;
                }

                @NotNull
                /* renamed from: C, reason: from getter */
                public ExportTimeRange getTimeRange() {
                    return this.timeRange;
                }

                /* renamed from: D, reason: from getter */
                public final boolean getTimelineSingleFrame() {
                    return this.timelineSingleFrame;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: a, reason: from getter */
                public String getCutoutColor() {
                    return this.cutoutColor;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: b, reason: from getter */
                public boolean getCutoutEnabled() {
                    return this.cutoutEnabled;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: c, reason: from getter */
                public DepthBackgroundExportSource getDepthBackgroundExportSource() {
                    return this.depthBackgroundExportSource;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: d, reason: from getter */
                public boolean getDepthEffectEnabled() {
                    return this.depthEffectEnabled;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: e, reason: from getter */
                public DepthStaticLayerExportSource getDepthStaticLayerExportSource() {
                    return this.depthStaticLayerExportSource;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Sequence)) {
                        return false;
                    }
                    Sequence sequence = (Sequence) other;
                    return Intrinsics.areEqual(this.videoUri, sequence.videoUri) && Intrinsics.areEqual(this.textureWindowState, sequence.textureWindowState) && Intrinsics.areEqual(this.presentationShape, sequence.presentationShape) && this.referenceLayoutWidthPx == sequence.referenceLayoutWidthPx && this.referenceLayoutHeightPx == sequence.referenceLayoutHeightPx && Intrinsics.areEqual(this.timeRange, sequence.timeRange) && Intrinsics.areEqual(this.resolution, sequence.resolution) && Intrinsics.areEqual(this.portraitTopOverlayCompositor, sequence.portraitTopOverlayCompositor) && Intrinsics.areEqual(this.depthStaticLayerExportSource, sequence.depthStaticLayerExportSource) && Intrinsics.areEqual(this.depthBackgroundExportSource, sequence.depthBackgroundExportSource) && this.staticBgPortraitVideoHybrid == sequence.staticBgPortraitVideoHybrid && Intrinsics.areEqual(this.slotForegroundMask, sequence.slotForegroundMask) && Intrinsics.areEqual(this.slotBackgroundMask, sequence.slotBackgroundMask) && this.slotMaskExportEnabled == sequence.slotMaskExportEnabled && this.cutoutEnabled == sequence.cutoutEnabled && Intrinsics.areEqual(this.cutoutColor, sequence.cutoutColor) && this.userMaskEffectEnabled == sequence.userMaskEffectEnabled && this.depthEffectEnabled == sequence.depthEffectEnabled && this.outlineEffectEnabled == sequence.outlineEffectEnabled && Intrinsics.areEqual(this.outlineParams, sequence.outlineParams) && this.isFusedStage == sequence.isFusedStage && Float.compare(this.maskThreshold, sequence.maskThreshold) == 0 && Float.compare(this.maskSoftness, sequence.maskSoftness) == 0 && this.wasMainPlaying == sequence.wasMainPlaying && this.requiresVideoTimelineForExport == sequence.requiresVideoTimelineForExport && Intrinsics.areEqual(this.output, sequence.output) && Intrinsics.areEqual(this.encoding, sequence.encoding) && this.forceStaticSingleFrame == sequence.forceStaticSingleFrame && this.timelineSingleFrame == sequence.timelineSingleFrame && Intrinsics.areEqual(this.segments, sequence.segments);
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: f, reason: from getter */
                public float getMaskSoftness() {
                    return this.maskSoftness;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: g, reason: from getter */
                public float getMaskThreshold() {
                    return this.maskThreshold;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: h, reason: from getter */
                public boolean getOutlineEffectEnabled() {
                    return this.outlineEffectEnabled;
                }

                public int hashCode() {
                    Uri uri = this.videoUri;
                    int iHashCode = (((((((((((((uri == null ? 0 : uri.hashCode()) * 31) + this.textureWindowState.hashCode()) * 31) + this.presentationShape.hashCode()) * 31) + Integer.hashCode(this.referenceLayoutWidthPx)) * 31) + Integer.hashCode(this.referenceLayoutHeightPx)) * 31) + this.timeRange.hashCode()) * 31) + this.resolution.hashCode()) * 31;
                    sre sreVar = this.portraitTopOverlayCompositor;
                    int iHashCode2 = (iHashCode + (sreVar == null ? 0 : sreVar.hashCode())) * 31;
                    DepthStaticLayerExportSource depthStaticLayerExportSource = this.depthStaticLayerExportSource;
                    int iHashCode3 = (iHashCode2 + (depthStaticLayerExportSource == null ? 0 : depthStaticLayerExportSource.hashCode())) * 31;
                    DepthBackgroundExportSource depthBackgroundExportSource = this.depthBackgroundExportSource;
                    int iHashCode4 = (((iHashCode3 + (depthBackgroundExportSource == null ? 0 : depthBackgroundExportSource.hashCode())) * 31) + Boolean.hashCode(this.staticBgPortraitVideoHybrid)) * 31;
                    Bitmap bitmap = this.slotForegroundMask;
                    int iHashCode5 = (iHashCode4 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
                    Bitmap bitmap2 = this.slotBackgroundMask;
                    return ((((((((((((((((((((((((((((((((((iHashCode5 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31) + Boolean.hashCode(this.slotMaskExportEnabled)) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31) + this.cutoutColor.hashCode()) * 31) + Boolean.hashCode(this.userMaskEffectEnabled)) * 31) + Boolean.hashCode(this.depthEffectEnabled)) * 31) + Boolean.hashCode(this.outlineEffectEnabled)) * 31) + this.outlineParams.hashCode()) * 31) + Boolean.hashCode(this.isFusedStage)) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Boolean.hashCode(this.wasMainPlaying)) * 31) + Boolean.hashCode(this.requiresVideoTimelineForExport)) * 31) + this.output.hashCode()) * 31) + this.encoding.hashCode()) * 31) + Boolean.hashCode(this.forceStaticSingleFrame)) * 31) + Boolean.hashCode(this.timelineSingleFrame)) * 31) + this.segments.hashCode();
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: i, reason: from getter */
                public OutlineMaskParams getOutlineParams() {
                    return this.outlineParams;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: j, reason: from getter */
                public sre getPortraitTopOverlayCompositor() {
                    return this.portraitTopOverlayCompositor;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: k, reason: from getter */
                public PlayerPresentationShapeSpec getPresentationShape() {
                    return this.presentationShape;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: l, reason: from getter */
                public int getReferenceLayoutHeightPx() {
                    return this.referenceLayoutHeightPx;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: m, reason: from getter */
                public int getReferenceLayoutWidthPx() {
                    return this.referenceLayoutWidthPx;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: n, reason: from getter */
                public boolean getRequiresVideoTimelineForExport() {
                    return this.requiresVideoTimelineForExport;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: o, reason: from getter */
                public Bitmap getSlotBackgroundMask() {
                    return this.slotBackgroundMask;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: p, reason: from getter */
                public Bitmap getSlotForegroundMask() {
                    return this.slotForegroundMask;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: q, reason: from getter */
                public boolean getSlotMaskExportEnabled() {
                    return this.slotMaskExportEnabled;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: r, reason: from getter */
                public boolean getStaticBgPortraitVideoHybrid() {
                    return this.staticBgPortraitVideoHybrid;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @NotNull
                /* renamed from: s, reason: from getter */
                public TextureWindowState getTextureWindowState() {
                    return this.textureWindowState;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: t, reason: from getter */
                public boolean getUserMaskEffectEnabled() {
                    return this.userMaskEffectEnabled;
                }

                @NotNull
                public String toString() {
                    return "Sequence(videoUri=" + this.videoUri + ", textureWindowState=" + this.textureWindowState + ", presentationShape=" + this.presentationShape + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", portraitTopOverlayCompositor=" + this.portraitTopOverlayCompositor + ", depthStaticLayerExportSource=" + this.depthStaticLayerExportSource + ", depthBackgroundExportSource=" + this.depthBackgroundExportSource + ", staticBgPortraitVideoHybrid=" + this.staticBgPortraitVideoHybrid + ", slotForegroundMask=" + this.slotForegroundMask + ", slotBackgroundMask=" + this.slotBackgroundMask + ", slotMaskExportEnabled=" + this.slotMaskExportEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", cutoutColor=" + this.cutoutColor + ", userMaskEffectEnabled=" + this.userMaskEffectEnabled + ", depthEffectEnabled=" + this.depthEffectEnabled + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ", outlineParams=" + this.outlineParams + ", isFusedStage=" + this.isFusedStage + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", wasMainPlaying=" + this.wasMainPlaying + ", requiresVideoTimelineForExport=" + this.requiresVideoTimelineForExport + ", output=" + this.output + ", encoding=" + this.encoding + ", forceStaticSingleFrame=" + this.forceStaticSingleFrame + ", timelineSingleFrame=" + this.timelineSingleFrame + ", segments=" + this.segments + ")";
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                @Nullable
                /* renamed from: u, reason: from getter */
                public Uri getVideoUri() {
                    return this.videoUri;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: v, reason: from getter */
                public boolean getWasMainPlaying() {
                    return this.wasMainPlaying;
                }

                @Override // com.oplus.aiunit.vision.eb7.a.b
                /* renamed from: w, reason: from getter */
                public boolean getIsFusedStage() {
                    return this.isFusedStage;
                }

                @NotNull
                /* renamed from: x, reason: from getter */
                public final ExportEncodingSpec getEncoding() {
                    return this.encoding;
                }

                /* renamed from: y, reason: from getter */
                public final boolean getForceStaticSingleFrame() {
                    return this.forceStaticSingleFrame;
                }

                @NotNull
                /* renamed from: z, reason: from getter */
                public final sa7.a.Sequence getOutput() {
                    return this.output;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Sequence(@Nullable Uri uri, @NotNull TextureWindowState textureWindowState, @NotNull PlayerPresentationShapeSpec presentationShape, int i, int i2, @NotNull ExportTimeRange timeRange, @NotNull ExportResolution resolution, @Nullable sre sreVar, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z2, boolean z3, @NotNull String cutoutColor, boolean z4, boolean z5, boolean z6, @NotNull OutlineMaskParams outlineParams, boolean z7, float f, float f2, boolean z8, boolean z9, @NotNull sa7.a.Sequence output, @NotNull ExportEncodingSpec encoding, boolean z10, boolean z11, @NotNull List<SegmentRequest> segments) {
                    super(null);
                    Intrinsics.checkNotNullParameter(textureWindowState, "textureWindowState");
                    Intrinsics.checkNotNullParameter(presentationShape, "presentationShape");
                    Intrinsics.checkNotNullParameter(timeRange, "timeRange");
                    Intrinsics.checkNotNullParameter(resolution, "resolution");
                    Intrinsics.checkNotNullParameter(cutoutColor, "cutoutColor");
                    Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
                    Intrinsics.checkNotNullParameter(output, "output");
                    Intrinsics.checkNotNullParameter(encoding, "encoding");
                    Intrinsics.checkNotNullParameter(segments, "segments");
                    this.videoUri = uri;
                    this.textureWindowState = textureWindowState;
                    this.presentationShape = presentationShape;
                    this.referenceLayoutWidthPx = i;
                    this.referenceLayoutHeightPx = i2;
                    this.timeRange = timeRange;
                    this.resolution = resolution;
                    this.portraitTopOverlayCompositor = sreVar;
                    this.depthStaticLayerExportSource = depthStaticLayerExportSource;
                    this.depthBackgroundExportSource = depthBackgroundExportSource;
                    this.staticBgPortraitVideoHybrid = z;
                    this.slotForegroundMask = bitmap;
                    this.slotBackgroundMask = bitmap2;
                    this.slotMaskExportEnabled = z2;
                    this.cutoutEnabled = z3;
                    this.cutoutColor = cutoutColor;
                    this.userMaskEffectEnabled = z4;
                    this.depthEffectEnabled = z5;
                    this.outlineEffectEnabled = z6;
                    this.outlineParams = outlineParams;
                    this.isFusedStage = z7;
                    this.maskThreshold = f;
                    this.maskSoftness = f2;
                    this.wasMainPlaying = z8;
                    this.requiresVideoTimelineForExport = z9;
                    this.output = output;
                    this.encoding = encoding;
                    this.forceStaticSingleFrame = z10;
                    this.timelineSingleFrame = z11;
                    this.segments = segments;
                }
            }
        }

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0014\u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/eb7$a$c;", "Lcom/oplus/aiunit/vision/eb7$a;", "Lcom/oplus/aiunit/vision/ib7$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/xgo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xgo;", "()Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/oplus/aiunit/vision/qb7;", "b", "Lcom/oplus/aiunit/vision/qb7;", "d", "()Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "c", "Lcom/oplus/aiunit/vision/hb7;", "()Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/sa7$a$b;", "output", "Lcom/oplus/aiunit/vision/sa7$a$b;", "()Lcom/oplus/aiunit/vision/sa7$a$b;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.eb7$a$c, reason: from toString */
        public static final /* data */ class Video extends a<ib7.DepthVideo> {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final xgo editor;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final ExportTimeRange timeRange;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final ExportResolution resolution;

            @NotNull
            /* renamed from: a, reason: from getter */
            public final xgo getEditor() {
                return this.editor;
            }

            @NotNull
            public final sa7.a.b b() {
                return null;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final ExportResolution getResolution() {
                return this.resolution;
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final ExportTimeRange getTimeRange() {
                return this.timeRange;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Video)) {
                    return false;
                }
                Video video = (Video) other;
                return Intrinsics.areEqual(this.editor, video.editor) && Intrinsics.areEqual(this.timeRange, video.timeRange) && Intrinsics.areEqual(this.resolution, video.resolution) && Intrinsics.areEqual((Object) null, (Object) null);
            }

            public int hashCode() {
                this.editor.hashCode();
                this.timeRange.hashCode();
                this.resolution.hashCode();
                throw null;
            }

            @NotNull
            public String toString() {
                return "Video(editor=" + this.editor + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", output=" + ((Object) null) + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(null);
        }

        @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b*\u00104R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b2\u00107R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b8\u00107R\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b,\u00106\u001a\u0004\b#\u00107R\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b.\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b(\u0010:\u001a\u0004\b5\u0010;R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b8\u0010<\u001a\u0004\b9\u0010=¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/eb7$a$a;", "Lcom/oplus/aiunit/vision/eb7$a;", "Lcom/oplus/aiunit/vision/ib7$a;", "Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/oplus/aiunit/vision/hb7;", "resolution", "Lcom/oplus/aiunit/vision/sa7$a$a;", "output", "Lcom/oplus/aiunit/vision/ca7;", "encoding", "", "forceStaticSingleFrame", "timelineSingleFrame", "compositeMaskedThumbnail", "flatCompositeExport", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "", "Lcom/oplus/aiunit/vision/wyh;", "segments", "<init>", "(Lcom/oplus/aiunit/vision/xgo;Lcom/oplus/aiunit/vision/qb7;Lcom/oplus/aiunit/vision/hb7;Lcom/oplus/aiunit/vision/sa7$a$a;Lcom/oplus/aiunit/vision/ca7;ZZZZLcom/heytap/health/video/api/MainContentExportTrack;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xgo;", "b", "()Lcom/oplus/aiunit/vision/xgo;", "Lcom/oplus/aiunit/vision/qb7;", "j", "()Lcom/oplus/aiunit/vision/qb7;", "c", "Lcom/oplus/aiunit/vision/hb7;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/hb7;", "d", "Lcom/oplus/aiunit/vision/sa7$a$a;", "g", "()Lcom/oplus/aiunit/vision/sa7$a$a;", "e", "Lcom/oplus/aiunit/vision/ca7;", "()Lcom/oplus/aiunit/vision/ca7;", "f", "Z", "()Z", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/video/api/MainContentExportTrack;", "()Lcom/heytap/health/video/api/MainContentExportTrack;", "Ljava/util/List;", "()Ljava/util/List;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.eb7$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class Sequence extends a<ib7.DepthSequence> {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final xgo editor;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final ExportTimeRange timeRange;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final ExportResolution resolution;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final sa7.a.Sequence output;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final ExportEncodingSpec encoding;

            /* renamed from: f, reason: from kotlin metadata and from toString */
            public final boolean forceStaticSingleFrame;

            /* renamed from: g, reason: from kotlin metadata and from toString */
            public final boolean timelineSingleFrame;

            /* renamed from: h, reason: from kotlin metadata and from toString */
            public final boolean compositeMaskedThumbnail;

            /* renamed from: i, reason: from kotlin metadata and from toString */
            public final boolean flatCompositeExport;

            /* renamed from: j, reason: from kotlin metadata and from toString */
            @Nullable
            public final MainContentExportTrack mainContentExportTrack;

            /* renamed from: k, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<SegmentRequest> segments;

            public /* synthetic */ Sequence(xgo xgoVar, ExportTimeRange exportTimeRange, ExportResolution exportResolution, sa7.a.Sequence sequence, ExportEncodingSpec exportEncodingSpec, boolean z, boolean z2, boolean z3, boolean z4, MainContentExportTrack mainContentExportTrack, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(xgoVar, exportTimeRange, exportResolution, sequence, (i & 16) != 0 ? new ExportEncodingSpec(null, 0, null, 7, null) : exportEncodingSpec, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? null : mainContentExportTrack, (i & 1024) != 0 ? CollectionsKt.emptyList() : list);
            }

            /* renamed from: a, reason: from getter */
            public final boolean getCompositeMaskedThumbnail() {
                return this.compositeMaskedThumbnail;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final xgo getEditor() {
                return this.editor;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final ExportEncodingSpec getEncoding() {
                return this.encoding;
            }

            /* renamed from: d, reason: from getter */
            public final boolean getFlatCompositeExport() {
                return this.flatCompositeExport;
            }

            /* renamed from: e, reason: from getter */
            public final boolean getForceStaticSingleFrame() {
                return this.forceStaticSingleFrame;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Sequence)) {
                    return false;
                }
                Sequence sequence = (Sequence) other;
                return Intrinsics.areEqual(this.editor, sequence.editor) && Intrinsics.areEqual(this.timeRange, sequence.timeRange) && Intrinsics.areEqual(this.resolution, sequence.resolution) && Intrinsics.areEqual(this.output, sequence.output) && Intrinsics.areEqual(this.encoding, sequence.encoding) && this.forceStaticSingleFrame == sequence.forceStaticSingleFrame && this.timelineSingleFrame == sequence.timelineSingleFrame && this.compositeMaskedThumbnail == sequence.compositeMaskedThumbnail && this.flatCompositeExport == sequence.flatCompositeExport && this.mainContentExportTrack == sequence.mainContentExportTrack && Intrinsics.areEqual(this.segments, sequence.segments);
            }

            @Nullable
            /* renamed from: f, reason: from getter */
            public final MainContentExportTrack getMainContentExportTrack() {
                return this.mainContentExportTrack;
            }

            @NotNull
            /* renamed from: g, reason: from getter */
            public final sa7.a.Sequence getOutput() {
                return this.output;
            }

            @NotNull
            /* renamed from: h, reason: from getter */
            public final ExportResolution getResolution() {
                return this.resolution;
            }

            public int hashCode() {
                int iHashCode = ((((((((((((((((this.editor.hashCode() * 31) + this.timeRange.hashCode()) * 31) + this.resolution.hashCode()) * 31) + this.output.hashCode()) * 31) + this.encoding.hashCode()) * 31) + Boolean.hashCode(this.forceStaticSingleFrame)) * 31) + Boolean.hashCode(this.timelineSingleFrame)) * 31) + Boolean.hashCode(this.compositeMaskedThumbnail)) * 31) + Boolean.hashCode(this.flatCompositeExport)) * 31;
                MainContentExportTrack mainContentExportTrack = this.mainContentExportTrack;
                return ((iHashCode + (mainContentExportTrack == null ? 0 : mainContentExportTrack.hashCode())) * 31) + this.segments.hashCode();
            }

            @NotNull
            public final List<SegmentRequest> i() {
                return this.segments;
            }

            @NotNull
            /* renamed from: j, reason: from getter */
            public final ExportTimeRange getTimeRange() {
                return this.timeRange;
            }

            /* renamed from: k, reason: from getter */
            public final boolean getTimelineSingleFrame() {
                return this.timelineSingleFrame;
            }

            @NotNull
            public String toString() {
                return "Sequence(editor=" + this.editor + ", timeRange=" + this.timeRange + ", resolution=" + this.resolution + ", output=" + this.output + ", encoding=" + this.encoding + ", forceStaticSingleFrame=" + this.forceStaticSingleFrame + ", timelineSingleFrame=" + this.timelineSingleFrame + ", compositeMaskedThumbnail=" + this.compositeMaskedThumbnail + ", flatCompositeExport=" + this.flatCompositeExport + ", mainContentExportTrack=" + this.mainContentExportTrack + ", segments=" + this.segments + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Sequence(@NotNull xgo editor, @NotNull ExportTimeRange timeRange, @NotNull ExportResolution resolution, @NotNull sa7.a.Sequence output, @NotNull ExportEncodingSpec encoding, boolean z, boolean z2, boolean z3, boolean z4, @Nullable MainContentExportTrack mainContentExportTrack, @NotNull List<SegmentRequest> segments) {
                super(null);
                Intrinsics.checkNotNullParameter(editor, "editor");
                Intrinsics.checkNotNullParameter(timeRange, "timeRange");
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                Intrinsics.checkNotNullParameter(output, "output");
                Intrinsics.checkNotNullParameter(encoding, "encoding");
                Intrinsics.checkNotNullParameter(segments, "segments");
                this.editor = editor;
                this.timeRange = timeRange;
                this.resolution = resolution;
                this.output = output;
                this.encoding = encoding;
                this.forceStaticSingleFrame = z;
                this.timelineSingleFrame = z2;
                this.compositeMaskedThumbnail = z3;
                this.flatCompositeExport = z4;
                this.mainContentExportTrack = mainContentExportTrack;
                this.segments = segments;
            }
        }
    }

    public /* synthetic */ eb7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public eb7() {
    }
}
