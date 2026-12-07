package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.oplus.aiunit.vision.ChromeDecision;
import com.oplus.aiunit.vision.ExportEncodingSpec;
import com.oplus.aiunit.vision.ExportResolution;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.ExportTrackOutput;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.OverlayExportBundle;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.TaggedOverlayExportLayer;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.TopOverlayExportSnapshot;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.hho;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ovm;
import com.oplus.aiunit.vision.r3e;
import com.oplus.aiunit.vision.r78;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.sa7;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.yin;
import com.oplus.aiunit.vision.zn5;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u00037\n8B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u00020#*\u00020#2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u00020-*\u00020+2\u0006\u0010,\u001a\u00020'2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020\u0014*\u00020+H\u0002¢\u0006\u0004\b0\u00101J/\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\r\u001a\u00020\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u00103\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$b;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/eb7$a$b$a;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$b;)Lcom/oplus/aiunit/vision/eb7$a$b$a;", "Landroid/content/Context;", "context", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItems", "", "screenW", "screenH", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/util/List;II)Ljava/util/List;", "", "n", "()Z", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "hostWidth", "hostHeight", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "Lcom/oplus/aiunit/vision/wjm;", "e", "(Lcom/oplus/aiunit/vision/azm;IILandroid/content/Context;Lcom/oplus/aiunit/vision/q3e;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/yin;", "layer", "k", "(Lcom/oplus/aiunit/vision/yin;Lcom/oplus/aiunit/vision/q3e;)Ljava/util/List;", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "track", "f", "(Lcom/oplus/aiunit/vision/yin;Lcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/oplus/aiunit/vision/yin;", "Lcom/oplus/aiunit/vision/dzd$c;", "exportTrack", "Lcom/oplus/aiunit/vision/yin$d;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/dzd$c;Lcom/heytap/health/video/api/DepthOverlayExportTrack;Landroid/content/Context;)Lcom/oplus/aiunit/vision/yin$d;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/dzd$c;)Landroid/net/Uri;", "layers", "fps", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$a;", "j", "(Landroid/content/Context;Ljava/util/List;I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$a;", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateMultiStandaloneExport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateMultiStandaloneExport.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,467:1\n1#2:468\n1#2:502\n1#2:515\n1761#3,3:469\n1563#3:472\n1634#3,3:473\n1563#3:476\n1634#3,3:477\n1563#3:480\n1634#3,3:481\n1563#3:484\n1634#3,3:485\n1788#3,4:488\n1617#3,9:492\n1869#3:501\n1870#3:503\n1626#3:504\n1617#3,9:505\n1869#3:514\n1870#3:516\n1626#3:517\n1563#3:518\n1634#3,3:519\n1969#3,14:522\n*S KotlinDebug\n*F\n+ 1 TemplateMultiStandaloneExport.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport\n*L\n400#1:502\n442#1:515\n110#1:469,3\n150#1:472\n150#1:473,3\n188#1:476\n188#1:477,3\n274#1:480\n274#1:481,3\n320#1:484\n320#1:485,3\n393#1:488,4\n400#1:492,9\n400#1:501\n400#1:503\n400#1:504\n442#1:505,9\n442#1:514\n442#1:516\n442#1:517\n446#1:518\n446#1:519,3\n458#1:522,14\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateMultiStandaloneExport {

    @NotNull
    public static final TemplateMultiStandaloneExport a = new TemplateMultiStandaloneExport();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$a;", "", "Landroid/net/Uri;", "uri", "", "endMs", "<init>", "(Landroid/net/Uri;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "J", "()J", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport$a, reason: from toString */
    public static final /* data */ class GroupClock {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long endMs;

        public GroupClock(@NotNull Uri uri, long j) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.endMs = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getEndMs() {
            return this.endMs;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupClock)) {
                return false;
            }
            GroupClock groupClock = (GroupClock) other;
            return Intrinsics.areEqual(this.uri, groupClock.uri) && this.endMs == groupClock.endMs;
        }

        public int hashCode() {
            return (this.uri.hashCode() * 31) + Long.hashCode(this.endMs);
        }

        @NotNull
        public String toString() {
            return "GroupClock(uri=" + this.uri + ", endMs=" + this.endMs + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;", "", "Ljava/io/File;", "bgDir", "portraitDir", "", "Lcom/oplus/aiunit/vision/sb7;", "outputs", "Lcom/heytap/health/video/api/ExportFrameTrack;", "requestedTracks", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport$c, reason: from toString */
    public static final /* data */ class Result {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File bgDir;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final File portraitDir;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ExportTrackOutput> outputs;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ExportFrameTrack> requestedTracks;

        /* JADX WARN: Multi-variable type inference failed */
        public Result(@NotNull File bgDir, @NotNull File portraitDir, @NotNull List<ExportTrackOutput> outputs, @NotNull List<? extends ExportFrameTrack> requestedTracks) {
            Intrinsics.checkNotNullParameter(bgDir, "bgDir");
            Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
            Intrinsics.checkNotNullParameter(outputs, "outputs");
            Intrinsics.checkNotNullParameter(requestedTracks, "requestedTracks");
            this.bgDir = bgDir;
            this.portraitDir = portraitDir;
            this.outputs = outputs;
            this.requestedTracks = requestedTracks;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final File getBgDir() {
            return this.bgDir;
        }

        @NotNull
        public final List<ExportTrackOutput> b() {
            return this.outputs;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final File getPortraitDir() {
            return this.portraitDir;
        }

        @NotNull
        public final List<ExportFrameTrack> d() {
            return this.requestedTracks;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.bgDir, result.bgDir) && Intrinsics.areEqual(this.portraitDir, result.portraitDir) && Intrinsics.areEqual(this.outputs, result.outputs) && Intrinsics.areEqual(this.requestedTracks, result.requestedTracks);
        }

        public int hashCode() {
            return (((((this.bgDir.hashCode() * 31) + this.portraitDir.hashCode()) * 31) + this.outputs.hashCode()) * 31) + this.requestedTracks.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(bgDir=" + this.bgDir + ", portraitDir=" + this.portraitDir + ", outputs=" + this.outputs + ", requestedTracks=" + this.requestedTracks + ")";
        }
    }

    public static final Integer d(TemplateImageItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return r78.a.g(it);
    }

    public static final boolean m(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.i8() && !applyInfo.f9(120);
    }

    @NotNull
    public final eb7.a.b.Sequence c(@NotNull Params params) {
        boolean z;
        List list;
        Integer num;
        TemplateStickerLayer sticker;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(params, "params");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(params.getScreenW(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(params.getScreenH(), 1);
        d.SlotOverlayBundle overlayBundle = params.getOverlayBundle();
        boolean z2 = (overlayBundle == null || (sticker = overlayBundle.getSticker()) == null || (bitmap = sticker.getBitmap()) == null || !(bitmap.isRecycled() ^ true)) ? false : true;
        List<TemplateImageItem> listD = params.d();
        if ((listD instanceof Collection) && listD.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                if (((TemplateImageItem) it.next()).getDofEnabled()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        PackLayerAssignment packLayerAssignmentJ = r3e.j(r3e.a, params.getIsMultiImage() ? new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, ImageElement.CONTENT_TYPE_MULTI, null, null, null, null, null, false, null, null, false, z, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268697601, -1, 3, null) : params.getReferenceItem(), z2, params.getIsMultiImage(), false, 8, null);
        List<TaggedOverlayExportLayer> listE = e(new TemplatePreviewFrame("overlay-standalone", "overlay-standalone", iCoerceAtLeast, iCoerceAtLeast2, params.d(), params.getIsMultiImage(), params.a(), 0L, null, null, null, 1920, null), iCoerceAtLeast, iCoerceAtLeast2, params.getContext(), packLayerAssignmentJ);
        if (packLayerAssignmentJ.a(PackLayerComponentId.MULTI_SLOT) && listE.isEmpty()) {
            throw new IllegalStateException(("MULTI_SLOT assigned but slot overlay layers empty slots=" + params.d().size()).toString());
        }
        l lVar = l.a;
        Context context = params.getContext();
        TemplateImageItem referenceItem = params.getReferenceItem();
        d.SlotOverlayBundle overlayBundle2 = params.getOverlayBundle();
        OverlayScene overlayPolicy = params.getOverlayPolicy();
        Bitmap border = rtm.a(params.getReferenceItem()).getBorder();
        OverlayExportBundle overlayExportBundleA = lVar.a(context, referenceItem, overlayBundle2, iCoerceAtLeast, iCoerceAtLeast2, overlayPolicy, z, (border == null || border.isRecycled()) ? null : border, packLayerAssignmentJ, params.d());
        TopOverlayExportSnapshot snapshot = overlayExportBundleA.getSnapshot();
        List<TaggedOverlayExportLayer> list2 = listE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((TaggedOverlayExportLayer) it2.next()).getLayer());
        }
        List<yin> listA = snapshot != null ? snapshot.a() : null;
        if (listA == null) {
            listA = CollectionsKt.emptyList();
        }
        List<? extends yin> listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) listA);
        boolean z3 = z;
        TopOverlayExportSnapshot topOverlayExportSnapshot = new TopOverlayExportSnapshot(iCoerceAtLeast, iCoerceAtLeast2, listPlus, z3, false, 0, 0, 0.0f, 0.0f, 496, null);
        TemplateSlotPreviewPipeline templateSlotPreviewPipeline = TemplateSlotPreviewPipeline.a;
        TemplateImageItem referenceItem2 = params.getReferenceItem();
        if (params.getIsMultiImage()) {
            referenceItem2 = null;
        }
        Bitmap bitmapK = templateSlotPreviewPipeline.k(referenceItem2, iCoerceAtLeast, iCoerceAtLeast2, true, params.getIsMultiImage(), params.a());
        boolean z4 = !params.getSingleFrameExport() && n();
        List listC = ovm.c(ovm.a, packLayerAssignmentJ, topOverlayExportSnapshot, iCoerceAtLeast, iCoerceAtLeast2, (params.getOverlayPolicy() == OverlayScene.PREVIEW_COVER || z4) ? null : (Integer) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(params.d()), new Function1() { // from class: com.oplus.aiunit.vision.kvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateMultiStandaloneExport.d((TemplateImageItem) obj);
            }
        })), bitmapK, 0, CollectionsKt.plus((Collection) listE, (Iterable) overlayExportBundleA.b()), 64, null);
        if (params.getSingleFrameExport()) {
            List list3 = listC;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList2.add(SegmentRequest.b((SegmentRequest) it3.next(), null, null, null, 1, false, null, 55, null));
            }
            list = arrayList2;
        } else {
            list = listC;
        }
        if (list.isEmpty()) {
            throw new IllegalArgumentException(("MultiStandalone segments empty slots=" + params.d().size() + " dof=" + z3).toString());
        }
        GroupClock groupClockJ = j(params.getContext(), listPlus, z4 ? 15 : params.getTimeRange().getFps());
        Uri uri = groupClockJ != null ? groupClockJ.getUri() : null;
        TemplatePackExportSnapshot packSnapshot = params.getPackSnapshot();
        ExportTimeRange exportTimeRange = params.getSingleFrameExport() ? new ExportTimeRange(0L, 0L, 1) : (groupClockJ == null || !z4) ? groupClockJ != null ? ExportTimeRange.b(params.getTimeRange(), 0L, Long.valueOf(groupClockJ.getEndMs()), 0, 5, null) : z4 ? ExportTimeRange.b(params.getTimeRange(), 0L, null, 15, 3, null) : params.getTimeRange() : ExportTimeRange.b(params.getTimeRange(), 0L, Long.valueOf(groupClockJ.getEndMs()), 15, 1, null);
        TextureWindowState textureWindowState = packSnapshot.getTextureWindowState();
        TextureWindowState textureWindowState2 = textureWindowState == null ? new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null) : textureWindowState;
        PlayerPresentationShapeSpec presentationShapeSpec = packSnapshot.getPresentationShapeSpec();
        if (presentationShapeSpec == null) {
            num = null;
            presentationShapeSpec = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);
        } else {
            num = null;
        }
        PlayerPresentationShapeSpec playerPresentationShapeSpec = presentationShapeSpec;
        Integer numValueOf = Integer.valueOf(packSnapshot.getPreviewLayoutWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = num;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : iCoerceAtLeast;
        Integer numValueOf2 = Integer.valueOf(packSnapshot.getPreviewLayoutHeightPx());
        Integer num2 = numValueOf2.intValue() > 0 ? numValueOf2 : num;
        return new eb7.a.b.Sequence(uri, textureWindowState2, playerPresentationShapeSpec, iIntValue, num2 != null ? num2.intValue() : iCoerceAtLeast2, exportTimeRange, new ExportResolution(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtLeast2)), null, null, null, false, null, null, false, false, "#00FF00", false, false, false, null, false, 0.0f, 0.0f, false, uri != null, new sa7.a.Sequence(params.getOutputRoot(), null, null, "frame_%06d", 6, null), new ExportEncodingSpec(ExportImageFormat.PNG, 524288, params.getBgImageFormat()), false, params.getSingleFrameExport(), list, 141033472, null);
    }

    public final List<TaggedOverlayExportLayer> e(TemplatePreviewFrame frame, int hostWidth, int hostHeight, Context context, PackLayerAssignment assignment) {
        DepthOverlayExportTrack depthOverlayExportTrack;
        yin image;
        ChromeDecision chromeDecisionH0 = jym.a.H0(PackLayerComponentId.MULTI_SLOT, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, frame.getIsMultiImage(), false, false, false, assignment, null, false, 221, null));
        if (!chromeDecisionH0.d()) {
            throw new IllegalStateException(("MULTI_SLOT not writable for export assignment=" + assignment).toString());
        }
        DepthOverlayExportTrack track = chromeDecisionH0.getTrack();
        List listE = k1n.e(k1n.a, frame, hostWidth, hostHeight, context, true, null, false, 96, null);
        if (listE.isEmpty()) {
            throw new IllegalStateException(("MULTI_SLOT specs empty slots=" + frame.e().size() + " page=" + frame.getPageId()).toString());
        }
        List<Pair> list = listE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Pair pair : list) {
            TemplateImageItem templateImageItem = (TemplateImageItem) pair.component1();
            dzd dzdVar = (dzd) pair.component2();
            if (dzdVar instanceof dzd.MaskedSlotVideo) {
                image = a.l((dzd.MaskedSlotVideo) dzdVar, track, context);
                depthOverlayExportTrack = track;
            } else {
                if (!(dzdVar instanceof dzd.Image)) {
                    throw new IllegalStateException(("unsupported slot overlay " + dzdVar.getClass().getSimpleName() + " widgetId=" + templateImageItem.getWidgetId()).toString());
                }
                dzd.Image image2 = (dzd.Image) dzdVar;
                dzd.RectLayout layout = image2.getLayout();
                if (layout == null) {
                    throw new IllegalStateException(("image slot layout missing widgetId=" + templateImageItem.getWidgetId()).toString());
                }
                depthOverlayExportTrack = track;
                image = new yin.Image(image2.getUri(), image2.getLayerZ(), image2.getAlpha(), 0.0f, 0.0f, 1.0f, 0.0f, layout.getWidthPx(), layout.getHeightPx(), layout.getLeftPx(), layout.getTopPx(), depthOverlayExportTrack);
            }
            arrayList.add(a.k(image, assignment));
            track = depthOverlayExportTrack;
        }
        return CollectionsKt.flatten(arrayList);
    }

    public final yin f(yin yinVar, DepthOverlayExportTrack depthOverlayExportTrack) {
        if (yinVar instanceof yin.Video) {
            return yin.Video.m((yin.Video) yinVar, null, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, depthOverlayExportTrack, null, null, null, null, false, null, false, null, 0.0f, 0.0f, false, false, false, 67104767, null);
        }
        if (yinVar instanceof yin.Image) {
            return yin.Image.m((yin.Image) yinVar, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, depthOverlayExportTrack, 2047, null);
        }
        if (yinVar instanceof yin.Rasterized) {
            return yin.Rasterized.m((yin.Rasterized) yinVar, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, depthOverlayExportTrack, 2047, null);
        }
        if (!(yinVar instanceof yin.SplitPortraitVideo)) {
            throw new NoWhenBranchMatchedException();
        }
        yin.SplitPortraitVideo splitPortraitVideo = (yin.SplitPortraitVideo) yinVar;
        return splitPortraitVideo.l((16383 & 1) != 0 ? splitPortraitVideo.uri : null, (16383 & 2) != 0 ? splitPortraitVideo.videoRotationDegrees : 0, (16383 & 4) != 0 ? splitPortraitVideo.maskThreshold : 0.0f, (16383 & 8) != 0 ? splitPortraitVideo.maskSoftness : 0.0f, (16383 & 16) != 0 ? splitPortraitVideo.layerZ : 0, (16383 & 32) != 0 ? splitPortraitVideo.alpha : 0.0f, (16383 & 64) != 0 ? splitPortraitVideo.offsetXPx : 0.0f, (16383 & 128) != 0 ? splitPortraitVideo.offsetYPx : 0.0f, (16383 & 256) != 0 ? splitPortraitVideo.scale : 0.0f, (16383 & 512) != 0 ? splitPortraitVideo.rotationDeg : 0.0f, (16383 & 1024) != 0 ? splitPortraitVideo.childWidthPx : 0, (16383 & 2048) != 0 ? splitPortraitVideo.childHeightPx : 0, (16383 & 4096) != 0 ? splitPortraitVideo.childLeftPx : 0, (16383 & 8192) != 0 ? splitPortraitVideo.childTopPx : 0, (16383 & 16384) != 0 ? splitPortraitVideo.exportTrack : depthOverlayExportTrack);
    }

    @Nullable
    public final Object g(@NotNull Params params, @NotNull Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateMultiStandaloneExport$export$2(params, null), continuation);
    }

    public final Uri h(dzd.MaskedSlotVideo maskedSlotVideo) {
        Uri portraitUri = (maskedSlotVideo.getDofEnabled() && maskedSlotVideo.getOutlineEffectEnabled() && maskedSlotVideo.getPortraitUri() != null) ? maskedSlotVideo.getPortraitUri() : (!maskedSlotVideo.getDofEnabled() || maskedSlotVideo.getPortraitUri() == null) ? (!maskedSlotVideo.getOutlineEffectEnabled() || maskedSlotVideo.getOutlineFusedUri() == null) ? maskedSlotVideo.getUri() : maskedSlotVideo.getOutlineFusedUri() : maskedSlotVideo.getPortraitUri();
        return portraitUri == null ? maskedSlotVideo.getUri() : portraitUri;
    }

    @NotNull
    public final List<Uri> i(@NotNull Context context, @NotNull List<TemplateImageItem> imageItems, int screenW, int screenH) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(screenW, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(screenH, 1);
        int i = 0;
        TemplatePreviewFrame templatePreviewFrame = new TemplatePreviewFrame("avc-probe", "avc-probe", iCoerceAtLeast, iCoerceAtLeast2, imageItems, imageItems.size() > 1, null, 0L, null, null, null, 1984, null);
        List<TemplateImageItem> list = imageItems;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((TemplateImageItem) it.next()).isVideoSlot() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = i;
        List listE = k1n.e(k1n.a, templatePreviewFrame, iCoerceAtLeast, iCoerceAtLeast2, context, true, null, false, 96, null);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listE.iterator();
        while (it2.hasNext()) {
            dzd dzdVar = (dzd) ((Pair) it2.next()).component2();
            dzd.MaskedSlotVideo maskedSlotVideo = dzdVar instanceof dzd.MaskedSlotVideo ? (dzd.MaskedSlotVideo) dzdVar : null;
            Uri uriH = maskedSlotVideo != null ? a.h(maskedSlotVideo) : null;
            if (uriH != null) {
                arrayList.add(uriH);
            }
        }
        if (arrayList.size() == i2) {
            return arrayList;
        }
        throw new IllegalStateException(("playback uri count=" + arrayList.size() + " videoSlots=" + i2).toString());
    }

    public final GroupClock j(Context context, List<? extends yin> layers, int fps) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = layers.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            yin yinVar = (yin) it.next();
            yin.Video video = yinVar instanceof yin.Video ? (yin.Video) yinVar : null;
            Uri uri = video != null ? video.getUri() : null;
            if (uri != null) {
                arrayList.add(uri);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.isEmpty()) {
            return null;
        }
        List<Uri> list = listDistinct;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Uri uri2 : list) {
            Context context2 = context;
            int i = fps;
            long jA = hho.a.a(context2, uri2, 0L, i);
            if (jA <= 0) {
                throw new IllegalStateException(("video overlay duration unreadable uri=" + uri2).toString());
            }
            arrayList2.add(TuplesKt.to(uri2, Long.valueOf(RangesKt.coerceAtMost(jA, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS))));
            context = context2;
            fps = i;
        }
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            long jLongValue = ((Number) ((Pair) next).getSecond()).longValue();
            do {
                Object next2 = it2.next();
                long jLongValue2 = ((Number) ((Pair) next2).getSecond()).longValue();
                if (jLongValue < jLongValue2) {
                    next = next2;
                    jLongValue = jLongValue2;
                }
            } while (it2.hasNext());
        }
        Pair pair = (Pair) next;
        return new GroupClock((Uri) pair.component1(), ((Number) pair.component2()).longValue());
    }

    public final List<TaggedOverlayExportLayer> k(yin layer, PackLayerAssignment assignment) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        PackLayerComponentId packLayerComponentId = PackLayerComponentId.MULTI_SLOT;
        if (assignment.d(packLayerComponentId)) {
            listCreateListBuilder.add(DepthOverlayExportTrack.BACKGROUND);
        }
        if (assignment.f(packLayerComponentId)) {
            listCreateListBuilder.add(DepthOverlayExportTrack.FOREGROUND);
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        if (listBuild.isEmpty()) {
            throw new IllegalStateException(("MULTI_SLOT assigned but not on any export track assignment=" + assignment).toString());
        }
        List list = listBuild;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TaggedOverlayExportLayer(PackLayerComponentId.MULTI_SLOT, a.f(layer, (DepthOverlayExportTrack) it.next())));
        }
        return arrayList;
    }

    public final yin.Video l(dzd.MaskedSlotVideo maskedSlotVideo, DepthOverlayExportTrack depthOverlayExportTrack, Context context) {
        Uri uriH = h(maskedSlotVideo);
        return new yin.Video(uriH, zn5.a.a(context, uriH), maskedSlotVideo.getLayerZ(), maskedSlotVideo.getAlpha(), 0.0f, 0.0f, 1.0f, 0.0f, maskedSlotVideo.getLayout().getWidthPx(), maskedSlotVideo.getLayout().getHeightPx(), maskedSlotVideo.getLayout().getLeftPx(), maskedSlotVideo.getLayout().getTopPx(), depthOverlayExportTrack, maskedSlotVideo.getForegroundSlotMask(), maskedSlotVideo.getBackgroundSlotMask(), maskedSlotVideo.getTextureWindow(), maskedSlotVideo.getPortraitUri(), maskedSlotVideo.getDofEnabled(), maskedSlotVideo.getOutlineFusedUri(), maskedSlotVideo.getOutlineEffectEnabled(), maskedSlotVideo.getOutlineParams(), maskedSlotVideo.getMaskThreshold(), maskedSlotVideo.getMaskSoftness(), maskedSlotVideo.getClampPanToMask(), maskedSlotVideo.getPortraitOnlySampling(), maskedSlotVideo.getOpaqueInsideSlotMask());
    }

    public final boolean n() {
        return ((Boolean) ur5.b(lo4.managerApi.h()).a(new Function1() { // from class: com.oplus.aiunit.vision.lvm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateMultiStandaloneExport.m((uv5) obj));
            }
        })).booleanValue();
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b%\u0010,R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010!R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b0\u00107R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b.\u0010<\u001a\u0004\b8\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b3\u0010?R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b2\u0010@\u001a\u0004\b5\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b:\u0010E\u001a\u0004\b)\u0010FR\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bG\u0010D¨\u0006H"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$b;", "", "Landroid/content/Context;", "context", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItems", "backplateItems", "referenceItem", "", "screenW", "screenH", "Ljava/io/File;", "outputRoot", "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "packSnapshot", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "overlayBundle", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "overlayPolicy", "", "singleFrameExport", "Lcom/heytap/health/video/model/ExportImageFormat;", "bgImageFormat", "isMultiImage", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILjava/io/File;Lcom/oplus/aiunit/vision/qb7;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;ZLcom/heytap/health/video/model/ExportImageFormat;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "e", "I", "k", "f", "j", "g", "Ljava/io/File;", "()Ljava/io/File;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/qb7;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/qb7;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", CmcdData.STREAM_TYPE_LIVE, "Z", "()Z", "Lcom/heytap/health/video/model/ExportImageFormat;", "()Lcom/heytap/health/video/model/ExportImageFormat;", "n", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport$b, reason: from toString */
    public static final /* data */ class Params {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateImageItem> imageItems;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateImageItem> backplateItems;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateImageItem referenceItem;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int screenW;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int screenH;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final File outputRoot;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportTimeRange timeRange;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplatePackExportSnapshot packSnapshot;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final d.SlotOverlayBundle overlayBundle;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final OverlayScene overlayPolicy;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean singleFrameExport;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final ExportImageFormat bgImageFormat;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean isMultiImage;

        public Params(@NotNull Context context, @NotNull List<TemplateImageItem> imageItems, @NotNull List<TemplateImageItem> backplateItems, @NotNull TemplateImageItem referenceItem, int i, int i2, @NotNull File outputRoot, @NotNull ExportTimeRange timeRange, @NotNull TemplatePackExportSnapshot packSnapshot, @Nullable d.SlotOverlayBundle slotOverlayBundle, @NotNull OverlayScene overlayPolicy, boolean z, @Nullable ExportImageFormat exportImageFormat, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageItems, "imageItems");
            Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
            Intrinsics.checkNotNullParameter(referenceItem, "referenceItem");
            Intrinsics.checkNotNullParameter(outputRoot, "outputRoot");
            Intrinsics.checkNotNullParameter(timeRange, "timeRange");
            Intrinsics.checkNotNullParameter(packSnapshot, "packSnapshot");
            Intrinsics.checkNotNullParameter(overlayPolicy, "overlayPolicy");
            this.context = context;
            this.imageItems = imageItems;
            this.backplateItems = backplateItems;
            this.referenceItem = referenceItem;
            this.screenW = i;
            this.screenH = i2;
            this.outputRoot = outputRoot;
            this.timeRange = timeRange;
            this.packSnapshot = packSnapshot;
            this.overlayBundle = slotOverlayBundle;
            this.overlayPolicy = overlayPolicy;
            this.singleFrameExport = z;
            this.bgImageFormat = exportImageFormat;
            this.isMultiImage = z2;
        }

        @NotNull
        public final List<TemplateImageItem> a() {
            return this.backplateItems;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final ExportImageFormat getBgImageFormat() {
            return this.bgImageFormat;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final List<TemplateImageItem> d() {
            return this.imageItems;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final File getOutputRoot() {
            return this.outputRoot;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return Intrinsics.areEqual(this.context, params.context) && Intrinsics.areEqual(this.imageItems, params.imageItems) && Intrinsics.areEqual(this.backplateItems, params.backplateItems) && Intrinsics.areEqual(this.referenceItem, params.referenceItem) && this.screenW == params.screenW && this.screenH == params.screenH && Intrinsics.areEqual(this.outputRoot, params.outputRoot) && Intrinsics.areEqual(this.timeRange, params.timeRange) && Intrinsics.areEqual(this.packSnapshot, params.packSnapshot) && Intrinsics.areEqual(this.overlayBundle, params.overlayBundle) && this.overlayPolicy == params.overlayPolicy && this.singleFrameExport == params.singleFrameExport && this.bgImageFormat == params.bgImageFormat && this.isMultiImage == params.isMultiImage;
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final d.SlotOverlayBundle getOverlayBundle() {
            return this.overlayBundle;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final OverlayScene getOverlayPolicy() {
            return this.overlayPolicy;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final TemplatePackExportSnapshot getPackSnapshot() {
            return this.packSnapshot;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.context.hashCode() * 31) + this.imageItems.hashCode()) * 31) + this.backplateItems.hashCode()) * 31) + this.referenceItem.hashCode()) * 31) + Integer.hashCode(this.screenW)) * 31) + Integer.hashCode(this.screenH)) * 31) + this.outputRoot.hashCode()) * 31) + this.timeRange.hashCode()) * 31) + this.packSnapshot.hashCode()) * 31;
            d.SlotOverlayBundle slotOverlayBundle = this.overlayBundle;
            int iHashCode2 = (((((iHashCode + (slotOverlayBundle == null ? 0 : slotOverlayBundle.hashCode())) * 31) + this.overlayPolicy.hashCode()) * 31) + Boolean.hashCode(this.singleFrameExport)) * 31;
            ExportImageFormat exportImageFormat = this.bgImageFormat;
            return ((iHashCode2 + (exportImageFormat != null ? exportImageFormat.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMultiImage);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final TemplateImageItem getReferenceItem() {
            return this.referenceItem;
        }

        /* renamed from: j, reason: from getter */
        public final int getScreenH() {
            return this.screenH;
        }

        /* renamed from: k, reason: from getter */
        public final int getScreenW() {
            return this.screenW;
        }

        /* renamed from: l, reason: from getter */
        public final boolean getSingleFrameExport() {
            return this.singleFrameExport;
        }

        @NotNull
        /* renamed from: m, reason: from getter */
        public final ExportTimeRange getTimeRange() {
            return this.timeRange;
        }

        /* renamed from: n, reason: from getter */
        public final boolean getIsMultiImage() {
            return this.isMultiImage;
        }

        @NotNull
        public String toString() {
            return "Params(context=" + this.context + ", imageItems=" + this.imageItems + ", backplateItems=" + this.backplateItems + ", referenceItem=" + this.referenceItem + ", screenW=" + this.screenW + ", screenH=" + this.screenH + ", outputRoot=" + this.outputRoot + ", timeRange=" + this.timeRange + ", packSnapshot=" + this.packSnapshot + ", overlayBundle=" + this.overlayBundle + ", overlayPolicy=" + this.overlayPolicy + ", singleFrameExport=" + this.singleFrameExport + ", bgImageFormat=" + this.bgImageFormat + ", isMultiImage=" + this.isMultiImage + ")";
        }

        public /* synthetic */ Params(Context context, List list, List list2, TemplateImageItem templateImageItem, int i, int i2, File file, ExportTimeRange exportTimeRange, TemplatePackExportSnapshot templatePackExportSnapshot, d.SlotOverlayBundle slotOverlayBundle, OverlayScene overlayScene, boolean z, ExportImageFormat exportImageFormat, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, list, list2, templateImageItem, i, i2, file, exportTimeRange, templatePackExportSnapshot, (i3 & 512) != 0 ? null : slotOverlayBundle, (i3 & 1024) != 0 ? OverlayScene.EXPORT_PACK : overlayScene, (i3 & 2048) != 0 ? false : z, (i3 & 4096) != 0 ? null : exportImageFormat, (i3 & 8192) != 0 ? true : z2);
        }
    }
}
