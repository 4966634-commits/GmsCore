package com.heytap.health.watchface.business.creation.category.template.trim;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.video.model.SeekMode;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity;
import com.heytap.health.watchface.business.creation.category.template.trim.c;
import com.oplus.aiunit.vision.TemplateVideoTrimJob;
import com.oplus.aiunit.vision.ThumbnailFrame;
import com.oplus.aiunit.vision.TimelineState;
import com.oplus.aiunit.vision.VideoBean;
import com.oplus.aiunit.vision.c4n;
import com.oplus.aiunit.vision.cpe;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ijo;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.zzm;
import com.platform.account.webview.constant.Constants;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\b*\u0006\u0093\u0001\u0096\u0001\u009a\u0001\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0004\u009f\u0001 \u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J#\u0010(\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)J*\u0010-\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0082@¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b/\u0010\u0016J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020*H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u00020*H\u0002¢\u0006\u0004\b6\u00107J\u001d\u0010;\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020908H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u0003J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u000bH\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010AH\u0014¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010F\u001a\u00020\u0006H\u0014¢\u0006\u0004\bF\u0010\u0003J\u000f\u0010G\u001a\u00020\u0006H\u0014¢\u0006\u0004\bG\u0010\u0003J\u000f\u0010H\u001a\u00020\u0006H\u0014¢\u0006\u0004\bH\u0010\u0003R\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00170d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020h0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010fR\u0016\u0010l\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010VR\u0016\u0010o\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00020r088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010{\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0016\u0010}\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010nR\u0018\u0010\u0081\u0001\u001a\u00020~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010VR\u0018\u0010\u0089\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010VR\u0018\u0010\u008a\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010VR\u0018\u0010\u008c\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010VR\u0018\u0010\u008e\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010nR\u0018\u0010\u0090\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010VR\u0018\u0010\u0092\u0001\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010xR\u0017\u0010\u0095\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006¡\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "resumePlayback", "", "Db", "(Z)V", "", "exportPath", "Landroid/net/Uri;", "videoUri", "coverPath", "widgetId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b;", "Eb", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Jb", "ob", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/b4n;", "job", "playbackUri", "Ib", "(Lcom/oplus/aiunit/vision/b4n;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vb", "nextJob", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", DBTableConstants.BreathRateTable.CONFIG, "Ab", "(Lcom/oplus/aiunit/vision/b4n;Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;)V", "ub", "qb", "(Lcom/oplus/aiunit/vision/b4n;)Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", "Cb", "(Lcom/oplus/aiunit/vision/b4n;)Landroid/net/Uri;", "trimmedVideoUri", "rb", "(Lcom/oplus/aiunit/vision/b4n;Landroid/net/Uri;)Landroid/net/Uri;", "", "progressStart", "progressEnd", "sb", "(Landroid/net/Uri;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pb", "progress", "Lb", "(I)V", "Kb", "generation", "Lcom/oplus/aiunit/vision/cpe;", "zb", "(I)Lcom/oplus/aiunit/vision/cpe;", "", "Lcom/oplus/aiunit/vision/icn;", "thumbnails", "Bb", "(Ljava/util/List;)V", "Hb", "uri", "xb", "(Landroid/net/Uri;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", Constants.JS_ACTION_ON_RESUME, "onPause", "onDestroy", "Landroid/widget/FrameLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/FrameLayout;", "previewHost", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "previewPlaceholder", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2;", "controllerView", CmcdData.STREAM_TYPE_LIVE, "Z", "previewPlaceholderVisible", CmcdData.OBJECT_TYPE_MANIFEST, "switchInFlight", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoLibTrimSession;", "n", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoLibTrimSession;", "session", "o", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", "trimConfig", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/b4n;", "currentJob", "Ljava/util/ArrayDeque;", "q", "Ljava/util/ArrayDeque;", "pendingJobs", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "r", "resultQueue", CmcdData.STREAMING_FORMAT_SS, "isBatchMode", "t", "I", "thumbPx", "u", "visibleStripWidthPx", "Lcom/heytap/health/watchface/business/creation/category/template/trim/c$a;", "v", "Ljava/util/List;", "frameStripItems", "", "w", "J", "durationMs", "x", "videoWidth", "y", "videoHeight", "", "z", "D", "pxPerMs", "Landroidx/appcompat/app/AlertDialog;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/appcompat/app/AlertDialog;", "compileDialog", "B", "previewReady", "C", "timelineInitialized", "trimBoundaryHandled", ExifInterface.LONGITUDE_EAST, "trimRangePlaybackActive", UserInfo.SEX_FEMALE, "sourceGeneration", "G", "pendingPlayAfterSeekToTrimIn", "H", "pendingPlayTrimInMs", "com/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$c", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$c;", "playback", "com/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$cancelDoneListener$1", "L", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$cancelDoneListener$1;", "cancelDoneListener", "com/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$d", "M", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$d;", "playbackListener", "Q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoTrimActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1037:1\n1#2:1038\n1869#3,2:1039\n1563#3:1041\n1634#3,2:1042\n2423#3,14:1044\n1636#3:1058\n*S KotlinDebug\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity\n*L\n744#1:1039,2\n985#1:1041\n985#1:1042,2\n986#1:1044,14\n985#1:1058\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoTrimActivity extends BaseActivity {

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int R = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public AlertDialog compileDialog;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean previewReady;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean timelineInitialized;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean trimBoundaryHandled;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean trimRangePlaybackActive;

    /* renamed from: F, reason: from kotlin metadata */
    public int sourceGeneration;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean pendingPlayAfterSeekToTrimIn;

    /* renamed from: H, reason: from kotlin metadata */
    public long pendingPlayTrimInMs;

    /* renamed from: i, reason: from kotlin metadata */
    public FrameLayout previewHost;

    /* renamed from: j, reason: from kotlin metadata */
    public ImageView previewPlaceholder;

    /* renamed from: k, reason: from kotlin metadata */
    public TemplateTrimControlBarView2 controllerView;

    /* renamed from: l, reason: from kotlin metadata */
    public volatile boolean previewPlaceholderVisible;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean switchInFlight;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public VideoEditTrimConfig trimConfig;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TemplateVideoTrimJob currentJob;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isBatchMode;

    /* renamed from: t, reason: from kotlin metadata */
    public int thumbPx;

    /* renamed from: u, reason: from kotlin metadata */
    public int visibleStripWidthPx;

    /* renamed from: w, reason: from kotlin metadata */
    public long durationMs;

    /* renamed from: x, reason: from kotlin metadata */
    public int videoWidth;

    /* renamed from: y, reason: from kotlin metadata */
    public int videoHeight;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final VideoLibTrimSession session = new VideoLibTrimSession(this);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<TemplateVideoTrimJob> pendingJobs = new ArrayDeque<>();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<TemplateVideoTrimResult> resultQueue = new ArrayDeque<>();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public List<c.FrameStripItem> frameStripItems = CollectionsKt.emptyList();

    /* renamed from: z, reason: from kotlin metadata */
    public double pxPerMs = 1.0d;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final c playback = new c();

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final TemplateVideoTrimActivity$cancelDoneListener$1 cancelDoneListener = new TemplateTrimControlBarView2.b() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$cancelDoneListener$1
        @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.b
        public void a() {
            this.a.Jb();
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.b
        public void b(long trimInMs, long trimOutMs) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), null, null, new TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1(this.a, trimInMs, trimOutMs, null), 3, null);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.b
        public void c() {
            this.a.trimRangePlaybackActive = true;
            if (this.a.pendingPlayAfterSeekToTrimIn) {
                return;
            }
            this.a.trimBoundaryHandled = false;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.b
        public void d() {
            this.a.trimRangePlaybackActive = false;
        }
    };

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final d playbackListener = new d();

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u00ad\u0001\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001d\u0010\u001eJk\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*2\b\u0010$\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00102\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010.R\u0014\u00106\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010.R\u0014\u00107\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010.R\u0014\u00108\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010.R\u0014\u00109\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010.R\u0014\u0010:\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010.R\u0014\u0010;\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010.R\u0014\u0010<\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010.R\u0014\u0010=\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010.R\u0014\u0010>\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010.R\u0014\u0010?\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010.R\u0014\u0010@\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010.R\u0014\u0010A\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010.R\u0014\u0010B\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010.R\u0014\u0010C\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010.R\u0014\u0010D\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010.R\u0014\u0010E\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010.R\u0014\u0010F\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010.R\u0014\u0010G\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010.R\u0014\u0010H\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010.R\u0014\u0010I\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010.¨\u0006J"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "sourceUri", "", "exportFilePath", "widgetId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "mediaType", "coverFilePath", "", "exportWidthPx", "exportHeightPx", "cropWidthPx", "cropHeightPx", "", "maxTrimMs", "minTrimMs", "exportFps", "", "rejectGif", "scaleTo720p", "requirePortraitMatting", "mattingWorkDir", "Landroid/content/Intent;", "c", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;Ljava/lang/String;IIIIJJIZZZLjava/lang/String;)Landroid/content/Intent;", "", "Lcom/oplus/aiunit/vision/b4n;", "jobs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/util/Collection;JJIZZZLjava/lang/String;)Landroid/content/Intent;", "intent", "Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", "f", "(Landroid/content/Intent;)Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", "Ljava/util/ArrayList;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "Lkotlin/collections/ArrayList;", "e", "(Landroid/content/Intent;)Ljava/util/ArrayList;", "TAG", "Ljava/lang/String;", "TRIM_IN_READY_TOLERANCE_MS", "J", "COVER_PROGRESS_DURATION_MS", "PLACEHOLDER_FADE_MS", "EXPORT_PROGRESS_END", "I", "EXTRA_VIDEO_URI", "EXTRA_EXPORT_FILE_PATH", "EXTRA_EXPORT_COVER_PATH", "EXTRA_MEDIA_TYPE", "EXTRA_EXPORT_WIDTH_PX", "EXTRA_EXPORT_HEIGHT_PX", "EXTRA_CROP_WIDTH_PX", "EXTRA_CROP_HEIGHT_PX", "EXTRA_MAX_TRIM_MS", "EXTRA_MIN_TRIM_MS", "EXTRA_EXPORT_FPS", "EXTRA_REJECT_GIF", "EXTRA_SCALE_TO_720P", "EXTRA_REQUIRE_PORTRAIT_MATTING", "EXTRA_MATTING_WORK_DIR", "EXTRA_BATCH_WIDGET_IDS", "EXTRA_BATCH_VIDEO_URIS", "EXTRA_BATCH_EXPORT_PATHS", "EXTRA_BATCH_COVER_PATHS", "EXTRA_BATCH_MEDIA_TYPES", "EXTRA_RESULT_ITEMS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateVideoTrimActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1037:1\n1563#2:1038\n1634#2,3:1039\n1563#2:1042\n1634#2,3:1043\n1563#2:1046\n1634#2,3:1047\n1563#2:1050\n1634#2,3:1051\n1563#2:1054\n1634#2,3:1055\n1#3:1058\n*S KotlinDebug\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$Companion\n*L\n179#1:1038\n179#1:1039,3\n182#1:1042\n182#1:1043,3\n186#1:1046\n186#1:1047,3\n190#1:1050\n190#1:1051,3\n194#1:1054\n194#1:1055,3\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull Collection<TemplateVideoTrimJob> jobs, long maxTrimMs, long minTrimMs, int exportFps, boolean rejectGif, boolean scaleTo720p, boolean requirePortraitMatting, @Nullable String mattingWorkDir) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(jobs, "jobs");
            Intent intent = new Intent(context, (Class<?>) TemplateVideoTrimActivity.class);
            Collection<TemplateVideoTrimJob> collection = jobs;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((TemplateVideoTrimJob) it.next()).getWidgetId());
            }
            intent.putStringArrayListExtra("extra_batch_widget_ids", new ArrayList<>(arrayList));
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TemplateVideoTrimJob) it2.next()).getSourceUri().toString());
            }
            intent.putStringArrayListExtra("extra_batch_video_uris", new ArrayList<>(arrayList2));
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it3 = collection.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((TemplateVideoTrimJob) it3.next()).getExportFilePath());
            }
            intent.putStringArrayListExtra("extra_batch_export_paths", new ArrayList<>(arrayList3));
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it4 = collection.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((TemplateVideoTrimJob) it4.next()).getCoverFilePath());
            }
            intent.putStringArrayListExtra("extra_batch_cover_paths", new ArrayList<>(arrayList4));
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it5 = collection.iterator();
            while (it5.hasNext()) {
                arrayList5.add(((TemplateVideoTrimJob) it5.next()).getMediaType().name());
            }
            intent.putStringArrayListExtra("extra_batch_media_types", new ArrayList<>(arrayList5));
            intent.putExtra("extra_max_trim_ms", maxTrimMs);
            intent.putExtra("extra_min_trim_ms", minTrimMs);
            intent.putExtra("extra_export_fps", exportFps);
            intent.putExtra("extra_reject_gif", rejectGif);
            intent.putExtra("extra_scale_to_720p", scaleTo720p);
            intent.putExtra("extra_require_portrait_matting", requirePortraitMatting);
            if (mattingWorkDir != null) {
                if (StringsKt.isBlank(mattingWorkDir)) {
                    mattingWorkDir = null;
                }
                if (mattingWorkDir != null) {
                    intent.putExtra("extra_matting_work_dir", mattingWorkDir);
                }
            }
            return intent;
        }

        @NotNull
        public final Intent c(@NotNull Context context, @NotNull Uri sourceUri, @NotNull String exportFilePath, @NotNull String widgetId, @NotNull TemplateSlotMediaType mediaType, @NotNull String coverFilePath, int exportWidthPx, int exportHeightPx, int cropWidthPx, int cropHeightPx, long maxTrimMs, long minTrimMs, int exportFps, boolean rejectGif, boolean scaleTo720p, boolean requirePortraitMatting, @Nullable String mattingWorkDir) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
            Intrinsics.checkNotNullParameter(exportFilePath, "exportFilePath");
            Intrinsics.checkNotNullParameter(widgetId, "widgetId");
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            Intrinsics.checkNotNullParameter(coverFilePath, "coverFilePath");
            Intent intentA = a(context, CollectionsKt.listOf(new TemplateVideoTrimJob(widgetId, sourceUri, mediaType, exportFilePath, coverFilePath)), maxTrimMs, minTrimMs, exportFps, rejectGif, scaleTo720p, requirePortraitMatting, mattingWorkDir);
            if (exportWidthPx > 0) {
                intentA.putExtra("extra_export_width_px", exportWidthPx);
            }
            if (exportHeightPx > 0) {
                intentA.putExtra("extra_export_height_px", exportHeightPx);
            }
            if (cropWidthPx > 0) {
                intentA.putExtra("extra_crop_width_px", cropWidthPx);
            }
            if (cropHeightPx > 0) {
                intentA.putExtra("extra_crop_height_px", cropHeightPx);
            }
            return intentA;
        }

        @NotNull
        public final ArrayList<TemplateVideoTrimResult> e(@Nullable Intent intent) {
            ArrayList<TemplateVideoTrimResult> arrayListC = zzm.a.c(intent, "extra_result_items", TemplateVideoTrimResult.class);
            return arrayListC == null ? new ArrayList<>() : arrayListC;
        }

        @Nullable
        public final VideoEditTrimConfig f(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Uri uri = (Uri) intent.getParcelableExtra("extra_video_uri");
            if (uri == null) {
                return null;
            }
            return new VideoEditTrimConfig(uri, intent.getStringExtra("extra_export_file_path"), intent.getIntExtra("extra_export_width_px", 0), intent.getIntExtra("extra_export_height_px", 0), intent.getIntExtra("extra_crop_width_px", 0), intent.getIntExtra("extra_crop_height_px", 0), intent.getLongExtra("extra_max_trim_ms", 5000L), intent.getLongExtra("extra_min_trim_ms", 1000L), RangesKt.coerceAtLeast(intent.getIntExtra("extra_export_fps", 24), 1), intent.getBooleanExtra("extra_reject_gif", false), false, intent.getBooleanExtra("extra_scale_to_720p", false), 1024, null);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b$a;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b$a;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b;", "", "toastRes", "", "resumePlayback", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$b$a, reason: from toString */
        public static final /* data */ class Failure extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int toastRes;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean resumePlayback;

            public Failure(int i, boolean z) {
                super(null);
                this.toastRes = i;
                this.resumePlayback = z;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getResumePlayback() {
                return this.resumePlayback;
            }

            /* renamed from: b, reason: from getter */
            public final int getToastRes() {
                return this.toastRes;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return this.toastRes == failure.toastRes && this.resumePlayback == failure.resumePlayback;
            }

            public int hashCode() {
                return (Integer.hashCode(this.toastRes) * 31) + Boolean.hashCode(this.resumePlayback);
            }

            @NotNull
            public String toString() {
                return "Failure(toastRes=" + this.toastRes + ", resumePlayback=" + this.resumePlayback + ")";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b$b;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$b$b, reason: collision with other inner class name */
        public static final /* data */ class C0458b extends b {

            @NotNull
            public static final C0458b a = new C0458b();

            public C0458b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C0458b);
            }

            public int hashCode() {
                return 2104527740;
            }

            @NotNull
            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$c", "Lcom/oplus/aiunit/vision/ijo;", "", "pause", "()V", "play", "", "isPlaying", "()Z", "", "getCurrentPositionMs", "()J", "positionMs", "seekTo", "(J)V", "trimInMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements ijo {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.ijo
        public boolean a(long trimInMs) {
            if (TemplateVideoTrimActivity.this.session.getExportInFlight()) {
                return false;
            }
            long currentPositionMs = TemplateVideoTrimActivity.this.session.f().getCurrentPositionMs();
            if (Math.abs(currentPositionMs - trimInMs) <= 80) {
                TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn = false;
                TemplateVideoTrimActivity.this.trimBoundaryHandled = false;
                hnp.d("TemplateVideoTrimActivity", "playFromTrimIn skip seek cur=" + currentPositionMs + " trimIn=" + trimInMs);
                TemplateVideoTrimActivity.this.session.f().play();
                return true;
            }
            TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn = true;
            TemplateVideoTrimActivity.this.pendingPlayTrimInMs = trimInMs;
            hnp.d("TemplateVideoTrimActivity", "playFromTrimIn await seek cur=" + currentPositionMs + " trimIn=" + trimInMs);
            TemplateVideoTrimActivity.this.session.f().q(trimInMs, SeekMode.PRECISE);
            return false;
        }

        @Override // com.oplus.aiunit.vision.ijo
        public long getCurrentPositionMs() {
            return TemplateVideoTrimActivity.this.session.f().getCurrentPositionMs();
        }

        @Override // com.oplus.aiunit.vision.ijo
        public boolean isPlaying() {
            return TemplateVideoTrimActivity.this.session.f().isPlaying();
        }

        @Override // com.oplus.aiunit.vision.ijo
        public void pause() {
            TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn = false;
            TemplateVideoTrimActivity.this.session.f().pause();
        }

        @Override // com.oplus.aiunit.vision.ijo
        public void play() {
            if (TemplateVideoTrimActivity.this.session.getExportInFlight()) {
                return;
            }
            TemplateVideoTrimActivity.this.session.f().play();
        }

        @Override // com.oplus.aiunit.vision.ijo
        public void seekTo(long positionMs) {
            TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn = false;
            TemplateVideoTrimActivity.this.session.f().q(positionMs, SeekMode.PRECISE);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$d", "Lcom/oplus/aiunit/vision/cpe;", "", "duration", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JII)V", "positionMs", "b", "(J)V", "", "cause", "onError", "(Ljava/lang/Throwable;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements cpe {
        public d() {
        }

        public static final void j(final TemplateVideoTrimActivity templateVideoTrimActivity) {
            new HealthAlertDialogBuilder(templateVideoTrimActivity).setTitle(R$string.watch_face_video_decode_not_support).setMessage(R$string.watch_face_video_please_change_file).setCancelable(false).setPositiveButton(R$string.watch_face_not_support_agree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.a4n
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TemplateVideoTrimActivity.d.k(templateVideoTrimActivity, dialogInterface, i);
                }
            }).create().show();
        }

        public static final void k(TemplateVideoTrimActivity templateVideoTrimActivity, DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            templateVideoTrimActivity.Jb();
        }

        public static final void l(TemplateVideoTrimActivity templateVideoTrimActivity) {
            templateVideoTrimActivity.vb();
        }

        public static final void m(TemplateVideoTrimActivity templateVideoTrimActivity, long j, long j2, long j3) {
            TemplateTrimControlBarView2 templateTrimControlBarView2 = templateVideoTrimActivity.controllerView;
            TemplateTrimControlBarView2 templateTrimControlBarView22 = null;
            if (templateTrimControlBarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                templateTrimControlBarView2 = null;
            }
            templateTrimControlBarView2.z(RangesKt.coerceIn(j, j2, j3));
            TemplateTrimControlBarView2 templateTrimControlBarView23 = templateVideoTrimActivity.controllerView;
            if (templateTrimControlBarView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            } else {
                templateTrimControlBarView22 = templateTrimControlBarView23;
            }
            templateTrimControlBarView22.A();
        }

        public static final void n(TemplateVideoTrimActivity templateVideoTrimActivity, long j) {
            TemplateTrimControlBarView2 templateTrimControlBarView2 = templateVideoTrimActivity.controllerView;
            TemplateTrimControlBarView2 templateTrimControlBarView22 = null;
            if (templateTrimControlBarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                templateTrimControlBarView2 = null;
            }
            templateTrimControlBarView2.z(j);
            TemplateTrimControlBarView2 templateTrimControlBarView23 = templateVideoTrimActivity.controllerView;
            if (templateTrimControlBarView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            } else {
                templateTrimControlBarView22 = templateTrimControlBarView23;
            }
            templateTrimControlBarView22.y();
        }

        public static final void o(TemplateVideoTrimActivity templateVideoTrimActivity, long j) {
            TemplateTrimControlBarView2 templateTrimControlBarView2 = templateVideoTrimActivity.controllerView;
            if (templateTrimControlBarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                templateTrimControlBarView2 = null;
            }
            templateTrimControlBarView2.z(j);
        }

        public static final void p(TemplateVideoTrimActivity templateVideoTrimActivity, long j, VideoEditTrimConfig videoEditTrimConfig) {
            TemplateTrimControlBarView2 templateTrimControlBarView2;
            VideoLibTrimSession videoLibTrimSession = templateVideoTrimActivity.session;
            FrameLayout frameLayout = templateVideoTrimActivity.previewHost;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewHost");
                frameLayout = null;
            }
            int width = frameLayout.getWidth();
            FrameLayout frameLayout2 = templateVideoTrimActivity.previewHost;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewHost");
                frameLayout2 = null;
            }
            videoLibTrimSession.h(width, frameLayout2.getHeight(), templateVideoTrimActivity.videoWidth, templateVideoTrimActivity.videoHeight);
            TemplateTrimControlBarView2 templateTrimControlBarView22 = templateVideoTrimActivity.controllerView;
            if (templateTrimControlBarView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                templateTrimControlBarView2 = null;
            } else {
                templateTrimControlBarView2 = templateTrimControlBarView22;
            }
            templateTrimControlBarView2.x(j, videoEditTrimConfig.getMaxTrimMs(), videoEditTrimConfig.getMinTrimMs(), templateVideoTrimActivity.playback);
            templateVideoTrimActivity.Bb(CollectionsKt.emptyList());
        }

        @Override // com.oplus.aiunit.vision.cpe
        public void a(final long duration, int width, int height) {
            if (TemplateVideoTrimActivity.this.timelineInitialized) {
                return;
            }
            TemplateVideoTrimActivity.this.timelineInitialized = true;
            TemplateVideoTrimActivity.this.previewReady = true;
            TemplateVideoTrimActivity.this.durationMs = duration;
            TemplateVideoTrimActivity.this.videoWidth = width;
            TemplateVideoTrimActivity.this.videoHeight = height;
            final VideoEditTrimConfig videoEditTrimConfig = TemplateVideoTrimActivity.this.trimConfig;
            if (videoEditTrimConfig == null) {
                return;
            }
            com.heytap.health.watchface.business.creation.category.template.trim.c cVar = com.heytap.health.watchface.business.creation.category.template.trim.c.a;
            c.InitialTrim initialTrimB = cVar.b(duration, videoEditTrimConfig.getMaxTrimMs());
            List<c.FrameStripItem> listA = cVar.a(duration / 1000.0d, videoEditTrimConfig.getMaxTrimMs(), RangesKt.coerceAtLeast(TemplateVideoTrimActivity.this.visibleStripWidthPx, 1), RangesKt.coerceAtLeast(TemplateVideoTrimActivity.this.thumbPx, 1));
            TemplateVideoTrimActivity.this.frameStripItems = listA;
            TemplateVideoTrimActivity.this.session.j(videoEditTrimConfig.getSourceUri(), TemplateVideoTrimActivity.this.thumbPx, listA.size() > 1 ? RangesKt.coerceAtLeast(listA.get(1).getTimeMs() - listA.get(0).getTimeMs(), 200L) : 1000L);
            TemplateVideoTrimActivity.this.session.t(initialTrimB.getTrimInMs(), initialTrimB.getTrimOutMs());
            TemplateVideoTrimActivity.this.session.s(initialTrimB.getTrimInMs());
            TemplateVideoTrimActivity templateVideoTrimActivity = TemplateVideoTrimActivity.this;
            templateVideoTrimActivity.pxPerMs = cVar.c(templateVideoTrimActivity.visibleStripWidthPx, initialTrimB.getTrimOutMs() - initialTrimB.getTrimInMs());
            final TemplateVideoTrimActivity templateVideoTrimActivity2 = TemplateVideoTrimActivity.this;
            templateVideoTrimActivity2.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.u3n
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateVideoTrimActivity.d.p(templateVideoTrimActivity2, duration, videoEditTrimConfig);
                }
            });
            TemplateVideoTrimActivity.this.session.f().q(initialTrimB.getTrimInMs(), SeekMode.PRECISE);
        }

        @Override // com.oplus.aiunit.vision.cpe
        public void b(final long positionMs) {
            if (TemplateVideoTrimActivity.this.durationMs <= 0) {
                return;
            }
            if (TemplateVideoTrimActivity.this.previewPlaceholderVisible) {
                final TemplateVideoTrimActivity templateVideoTrimActivity = TemplateVideoTrimActivity.this;
                templateVideoTrimActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.w3n
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateVideoTrimActivity.d.l(templateVideoTrimActivity);
                    }
                });
            }
            TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateVideoTrimActivity.this.controllerView;
            TemplateTrimControlBarView2 templateTrimControlBarView22 = null;
            if (templateTrimControlBarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                templateTrimControlBarView2 = null;
            }
            final long trimInMs = templateTrimControlBarView2.getMTrimInTime();
            TemplateTrimControlBarView2 templateTrimControlBarView23 = TemplateVideoTrimActivity.this.controllerView;
            if (templateTrimControlBarView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            } else {
                templateTrimControlBarView22 = templateTrimControlBarView23;
            }
            final long trimOutMs = templateTrimControlBarView22.getMTrimOutTime();
            if (TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn) {
                if (Math.abs(positionMs - TemplateVideoTrimActivity.this.pendingPlayTrimInMs) > 80) {
                    return;
                }
                TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn = false;
                TemplateVideoTrimActivity.this.trimBoundaryHandled = false;
                if (!TemplateVideoTrimActivity.this.session.getExportInFlight()) {
                    TemplateVideoTrimActivity.this.session.f().play();
                }
                final TemplateVideoTrimActivity templateVideoTrimActivity2 = TemplateVideoTrimActivity.this;
                templateVideoTrimActivity2.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.x3n
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateVideoTrimActivity.d.m(templateVideoTrimActivity2, positionMs, trimInMs, trimOutMs);
                    }
                });
                return;
            }
            if (!TemplateVideoTrimActivity.this.trimBoundaryHandled || positionMs >= trimOutMs) {
                if (TemplateVideoTrimActivity.this.trimRangePlaybackActive || positionMs >= trimInMs) {
                    if (positionMs < trimOutMs) {
                        TemplateVideoTrimActivity.this.trimBoundaryHandled = false;
                        final TemplateVideoTrimActivity templateVideoTrimActivity3 = TemplateVideoTrimActivity.this;
                        templateVideoTrimActivity3.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z3n
                            @Override // java.lang.Runnable
                            public final void run() {
                                TemplateVideoTrimActivity.d.o(templateVideoTrimActivity3, positionMs);
                            }
                        });
                        return;
                    }
                    if (!TemplateVideoTrimActivity.this.trimBoundaryHandled) {
                        TemplateVideoTrimActivity.this.trimBoundaryHandled = true;
                        TemplateVideoTrimActivity.this.trimRangePlaybackActive = false;
                        TemplateVideoTrimActivity.this.pendingPlayAfterSeekToTrimIn = false;
                        TemplateVideoTrimActivity.this.session.f().pause();
                        hnp.d("TemplateVideoTrimActivity", "trim boundary pause at positionMs=" + positionMs + " trimOut=" + trimOutMs);
                    }
                    final TemplateVideoTrimActivity templateVideoTrimActivity4 = TemplateVideoTrimActivity.this;
                    templateVideoTrimActivity4.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.y3n
                        @Override // java.lang.Runnable
                        public final void run() {
                            TemplateVideoTrimActivity.d.n(templateVideoTrimActivity4, trimOutMs);
                        }
                    });
                }
            }
        }

        @Override // com.oplus.aiunit.vision.cpe
        public void onError(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            hnp.b("TemplateVideoTrimActivity", "playback error: " + cause.getMessage());
            final TemplateVideoTrimActivity templateVideoTrimActivity = TemplateVideoTrimActivity.this;
            templateVideoTrimActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v3n
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateVideoTrimActivity.d.j(templateVideoTrimActivity);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$e", "Lcom/oplus/aiunit/vision/cpe;", "", "duration", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JII)V", "positionMs", "b", "(J)V", "", "cause", "onError", "(Ljava/lang/Throwable;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements cpe {
        public final /* synthetic */ int a;
        public final /* synthetic */ TemplateVideoTrimActivity b;

        public e(int i, TemplateVideoTrimActivity templateVideoTrimActivity) {
            this.a = i;
            this.b = templateVideoTrimActivity;
        }

        @Override // com.oplus.aiunit.vision.cpe
        public void a(long duration, int width, int height) {
            if (this.a == this.b.sourceGeneration) {
                this.b.playbackListener.a(duration, width, height);
            }
        }

        @Override // com.oplus.aiunit.vision.cpe
        public void b(long positionMs) {
            if (this.a == this.b.sourceGeneration) {
                this.b.playbackListener.b(positionMs);
            }
        }

        @Override // com.oplus.aiunit.vision.cpe
        public void onError(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            if (this.a == this.b.sourceGeneration) {
                this.b.playbackListener.onError(cause);
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6", f = "TemplateVideoTrimActivity.kt", i = {}, l = {815}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTemplateVideoTrimActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$onCreate$6\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,1037:1\n49#2:1038\n51#2:1042\n46#3:1039\n51#3:1041\n105#4:1040\n*S KotlinDebug\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$onCreate$6\n*L\n813#1:1038\n813#1:1042\n813#1:1039\n813#1:1041\n813#1:1040\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/oplus/aiunit/vision/icn;", "it", "", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6$2", f = "TemplateVideoTrimActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<List<? extends ThumbnailFrame>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TemplateVideoTrimActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TemplateVideoTrimActivity templateVideoTrimActivity, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = templateVideoTrimActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends ThumbnailFrame> list, Continuation<? super Unit> continuation) {
                return invoke2((List<ThumbnailFrame>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List list = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.Bb(list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<ThumbnailFrame> list, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TemplateVideoTrimActivity.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final StateFlow<TimelineState> state = TemplateVideoTrimActivity.this.session.u().getState();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<List<? extends ThumbnailFrame>>() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6$invokeSuspend$$inlined$map$1

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$onCreate$6\n*L\n1#1,49:1\n50#2:50\n813#3:51\n*E\n"})
                    /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6$invokeSuspend$$inlined$map$1$2", f = "TemplateVideoTrimActivity.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$onCreate$6$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.i = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.i;
                                List<ThumbnailFrame> listF = ((TimelineState) obj).f();
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(listF, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super List<? extends ThumbnailFrame>> flowCollector, Continuation continuation) {
                        Object objCollect = state.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                });
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(TemplateVideoTrimActivity.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit Fb(final TemplateVideoTrimActivity templateVideoTrimActivity, int i) {
        final int i2 = ((i * 15) / 100) + 85;
        templateVideoTrimActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.s3n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateVideoTrimActivity.Gb(this.i, i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void Gb(TemplateVideoTrimActivity templateVideoTrimActivity, int i) {
        templateVideoTrimActivity.Lb(i);
    }

    public static final void Mb(TemplateVideoTrimActivity templateVideoTrimActivity, int i) {
        COUIHorizontalProgressBar cOUIHorizontalProgressBar;
        AlertDialog alertDialog = templateVideoTrimActivity.compileDialog;
        if (alertDialog == null || (cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) alertDialog.findViewById(R$id.progress)) == null) {
            return;
        }
        cOUIHorizontalProgressBar.setProgress(RangesKt.coerceIn(i, 0, 100));
    }

    public static final void tb(TemplateVideoTrimActivity templateVideoTrimActivity, int i, int i2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        templateVideoTrimActivity.Lb(i + ((i2 * RangesKt.coerceIn(((Integer) animatedValue).intValue(), 0, 99)) / 100));
    }

    public static final void wb(TemplateVideoTrimActivity templateVideoTrimActivity) {
        ImageView imageView = templateVideoTrimActivity.previewPlaceholder;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
            imageView = null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = templateVideoTrimActivity.previewPlaceholder;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
            imageView2 = null;
        }
        imageView2.setAlpha(1.0f);
        ImageView imageView3 = templateVideoTrimActivity.previewPlaceholder;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
            imageView3 = null;
        }
        imageView3.setImageDrawable(null);
    }

    public static final void yb(TemplateVideoTrimActivity templateVideoTrimActivity) {
        templateVideoTrimActivity.Kb();
    }

    public final void Ab(TemplateVideoTrimJob nextJob, VideoEditTrimConfig config) {
        this.sourceGeneration++;
        this.currentJob = nextJob;
        this.trimConfig = config;
        this.timelineInitialized = false;
        this.previewReady = false;
        this.trimBoundaryHandled = false;
        this.trimRangePlaybackActive = false;
        this.pendingPlayAfterSeekToTrimIn = false;
        this.frameStripItems = CollectionsKt.emptyList();
        this.durationMs = 0L;
        this.videoWidth = 0;
        this.videoHeight = 0;
        this.pxPerMs = 1.0d;
        TemplateTrimControlBarView2 templateTrimControlBarView2 = this.controllerView;
        FrameLayout frameLayout = null;
        if (templateTrimControlBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            templateTrimControlBarView2 = null;
        }
        templateTrimControlBarView2.B();
        VideoLibTrimSession videoLibTrimSession = this.session;
        FrameLayout frameLayout2 = this.previewHost;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
        } else {
            frameLayout = frameLayout2;
        }
        videoLibTrimSession.p(frameLayout, config.getSourceUri(), config, zb(this.sourceGeneration));
        this.session.f().pause();
    }

    public final void Bb(List<ThumbnailFrame> thumbnails) {
        TemplateTrimControlBarView2 templateTrimControlBarView2;
        Object next;
        List<c.FrameStripItem> list = this.frameStripItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            templateTrimControlBarView2 = null;
            Bitmap bitmap = null;
            if (!it.hasNext()) {
                break;
            }
            c.FrameStripItem frameStripItem = (c.FrameStripItem) it.next();
            Iterator<T> it2 = thumbnails.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long jAbs = Math.abs(((ThumbnailFrame) next).getTimeMs() - frameStripItem.getTimeMs());
                    do {
                        Object next2 = it2.next();
                        long jAbs2 = Math.abs(((ThumbnailFrame) next2).getTimeMs() - frameStripItem.getTimeMs());
                        if (jAbs > jAbs2) {
                            next = next2;
                            jAbs = jAbs2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            ThumbnailFrame thumbnailFrame = (ThumbnailFrame) next;
            long timeMs = frameStripItem.getTimeMs();
            int widthPx = frameStripItem.getWidthPx();
            if (thumbnailFrame != null) {
                bitmap = thumbnailFrame.getBitmap();
            }
            arrayList.add(new VideoBean(timeMs, widthPx, bitmap));
        }
        TemplateTrimControlBarView2 templateTrimControlBarView22 = this.controllerView;
        if (templateTrimControlBarView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerView");
        } else {
            templateTrimControlBarView2 = templateTrimControlBarView22;
        }
        templateTrimControlBarView2.G(arrayList);
    }

    public final Uri Cb(TemplateVideoTrimJob job) {
        if (job.getMediaType() != TemplateSlotMediaType.LIVEPHOTO) {
            return job.getSourceUri();
        }
        c4n c4nVar = c4n.a;
        Uri sourceUri = job.getSourceUri();
        File parentFile = new File(job.getExportFilePath()).getParentFile();
        if (parentFile == null) {
            parentFile = getFilesDir();
        }
        Intrinsics.checkNotNull(parentFile);
        Uri uriI = c4nVar.i(this, sourceUri, parentFile);
        return uriI == null ? job.getSourceUri() : uriI;
    }

    public final void Db(boolean resumePlayback) {
        long currentPositionMs = this.session.f().getCurrentPositionMs();
        this.session.r();
        TemplateTrimControlBarView2 templateTrimControlBarView2 = null;
        if (resumePlayback) {
            TemplateTrimControlBarView2 templateTrimControlBarView22 = this.controllerView;
            if (templateTrimControlBarView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            } else {
                templateTrimControlBarView2 = templateTrimControlBarView22;
            }
            templateTrimControlBarView2.E(currentPositionMs);
            return;
        }
        TemplateTrimControlBarView2 templateTrimControlBarView23 = this.controllerView;
        if (templateTrimControlBarView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerView");
        } else {
            templateTrimControlBarView2 = templateTrimControlBarView23;
        }
        templateTrimControlBarView2.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Eb(String str, Uri uri, String str2, String str3, TemplateSlotMediaType templateSlotMediaType, Continuation<? super b> continuation) {
        TemplateVideoTrimActivity$runPortraitMattingAfterTrim$1 templateVideoTrimActivity$runPortraitMattingAfterTrim$1;
        File file;
        nsh nshVar;
        TemplateImageItem templateImageItem;
        String str4;
        VideoEffectPipeline videoEffectPipeline;
        Context applicationContext;
        String absolutePath;
        Function1 function1;
        File parentFile;
        if (continuation instanceof TemplateVideoTrimActivity$runPortraitMattingAfterTrim$1) {
            templateVideoTrimActivity$runPortraitMattingAfterTrim$1 = (TemplateVideoTrimActivity$runPortraitMattingAfterTrim$1) continuation;
            int i = templateVideoTrimActivity$runPortraitMattingAfterTrim$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVideoTrimActivity$runPortraitMattingAfterTrim$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVideoTrimActivity$runPortraitMattingAfterTrim$1 = new TemplateVideoTrimActivity$runPortraitMattingAfterTrim$1(this, continuation);
            }
        }
        TemplateVideoTrimActivity$runPortraitMattingAfterTrim$1 templateVideoTrimActivity$runPortraitMattingAfterTrim$12 = templateVideoTrimActivity$runPortraitMattingAfterTrim$1;
        Object obj = templateVideoTrimActivity$runPortraitMattingAfterTrim$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVideoTrimActivity$runPortraitMattingAfterTrim$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                File parentFile2 = new File(str).getParentFile();
                if (parentFile2 == null) {
                    return new b.Failure(R$string.watch_face_video_save_fail, false);
                }
                String stringExtra = getIntent().getStringExtra("extra_matting_work_dir");
                try {
                    if (stringExtra != null) {
                        if (StringsKt.isBlank(stringExtra)) {
                            stringExtra = null;
                        }
                        if (stringExtra != null) {
                            file = new File(stringExtra);
                        }
                        nshVar = (Intrinsics.areEqual(file, parentFile2) || (parentFile = parentFile2.getParentFile()) == null) ? null : new nsh(parentFile);
                        templateImageItem = new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, str3, null, null, null, uri.toString(), str2, true, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, templateSlotMediaType, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -29622273, -65537, 3, null);
                        videoEffectPipeline = VideoEffectPipeline.a;
                        applicationContext = getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        function1 = new Function1() { // from class: com.oplus.aiunit.vision.q3n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return TemplateVideoTrimActivity.Fb(this.i, ((Integer) obj2).intValue());
                            }
                        };
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$1 = SpillingKt.nullOutSpilledVariable(uri);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$3 = str3;
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$4 = SpillingKt.nullOutSpilledVariable(templateSlotMediaType);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$5 = SpillingKt.nullOutSpilledVariable(parentFile2);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$6 = SpillingKt.nullOutSpilledVariable(file);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$7 = SpillingKt.nullOutSpilledVariable(nshVar);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                        templateVideoTrimActivity$runPortraitMattingAfterTrim$12.label = 1;
                        if (videoEffectPipeline.f(applicationContext, templateImageItem, true, false, absolutePath, (64 & 32) != 0 ? null : nshVar, (64 & 64) != 0 ? StrokeParams.copy$default(kql.a(templateImageItem.getStrokeParams()), false, false, 0, 0.0f, 0.0f, 0, 0, 126, null) : null, (64 & 128) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.fho
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VideoEffectPipeline.h(((Integer) obj2).intValue());
                            }
                        } : function1, templateVideoTrimActivity$runPortraitMattingAfterTrim$12) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = str3;
                    }
                    videoEffectPipeline = VideoEffectPipeline.a;
                    applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    function1 = new Function1() { // from class: com.oplus.aiunit.vision.q3n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateVideoTrimActivity.Fb(this.i, ((Integer) obj2).intValue());
                        }
                    };
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$1 = SpillingKt.nullOutSpilledVariable(uri);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$3 = str3;
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$4 = SpillingKt.nullOutSpilledVariable(templateSlotMediaType);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$5 = SpillingKt.nullOutSpilledVariable(parentFile2);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$6 = SpillingKt.nullOutSpilledVariable(file);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$7 = SpillingKt.nullOutSpilledVariable(nshVar);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$8 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    templateVideoTrimActivity$runPortraitMattingAfterTrim$12.label = 1;
                    if (videoEffectPipeline.f(applicationContext, templateImageItem, true, false, absolutePath, (64 & 32) != 0 ? null : nshVar, (64 & 64) != 0 ? StrokeParams.copy$default(kql.a(templateImageItem.getStrokeParams()), false, false, 0, 0.0f, 0.0f, 0, 0, 126, null) : null, (64 & 128) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.fho
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VideoEffectPipeline.h(((Integer) obj2).intValue());
                        }
                    } : function1, templateVideoTrimActivity$runPortraitMattingAfterTrim$12) != coroutine_suspended) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    str4 = str3;
                    hnp.g("TemplateVideoTrimActivity", "portrait matting after trim failed widgetId=" + str4 + " " + e.getMessage());
                    if (!(e instanceof TemplateVideoMattingException)) {
                    }
                    return new b.Failure(TemplateLivephotoVideoMatting.INSTANCE.d(templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null), true);
                }
                file = parentFile2;
                if (Intrinsics.areEqual(file, parentFile2)) {
                }
                templateImageItem = new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, str3, null, null, null, uri.toString(), str2, true, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, templateSlotMediaType, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -29622273, -65537, 3, null);
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) templateVideoTrimActivity$runPortraitMattingAfterTrim$12.L$3;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    hnp.g("TemplateVideoTrimActivity", "portrait matting after trim failed widgetId=" + str4 + " " + e.getMessage());
                    TemplateVideoMattingException templateVideoMattingException = !(e instanceof TemplateVideoMattingException) ? (TemplateVideoMattingException) e : null;
                    return new b.Failure(TemplateLivephotoVideoMatting.INSTANCE.d(templateVideoMattingException != null ? templateVideoMattingException.getErrorCode() : null), true);
                }
            }
            return b.C0458b.a;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final void Hb() {
        COUIHorizontalProgressBar cOUIHorizontalProgressBar;
        if (this.compileDialog == null) {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Progress);
            cOUIAlertDialogBuilder.setTitle(getString(R$string.watch_face_video_saving));
            cOUIAlertDialogBuilder.setCancelable(false);
            this.compileDialog = cOUIAlertDialogBuilder.create();
        }
        AlertDialog alertDialog = this.compileDialog;
        if (alertDialog != null) {
            alertDialog.show();
        }
        AlertDialog alertDialog2 = this.compileDialog;
        if (alertDialog2 == null || (cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) alertDialog2.findViewById(R$id.progress)) == null) {
            return;
        }
        cOUIHorizontalProgressBar.setProgress(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Ib(TemplateVideoTrimJob templateVideoTrimJob, Uri uri, Continuation<? super Unit> continuation) {
        TemplateVideoTrimActivity$showPreviewPlaceholder$1 templateVideoTrimActivity$showPreviewPlaceholder$1;
        if (continuation instanceof TemplateVideoTrimActivity$showPreviewPlaceholder$1) {
            templateVideoTrimActivity$showPreviewPlaceholder$1 = (TemplateVideoTrimActivity$showPreviewPlaceholder$1) continuation;
            int i = templateVideoTrimActivity$showPreviewPlaceholder$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVideoTrimActivity$showPreviewPlaceholder$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVideoTrimActivity$showPreviewPlaceholder$1 = new TemplateVideoTrimActivity$showPreviewPlaceholder$1(this, continuation);
            }
        }
        Object objWithContext = templateVideoTrimActivity$showPreviewPlaceholder$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVideoTrimActivity$showPreviewPlaceholder$1.label;
        ImageView imageView = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1 templateVideoTrimActivity$showPreviewPlaceholder$bitmap$1 = new TemplateVideoTrimActivity$showPreviewPlaceholder$bitmap$1(this, uri, null);
            templateVideoTrimActivity$showPreviewPlaceholder$1.L$0 = templateVideoTrimJob;
            templateVideoTrimActivity$showPreviewPlaceholder$1.L$1 = SpillingKt.nullOutSpilledVariable(uri);
            templateVideoTrimActivity$showPreviewPlaceholder$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, templateVideoTrimActivity$showPreviewPlaceholder$bitmap$1, templateVideoTrimActivity$showPreviewPlaceholder$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateVideoTrimJob = (TemplateVideoTrimJob) templateVideoTrimActivity$showPreviewPlaceholder$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        Bitmap bitmap = (Bitmap) objWithContext;
        if (bitmap == null) {
            hnp.g("TemplateVideoTrimActivity", "placeholder first frame unavailable widgetId=" + templateVideoTrimJob.getWidgetId());
            return Unit.INSTANCE;
        }
        ImageView imageView2 = this.previewPlaceholder;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
            imageView2 = null;
        }
        imageView2.animate().cancel();
        ImageView imageView3 = this.previewPlaceholder;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
            imageView3 = null;
        }
        imageView3.setImageBitmap(bitmap);
        ImageView imageView4 = this.previewPlaceholder;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
            imageView4 = null;
        }
        imageView4.setAlpha(1.0f);
        ImageView imageView5 = this.previewPlaceholder;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
        } else {
            imageView = imageView5;
        }
        imageView.setVisibility(0);
        this.previewPlaceholderVisible = true;
        return Unit.INSTANCE;
    }

    public final void Jb() {
        if (!this.isBatchMode) {
            setResult(0);
            finish();
        } else {
            if (this.switchInFlight) {
                return;
            }
            this.pendingJobs.pollFirst();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TemplateVideoTrimActivity$skipCurrentJob$1(this, null), 3, null);
        }
    }

    public final void Kb() {
        VideoEditTrimConfig videoEditTrimConfig;
        if (this.previewReady || (videoEditTrimConfig = this.trimConfig) == null) {
            return;
        }
        VideoLibTrimSession videoLibTrimSession = this.session;
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        videoLibTrimSession.c(frameLayout, videoEditTrimConfig.getSourceUri(), videoEditTrimConfig, zb(this.sourceGeneration));
    }

    public final void Lb(final int progress) {
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p3n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateVideoTrimActivity.Mb(this.i, progress);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ob(Continuation<? super Unit> continuation) {
        TemplateVideoTrimActivity$advanceToNextJob$1 templateVideoTrimActivity$advanceToNextJob$1;
        TemplateVideoTrimJob templateVideoTrimJob;
        VideoEditTrimConfig videoEditTrimConfig;
        if (continuation instanceof TemplateVideoTrimActivity$advanceToNextJob$1) {
            templateVideoTrimActivity$advanceToNextJob$1 = (TemplateVideoTrimActivity$advanceToNextJob$1) continuation;
            int i = templateVideoTrimActivity$advanceToNextJob$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVideoTrimActivity$advanceToNextJob$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVideoTrimActivity$advanceToNextJob$1 = new TemplateVideoTrimActivity$advanceToNextJob$1(this, continuation);
            }
        }
        Object obj = templateVideoTrimActivity$advanceToNextJob$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVideoTrimActivity$advanceToNextJob$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                this.switchInFlight = true;
                TemplateVideoTrimJob templateVideoTrimJobPeekFirst = this.pendingJobs.peekFirst();
                if (templateVideoTrimJobPeekFirst == null) {
                    AlertDialog alertDialog = this.compileDialog;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                    ub();
                    return Unit.INSTANCE;
                }
                VideoEditTrimConfig videoEditTrimConfigQb = qb(templateVideoTrimJobPeekFirst);
                Uri sourceUri = videoEditTrimConfigQb.getSourceUri();
                templateVideoTrimActivity$advanceToNextJob$1.L$0 = templateVideoTrimJobPeekFirst;
                templateVideoTrimActivity$advanceToNextJob$1.L$1 = videoEditTrimConfigQb;
                templateVideoTrimActivity$advanceToNextJob$1.label = 1;
                if (Ib(templateVideoTrimJobPeekFirst, sourceUri, templateVideoTrimActivity$advanceToNextJob$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                templateVideoTrimJob = templateVideoTrimJobPeekFirst;
                videoEditTrimConfig = videoEditTrimConfigQb;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                videoEditTrimConfig = (VideoEditTrimConfig) templateVideoTrimActivity$advanceToNextJob$1.L$1;
                templateVideoTrimJob = (TemplateVideoTrimJob) templateVideoTrimActivity$advanceToNextJob$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            AlertDialog alertDialog2 = this.compileDialog;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            Ab(templateVideoTrimJob, videoEditTrimConfig);
            this.switchInFlight = false;
            return Unit.INSTANCE;
        } finally {
            this.switchInFlight = false;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isBatchMode) {
            Jb();
        } else {
            setResult(0);
            super.onBackPressed();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Uri uri;
        VideoEditTrimConfig videoEditTrimConfigF;
        super.onCreate(savedInstanceState);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("extra_batch_widget_ids");
        ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("extra_batch_video_uris");
        ArrayList<String> stringArrayListExtra3 = getIntent().getStringArrayListExtra("extra_batch_export_paths");
        ArrayList<String> stringArrayListExtra4 = getIntent().getStringArrayListExtra("extra_batch_cover_paths");
        ArrayList<String> stringArrayListExtra5 = getIntent().getStringArrayListExtra("extra_batch_media_types");
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty() && stringArrayListExtra2 != null && stringArrayListExtra.size() == stringArrayListExtra2.size() && stringArrayListExtra3 != null && stringArrayListExtra.size() == stringArrayListExtra3.size() && stringArrayListExtra4 != null && stringArrayListExtra.size() == stringArrayListExtra4.size() && stringArrayListExtra5 != null && stringArrayListExtra.size() == stringArrayListExtra5.size()) {
            this.isBatchMode = true;
            Iterator<Integer> it = CollectionsKt.getIndices(stringArrayListExtra).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                ArrayDeque<TemplateVideoTrimJob> arrayDeque = this.pendingJobs;
                String str = stringArrayListExtra.get(iNextInt);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                Uri uri2 = Uri.parse(stringArrayListExtra2.get(iNextInt));
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                TemplateSlotMediaType templateSlotMediaTypeA = TemplateSlotMediaType.INSTANCE.a(stringArrayListExtra5.get(iNextInt));
                String str2 = stringArrayListExtra3.get(iNextInt);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                String str3 = stringArrayListExtra4.get(iNextInt);
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                arrayDeque.addLast(new TemplateVideoTrimJob(str, uri2, templateSlotMediaTypeA, str2, str3));
            }
        }
        Uri sourceUri = (Uri) getIntent().getParcelableExtra("extra_video_uri");
        if (sourceUri != null) {
            uri = sourceUri;
        } else {
            TemplateVideoTrimJob templateVideoTrimJobPeekFirst = this.pendingJobs.peekFirst();
            if (templateVideoTrimJobPeekFirst != null) {
                sourceUri = templateVideoTrimJobPeekFirst.getSourceUri();
                uri = sourceUri;
            } else {
                uri = null;
            }
        }
        if (uri == null) {
            iin.e(getString(R$string.watch_face_video_save_fail));
            finish();
            return;
        }
        TemplateVideoTrimJob templateVideoTrimJobPeekFirst2 = this.pendingJobs.peekFirst();
        if (templateVideoTrimJobPeekFirst2 == null) {
            Uri uri3 = (Uri) getIntent().getParcelableExtra("extra_video_uri");
            if (uri3 != null) {
                TemplateSlotMediaType templateSlotMediaTypeA2 = TemplateSlotMediaType.INSTANCE.a(getIntent().getStringExtra("extra_media_type"));
                String stringExtra = getIntent().getStringExtra("extra_export_file_path");
                String str4 = stringExtra == null ? "" : stringExtra;
                String stringExtra2 = getIntent().getStringExtra("extra_export_cover_path");
                templateVideoTrimJobPeekFirst2 = new TemplateVideoTrimJob("", uri3, templateSlotMediaTypeA2, str4, stringExtra2 == null ? "" : stringExtra2);
            } else {
                templateVideoTrimJobPeekFirst2 = null;
            }
        }
        this.currentJob = templateVideoTrimJobPeekFirst2;
        if (templateVideoTrimJobPeekFirst2 == null || (videoEditTrimConfigF = qb(templateVideoTrimJobPeekFirst2)) == null) {
            Companion companion = INSTANCE;
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            videoEditTrimConfigF = companion.f(intent);
            if (videoEditTrimConfigF == null) {
                videoEditTrimConfigF = new VideoEditTrimConfig(uri, null, 0, 0, 0, 0, 0L, 0L, 0, false, false, false, 3580, null);
            }
        }
        this.trimConfig = videoEditTrimConfigF;
        Intrinsics.checkNotNull(videoEditTrimConfigF);
        if (videoEditTrimConfigF.getRejectGif() && xb(uri)) {
            iin.e(getString(R$string.watch_face_video_save_fail));
            finish();
            return;
        }
        VideoEditTrimConfig videoEditTrimConfig = this.trimConfig;
        Intrinsics.checkNotNull(videoEditTrimConfig);
        String exportFilePath = videoEditTrimConfig.getExportFilePath();
        if (exportFilePath == null || StringsKt.isBlank(exportFilePath)) {
            hnp.g("TemplateVideoTrimActivity", "trim requires export path");
            finish();
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
            window.setNavigationBarColor(Color.parseColor("#FF0A0A0A"));
        }
        changeStatusBarStyle(ViewCompat.MEASURED_STATE_MASK);
        setContentView(R$layout.watch_face_activity_template_video_trim);
        View viewFindViewById = findViewById(com.heytap.health.watch.watchface.R$id.video_preview_host);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.previewHost = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(com.heytap.health.watch.watchface.R$id.video_preview_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.previewPlaceholder = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.heytap.health.watch.watchface.R$id.controlBarView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TemplateTrimControlBarView2 templateTrimControlBarView2 = (TemplateTrimControlBarView2) viewFindViewById3;
        this.controllerView = templateTrimControlBarView2;
        if (templateTrimControlBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            templateTrimControlBarView2 = null;
        }
        templateTrimControlBarView2.setCancelDoneClickListener(this.cancelDoneListener);
        this.thumbPx = oth.a(this, 30.0f);
        this.visibleStripWidthPx = oth.e(this) - oth.a(this, 96.0f);
        FrameLayout frameLayout = this.previewHost;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewHost");
            frameLayout = null;
        }
        frameLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.r3n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateVideoTrimActivity.yb(this.i);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass6(null), 3, null);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.session.q();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.session.l();
        TemplateTrimControlBarView2 templateTrimControlBarView2 = this.controllerView;
        if (templateTrimControlBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerView");
            templateTrimControlBarView2 = null;
        }
        templateTrimControlBarView2.A();
        super.onPause();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.session.m();
        this.session.n();
    }

    public final Object pb(Continuation<? super Unit> continuation) {
        Window window;
        View decorView;
        AlertDialog alertDialog = this.compileDialog;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new TemplateVideoTrimActivity$awaitCompileProgressRendered$2(decorView, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final VideoEditTrimConfig qb(TemplateVideoTrimJob job) {
        return new VideoEditTrimConfig(Cb(job), job.getExportFilePath(), 0, 0, 0, 0, getIntent().getLongExtra("extra_max_trim_ms", 5000L), getIntent().getLongExtra("extra_min_trim_ms", 1000L), RangesKt.coerceAtLeast(getIntent().getIntExtra("extra_export_fps", 24), 1), getIntent().getBooleanExtra("extra_reject_gif", false), false, getIntent().getBooleanExtra("extra_scale_to_720p", false), 1084, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri rb(TemplateVideoTrimJob job, Uri trimmedVideoUri) {
        Object objM4889constructorimpl;
        Uri uriFromFile;
        if (job == null) {
            return null;
        }
        File file = new File(job.getCoverFilePath());
        try {
            Result.Companion companion = Result.INSTANCE;
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            Bitmap bitmapG = VideoEditSessionHelper.a.g(this, trimmedVideoUri);
            if (bitmapG == null) {
                uriFromFile = null;
                objM4889constructorimpl = Result.m4889constructorimpl(uriFromFile);
            } else {
                in1.K(bitmapG, file.getAbsolutePath());
                if (!file.isFile() || file.length() <= 0) {
                    file = null;
                }
                if (file != null) {
                    uriFromFile = Uri.fromFile(file);
                }
                objM4889constructorimpl = Result.m4889constructorimpl(uriFromFile);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.b("TemplateVideoTrimActivity", "create Live Photo cover failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (Uri) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sb(Uri uri, final int i, int i2, Continuation<? super Uri> continuation) throws Throwable {
        TemplateVideoTrimActivity$createCoverUriWithProgress$1 templateVideoTrimActivity$createCoverUriWithProgress$1;
        ValueAnimator valueAnimator;
        if (continuation instanceof TemplateVideoTrimActivity$createCoverUriWithProgress$1) {
            templateVideoTrimActivity$createCoverUriWithProgress$1 = (TemplateVideoTrimActivity$createCoverUriWithProgress$1) continuation;
            int i3 = templateVideoTrimActivity$createCoverUriWithProgress$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateVideoTrimActivity$createCoverUriWithProgress$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateVideoTrimActivity$createCoverUriWithProgress$1 = new TemplateVideoTrimActivity$createCoverUriWithProgress$1(this, continuation);
            }
        }
        Object objWithContext = templateVideoTrimActivity$createCoverUriWithProgress$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateVideoTrimActivity$createCoverUriWithProgress$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            final int iCoerceAtLeast = RangesKt.coerceAtLeast(i2 - i, 0);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.o3n
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    TemplateVideoTrimActivity.tb(this.i, i, iCoerceAtLeast, valueAnimator2);
                }
            });
            if (iCoerceAtLeast > 0) {
                valueAnimatorOfInt.start();
            }
            try {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TemplateVideoTrimActivity$createCoverUriWithProgress$2 templateVideoTrimActivity$createCoverUriWithProgress$2 = new TemplateVideoTrimActivity$createCoverUriWithProgress$2(this, uri, null);
                templateVideoTrimActivity$createCoverUriWithProgress$1.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                templateVideoTrimActivity$createCoverUriWithProgress$1.L$1 = valueAnimatorOfInt;
                templateVideoTrimActivity$createCoverUriWithProgress$1.I$0 = i;
                templateVideoTrimActivity$createCoverUriWithProgress$1.I$1 = i2;
                templateVideoTrimActivity$createCoverUriWithProgress$1.I$2 = iCoerceAtLeast;
                templateVideoTrimActivity$createCoverUriWithProgress$1.label = 1;
                objWithContext = BuildersKt.withContext(io2, templateVideoTrimActivity$createCoverUriWithProgress$2, templateVideoTrimActivity$createCoverUriWithProgress$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                valueAnimator = valueAnimatorOfInt;
            } catch (Throwable th) {
                th = th;
                valueAnimator = valueAnimatorOfInt;
                valueAnimator.cancel();
                Lb(i2);
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = templateVideoTrimActivity$createCoverUriWithProgress$1.I$1;
            valueAnimator = (ValueAnimator) templateVideoTrimActivity$createCoverUriWithProgress$1.L$1;
            try {
                ResultKt.throwOnFailure(objWithContext);
            } catch (Throwable th2) {
                th = th2;
                valueAnimator.cancel();
                Lb(i2);
                throw th;
            }
        }
        Uri uri2 = (Uri) objWithContext;
        valueAnimator.cancel();
        Lb(i2);
        return uri2;
    }

    public final void ub() {
        if (this.resultQueue.isEmpty()) {
            setResult(0);
            finish();
        } else {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.resultQueue);
            this.resultQueue.clear();
            setResult(-1, new Intent().putParcelableArrayListExtra("extra_result_items", arrayList));
            finish();
        }
    }

    public final void vb() {
        if (this.previewPlaceholderVisible) {
            this.previewPlaceholderVisible = false;
            ImageView imageView = this.previewPlaceholder;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewPlaceholder");
                imageView = null;
            }
            imageView.animate().alpha(0.0f).setDuration(120L).withEndAction(new Runnable() { // from class: com.oplus.aiunit.vision.t3n
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateVideoTrimActivity.wb(this.i);
                }
            }).start();
        }
    }

    public final boolean xb(Uri uri) {
        String type = getContentResolver().getType(uri);
        if (type != null && StringsKt.contains((CharSequence) type, (CharSequence) "gif", true)) {
            return true;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.endsWith(string, ".gif", true);
    }

    public final cpe zb(int generation) {
        return new e(generation, this);
    }
}
