package com.heytap.health.watchface.business.creation.category.template.editor.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.model.PlayerPresentationShape;
import com.heytap.health.video.model.VerticalGravity;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.VideoCoverStrokeMeta;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.CoopSubjectDebugView;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditChromeOverlayController;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditPreviewCoordinator;
import com.heytap.health.watchface.business.creation.category.template.editor.video.save.VideoEditSaveUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.BRingLayout;
import com.oplus.aiunit.vision.EditVideoMultiContext;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.VideoEditPreviewState;
import com.oplus.aiunit.vision.VideoEditSaveParams;
import com.oplus.aiunit.vision.b84;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.fzm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j1p;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.kob;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.ogo;
import com.oplus.aiunit.vision.qgo;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qtm;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.vy0;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wgo;
import com.oplus.aiunit.vision.yeo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  \u00012\u00020\u00012\u00020\u0002:\u0002¡\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J(\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0004J6\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\r2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0&H\u0082@¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u00020\b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106J\"\u00109\u001a\u0004\u0018\u00010\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\rH\u0082@¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J-\u0010@\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000202\u0018\u00010?2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\u0004J\u0019\u0010C\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bC\u0010/J\u0019\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u0019H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020'H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010K\u001a\u00020'H\u0002¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020\bH\u0002¢\u0006\u0004\bO\u0010\u0004J\u001f\u0010T\u001a\u00020S2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\rH\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0002H\u0014¢\u0006\u0004\bV\u0010WJ!\u0010[\u001a\u00020\b2\u0006\u0010X\u001a\u00020\u00132\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J\u0013\u0010]\u001a\u00020\b*\u00020\u0013H\u0016¢\u0006\u0004\b]\u0010\u0016J\u0017\u0010^\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b^\u0010/J\u0017\u0010_\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b_\u0010/J\u001f\u0010c\u001a\u00020\r2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0014¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0004J\u000f\u0010f\u001a\u00020\bH\u0016¢\u0006\u0004\bf\u0010\u0004J\u000f\u0010g\u001a\u00020\bH\u0016¢\u0006\u0004\bg\u0010\u0004R\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010jR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0085\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010fR\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0082\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010\u0082\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0082\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009c\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/fragment/BaseEditFragment;", "Lcom/oplus/aiunit/vision/ogo;", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "u1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "J2", "K2", "E2", "item", "", "targetEnabled", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "o1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLcom/oplus/aiunit/vision/nsh;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "root", "A1", "(Landroid/view/View;)V", "v1", "z2", "", "widthPx", "heightPx", "Lcom/oplus/aiunit/vision/hpe;", "spec", "Landroid/graphics/Path;", "q1", "(IILcom/oplus/aiunit/vision/hpe;)Landroid/graphics/Path;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "n2", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "H2", "dofEnabled", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/ic4;", "onSyncCrop", "Lcom/oplus/aiunit/vision/sgo;", "s1", "(Lcom/oplus/aiunit/vision/nsh;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p2", "rawItem", "L2", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "Z1", "()Z", "", "x", "y", "t2", "(FF)V", "outgoing", "readLiveCrop", "M2", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "widgetId", "R0", "(Ljava/lang/String;)Z", "Lkotlin/Pair;", "m2", "(FF)Lkotlin/Pair;", "z1", "B2", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "h2", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "deviceWidth", "deviceHeight", "S2", "(II)V", "crop", "x2", "(Lcom/oplus/aiunit/vision/ic4;)V", "O2", "s2", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "isMulti", "Lcom/oplus/aiunit/vision/p4h;", "r1", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Z)Lcom/oplus/aiunit/vision/p4h;", "t0", "()Lcom/oplus/aiunit/vision/ogo;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m0", "q0", "r0", "Lcom/oplus/aiunit/vision/mob;", "old", "new", "n0", "(Lcom/oplus/aiunit/vision/mob;Lcom/oplus/aiunit/vision/mob;)Z", "onDestroyView", "I", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/widget/FrameLayout;", "o", "Landroid/widget/FrameLayout;", "previewHost", TtmlNode.TAG_P, "previewContainer", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditPreviewCoordinator;", "q", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditPreviewCoordinator;", "coordinator", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController;", "r", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController;", "timeOverlayController", "Lcom/oplus/aiunit/vision/fzm;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/fzm;", "gestureHandler", "t", "Lcom/oplus/aiunit/vision/ic4;", "pendingVideoCropOnGestureEnd", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator;", "u", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator;", "videoStrokeApplyCoordinator", "v", "Ljava/lang/String;", "mediaReplaceSuspendedRenderKey", "w", "focusGen", "presentedWidgetId", "focusSwitchTargetWidgetId", "z", "Z", "acceptPreviewWrites", "Lcom/oplus/aiunit/vision/vy0;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/vy0;", "bRingBorderView", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/CoopSubjectDebugView;", "B", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/CoopSubjectDebugView;", "coopSubjectDebugView", "C", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "coopDebugMeta", "D", "coopDebugMetaKey", "Landroid/view/View$OnLayoutChangeListener;", ExifInterface.LONGITUDE_EAST, "Landroid/view/View$OnLayoutChangeListener;", "previewHostRelayoutListener", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy;", "t1", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy;", "videoStrategy", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1024:1\n351#2,11:1025\n1#3:1036\n1563#4:1037\n1634#4,3:1038\n295#4,2:1041\n*S KotlinDebug\n*F\n+ 1 VideoEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment\n*L\n295#1:1025,11\n837#1:1037\n837#1:1038,3\n348#1:1041,2\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditFragment extends BaseEditFragment implements ogo {

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int G = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public vy0 bRingBorderView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public CoopSubjectDebugView coopSubjectDebugView;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public VideoCoverStrokeMeta coopDebugMeta;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public String coopDebugMetaKey;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final View.OnLayoutChangeListener previewHostRelayoutListener;

    /* renamed from: o, reason: from kotlin metadata */
    public FrameLayout previewHost;

    /* renamed from: p, reason: from kotlin metadata */
    public FrameLayout previewContainer;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public VideoEditPreviewCoordinator coordinator;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public VideoEditChromeOverlayController timeOverlayController;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public fzm gestureHandler;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public ic4 pendingVideoCropOnGestureEnd;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final VideoStrokeApplyCoordinator videoStrokeApplyCoordinator;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public String mediaReplaceSuspendedRenderKey;

    /* renamed from: w, reason: from kotlin metadata */
    public int focusGen;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public String presentedWidgetId;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public String focusSwitchTargetWidgetId;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean acceptPreviewWrites;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment;", "", "TAG", "Ljava/lang/String;", "", "B_RING_HORIZONTAL_MARGIN_DP", UserInfo.SEX_FEMALE, "B_RING_TOP_MARGIN_DP", "B_RING_MAX_DISPLAY_WIDTH_DP", "A_RING_ALPHA", "B_RING_ALPHA", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VideoEditFragment a() {
            return new VideoEditFragment();
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function2<Boolean, Boolean, Unit> {
        public final /* synthetic */ TemplateImageItem j;
        public final /* synthetic */ CancellableContinuation<TemplateImageItem> k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TemplateImageItem templateImageItem, CancellableContinuation<? super TemplateImageItem> cancellableContinuation) {
            this.j = templateImageItem;
            this.k = cancellableContinuation;
        }

        public final void a(boolean z, boolean z2) {
            TemplateImageItem value = VideoEditFragment.this.getViewModel().B0().getValue();
            if (value == null) {
                value = this.j;
            }
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, z, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
            if (this.k.isActive()) {
                this.k.resumeWith(Result.m4889constructorimpl(templateImageItemCopy$default));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
            a(bool.booleanValue(), bool2.booleanValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditFragment$c", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "", "percent", "", "e", "(I)V", "errorCode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Integer;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "", "maskPath", "c", "(Ljava/lang/String;)V", "fusedPath", "Lcom/oplus/aiunit/vision/s98;", "fusionMode", "videoContentKey", "b", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;Ljava/lang/String;)V", "d", "()V", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "f", "(II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "pendingPortraitMaskPath", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements TemplateEditPreviewController.a {

        /* renamed from: a, reason: from kotlin metadata */
        public String pendingPortraitMaskPath;

        public c() {
        }

        public static final TemplateImageItem o(String str, TemplateImageItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return TemplateImageItem.copy$default(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, str, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -131073, 3, null);
        }

        public static final TemplateImageItem p(c cVar, String str, s98 s98Var, String str2, TemplateImageItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            wgo wgoVar = wgo.a;
            String videoMaskUri = cVar.pendingPortraitMaskPath;
            if (videoMaskUri == null && (videoMaskUri = it.getVideoMaskUri()) == null) {
                videoMaskUri = "";
            }
            return TemplateImageItem.copy$default(wgoVar.b(it, videoMaskUri, str, s98Var, str2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, true, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        }

        public static final TemplateImageItem q(VideoEditFragment videoEditFragment, TemplateImageItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Pair<Integer, Integer> pairA = erm.a.A(it, videoEditFragment.getViewModel().getDeviceInfo().getScreenWidth(), videoEditFragment.getViewModel().getDeviceInfo().getScreenHeight());
            int iIntValue = pairA.component1().intValue();
            int iIntValue2 = pairA.component2().intValue();
            return (it.getContentViewWidth() == iIntValue && it.getContentViewHeight() == iIntValue2) ? it : TemplateImageItem.copy$default(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, iIntValue, iIntValue2, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -193, 3, null);
        }

        public static final TemplateImageItem r(TemplateImageItem templateImageItem, TemplateImageItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return templateImageItem;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void b(final String fusedPath, final s98 fusionMode, final String videoContentKey) {
            Intrinsics.checkNotNullParameter(fusedPath, "fusedPath");
            Intrinsics.checkNotNullParameter(fusionMode, "fusionMode");
            VideoEditFragment videoEditFragment = VideoEditFragment.this;
            TemplateImageItem value = videoEditFragment.getViewModel().B0().getValue();
            if (videoEditFragment.R0(value != null ? value.getWidgetId() : null)) {
                VideoEditFragment.this.getViewModel().x1(new Function1() { // from class: com.oplus.aiunit.vision.bgo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VideoEditFragment.c.p(this.i, fusedPath, fusionMode, videoContentKey, (TemplateImageItem) obj);
                    }
                });
                this.pendingPortraitMaskPath = null;
            }
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void c(final String maskPath) {
            Intrinsics.checkNotNullParameter(maskPath, "maskPath");
            VideoEditFragment videoEditFragment = VideoEditFragment.this;
            TemplateImageItem value = videoEditFragment.getViewModel().B0().getValue();
            if (videoEditFragment.R0(value != null ? value.getWidgetId() : null)) {
                this.pendingPortraitMaskPath = maskPath;
                VideoEditFragment.this.getViewModel().x1(new Function1() { // from class: com.oplus.aiunit.vision.zfo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VideoEditFragment.c.o(maskPath, (TemplateImageItem) obj);
                    }
                });
            }
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void d() {
            TemplateImageItem value = VideoEditFragment.this.getViewModel().B0().getValue();
            if (VideoEditFragment.this.R0(value != null ? value.getWidgetId() : null)) {
                VideoEditFragment.this.presentedWidgetId = value != null ? value.getWidgetId() : null;
                VideoEditPreviewCoordinator videoEditPreviewCoordinator = VideoEditFragment.this.coordinator;
                if (videoEditPreviewCoordinator != null) {
                    videoEditPreviewCoordinator.A(true);
                }
            }
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void e(int percent) {
            VideoEditFragment.this.getViewModel().w1(percent);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void f(int width, int height) {
            VideoEditFragment videoEditFragment = VideoEditFragment.this;
            TemplateImageItem value = videoEditFragment.getViewModel().B0().getValue();
            if (videoEditFragment.R0(value != null ? value.getWidgetId() : null)) {
                MediaEditViewModel viewModel = VideoEditFragment.this.getViewModel();
                final VideoEditFragment videoEditFragment2 = VideoEditFragment.this;
                viewModel.x1(new Function1() { // from class: com.oplus.aiunit.vision.cgo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VideoEditFragment.c.q(videoEditFragment2, (TemplateImageItem) obj);
                    }
                });
            }
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void g(final TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (VideoEditFragment.this.R0(item.getWidgetId())) {
                VideoEditFragment.this.getViewModel().x1(new Function1() { // from class: com.oplus.aiunit.vision.ago
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VideoEditFragment.c.r(item, (TemplateImageItem) obj);
                    }
                });
            }
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public Object h(Continuation<? super Unit> continuation) {
            Object objN;
            VideoEditChromeOverlayController videoEditChromeOverlayController = VideoEditFragment.this.timeOverlayController;
            return (videoEditChromeOverlayController == null || (objN = videoEditChromeOverlayController.n(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objN;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController.a
        public void i(Integer errorCode) {
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarZ;
            VideoEditPreviewCoordinator videoEditPreviewCoordinator = VideoEditFragment.this.coordinator;
            if (videoEditPreviewCoordinator != null && (aVarZ = videoEditPreviewCoordinator.getSession()) != null) {
                aVarZ.c();
            }
            iin.e(VideoEditFragment.this.getString(TemplateLivephotoVideoMatting.INSTANCE.d(errorCode)));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements yeo {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.yeo
        public final Object a(TemplateImageItem templateImageItem, boolean z, nsh nshVar, Continuation<? super TemplateImageItem> continuation) {
            return VideoEditFragment.this.o1(templateImageItem, z, nshVar, continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements qgo {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.qgo
        public final Object a(nsh nshVar, boolean z, Function1<? super ic4, Unit> function1, Continuation<? super VideoEditSaveParams> continuation) {
            return VideoEditFragment.this.s1(nshVar, z, function1, continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoEditFragment() {
        super(R$layout.watch_face_fragment_media_video_edit);
        this.videoStrokeApplyCoordinator = new VideoStrokeApplyCoordinator(null, 1, 0 == true ? 1 : 0);
        this.acceptPreviewWrites = true;
        this.previewHostRelayoutListener = new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.qfo
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                VideoEditFragment.w2(this.i, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
    }

    public static final com.heytap.health.watchface.business.creation.category.template.preview.session.a B1(VideoEditFragment videoEditFragment) {
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = videoEditFragment.coordinator;
        if (videoEditPreviewCoordinator != null) {
            return videoEditPreviewCoordinator.getSession();
        }
        return null;
    }

    public static final Unit C1() {
        return Unit.INSTANCE;
    }

    public static final boolean G2(VideoEditFragment videoEditFragment, boolean z, boolean z2) {
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarZ;
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = videoEditFragment.coordinator;
        return (videoEditPreviewCoordinator == null || (aVarZ = videoEditPreviewCoordinator.getSession()) == null || !aVarZ.B(z, z2)) ? false : true;
    }

    public static final Unit L1(VideoEditFragment videoEditFragment) {
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarZ;
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = videoEditFragment.coordinator;
        if (videoEditPreviewCoordinator == null || (aVarZ = videoEditPreviewCoordinator.getSession()) == null) {
            return Unit.INSTANCE;
        }
        TemplateImageItem value = videoEditFragment.getViewModel().B0().getValue();
        if (value == null) {
            return Unit.INSTANCE;
        }
        String widgetId = value.getWidgetId();
        if (!value.isVideoSlot() || widgetId == null || !Intrinsics.areEqual(widgetId, videoEditFragment.presentedWidgetId)) {
            return Unit.INSTANCE;
        }
        ic4 ic4VarX = aVarZ.x();
        videoEditFragment.pendingVideoCropOnGestureEnd = ic4VarX;
        videoEditFragment.x2(ic4VarX);
        videoEditFragment.O2(ic4VarX);
        videoEditFragment.B2(value);
        return Unit.INSTANCE;
    }

    public static final Unit N1(VideoEditFragment videoEditFragment, float f, float f2) {
        videoEditFragment.t2(f, f2);
        return Unit.INSTANCE;
    }

    public static final Unit N2(ic4 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final TemplateImageItem P2(VideoEditFragment videoEditFragment, ic4 ic4Var, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3, TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Pair<Integer, Integer> pairA = erm.a.A(item, videoEditFragment.getViewModel().getDeviceInfo().getScreenWidth(), videoEditFragment.getViewModel().getDeviceInfo().getScreenHeight());
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            return item;
        }
        wgo wgoVar = wgo.a;
        Context contextRequireContext = videoEditFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        TemplateImageItem templateImageItemC = wgoVar.c(contextRequireContext, item, ic4Var, iIntValue, iIntValue2, videoEditFragment.getViewModel().D0().getValue().getDofState());
        floatRef.element = templateImageItemC.getContentScale();
        floatRef2.element = templateImageItemC.getContentTranslateX();
        floatRef3.element = templateImageItemC.getContentTranslateY();
        return templateImageItemC;
    }

    public static final TemplateEditPreviewController R1(VideoEditFragment videoEditFragment) {
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = videoEditFragment.coordinator;
        if (videoEditPreviewCoordinator != null) {
            return videoEditPreviewCoordinator.getController();
        }
        return null;
    }

    public static final qnm S1(VideoEditFragment videoEditFragment) {
        return videoEditFragment.getViewModel().getTemplate();
    }

    public static final TemplateTimeState U1(VideoEditFragment videoEditFragment) {
        return videoEditFragment.getViewModel().getTimeState();
    }

    public static final Bitmap X1(VideoEditFragment videoEditFragment) {
        Bitmap bitmapW0 = videoEditFragment.getViewModel().getOverlayTimeBitmap();
        Object obj = null;
        if (bitmapW0 != null) {
            if (bitmapW0.isRecycled() || bitmapW0.getWidth() <= 0 || bitmapW0.getHeight() <= 0) {
                bitmapW0 = null;
            }
            if (bitmapW0 != null) {
                return bitmapW0;
            }
        }
        Iterator<T> it = videoEditFragment.getViewModel().x0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Bitmap bitmap = (Bitmap) next;
            if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                obj = next;
                break;
            }
        }
        return (Bitmap) obj;
    }

    public static final boolean Y1(VideoEditFragment videoEditFragment) {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        ImageContentType imageContentTypeC;
        qnm qnmVarA0 = videoEditFragment.getViewModel().getTemplate();
        return jym.a.H0(PackLayerComponentId.TIME_DIGITS, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, qnmVarA0 != null && (imagePalette = qnmVarA0.getImagePalette()) != null && (imageContentTypeC = imagePalette.getContentType()) != null && imageContentTypeC.isMulti(), false, false, false, null, null, false, 253, null)).getLayerZ() > 10;
    }

    public static final void w2(VideoEditFragment videoEditFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        String sourceUri;
        TemplateEditPreviewController templateEditPreviewControllerS;
        VideoEditChromeOverlayController videoEditChromeOverlayController;
        int i9 = i3 - i;
        int i10 = i4 - i2;
        int i11 = i7 - i5;
        int i12 = i8 - i6;
        if (i9 <= 0 || i10 <= 0) {
            return;
        }
        if (i9 == i11 && i10 == i12) {
            return;
        }
        videoEditFragment.z2();
        videoEditFragment.B2(videoEditFragment.getViewModel().B0().getValue());
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = videoEditFragment.coordinator;
        if (videoEditPreviewCoordinator != null) {
            videoEditPreviewCoordinator.t(i9, i10);
        }
        TemplateImageItem value = videoEditFragment.getViewModel().B0().getValue();
        if (value == null || !value.isVideoSlot() || (sourceUri = value.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) {
            return;
        }
        VideoEditPreviewState videoEditPreviewState = new VideoEditPreviewState(value, false, null, 6, null);
        VideoEditPreviewCoordinator videoEditPreviewCoordinator2 = videoEditFragment.coordinator;
        if (videoEditPreviewCoordinator2 != null) {
            videoEditPreviewCoordinator2.r(i9, i10, videoEditPreviewState);
        }
        VideoEditPreviewCoordinator videoEditPreviewCoordinator3 = videoEditFragment.coordinator;
        if (videoEditPreviewCoordinator3 == null || (templateEditPreviewControllerS = videoEditPreviewCoordinator3.getController()) == null || !templateEditPreviewControllerS.N0() || (videoEditChromeOverlayController = videoEditFragment.timeOverlayController) == null) {
            return;
        }
        videoEditChromeOverlayController.i();
    }

    public final void A1(View root) {
        Proto.DeviceInfo deviceInfoO0 = getViewModel().getDeviceInfo();
        int screenWidth = deviceInfoO0.getScreenWidth();
        int screenHeight = deviceInfoO0.getScreenHeight();
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        frameLayout.addOnLayoutChangeListener(this.previewHostRelayoutListener);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner);
        FrameLayout frameLayout2 = this.previewHost;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout2 = null;
        }
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = new VideoEditPreviewCoordinator(contextRequireContext, lifecycleScope, frameLayout2, n2(), r1(deviceInfoO0, Z1()), deviceInfoO0);
        this.coordinator = videoEditPreviewCoordinator;
        videoEditPreviewCoordinator.n();
        S2(screenWidth, screenHeight);
        VideoEditPreviewCoordinator videoEditPreviewCoordinator2 = this.coordinator;
        if (videoEditPreviewCoordinator2 != null) {
            videoEditPreviewCoordinator2.A(false);
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        this.timeOverlayController = new VideoEditChromeOverlayController(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), new Function0() { // from class: com.oplus.aiunit.vision.tfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.R1(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ufo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.S1(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.vfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.U1(this.i);
            }
        }, screenWidth, screenHeight, new Function0() { // from class: com.oplus.aiunit.vision.wfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.X1(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.xfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VideoEditFragment.Y1(this.i));
            }
        }, null, 256, null);
        FrameLayout frameLayout3 = this.previewContainer;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewContainer");
            frameLayout3 = null;
        }
        fzm fzmVar = new fzm(frameLayout3, new Function0() { // from class: com.oplus.aiunit.vision.yfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.B1(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.nfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.C1();
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ofo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditFragment.L1(this.i);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.pfo
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VideoEditFragment.N1(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        });
        fzmVar.i();
        this.gestureHandler = fzmVar;
        v1();
        z1();
    }

    public final void B2(TemplateImageItem item) {
        String sourceUri;
        CoopSubjectDebugView coopSubjectDebugView = this.coopSubjectDebugView;
        if (coopSubjectDebugView == null) {
            return;
        }
        FrameLayout frameLayout = this.previewHost;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        int width = frameLayout.getWidth();
        FrameLayout frameLayout3 = this.previewHost;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout3 = null;
        }
        int height = frameLayout3.getHeight();
        if (item == null || !item.isCoop() || !item.isVideoSlot() || (sourceUri = item.getSourceUri()) == null || StringsKt.isBlank(sourceUri) || width <= 0 || height <= 0) {
            coopSubjectDebugView.setSubjectRect(null);
            return;
        }
        float textureWindowVisibleW = item.getTextureWindowVisibleW();
        float textureWindowVisibleH = item.getTextureWindowVisibleH();
        if (textureWindowVisibleW <= 0.0f || textureWindowVisibleH <= 0.0f) {
            coopSubjectDebugView.setSubjectRect(null);
            return;
        }
        VideoCoverStrokeMeta videoCoverStrokeMetaH2 = h2(item);
        if (videoCoverStrokeMetaH2 == null) {
            coopSubjectDebugView.setSubjectRect(null);
            return;
        }
        RectF rectFA = b84.a(videoCoverStrokeMetaH2, new TextureWindowState(textureWindowVisibleW, textureWindowVisibleH, item.getTextureWindowPanX(), item.getTextureWindowPanY()), r1(getViewModel().getDeviceInfo(), Z1()).l(width, height));
        if (rectFA != null) {
            FrameLayout frameLayout4 = this.previewHost;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewHost");
                frameLayout4 = null;
            }
            float left = frameLayout4.getLeft();
            FrameLayout frameLayout5 = this.previewHost;
            if (frameLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            } else {
                frameLayout2 = frameLayout5;
            }
            rectFA.offset(left, frameLayout2.getTop());
        }
        coopSubjectDebugView.setSubjectRect(rectFA);
        coopSubjectDebugView.bringToFront();
    }

    public final void E2() {
        t1().J(new d());
        t1().K(new Function2() { // from class: com.oplus.aiunit.vision.sfo
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(VideoEditFragment.G2(this.i, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue()));
            }
        });
    }

    public final void H2() {
        t1().L(new e());
    }

    @Override // com.oplus.aiunit.vision.ogo
    public void I() {
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarZ;
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
        if (videoEditPreviewCoordinator != null) {
            videoEditPreviewCoordinator.w();
        }
        VideoEditPreviewCoordinator videoEditPreviewCoordinator2 = this.coordinator;
        if (videoEditPreviewCoordinator2 == null || (aVarZ = videoEditPreviewCoordinator2.getSession()) == null) {
            return;
        }
        aVarZ.b();
    }

    public final void J2() {
        t1().M(new VideoEditFragment$registerStrokeContextProvider$1(this));
    }

    public final void K2() {
        t1().N(new VideoEditFragment$registerStrokeVisualSyncProvider$1(this));
    }

    public final void L2(TemplateImageItem rawItem) {
        TemplateImageItem templateImageItemU1 = u1(rawItem);
        if (templateImageItemU1.isVideoSlot()) {
            String str = this.focusSwitchTargetWidgetId;
            if (str != null && !Intrinsics.areEqual(templateImageItemU1.getWidgetId(), str)) {
                hnp.d("VideoEditFragment", "renderPreview skip stale widgetId=" + templateImageItemU1.getWidgetId() + " target=" + str);
                return;
            }
            VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
            if (videoEditPreviewCoordinator == null) {
                return;
            }
            VideoEditPreviewState videoEditPreviewState = new VideoEditPreviewState(templateImageItemU1, false, null, 6, null);
            String strB = VideoEditPreviewState.b(videoEditPreviewState, null, 1, null);
            String str2 = this.mediaReplaceSuspendedRenderKey;
            if (str2 != null) {
                if (Intrinsics.areEqual(strB, str2)) {
                    hnp.d("VideoEditFragment", "renderPreview skip suspended sameKey=" + strB);
                    B2(null);
                    return;
                }
                this.mediaReplaceSuspendedRenderKey = null;
                videoEditPreviewCoordinator.y();
                hnp.d("VideoEditFragment", "renderPreview resume after replace newKey=" + strB);
            } else if (videoEditPreviewCoordinator.getComposeSuspendedForReplace()) {
                hnp.d("VideoEditFragment", "renderPreview skip coordinator suspended");
                B2(null);
                return;
            }
            int screenWidth = getViewModel().getDeviceInfo().getScreenWidth();
            int screenHeight = getViewModel().getDeviceInfo().getScreenHeight();
            boolean zZ1 = Z1();
            VideoEditPreviewCoordinator videoEditPreviewCoordinator2 = this.coordinator;
            if (videoEditPreviewCoordinator2 != null) {
                videoEditPreviewCoordinator2.B(r1(getViewModel().getDeviceInfo(), zZ1));
            }
            S2(screenWidth, screenHeight);
            videoEditPreviewCoordinator.getController().J1(templateImageItemU1);
            videoEditPreviewCoordinator.v(videoEditPreviewState, screenWidth, screenHeight, VideoEditDraftIo.a.c(getViewModel().b1()));
            videoEditPreviewCoordinator.getController().A1();
            B2(templateImageItemU1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M2(TemplateImageItem templateImageItem, boolean z, Continuation<? super TemplateImageItem> continuation) {
        VideoEditFragment$stashOutgoingVideoItem$1 videoEditFragment$stashOutgoingVideoItem$1;
        MediaEditUiState value;
        TemplateImageItem templateImageItem2;
        boolean z2;
        if (continuation instanceof VideoEditFragment$stashOutgoingVideoItem$1) {
            videoEditFragment$stashOutgoingVideoItem$1 = (VideoEditFragment$stashOutgoingVideoItem$1) continuation;
            int i = videoEditFragment$stashOutgoingVideoItem$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditFragment$stashOutgoingVideoItem$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditFragment$stashOutgoingVideoItem$1 = new VideoEditFragment$stashOutgoingVideoItem$1(this, continuation);
            }
        }
        Object objS1 = videoEditFragment$stashOutgoingVideoItem$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditFragment$stashOutgoingVideoItem$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objS1);
            value = getViewModel().D0().getValue();
            nsh nshVarB1 = getViewModel().b1();
            boolean dofState = value.getDofState();
            Function1<? super ic4, Unit> function1 = new Function1() { // from class: com.oplus.aiunit.vision.mfo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VideoEditFragment.N2((ic4) obj);
                }
            };
            videoEditFragment$stashOutgoingVideoItem$1.L$0 = templateImageItem;
            videoEditFragment$stashOutgoingVideoItem$1.L$1 = value;
            videoEditFragment$stashOutgoingVideoItem$1.Z$0 = z;
            videoEditFragment$stashOutgoingVideoItem$1.label = 1;
            objS1 = s1(nshVarB1, dofState, function1, videoEditFragment$stashOutgoingVideoItem$1);
            if (objS1 != coroutine_suspended) {
                templateImageItem2 = templateImageItem;
                z2 = z;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objS1);
            return objS1;
        }
        z2 = videoEditFragment$stashOutgoingVideoItem$1.Z$0;
        value = (MediaEditUiState) videoEditFragment$stashOutgoingVideoItem$1.L$1;
        templateImageItem2 = (TemplateImageItem) videoEditFragment$stashOutgoingVideoItem$1.L$0;
        ResultKt.throwOnFailure(objS1);
        VideoEditSaveParams videoEditSaveParams = (VideoEditSaveParams) objS1;
        if (videoEditSaveParams == null) {
            return null;
        }
        if (!Intrinsics.areEqual(videoEditSaveParams.getTemplate().getWidgetId(), templateImageItem2.getWidgetId())) {
            hnp.b("VideoEditFragment", "stash widget changed outgoing=" + templateImageItem2.getWidgetId() + " current=" + videoEditSaveParams.getTemplate().getWidgetId());
            return null;
        }
        VideoEditSaveUseCase videoEditSaveUseCase = VideoEditSaveUseCase.a;
        boolean z3 = z2;
        VideoEditSaveParams videoEditSaveParamsD = VideoEditSaveParams.d(videoEditSaveParams, null, TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -134217729, -1, 3, null), value.getDofState(), value.getStroke().getParams().getEnabled(), null, 0, 0, 0, null, null, null, null, null, z2 ? videoEditSaveParams.getPendingVideoCrop() : null, null, null, false, z3, 57329, null);
        videoEditFragment$stashOutgoingVideoItem$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
        videoEditFragment$stashOutgoingVideoItem$1.L$1 = SpillingKt.nullOutSpilledVariable(value);
        videoEditFragment$stashOutgoingVideoItem$1.L$2 = SpillingKt.nullOutSpilledVariable(videoEditSaveParams);
        videoEditFragment$stashOutgoingVideoItem$1.Z$0 = z3;
        videoEditFragment$stashOutgoingVideoItem$1.label = 2;
        Object objA = videoEditSaveUseCase.a(videoEditSaveParamsD, videoEditFragment$stashOutgoingVideoItem$1);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    public final void O2(final ic4 crop) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = Float.NaN;
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
        getViewModel().x1(new Function1() { // from class: com.oplus.aiunit.vision.rfo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoEditFragment.P2(this.i, crop, floatRef, floatRef2, floatRef3, (TemplateImageItem) obj);
            }
        });
        if (Float.isNaN(floatRef.element)) {
            return;
        }
        getViewModel().y1(floatRef.element, floatRef2.element, floatRef3.element);
    }

    public final boolean R0(String widgetId) {
        TemplateImageItem value;
        if (!this.acceptPreviewWrites || widgetId == null || StringsKt.isBlank(widgetId) || (value = getViewModel().B0().getValue()) == null || !value.isVideoSlot() || !Intrinsics.areEqual(value.getWidgetId(), widgetId)) {
            return false;
        }
        String str = this.focusSwitchTargetWidgetId;
        return str == null || Intrinsics.areEqual(str, widgetId);
    }

    public final void S2(int deviceWidth, int deviceHeight) {
        Bitmap bitmap;
        TemplateEditPreviewController templateEditPreviewControllerS;
        TemplateEditPreviewController templateEditPreviewControllerS2;
        TemplateEditPreviewController templateEditPreviewControllerS3;
        if (!Z1()) {
            VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
            if (videoEditPreviewCoordinator == null || (templateEditPreviewControllerS3 = videoEditPreviewCoordinator.getController()) == null) {
                return;
            }
            templateEditPreviewControllerS3.E1(null);
            return;
        }
        TemplateImageItem value = getViewModel().B0().getValue();
        String widgetId = value != null ? value.getWidgetId() : null;
        if (widgetId == null) {
            widgetId = "";
        }
        String str = widgetId;
        List<TemplateImageItem> listY0 = getViewModel().y0();
        List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listY0, 10));
        for (TemplateImageItem templateImageItem : listY0) {
            if (value != null && Intrinsics.areEqual(templateImageItem.getWidgetId(), str)) {
                templateImageItem = value;
            }
            arrayList.add(TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null));
        }
        if (arrayList.isEmpty()) {
            arrayList = CollectionsKt.listOfNotNull(value != null ? TemplateImageItem.validBitmap$default(value, null, 1, null) : null);
        }
        List list = arrayList;
        qnm qnmVarA0 = getViewModel().getTemplate();
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = qnmVarA0 != null ? qnmVarA0.getImagePalette() : null;
        qnm qnmVarA02 = getViewModel().getTemplate();
        com assetLoader = qnmVarA02 != null ? qnmVarA02.getAssetLoader() : null;
        List<TemplateImageItem> listEmptyList = (imagePalette == null || assetLoader == null) ? CollectionsKt.emptyList() : qtm.a.c(imagePalette, assetLoader);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(deviceWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(deviceHeight, 1);
        Bitmap bitmapL = TemplateSlotPreviewPipeline.l(TemplateSlotPreviewPipeline.a, null, iCoerceAtLeast, iCoerceAtLeast2, true, true, listEmptyList, 1, null);
        VideoEditPreviewCoordinator videoEditPreviewCoordinator2 = this.coordinator;
        EditVideoMultiContext zr6VarI0 = (videoEditPreviewCoordinator2 == null || (templateEditPreviewControllerS2 = videoEditPreviewCoordinator2.getController()) == null) ? null : templateEditPreviewControllerS2.getEditVideoMultiContext();
        VideoEditPreviewCoordinator videoEditPreviewCoordinator3 = this.coordinator;
        if (videoEditPreviewCoordinator3 == null || (templateEditPreviewControllerS = videoEditPreviewCoordinator3.getController()) == null) {
            bitmap = bitmapL;
        } else {
            bitmap = bitmapL;
            templateEditPreviewControllerS.E1(new EditVideoMultiContext(list, str, iCoerceAtLeast, iCoerceAtLeast2, listEmptyList, bitmap));
        }
        Bitmap bitmapG = zr6VarI0 != null ? zr6VarI0.getShadeBackground() : null;
        if (bitmapG == null || bitmapG == bitmap || bitmapG.isRecycled()) {
            return;
        }
        bitmapG.recycle();
    }

    @Override // com.oplus.aiunit.vision.ogo
    public void V() {
        String strB;
        TemplateImageItem value = getViewModel().B0().getValue();
        if (value != null) {
            strB = VideoEditPreviewState.b(new VideoEditPreviewState(u1(value), false, null, 6, null), null, 1, null);
        } else {
            strB = "none";
        }
        this.mediaReplaceSuspendedRenderKey = strB;
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
        if (videoEditPreviewCoordinator != null) {
            videoEditPreviewCoordinator.g();
        }
        hnp.d("VideoEditFragment", "recreatePreviewSession suspended key=" + this.mediaReplaceSuspendedRenderKey);
    }

    public final boolean Z1() {
        TemplateImageItem value;
        return getViewModel().y0().size() > 1 || ((value = getViewModel().B0().getValue()) != null && value.isMulti());
    }

    public final VideoCoverStrokeMeta h2(TemplateImageItem item) {
        String str = item.getWidgetId() + "|" + item.getSourceUri();
        if (Intrinsics.areEqual(str, this.coopDebugMetaKey)) {
            return this.coopDebugMeta;
        }
        VideoCoverStrokeMeta videoCoverStrokeMetaF = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.a.a.f(item, getViewModel().b1());
        this.coopDebugMetaKey = str;
        this.coopDebugMeta = videoCoverStrokeMetaF;
        return videoCoverStrokeMetaF;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public void m0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        this.previewContainer = (FrameLayout) view;
        View viewFindViewById = view.findViewById(R$id.preview_host);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.previewHost = (FrameLayout) viewFindViewById;
    }

    public final Pair<Float, Float> m2(float x, float y) {
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        int width = frameLayout.getWidth();
        FrameLayout frameLayout2 = this.previewHost;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout2 = null;
        }
        int height = frameLayout2.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        return r1(getViewModel().getDeviceInfo(), Z1()).l(width, height).e(x, y);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public boolean n0(@NotNull MediaEditUiState old, @NotNull MediaEditUiState mediaEditUiState) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(mediaEditUiState, "new");
        return old.getDofState() == mediaEditUiState.getDofState() && StrokeParams.INSTANCE.e(old.getStroke().getParams(), mediaEditUiState.getStroke().getParams());
    }

    public final TemplateEditPreviewController.a n2() {
        return new c();
    }

    public final Object o1(TemplateImageItem templateImageItem, boolean z, nsh nshVar, Continuation<? super TemplateImageItem> continuation) {
        String strC = VideoEditDraftIo.a.c(nshVar);
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
        if (videoEditPreviewCoordinator == null) {
            return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, z, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        }
        if (videoEditPreviewCoordinator.p()) {
            TemplateImageItem value = getViewModel().B0().getValue();
            if (value != null) {
                return value;
            }
        } else {
            boolean dofState = getViewModel().D0().getValue().getDofState();
            if (dofState != z) {
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                cancellableContinuationImpl.initCancellability();
                videoEditPreviewCoordinator.q(new VideoEditPreviewState(templateImageItem, dofState, kql.b(getViewModel().D0().getValue().getStroke().getParams())), strC, new b(templateImageItem, cancellableContinuationImpl), getViewModel().r0());
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            }
            TemplateImageItem value2 = getViewModel().B0().getValue();
            if (value2 != null) {
                return value2;
            }
        }
        return templateImageItem;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.acceptPreviewWrites = false;
        this.presentedWidgetId = null;
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        frameLayout.removeOnLayoutChangeListener(this.previewHostRelayoutListener);
        fzm fzmVar = this.gestureHandler;
        if (fzmVar != null) {
            fzmVar.j();
        }
        this.gestureHandler = null;
        VideoEditChromeOverlayController videoEditChromeOverlayController = this.timeOverlayController;
        if (videoEditChromeOverlayController != null) {
            videoEditChromeOverlayController.m();
        }
        this.timeOverlayController = null;
        this.videoStrokeApplyCoordinator.l();
        this.mediaReplaceSuspendedRenderKey = null;
        this.bRingBorderView = null;
        this.coopSubjectDebugView = null;
        this.coopDebugMeta = null;
        this.coopDebugMetaKey = null;
        VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
        if (videoEditPreviewCoordinator != null) {
            videoEditPreviewCoordinator.u();
        }
        this.coordinator = null;
        super.onDestroyView();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        hnp.a("VideoEditFragment", "onViewCreated " + getViewModel().B0().getValue());
        A1(view);
        H2();
        E2();
        J2();
        K2();
        p2();
        s2();
    }

    public final void p2() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new VideoEditFragment$observePreviewRender$1(this, null), 3, null);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public void q0(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        L2(item);
    }

    public final Path q1(int widthPx, int heightPx, PlayerPresentationShapeSpec spec) {
        if (spec.getShape() != PlayerPresentationShape.CIRCLE) {
            return j1p.a.a(widthPx, heightPx, spec);
        }
        float f = widthPx;
        float f2 = heightPx;
        float fMin = Math.min(f, f2) * 0.5f;
        Path path = new Path();
        path.addCircle(f * 0.5f, f2 * 0.5f, fMin, Path.Direction.CW);
        return path;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    public void r0(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        L2(item);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RingPreviewParams r1(Proto.DeviceInfo deviceInfo, boolean isMulti) {
        int width;
        float screenWidth = deviceInfo.getScreenWidth();
        float screenHeight = deviceInfo.getScreenHeight();
        float fC = w0h.c(24.0f);
        float fC2 = w0h.c(320.0f);
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout == null) {
            width = getResources().getDisplayMetrics().widthPixels;
        } else {
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewHost");
                frameLayout = null;
            }
            if (frameLayout.getWidth() > 0) {
                FrameLayout frameLayout2 = this.previewHost;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewHost");
                    frameLayout2 = null;
                }
                width = frameLayout2.getWidth();
            }
        }
        float fMax = Math.max(fC, (width - fC2) / 2.0f);
        return new RingPreviewParams(screenWidth, screenHeight, fMax, w0h.c(60.0f), fMax, 0.0f, VerticalGravity.TOP, isMulti ? 0.0f : 0.2f, isMulti, new PlayerPresentationShapeSpec(PlayerPresentationShape.RECT, 0.0f, 2, null));
    }

    public final Object s1(nsh nshVar, boolean z, Function1<? super ic4, Unit> function1, Continuation<? super VideoEditSaveParams> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new VideoEditFragment$buildSaveParams$2(this, z, nshVar, function1, null), continuation);
    }

    public final void s2() {
        getViewLifecycleOwner().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment$observeVideoPlaybackLifecycle$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onCreate(LifecycleOwner lifecycleOwner) {
                super.onCreate(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner lifecycleOwner) {
                super.onDestroy(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(LifecycleOwner owner) {
                com.heytap.health.watchface.business.creation.category.template.preview.session.a session;
                Intrinsics.checkNotNullParameter(owner, "owner");
                VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.i.coordinator;
                if (videoEditPreviewCoordinator == null || (session = videoEditPreviewCoordinator.getSession()) == null) {
                    return;
                }
                session.b();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner owner) {
                com.heytap.health.watchface.business.creation.category.template.preview.session.a session;
                Intrinsics.checkNotNullParameter(owner, "owner");
                VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.i.coordinator;
                if (videoEditPreviewCoordinator == null || (session = videoEditPreviewCoordinator.getSession()) == null) {
                    return;
                }
                session.c();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStart(LifecycleOwner owner) {
                com.heytap.health.watchface.business.creation.category.template.preview.session.a session;
                Intrinsics.checkNotNullParameter(owner, "owner");
                VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.i.coordinator;
                if (videoEditPreviewCoordinator == null || (session = videoEditPreviewCoordinator.getSession()) == null) {
                    return;
                }
                session.d();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStop(LifecycleOwner owner) {
                VideoEditPreviewCoordinator videoEditPreviewCoordinator;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a session;
                Intrinsics.checkNotNullParameter(owner, "owner");
                if (!this.i.requireActivity().isFinishing() || (videoEditPreviewCoordinator = this.i.coordinator) == null || (session = videoEditPreviewCoordinator.getSession()) == null) {
                    return;
                }
                session.J0(true);
            }
        });
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.editor.fragment.BaseEditFragment
    @NotNull
    public ogo t0() {
        return this;
    }

    public final VideoEditActionStrategy t1() {
        vnb vnbVarC1 = getViewModel().c1();
        Intrinsics.checkNotNull(vnbVarC1, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy");
        return (VideoEditActionStrategy) vnbVarC1;
    }

    public final void t2(float x, float y) {
        TemplateImageItem value;
        String widgetId;
        Pair<Float, Float> pairM2;
        TemplateImageItem templateImageItemA;
        String widgetId2;
        TemplateEditPreviewController templateEditPreviewControllerS;
        if (Z1() && (value = getViewModel().B0().getValue()) != null && value.isVideoSlot() && (widgetId = value.getWidgetId()) != null) {
            List<TemplateImageItem> listY0 = getViewModel().y0();
            if (listY0.size() <= 1 || (pairM2 = m2(x, y)) == null || (templateImageItemA = kob.a.a(listY0, value, pairM2.getFirst().floatValue(), pairM2.getSecond().floatValue())) == null || (widgetId2 = templateImageItemA.getWidgetId()) == null || Intrinsics.areEqual(widgetId2, widgetId)) {
                return;
            }
            VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.coordinator;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarZ = videoEditPreviewCoordinator != null ? videoEditPreviewCoordinator.getSession() : null;
            boolean z = Intrinsics.areEqual(widgetId, this.presentedWidgetId) && aVarZ != null;
            int i = this.focusGen + 1;
            this.focusGen = i;
            this.presentedWidgetId = null;
            this.focusSwitchTargetWidgetId = widgetId2;
            VideoEditPreviewCoordinator videoEditPreviewCoordinator2 = this.coordinator;
            if (videoEditPreviewCoordinator2 != null && (templateEditPreviewControllerS = videoEditPreviewCoordinator2.getController()) != null) {
                templateEditPreviewControllerS.H1(i);
            }
            if (!z || aVarZ == null) {
                this.pendingVideoCropOnGestureEnd = null;
                hnp.d("VideoEditFragment", "onPreviewSingleTap keep stored window widgetId=" + widgetId + " target=" + widgetId2 + " gen=" + i);
                getViewModel().y1(value.getContentScale(), value.getContentTranslateX(), value.getContentTranslateY());
            } else {
                ic4 ic4VarX = aVarZ.x();
                this.pendingVideoCropOnGestureEnd = ic4VarX;
                x2(ic4VarX);
                O2(ic4VarX);
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new VideoEditFragment$onPreviewSingleTap$1(this, value, z, i, widgetId, widgetId2, null), 3, null);
        }
    }

    public final TemplateImageItem u1(TemplateImageItem templateImageItem) {
        return templateImageItem.isMulti() ? TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4161, -1, 3, null) : templateImageItem;
    }

    public final void v1() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        vy0 vy0Var = new vy0(contextRequireContext);
        FrameLayout frameLayout = this.previewContainer;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewContainer");
            frameLayout = null;
        }
        frameLayout.addView(vy0Var, new FrameLayout.LayoutParams(-1, -1));
        this.bRingBorderView = vy0Var;
        FrameLayout frameLayout3 = this.previewHost;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout3 = null;
        }
        if (frameLayout3.getWidth() > 0) {
            FrameLayout frameLayout4 = this.previewHost;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            } else {
                frameLayout2 = frameLayout4;
            }
            if (frameLayout2.getHeight() > 0) {
                z2();
            }
        }
    }

    public final void x2(ic4 crop) {
        Triple<Float, Float, Float> tripleL;
        TemplateImageItem value = getViewModel().B0().getValue();
        if (value == null) {
            return;
        }
        erm ermVar = erm.a;
        Pair<Integer, Integer> pairA = ermVar.A(value, getViewModel().getDeviceInfo().getScreenWidth(), getViewModel().getDeviceInfo().getScreenHeight());
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        if (iIntValue <= 0 || iIntValue2 <= 0 || (tripleL = ermVar.l(requireContext(), value, crop, iIntValue, iIntValue2, getViewModel().D0().getValue().getDofState())) == null) {
            return;
        }
        getViewModel().y1(tripleL.getFirst().floatValue(), tripleL.getSecond().floatValue(), tripleL.getThird().floatValue());
    }

    public final void z1() {
    }

    public final void z2() {
        vy0 vy0Var = this.bRingBorderView;
        if (vy0Var == null) {
            return;
        }
        FrameLayout frameLayout = this.previewHost;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        int width = frameLayout.getWidth();
        FrameLayout frameLayout3 = this.previewHost;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout3 = null;
        }
        int height = frameLayout3.getHeight();
        if (width <= 0 || height <= 0) {
            vy0Var.a(null);
            return;
        }
        BRingLayout bRingLayoutL = r1(getViewModel().getDeviceInfo(), Z1()).l(width, height);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) bRingLayoutL.getWidthPx(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) bRingLayoutL.getHeightPx(), 1);
        j1p j1pVar = j1p.a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Path pathQ1 = q1(iCoerceAtLeast, iCoerceAtLeast2, j1pVar.c(contextRequireContext, getViewModel().getDeviceInfo(), bRingLayoutL.getWidthPx()));
        FrameLayout frameLayout4 = this.previewHost;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout4 = null;
        }
        float left = frameLayout4.getLeft() + bRingLayoutL.getLeftPx();
        FrameLayout frameLayout5 = this.previewHost;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
        } else {
            frameLayout2 = frameLayout5;
        }
        pathQ1.offset(left, frameLayout2.getTop() + bRingLayoutL.getTopPx());
        vy0Var.a(pathQ1);
    }
}
