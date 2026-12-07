package com.heytap.health.watchface.business.creation.category.template.editor.image;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditDofOverlayKind;
import com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment;
import com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment;
import com.heytap.health.watchface.business.creation.category.template.editor.image.widget.BorderPlateView;
import com.heytap.health.watchface.business.creation.category.template.editor.image.widget.OverlaySafetyDetectView;
import com.heytap.health.watchface.business.creation.category.template.editor.image.widget.TopOverlayStackView;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplatePreviewAspectLayout;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.weiget.CoverLimitClampStrategy;
import com.heytap.sporthealth.blib.weiget.MaskedFrameLayout;
import com.heytap.sporthealth.blib.weiget.MimicImageView;
import com.heytap.sporthealth.blib.weiget.ZoomImageView;
import com.oplus.aiunit.vision.CachedContourResult;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.fen;
import com.oplus.aiunit.vision.ftl;
import com.oplus.aiunit.vision.mdn;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.yr6;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0003J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0019\u0010+\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0003J'\u00101\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001bH\u0002¢\u0006\u0004\b1\u00102J/\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001bH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0003J\u0017\u00109\u001a\u00020\u00072\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010<\u001a\u00020\u0007*\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b>\u0010\u0013J\u0017\u0010?\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010\u0013J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010\u0003R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010OR\u0016\u0010\\\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010CR\u0016\u0010^\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010CR\u0016\u0010a\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010`R\u0016\u0010d\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/fragment/BaseEditFragment;", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy;", "o1", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy;", "", "a1", "Y1", "V0", "Landroid/graphics/Bitmap;", "W0", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "U1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "X0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "", "n1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Z", "L1", "q1", "", "x", "y", "k1", "(FF)V", "r1", "t1", "", "viewW", "S1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)V", "s1", "B1", "X1", "Z0", "f1", "e1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", "j1", "scale", "tx", "ty", "N1", "(FFF)V", "editAction", Node.I_TAG, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy;FFF)V", "i1", "Landroid/graphics/Path;", "contourPath", "u1", "(Landroid/graphics/Path;)V", "Landroid/view/View;", "m0", "(Landroid/view/View;)V", "q0", "r0", "onDestroyView", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "borderBackground", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplatePreviewAspectLayout;", TtmlNode.TAG_P, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplatePreviewAspectLayout;", "previewAspect", "Lcom/heytap/sporthealth/blib/weiget/MimicImageView;", "q", "Lcom/heytap/sporthealth/blib/weiget/MimicImageView;", "bgOriginImg", "Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout;", "r", "Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout;", "bgMask", "Lcom/heytap/sporthealth/blib/weiget/ZoomImageView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/sporthealth/blib/weiget/ZoomImageView;", "bgImg", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/BorderPlateView;", "t", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/BorderPlateView;", "borderPlateView", "u", "frontMask", "v", "frontImg", "w", "timeOverlay", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/TopOverlayStackView;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/TopOverlayStackView;", "topOverlayStack", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/OverlaySafetyDetectView;", "overlaySafetyDetect", "Lcom/oplus/aiunit/vision/mdn;", "z", "Lcom/oplus/aiunit/vision/mdn;", "timeContourOverlapChecker", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/Bitmap;", "localComposedTimeOverlay", "Lkotlinx/coroutines/Job;", "B", "Lkotlinx/coroutines/Job;", "overlapCheckJob", "C", "borderPlateBindJob", "Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$OnTransformChangedListener;", "D", "Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$OnTransformChangedListener;", "transformChangedListener", "Landroid/view/View$OnLayoutChangeListener;", ExifInterface.LONGITUDE_EAST, "Landroid/view/View$OnLayoutChangeListener;", "previewLayoutChangeListener", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,677:1\n1#2:678\n774#3:679\n865#3,2:680\n256#4,2:682\n256#4,2:684\n256#4,2:686\n256#4,2:688\n256#4,2:690\n256#4,2:692\n256#4,2:694\n256#4,2:696\n*S KotlinDebug\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment\n*L\n140#1:679\n140#1:680,2\n183#1:682,2\n443#1:684,2\n446#1:686,2\n468#1:688,2\n473#1:690,2\n491#1:692,2\n497#1:694,2\n530#1:696,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageEditFragment extends BaseEditFragment {

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int G = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public Bitmap localComposedTimeOverlay;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public Job overlapCheckJob;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public Job borderPlateBindJob;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public ZoomImageView.OnTransformChangedListener transformChangedListener;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public View.OnLayoutChangeListener previewLayoutChangeListener;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView borderBackground;

    /* renamed from: p, reason: from kotlin metadata */
    public TemplatePreviewAspectLayout previewAspect;

    /* renamed from: q, reason: from kotlin metadata */
    public MimicImageView bgOriginImg;

    /* renamed from: r, reason: from kotlin metadata */
    public MaskedFrameLayout bgMask;

    /* renamed from: s, reason: from kotlin metadata */
    public ZoomImageView bgImg;

    /* renamed from: t, reason: from kotlin metadata */
    public BorderPlateView borderPlateView;

    /* renamed from: u, reason: from kotlin metadata */
    public MaskedFrameLayout frontMask;

    /* renamed from: v, reason: from kotlin metadata */
    public ImageView frontImg;

    /* renamed from: w, reason: from kotlin metadata */
    public ImageView timeOverlay;

    /* renamed from: x, reason: from kotlin metadata */
    public TopOverlayStackView topOverlayStack;

    /* renamed from: y, reason: from kotlin metadata */
    public OverlaySafetyDetectView overlaySafetyDetect;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final mdn timeContourOverlapChecker;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment;", "", "TAG", "Ljava/lang/String;", "", "OVERLAP_CHECK_DEBOUNCE_MS", "J", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ImageEditFragment a() {
            return new ImageEditFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ ZoomImageView i;
        public final /* synthetic */ ImageEditFragment j;

        public b(ZoomImageView zoomImageView, ImageEditFragment imageEditFragment) {
            this.i = zoomImageView;
            this.j = imageEditFragment;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.i.getViewTreeObserver().removeOnPreDrawListener(this);
            if (!this.j.isAdded() || this.i.getWidth() <= 0) {
                return true;
            }
            this.j.X1();
            return true;
        }
    }

    public ImageEditFragment() {
        super(R$layout.watch_face_fragment_media_image_edit);
        this.timeContourOverlapChecker = new mdn();
    }

    public static final Unit A1(ImageEditFragment imageEditFragment, float f, float f2) {
        imageEditFragment.k1(f, f2);
        return Unit.INSTANCE;
    }

    public static final void C1(ImageEditFragment imageEditFragment, ZoomImageView zoomImageView) {
        if (!imageEditFragment.isAdded() || imageEditFragment.o1() == null) {
            return;
        }
        if (zoomImageView.getWidth() > 0) {
            imageEditFragment.X1();
        } else {
            zoomImageView.getViewTreeObserver().addOnPreDrawListener(new b(zoomImageView, imageEditFragment));
        }
    }

    public static final void b1(ImageEditFragment imageEditFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        imageEditFragment.Y1();
    }

    public static final void c1(ImageEditFragment imageEditFragment) {
        imageEditFragment.Y1();
    }

    public static final void v1(ImageEditFragment imageEditFragment, Path it) {
        Intrinsics.checkNotNullParameter(it, "it");
        imageEditFragment.u1(it);
    }

    public static final void z1(ImageEditFragment imageEditFragment, float f, float f2, float f3, int i, int i2) {
        if (i <= 0 || imageEditFragment.o1() == null) {
            return;
        }
        float screenWidth = imageEditFragment.getViewModel().getDeviceInfo().getScreenWidth() / i;
        imageEditFragment.getViewModel().y1(f * screenWidth, f2 * screenWidth, screenWidth * f3);
        imageEditFragment.N1(f, f2, f3);
    }

    public final void B1() {
        final ZoomImageView zoomImageView = this.bgImg;
        if (zoomImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            zoomImageView = null;
        }
        zoomImageView.post(new Runnable() { // from class: com.oplus.aiunit.vision.y0a
            @Override // java.lang.Runnable
            public final void run() {
                ImageEditFragment.C1(this.i, zoomImageView);
            }
        });
    }

    public final void L1(TemplateImageItem item) {
        yr6.a.d("ImageEditFragment", "rebindForItem -> " + item.getWidgetId());
        X0(item);
        MaskedFrameLayout maskedFrameLayout = this.bgMask;
        ZoomImageView zoomImageView = null;
        if (maskedFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgMask");
            maskedFrameLayout = null;
        }
        maskedFrameLayout.setMaskBitmap(W0(item.getBgMask()));
        MaskedFrameLayout maskedFrameLayout2 = this.frontMask;
        if (maskedFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frontMask");
            maskedFrameLayout2 = null;
        }
        maskedFrameLayout2.setMaskBitmap(W0(item.getFgMask()));
        ZoomImageView zoomImageView2 = this.bgImg;
        if (zoomImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            zoomImageView2 = null;
        }
        Bitmap bitmapU1 = U1(item);
        if (bitmapU1 == null) {
            bitmapU1 = item.getOrigin();
        }
        zoomImageView2.setImageBitmap(bitmapU1);
        q1(item);
        MimicImageView mimicImageView = this.bgOriginImg;
        if (mimicImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
            mimicImageView = null;
        }
        mimicImageView.setImageBitmap(item.getOrigin());
        ZoomImageView zoomImageView3 = this.bgImg;
        if (zoomImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            zoomImageView3 = null;
        }
        if (zoomImageView3.getWidth() > 0) {
            ZoomImageView zoomImageView4 = this.bgImg;
            if (zoomImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            } else {
                zoomImageView = zoomImageView4;
            }
            S1(item, zoomImageView.getWidth());
        }
    }

    public final void N1(float scale, float tx, float ty) {
        ImageEditActionStrategy imageEditActionStrategyO1 = o1();
        if (imageEditActionStrategyO1 == null) {
            return;
        }
        R1(imageEditActionStrategyO1, scale, tx, ty);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R1(ImageEditActionStrategy editAction, float scale, float tx, float ty) {
        int i;
        int height;
        OverlaySafetyDetectView overlaySafetyDetectView;
        float f;
        float f2;
        OverlaySafetyDetectView overlaySafetyDetectView2;
        OverlaySafetyDetectView overlaySafetyDetectView3;
        OverlaySafetyDetectView overlaySafetyDetectView4;
        float f3;
        float f4;
        float f5;
        OverlaySafetyDetectView overlaySafetyDetectView5;
        CachedContourResult cachedContour = editAction.getCachedContour();
        SmartTransform cachedSmartLayoutDebug = editAction.getCachedSmartLayoutDebug();
        TemplateTimeState timeState = getViewModel().getTimeState();
        TemplateImageItem value = getViewModel().B0().getValue();
        OverlaySafetyDetectView overlaySafetyDetectView6 = null;
        List<TemplateGuideLine> guideLines = value != null ? value.getGuideLines() : null;
        if (guideLines == null) {
            guideLines = CollectionsKt.emptyList();
        }
        MediaEditDofOverlayKind mediaEditDofOverlayKindP0 = getViewModel().p0();
        boolean z = mediaEditDofOverlayKindP0 == MediaEditDofOverlayKind.Time && timeState != null;
        boolean z2 = (cachedContour != null ? cachedContour.getContourPath() : null) != null;
        boolean z3 = z2 || (z && n1(timeState)) || !guideLines.isEmpty() || cachedSmartLayoutDebug != null;
        float screenWidth = getViewModel().getDeviceInfo().getScreenWidth();
        float screenHeight = getViewModel().getDeviceInfo().getScreenHeight();
        OverlaySafetyDetectView overlaySafetyDetectView7 = this.overlaySafetyDetect;
        if (overlaySafetyDetectView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
            overlaySafetyDetectView7 = null;
        }
        overlaySafetyDetectView7.setVisibility(z3 ? 0 : 8);
        if (!z3) {
            OverlaySafetyDetectView overlaySafetyDetectView8 = this.overlaySafetyDetect;
            if (overlaySafetyDetectView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                overlaySafetyDetectView8 = null;
            }
            overlaySafetyDetectView8.b(null);
            if (z) {
                i1();
                return;
            }
            return;
        }
        if (z2) {
            OverlaySafetyDetectView overlaySafetyDetectView9 = this.overlaySafetyDetect;
            if (overlaySafetyDetectView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                overlaySafetyDetectView9 = null;
            }
            overlaySafetyDetectView9.b(cachedContour);
        } else {
            OverlaySafetyDetectView overlaySafetyDetectView10 = this.overlaySafetyDetect;
            if (overlaySafetyDetectView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                overlaySafetyDetectView10 = null;
            }
            overlaySafetyDetectView10.b(null);
        }
        TemplateImageItem value2 = getViewModel().B0().getValue();
        Bitmap origin = value2 != null ? value2.getOrigin() : null;
        OverlaySafetyDetectView overlaySafetyDetectView11 = this.overlaySafetyDetect;
        if (overlaySafetyDetectView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
            overlaySafetyDetectView11 = null;
        }
        Rect faceRect = cachedSmartLayoutDebug != null ? cachedSmartLayoutDebug.getFaceRect() : null;
        int imageWidth = cachedContour != null ? cachedContour.getImageWidth() : origin != null ? origin.getWidth() : 0;
        if (cachedContour != null) {
            height = cachedContour.getImageHeight();
        } else {
            if (origin == null) {
                i = 0;
                overlaySafetyDetectView11.k(faceRect, imageWidth, i, screenWidth, screenHeight);
                RectF displayAreaRect = cachedSmartLayoutDebug == null ? cachedSmartLayoutDebug.getDisplayAreaRect() : null;
                yr6.a.b("ImageEditFragment", "overlay smartLayout smartLayoutDebugNull=" + (cachedSmartLayoutDebug == null) + " timeSide=" + (cachedSmartLayoutDebug == null ? cachedSmartLayoutDebug.getTimeSide() : null) + " displayAreaRect=" + displayAreaRect + " screenW=" + screenWidth + " screenH=" + screenHeight + " kind=" + mediaEditDofOverlayKindP0);
                overlaySafetyDetectView = this.overlaySafetyDetect;
                if (overlaySafetyDetectView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                    overlaySafetyDetectView = null;
                }
                overlaySafetyDetectView.m(displayAreaRect, screenWidth, screenHeight);
                if (z) {
                    f = screenWidth;
                    f2 = screenHeight;
                    OverlaySafetyDetectView overlaySafetyDetectView12 = this.overlaySafetyDetect;
                    if (overlaySafetyDetectView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                        overlaySafetyDetectView2 = null;
                    } else {
                        overlaySafetyDetectView2 = overlaySafetyDetectView12;
                    }
                    overlaySafetyDetectView2.l(null, null, null, null, f, f2);
                } else {
                    OverlaySafetyDetectView overlaySafetyDetectView13 = this.overlaySafetyDetect;
                    if (overlaySafetyDetectView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                        overlaySafetyDetectView5 = null;
                    } else {
                        overlaySafetyDetectView5 = overlaySafetyDetectView13;
                    }
                    f = screenWidth;
                    f2 = screenHeight;
                    overlaySafetyDetectView5.l(timeState != null ? timeState.getStartX() : null, timeState != null ? timeState.getStartY() : null, timeState != null ? timeState.getWidth() : null, timeState != null ? timeState.getHeight() : null, f, f2);
                }
                float f6 = f;
                float f7 = f2;
                overlaySafetyDetectView3 = this.overlaySafetyDetect;
                if (overlaySafetyDetectView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                    overlaySafetyDetectView3 = null;
                }
                overlaySafetyDetectView3.n(guideLines, f6, f7);
                overlaySafetyDetectView4 = this.overlaySafetyDetect;
                if (overlaySafetyDetectView4 != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                    f5 = scale;
                    f3 = tx;
                    f4 = ty;
                } else {
                    overlaySafetyDetectView6 = overlaySafetyDetectView4;
                    f3 = tx;
                    f4 = ty;
                    f5 = scale;
                }
                overlaySafetyDetectView6.j(f5, f3, f4);
                if (z) {
                    return;
                }
                i1();
                return;
            }
            height = origin.getHeight();
        }
        i = height;
        overlaySafetyDetectView11.k(faceRect, imageWidth, i, screenWidth, screenHeight);
        if (cachedSmartLayoutDebug == null) {
        }
        if (cachedSmartLayoutDebug == null) {
        }
        if (cachedSmartLayoutDebug == null) {
        }
        yr6.a.b("ImageEditFragment", "overlay smartLayout smartLayoutDebugNull=" + (cachedSmartLayoutDebug == null) + " timeSide=" + (cachedSmartLayoutDebug == null ? cachedSmartLayoutDebug.getTimeSide() : null) + " displayAreaRect=" + displayAreaRect + " screenW=" + screenWidth + " screenH=" + screenHeight + " kind=" + mediaEditDofOverlayKindP0);
        overlaySafetyDetectView = this.overlaySafetyDetect;
        if (overlaySafetyDetectView == null) {
        }
        overlaySafetyDetectView.m(displayAreaRect, screenWidth, screenHeight);
        if (z) {
        }
        float f62 = f;
        float f72 = f2;
        overlaySafetyDetectView3 = this.overlaySafetyDetect;
        if (overlaySafetyDetectView3 == null) {
        }
        overlaySafetyDetectView3.n(guideLines, f62, f72);
        overlaySafetyDetectView4 = this.overlaySafetyDetect;
        if (overlaySafetyDetectView4 != null) {
        }
        overlaySafetyDetectView6.j(f5, f3, f4);
        if (z) {
        }
    }

    public final void S1(TemplateImageItem item, int viewW) {
        Integer numValueOf = Integer.valueOf(item.getContentViewWidth());
        ZoomImageView zoomImageView = null;
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        float fIntValue = viewW / (numValueOf != null ? numValueOf.intValue() : getViewModel().getDeviceInfo().getScreenWidth());
        float contentScale = item.getContentScale() * fIntValue;
        float contentTranslateX = item.getContentTranslateX() * fIntValue;
        float contentTranslateY = item.getContentTranslateY() * fIntValue;
        ZoomImageView zoomImageView2 = this.bgImg;
        if (zoomImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
        } else {
            zoomImageView = zoomImageView2;
        }
        zoomImageView.O(contentScale, contentTranslateX, contentTranslateY, false);
        N1(contentScale, contentTranslateX, contentTranslateY);
    }

    public final Bitmap U1(TemplateImageItem item) {
        Bitmap bitmapW0;
        return (!item.getStrokeParams().getEnabled() || (bitmapW0 = W0(item.getBorderDofBitmap())) == null) ? W0(item.getDofBitmap()) : bitmapW0;
    }

    public final void V0() {
        Proto.DeviceInfo deviceInfo = getViewModel().getDeviceInfo();
        TemplatePreviewAspectLayout templatePreviewAspectLayout = this.previewAspect;
        TemplatePreviewAspectLayout templatePreviewAspectLayout2 = null;
        if (templatePreviewAspectLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
            templatePreviewAspectLayout = null;
        }
        templatePreviewAspectLayout.d(deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight(), Integer.valueOf(deviceInfo.getScreenRadius()));
        TemplatePreviewAspectLayout templatePreviewAspectLayout3 = this.previewAspect;
        if (templatePreviewAspectLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
        } else {
            templatePreviewAspectLayout2 = templatePreviewAspectLayout3;
        }
        templatePreviewAspectLayout2.setCirclePreviewEnabled(deviceInfo.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL);
    }

    public final Bitmap W0(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        return bitmap;
    }

    public final void X0(TemplateImageItem item) {
        Job job = this.borderPlateBindJob;
        BorderPlateView borderPlateView = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        List<TemplateImageItem> listY0 = getViewModel().y0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listY0) {
            if (!Intrinsics.areEqual(((TemplateImageItem) obj).getWidgetId(), item.getWidgetId())) {
                arrayList.add(obj);
            }
        }
        Bitmap bitmapW0 = W0(item.getBgMask());
        Bitmap bitmapW02 = W0(item.getBorder());
        int screenWidth = getViewModel().getDeviceInfo().getScreenWidth();
        int screenHeight = getViewModel().getDeviceInfo().getScreenHeight();
        if (arrayList.isEmpty() && bitmapW02 == null && bitmapW0 == null) {
            BorderPlateView borderPlateView2 = this.borderPlateView;
            if (borderPlateView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderPlateView");
            } else {
                borderPlateView = borderPlateView2;
            }
            borderPlateView.e();
        } else {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            this.borderPlateBindJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageEditFragment$bindBorderPlate$1(this, bitmapW0, item, bitmapW02, screenWidth, screenHeight, arrayList, null), 3, null);
        }
    }

    public final void X1() {
        if (!isAdded() || o1() == null) {
            return;
        }
        ZoomImageView zoomImageView = this.bgImg;
        ZoomImageView zoomImageView2 = null;
        if (zoomImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            zoomImageView = null;
        }
        if (zoomImageView.getWidth() <= 0) {
            return;
        }
        ZoomImageView zoomImageView3 = this.bgImg;
        if (zoomImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
        } else {
            zoomImageView2 = zoomImageView3;
        }
        Triple<Float, Float, Float> transform = zoomImageView2.getTransform();
        N1(transform.component1().floatValue(), transform.component2().floatValue(), transform.component3().floatValue());
    }

    public final void Y1() {
        TemplatePreviewAspectLayout templatePreviewAspectLayout;
        if (this.bgOriginImg == null || (templatePreviewAspectLayout = this.previewAspect) == null) {
            return;
        }
        MimicImageView mimicImageView = null;
        if (templatePreviewAspectLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
            templatePreviewAspectLayout = null;
        }
        Object parent = templatePreviewAspectLayout.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null && view.getWidth() > 0) {
            TemplatePreviewAspectLayout templatePreviewAspectLayout2 = this.previewAspect;
            if (templatePreviewAspectLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
                templatePreviewAspectLayout2 = null;
            }
            if (templatePreviewAspectLayout2.getWidth() <= 0) {
                return;
            }
            TemplatePreviewAspectLayout templatePreviewAspectLayout3 = this.previewAspect;
            if (templatePreviewAspectLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
                templatePreviewAspectLayout3 = null;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(templatePreviewAspectLayout3.getLeft(), 0);
            int width = view.getWidth();
            TemplatePreviewAspectLayout templatePreviewAspectLayout4 = this.previewAspect;
            if (templatePreviewAspectLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
                templatePreviewAspectLayout4 = null;
            }
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(width - templatePreviewAspectLayout4.getRight(), 0);
            MimicImageView mimicImageView2 = this.bgOriginImg;
            if (mimicImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
                mimicImageView2 = null;
            }
            int paddingTop = mimicImageView2.getPaddingTop();
            MimicImageView mimicImageView3 = this.bgOriginImg;
            if (mimicImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
                mimicImageView3 = null;
            }
            int paddingBottom = mimicImageView3.getPaddingBottom();
            MimicImageView mimicImageView4 = this.bgOriginImg;
            if (mimicImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
                mimicImageView4 = null;
            }
            if (iCoerceAtLeast == mimicImageView4.getPaddingStart()) {
                MimicImageView mimicImageView5 = this.bgOriginImg;
                if (mimicImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
                    mimicImageView5 = null;
                }
                if (iCoerceAtLeast2 == mimicImageView5.getPaddingEnd()) {
                    return;
                }
            }
            MimicImageView mimicImageView6 = this.bgOriginImg;
            if (mimicImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
            } else {
                mimicImageView = mimicImageView6;
            }
            mimicImageView.setPaddingRelative(iCoerceAtLeast, paddingTop, iCoerceAtLeast2, paddingBottom);
        }
    }

    public final void Z0() {
        j1();
        ImageView imageView = null;
        if (W0(getViewModel().getOverlayTimeBitmap()) != null) {
            ImageView imageView2 = this.timeOverlay;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
                imageView2 = null;
            }
            imageView2.setImageBitmap(getViewModel().getOverlayTimeBitmap());
            ImageView imageView3 = this.timeOverlay;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(0);
        } else if (W0(getViewModel().getOverlayTextBitmap()) != null) {
            ImageView imageView4 = this.timeOverlay;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
                imageView4 = null;
            }
            imageView4.setImageBitmap(getViewModel().getOverlayTextBitmap());
            ImageView imageView5 = this.timeOverlay;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
            } else {
                imageView = imageView5;
            }
            imageView.setVisibility(0);
        } else {
            e1(getViewModel().getTimeState());
        }
        B1();
    }

    public final void a1() {
        View.OnLayoutChangeListener onLayoutChangeListener = this.previewLayoutChangeListener;
        TemplatePreviewAspectLayout templatePreviewAspectLayout = null;
        if (onLayoutChangeListener != null) {
            TemplatePreviewAspectLayout templatePreviewAspectLayout2 = this.previewAspect;
            if (templatePreviewAspectLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
                templatePreviewAspectLayout2 = null;
            }
            templatePreviewAspectLayout2.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.t0a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ImageEditFragment.b1(this.i, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.previewLayoutChangeListener = onLayoutChangeListener2;
        TemplatePreviewAspectLayout templatePreviewAspectLayout3 = this.previewAspect;
        if (templatePreviewAspectLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
            templatePreviewAspectLayout3 = null;
        }
        templatePreviewAspectLayout3.addOnLayoutChangeListener(onLayoutChangeListener2);
        TemplatePreviewAspectLayout templatePreviewAspectLayout4 = this.previewAspect;
        if (templatePreviewAspectLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
        } else {
            templatePreviewAspectLayout = templatePreviewAspectLayout4;
        }
        templatePreviewAspectLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.u0a
            @Override // java.lang.Runnable
            public final void run() {
                ImageEditFragment.c1(this.i);
            }
        });
    }

    public final void e1(TemplateTimeState timeState) {
        int screenWidth = getViewModel().getDeviceInfo().getScreenWidth();
        int screenHeight = getViewModel().getDeviceInfo().getScreenHeight();
        ImageView imageView = null;
        if (timeState == null) {
            ImageView imageView2 = this.timeOverlay;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
                imageView2 = null;
            }
            imageView2.setImageBitmap(null);
            ImageView imageView3 = this.timeOverlay;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(8);
            return;
        }
        Bitmap bitmapA = fen.a.a(timeState, screenWidth, screenHeight);
        this.localComposedTimeOverlay = bitmapA;
        ImageView imageView4 = this.timeOverlay;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
            imageView4 = null;
        }
        imageView4.setImageBitmap(bitmapA);
        ImageView imageView5 = this.timeOverlay;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
        } else {
            imageView = imageView5;
        }
        imageView.setVisibility(bitmapA != null ? 0 : 8);
    }

    public final void f1() {
        TopOverlayStackView topOverlayStackView = this.topOverlayStack;
        if (topOverlayStackView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topOverlayStack");
            topOverlayStackView = null;
        }
        topOverlayStackView.setBitmaps(getViewModel().x0());
    }

    public final void i1() {
        if (!isAdded() || getView() == null || isDetached() || !getViewModel().getSupportDofRaw()) {
            return;
        }
        Job job = this.overlapCheckJob;
        if (job == null || !job.isActive()) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            this.overlapCheckJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageEditFragment$checkTimeContourOverlap$1(this, null), 3, null);
        }
    }

    public final void j1() {
        Bitmap bitmap = this.localComposedTimeOverlay;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.localComposedTimeOverlay = null;
    }

    public final void k1(float x, float y) {
        TemplateImageItem value;
        if (!isAdded() || getView() == null || isDetached() || (value = getViewModel().B0().getValue()) == null || value.isVideoSlot()) {
            return;
        }
        BorderPlateView borderPlateView = this.borderPlateView;
        OverlaySafetyDetectView overlaySafetyDetectView = null;
        if (borderPlateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPlateView");
            borderPlateView = null;
        }
        String strH = borderPlateView.h(x, y);
        if (strH == null) {
            OverlaySafetyDetectView overlaySafetyDetectView2 = this.overlaySafetyDetect;
            if (overlaySafetyDetectView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
            } else {
                overlaySafetyDetectView = overlaySafetyDetectView2;
            }
            strH = overlaySafetyDetectView.c(x, y);
            if (strH == null) {
                return;
            }
        }
        if (Intrinsics.areEqual(strH, value.getWidgetId())) {
            return;
        }
        yr6.a.d("ImageEditFragment", "handlePreviewTap switch to " + strH + " at (" + x + Consistents.SPLIT_DOS + y + ")");
        getViewModel().p1(strH);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public void m0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        View viewFindViewById = view.findViewById(R$id.preview_aspect);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.previewAspect = (TemplatePreviewAspectLayout) viewFindViewById;
        V0();
        View viewFindViewById2 = view.findViewById(R$id.bg_origin_img);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bgOriginImg = (MimicImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.bg_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bgMask = (MaskedFrameLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.bg_img);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.bgImg = (ZoomImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.border_plate_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.borderPlateView = (BorderPlateView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.front_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.frontMask = (MaskedFrameLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.front_img);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.frontImg = (ImageView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.time_overlay_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.timeOverlay = (ImageView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.top_overlay_stack);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.topOverlayStack = (TopOverlayStackView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R$id.overlay_safety_detect_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.overlaySafetyDetect = (OverlaySafetyDetectView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(R$id.border_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.borderBackground = (ImageView) viewFindViewById11;
        ImageView imageView = this.timeOverlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeOverlay");
            imageView = null;
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        a1();
    }

    public final boolean n1(TemplateTimeState timeState) {
        Float width;
        if (timeState == null || (width = timeState.getWidth()) == null) {
            return false;
        }
        float fFloatValue = width.floatValue();
        Float height = timeState.getHeight();
        if (height != null) {
            return timeState.getStartX() != null && timeState.getStartY() != null && fFloatValue > 0.0f && height.floatValue() > 0.0f;
        }
        return false;
    }

    public final ImageEditActionStrategy o1() {
        vnb mediaStrategy = getViewModel().getMediaStrategy();
        if (mediaStrategy instanceof ImageEditActionStrategy) {
            return (ImageEditActionStrategy) mediaStrategy;
        }
        return null;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        TemplatePreviewAspectLayout templatePreviewAspectLayout;
        ZoomImageView zoomImageView;
        OverlaySafetyDetectView overlaySafetyDetectView = this.overlaySafetyDetect;
        TopOverlayStackView topOverlayStackView = null;
        if (overlaySafetyDetectView != null) {
            if (overlaySafetyDetectView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                overlaySafetyDetectView = null;
            }
            overlaySafetyDetectView.setOnSafetyDetectListener(null);
        }
        ZoomImageView.OnTransformChangedListener onTransformChangedListener = this.transformChangedListener;
        if (onTransformChangedListener != null && (zoomImageView = this.bgImg) != null) {
            if (zoomImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
                zoomImageView = null;
            }
            zoomImageView.removeOnTransformChangedListener(onTransformChangedListener);
        }
        this.transformChangedListener = null;
        ZoomImageView zoomImageView2 = this.bgImg;
        if (zoomImageView2 != null) {
            if (zoomImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
                zoomImageView2 = null;
            }
            zoomImageView2.setOnTap(null);
        }
        View.OnLayoutChangeListener onLayoutChangeListener = this.previewLayoutChangeListener;
        if (onLayoutChangeListener != null && (templatePreviewAspectLayout = this.previewAspect) != null) {
            if (templatePreviewAspectLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewAspect");
                templatePreviewAspectLayout = null;
            }
            templatePreviewAspectLayout.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.previewLayoutChangeListener = null;
        Job job = this.overlapCheckJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.overlapCheckJob = null;
        Job job2 = this.borderPlateBindJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.borderPlateBindJob = null;
        j1();
        BorderPlateView borderPlateView = this.borderPlateView;
        if (borderPlateView != null) {
            if (borderPlateView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderPlateView");
                borderPlateView = null;
            }
            borderPlateView.e();
        }
        TopOverlayStackView topOverlayStackView2 = this.topOverlayStack;
        if (topOverlayStackView2 != null) {
            if (topOverlayStackView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topOverlayStack");
            } else {
                topOverlayStackView = topOverlayStackView2;
            }
            topOverlayStackView.a();
        }
        super.onDestroyView();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public void q0(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Z0();
        f1();
        Bitmap backgroundBitmap = getViewModel().getBackgroundBitmap();
        ZoomImageView zoomImageView = null;
        if (backgroundBitmap != null) {
            ImageView imageView = this.borderBackground;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderBackground");
                imageView = null;
            }
            imageView.setVisibility(0);
            ImageView imageView2 = this.borderBackground;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderBackground");
                imageView2 = null;
            }
            imageView2.setImageBitmap(backgroundBitmap);
        }
        if (getViewModel().p0() != MediaEditDofOverlayKind.Empty) {
            OverlaySafetyDetectView overlaySafetyDetectView = this.overlaySafetyDetect;
            if (overlaySafetyDetectView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
                overlaySafetyDetectView = null;
            }
            overlaySafetyDetectView.setOnSafetyDetectListener(new OverlaySafetyDetectView.b() { // from class: com.oplus.aiunit.vision.v0a
                @Override // com.heytap.health.watchface.business.creation.category.template.editor.image.widget.OverlaySafetyDetectView.b
                public final void a(Path path) {
                    ImageEditFragment.v1(this.a, path);
                }
            });
        }
        ZoomImageView.OnTransformChangedListener onTransformChangedListener = this.transformChangedListener;
        if (onTransformChangedListener != null) {
            ZoomImageView zoomImageView2 = this.bgImg;
            if (zoomImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
                zoomImageView2 = null;
            }
            zoomImageView2.removeOnTransformChangedListener(onTransformChangedListener);
        }
        ZoomImageView.OnTransformChangedListener onTransformChangedListener2 = new ZoomImageView.OnTransformChangedListener() { // from class: com.oplus.aiunit.vision.w0a
            @Override // com.heytap.sporthealth.blib.weiget.ZoomImageView.OnTransformChangedListener
            public final void a(float f, float f2, float f3, int i, int i2) {
                ImageEditFragment.z1(this.a, f, f2, f3, i, i2);
            }
        };
        this.transformChangedListener = onTransformChangedListener2;
        ZoomImageView zoomImageView3 = this.bgImg;
        if (zoomImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            zoomImageView3 = null;
        }
        zoomImageView3.addOnTransformChangedListener(onTransformChangedListener2);
        if (getViewModel().y0().size() > 1) {
            ZoomImageView zoomImageView4 = this.bgImg;
            if (zoomImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            } else {
                zoomImageView = zoomImageView4;
            }
            zoomImageView.setOnTap(new Function2() { // from class: com.oplus.aiunit.vision.x0a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ImageEditFragment.A1(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            });
        }
        t1();
        s1();
        r1();
        B1();
    }

    public final void q1(TemplateImageItem item) {
        if (item.isVideoSlot()) {
            return;
        }
        ImageEditActionStrategy imageEditActionStrategyO1 = o1();
        ZoomImageView zoomImageView = null;
        if (imageEditActionStrategyO1 == null) {
            ZoomImageView zoomImageView2 = this.bgImg;
            if (zoomImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            } else {
                zoomImageView = zoomImageView2;
            }
            zoomImageView.B();
            return;
        }
        MaskOpaqueBounds cachedBgMaskOpaqueBounds = imageEditActionStrategyO1.getCachedBgMaskOpaqueBounds();
        if (!item.isCoop()) {
            if (cachedBgMaskOpaqueBounds == null) {
                ZoomImageView zoomImageView3 = this.bgImg;
                if (zoomImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgImg");
                } else {
                    zoomImageView = zoomImageView3;
                }
                zoomImageView.B();
                return;
            }
            ZoomImageView zoomImageView4 = this.bgImg;
            if (zoomImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            } else {
                zoomImageView = zoomImageView4;
            }
            zoomImageView.setClampStrategy(new CoverLimitClampStrategy(cachedBgMaskOpaqueBounds.getRect(), cachedBgMaskOpaqueBounds.getWidth(), cachedBgMaskOpaqueBounds.getHeight(), null, 8, null));
            return;
        }
        SmartTransform cachedSmartLayoutDebug = imageEditActionStrategyO1.getCachedSmartLayoutDebug();
        Float subjectCenterX = cachedSmartLayoutDebug != null ? cachedSmartLayoutDebug.getSubjectCenterX() : null;
        Float subjectCenterY = cachedSmartLayoutDebug != null ? cachedSmartLayoutDebug.getSubjectCenterY() : null;
        Float minScale = cachedSmartLayoutDebug != null ? cachedSmartLayoutDebug.getMinScale() : null;
        Float maxScale = cachedSmartLayoutDebug != null ? cachedSmartLayoutDebug.getMaxScale() : null;
        MaskOpaqueBounds cachedFgMaskOpaqueBounds = item.getDofEnabled() ? imageEditActionStrategyO1.getCachedFgMaskOpaqueBounds() : cachedBgMaskOpaqueBounds;
        if (subjectCenterX == null || Math.abs(subjectCenterX.floatValue()) > Float.MAX_VALUE || subjectCenterY == null || Math.abs(subjectCenterY.floatValue()) > Float.MAX_VALUE || minScale == null || Math.abs(minScale.floatValue()) > Float.MAX_VALUE || minScale.floatValue() <= 0.0f || maxScale == null || Math.abs(maxScale.floatValue()) > Float.MAX_VALUE || maxScale.floatValue() < minScale.floatValue() || cachedFgMaskOpaqueBounds == null || cachedFgMaskOpaqueBounds.getWidth() <= 0 || cachedFgMaskOpaqueBounds.getHeight() <= 0 || Math.abs(cachedFgMaskOpaqueBounds.getRect().left) > Float.MAX_VALUE || Math.abs(cachedFgMaskOpaqueBounds.getRect().top) > Float.MAX_VALUE || Math.abs(cachedFgMaskOpaqueBounds.getRect().right) > Float.MAX_VALUE || Math.abs(cachedFgMaskOpaqueBounds.getRect().bottom) > Float.MAX_VALUE || cachedFgMaskOpaqueBounds.getRect().isEmpty()) {
            if (cachedBgMaskOpaqueBounds == null) {
                ZoomImageView zoomImageView5 = this.bgImg;
                if (zoomImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgImg");
                } else {
                    zoomImageView = zoomImageView5;
                }
                zoomImageView.B();
                return;
            }
            ZoomImageView zoomImageView6 = this.bgImg;
            if (zoomImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgImg");
            } else {
                zoomImageView = zoomImageView6;
            }
            zoomImageView.setClampStrategy(new CoverLimitClampStrategy(cachedBgMaskOpaqueBounds.getRect(), cachedBgMaskOpaqueBounds.getWidth(), cachedBgMaskOpaqueBounds.getHeight(), null, 8, null));
            return;
        }
        Integer numValueOf = Integer.valueOf(item.getContentViewWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : getViewModel().getDeviceInfo().getScreenWidth();
        ZoomImageView zoomImageView7 = this.bgImg;
        if (zoomImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
        } else {
            zoomImageView = zoomImageView7;
        }
        Intrinsics.checkNotNull(subjectCenterX);
        float fFloatValue = subjectCenterX.floatValue();
        Intrinsics.checkNotNull(subjectCenterY);
        float fFloatValue2 = subjectCenterY.floatValue();
        Intrinsics.checkNotNull(minScale);
        float fFloatValue3 = minScale.floatValue();
        Intrinsics.checkNotNull(maxScale);
        float fFloatValue4 = maxScale.floatValue();
        Intrinsics.checkNotNull(cachedFgMaskOpaqueBounds);
        zoomImageView.setClampStrategy(new ftl(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, cachedFgMaskOpaqueBounds.getRect(), cachedFgMaskOpaqueBounds.getWidth(), cachedFgMaskOpaqueBounds.getHeight(), iIntValue));
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public void r0(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isVideoSlot()) {
            yr6.a.b("ImageEditFragment", "onTemplateItemChange ignore video slot");
            return;
        }
        Bitmap bitmapU1 = U1(item);
        yr6 yr6Var = yr6.a;
        yr6Var.b("ImageEditFragment", "onTemplateItemChange dofEnabled=" + item.getDofEnabled() + " foregroundBitmap=" + yr6Var.a(bitmapU1));
        ZoomImageView zoomImageView = null;
        if (item.getDofEnabled()) {
            MaskedFrameLayout maskedFrameLayout = this.frontMask;
            if (maskedFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frontMask");
                maskedFrameLayout = null;
            }
            maskedFrameLayout.setVisibility(0);
            ImageView imageView = this.frontImg;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frontImg");
                imageView = null;
            }
            imageView.setImageBitmap(bitmapU1);
        } else {
            MaskedFrameLayout maskedFrameLayout2 = this.frontMask;
            if (maskedFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frontMask");
                maskedFrameLayout2 = null;
            }
            maskedFrameLayout2.setVisibility(8);
        }
        if (item.getCutoutEnabled()) {
            MaskedFrameLayout maskedFrameLayout3 = this.bgMask;
            if (maskedFrameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgMask");
                maskedFrameLayout3 = null;
            }
            maskedFrameLayout3.setFillColor(otm.a.c(item.getBgColor()));
            if (bitmapU1 != null) {
                MimicImageView mimicImageView = this.bgOriginImg;
                if (mimicImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
                    mimicImageView = null;
                }
                mimicImageView.setImageBitmap(bitmapU1);
            }
        } else {
            Bitmap origin = item.getOrigin();
            if (origin != null) {
                MimicImageView mimicImageView2 = this.bgOriginImg;
                if (mimicImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgOriginImg");
                    mimicImageView2 = null;
                }
                mimicImageView2.setImageBitmap(origin);
            }
            MaskedFrameLayout maskedFrameLayout4 = this.bgMask;
            if (maskedFrameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgMask");
                maskedFrameLayout4 = null;
            }
            maskedFrameLayout4.setFillColor(null);
        }
        ZoomImageView zoomImageView2 = this.bgImg;
        if (zoomImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgImg");
        } else {
            zoomImageView = zoomImageView2;
        }
        if (bitmapU1 == null) {
            bitmapU1 = item.getOrigin();
        }
        zoomImageView.setImageBitmap(bitmapU1);
        B1();
    }

    public final void r1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageEditFragment$observeMainItemSwitch$1(this, null), 3, null);
    }

    public final void s1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageEditFragment$observeOverlayRefreshTriggers$1(this, null), 3, null);
    }

    public final void t1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImageEditFragment$observeTransform$1(this, null), 3, null);
    }

    public final void u1(Path contourPath) {
        i1();
    }
}
