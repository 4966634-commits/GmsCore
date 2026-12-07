package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.model.SeekMode;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplatePreviewGlGate;
import com.oplus.aiunit.vision.EditVideoMultiContext;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i1n;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.myd;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.vgo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 Á\u00022\u00020\u0001:\bÜ\u0001©\u0001Ú\u0001Þ\u0001B§\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012&\b\u0002\u0010\u0016\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b(\u0010 J#\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010)\u001a\u00020\u001d2\b\b\u0002\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010/J \u00103\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u000201H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000207H\u0002¢\u0006\u0004\b:\u00109J'\u0010>\u001a\u0002072\u0006\u0010;\u001a\u0002072\u0006\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b>\u0010?J'\u0010@\u001a\u0002072\u0006\u0010;\u001a\u0002072\u0006\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BJ \u0010C\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010/J \u0010F\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bF\u0010DJ(\u0010H\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020\u0017H\u0082@¢\u0006\u0004\bH\u0010IJ(\u0010K\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u0017H\u0082@¢\u0006\u0004\bK\u0010IJ \u0010L\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bL\u0010DJ(\u0010M\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u0017H\u0082@¢\u0006\u0004\bM\u0010IJ\u001f\u0010N\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010OJ \u0010Q\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010P\u001a\u000201H\u0082@¢\u0006\u0004\bQ\u00104J*\u0010S\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010R\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\bS\u0010TJ5\u0010V\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00052\b\b\u0002\u0010U\u001a\u00020\u00172\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bV\u0010WJ!\u0010Y\u001a\u00020X2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010R\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b[\u0010'J\u0019\u0010\\\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\\\u0010]J1\u0010a\u001a\u00020\u00152\u0006\u0010_\u001a\u00020^2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010`\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\"2\u0006\u0010c\u001a\u00020\"H\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0015H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u00172\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bh\u0010iJ1\u0010j\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\"2\b\u0010R\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010n\u001a\u00020\u00152\u0006\u0010m\u001a\u00020lH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u00152\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bp\u0010qJ0\u0010t\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010r\u001a\u0002012\u0006\u0010s\u001a\u000201H\u0082@¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u000207H\u0002¢\u0006\u0004\bv\u00109J \u0010x\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010w\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bx\u0010DJ\u000f\u0010y\u001a\u00020\u0015H\u0002¢\u0006\u0004\by\u0010gJ'\u0010z\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010r\u001a\u0002012\u0006\u0010s\u001a\u000201H\u0002¢\u0006\u0004\bz\u0010{J,\u0010\u007f\u001a\u0004\u0018\u00010}2\u0006\u0010|\u001a\u00020\u00172\b\u0010~\u001a\u0004\u0018\u00010}2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0081\u0001\u0010BJ\u0013\u0010\u0082\u0001\u001a\u00020\u0015H\u0082@¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\u0015H\u0002¢\u0006\u0005\b\u0084\u0001\u0010gJ$\u0010\u0087\u0001\u001a\u00020\u00152\u0007\u0010\u0085\u0001\u001a\u0002012\u0007\u0010\u0086\u0001\u001a\u000201H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J>\u0010\u008b\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u00020\u00172\u0019\u0010\u008a\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001Je\u0010\u0090\u0001\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010`\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u00020\u00172\u0007\u0010\u008d\u0001\u001a\u00020\u00172\u0019\u0010\u008a\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u00132\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J/\u0010\u0094\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0082@¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0019\u0010\u0096\u0001\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0096\u0001\u0010'JF\u0010\u0097\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u0089\u0001\u001a\u00020\u00172\u0019\u0010\u008a\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\"\u0010\u0099\u0001\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00052\u0006\u0010w\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001JR\u0010\u009c\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u009b\u0001\u001a\u00020\"2\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00012\u0019\u0010\u008a\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0013H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J/\u0010\u009e\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0082@¢\u0006\u0006\b\u009e\u0001\u0010\u0095\u0001J\u0090\u0001\u0010¥\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u009f\u0001\u001a\u00020\u001d2\u0007\u0010 \u0001\u001a\u00020\"2\b\u0010¡\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00172\t\b\u0002\u0010¢\u0001\u001a\u00020\u00172\u000b\b\u0002\u0010£\u0001\u001a\u0004\u0018\u00010\"2\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010\"2\u0006\u0010P\u001a\u0002012\u0019\u0010\u008a\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0013H\u0082@¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0019\u0010§\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0005\b§\u0001\u0010/J\u0019\u0010¨\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0005\b¨\u0001\u0010/J\u0019\u0010©\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0005\b©\u0001\u0010/J,\u0010ª\u0001\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0007\u0010\u009f\u0001\u001a\u00020\u001d2\u0006\u0010P\u001a\u000201H\u0082@¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001b\u0010\u00ad\u0001\u001a\u00020\u00152\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u0011¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001a\u0010±\u0001\u001a\u00020\u00152\b\u0010°\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0012\u0010³\u0001\u001a\u0004\u0018\u00010}¢\u0006\u0006\b³\u0001\u0010´\u0001J\u000f\u0010µ\u0001\u001a\u00020\u0017¢\u0006\u0005\bµ\u0001\u0010BJ\u001a\u0010¶\u0001\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0005\b¶\u0001\u0010 J\u0018\u0010·\u0001\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0018\u0010¹\u0001\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0006\b¹\u0001\u0010¸\u0001J\u0013\u0010º\u0001\u001a\u00020\u0015H\u0086@¢\u0006\u0006\bº\u0001\u0010\u0083\u0001J\u000f\u0010»\u0001\u001a\u00020\u0015¢\u0006\u0005\b»\u0001\u0010gJ\u000f\u0010¼\u0001\u001a\u00020\u0015¢\u0006\u0005\b¼\u0001\u0010gJ^\u0010Á\u0001\u001a\u0004\u0018\u00010\u001d2\u0007\u0010\u009f\u0001\u001a\u00020\u001d2\u0007\u0010½\u0001\u001a\u00020\u001d2\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00012\u0007\u0010¾\u0001\u001a\u00020\u00172 \u0010À\u0001\u001a\u001b\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010¿\u0001H\u0086@¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J4\u0010Å\u0001\u001a\u00020\u00152\u0006\u0010_\u001a\u00020^2\u0007\u0010Ã\u0001\u001a\u0002012\u0007\u0010Ä\u0001\u001a\u0002012\b\u0010`\u001a\u0004\u0018\u00010\"¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001Jo\u0010Ë\u0001\u001a\u00020\u00152\u0006\u0010_\u001a\u00020^2\b\u0010`\u001a\u0004\u0018\u00010\"2=\u0010\u008a\u0001\u001a8\u0012\u0016\u0012\u00140\u0017¢\u0006\u000f\bÇ\u0001\u0012\n\bÈ\u0001\u0012\u0005\b\b(É\u0001\u0012\u0016\u0012\u00140\u0017¢\u0006\u000f\bÇ\u0001\u0012\n\bÈ\u0001\u0012\u0005\b\b(Ê\u0001\u0012\u0004\u0012\u00020\u00150\u00132\f\b\u0002\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u000f\u0010Í\u0001\u001a\u00020\u0015¢\u0006\u0005\bÍ\u0001\u0010gJ\u000f\u0010Î\u0001\u001a\u00020\u0015¢\u0006\u0005\bÎ\u0001\u0010gJ\u0017\u0010Ï\u0001\u001a\u00020\u00152\u0006\u00102\u001a\u000201¢\u0006\u0005\bÏ\u0001\u0010qJ7\u0010Ð\u0001\u001a\u00020\u00172\u0006\u0010_\u001a\u00020^2\u0007\u0010Ã\u0001\u001a\u0002012\u0007\u0010Ä\u0001\u001a\u0002012\b\u0010`\u001a\u0004\u0018\u00010\"H\u0086@¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u000f\u0010Ò\u0001\u001a\u00020\u0015¢\u0006\u0005\bÒ\u0001\u0010gJ*\u0010Ó\u0001\u001a\u00020\u00152\u0007\u0010\u0085\u0001\u001a\u0002012\u0007\u0010\u0086\u0001\u001a\u0002012\u0006\u0010_\u001a\u00020^¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J\u000f\u0010Õ\u0001\u001a\u00020\u0015¢\u0006\u0005\bÕ\u0001\u0010gJ\u0019\u0010×\u0001\u001a\u00020\u00152\u0007\u0010Ö\u0001\u001a\u00020\u0017¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u000f\u0010Ù\u0001\u001a\u00020\u0017¢\u0006\u0005\bÙ\u0001\u0010BR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ý\u0001R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010Ý\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010ß\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R4\u0010\u0016\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010Ý\u0001R\u001e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010Ý\u0001R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001b\u0010î\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010ë\u0001R\u001b\u0010ð\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ë\u0001R\u001b\u0010ò\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ë\u0001R\u001b\u0010õ\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010ô\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010ô\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010ô\u0001R\u001c\u0010û\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010ô\u0001R\u001b\u0010þ\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001b\u0010\u0080\u0002\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010ý\u0001R\u001c\u0010\u0082\u0002\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010ô\u0001R\u001b\u0010\u0084\u0002\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010ë\u0001R\u0019\u0010\u0087\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0019\u0010\u0089\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0086\u0002R\u0019\u0010\u008b\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0086\u0002R\u0019\u0010\u008e\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u001a\u0010\u0092\u0002\u001a\u00030\u008f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0094\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u008d\u0002R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0095\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0019\u0010\u009a\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u008d\u0002R\u001b\u0010\u009d\u0002\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0019\u0010\u009f\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u008d\u0002R\u0019\u0010¡\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010\u0086\u0002R\u0019\u0010¢\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0086\u0002R\u0019\u0010£\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0086\u0002R\u0019\u0010¥\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010\u0086\u0002R\u0018\u0010©\u0002\u001a\u00030¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u001a\u0010¬\u0002\u001a\u00030¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R\u001b\u0010¯\u0002\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u0019\u0010±\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0002\u0010\u0086\u0002R\u0019\u0010³\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010\u0086\u0002R,\u0010»\u0002\u001a\u0005\u0018\u00010´\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0002\u0010¶\u0002\u001a\u0006\b·\u0002\u0010¸\u0002\"\u0006\b¹\u0002\u0010º\u0002R\u001b\u0010¾\u0002\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0002\u0010½\u0002R\u0019\u0010À\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010\u008d\u0002¨\u0006Â\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "sessionFactory", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting;", "mattingFactory", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;", "mattingCacheFactory", "Landroidx/lifecycle/LifecycleCoroutineScope;", "scope", "Landroid/widget/FrameLayout;", "previewHost", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "callbacks", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "abRingPresentationGate", "", "sessionAlive", "Lcom/oplus/aiunit/vision/hpe;", "presentationShapeProvider", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/LifecycleCoroutineScope;Landroid/widget/FrameLayout;Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;Lcom/oplus/aiunit/vision/p4h;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "L1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "session", "", "op", "P0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "K0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "K1", "item", "slotOnly", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;", "q0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;", "G0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;)V", "e", "", "gen", "v0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O1", "()I", "", "b1", "()F", "a1", "viewW", "viewH", TtmlNode.TAG_P, "y0", "(FFLcom/oplus/aiunit/vision/p4h;)F", "x0", "t1", "()Z", "w0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M1", "n0", "shouldPlay", "o1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncSingleImageTimeLayerZ", "s1", "l1", "T0", "P1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;)V", "opGen", "e1", "editDirPath", "H0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StravaActivity.FORCE, "l0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;ZLjava/lang/String;)V", "Lcom/oplus/aiunit/vision/rxe;", "z0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/oplus/aiunit/vision/rxe;", "w1", "r0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;", "state", "templateSaveDirPath", "r1", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;)V", "loadKey", "f1", "(Ljava/lang/String;)Ljava/lang/String;", "s0", "()V", "Q1", "(I)Z", "C1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$d;", "request", "O0", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$d;)V", "C0", "(I)V", "hostW", "hostH", "o0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S0", "selected", "i1", "z1", "p0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;II)Z", "isMulti", "Landroid/graphics/Bitmap;", "shade", "v1", "(ZLandroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "L0", "m0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q0", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "R0", "(II)V", "targetOn", "onResult", "X0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;ZLkotlin/jvm/functions/Function2;)V", "currentDof", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Z0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;ZZLkotlin/jvm/functions/Function2;Lcom/oplus/aiunit/vision/nsh;)V", "Lcom/oplus/aiunit/vision/ic4;", "fallbackRegion", "g1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A0", "U0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLkotlin/jvm/functions/Function2;)V", "V0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "videoUri", "B0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/oplus/aiunit/vision/nsh;Lkotlin/jvm/functions/Function2;)V", "h1", "restoreItem", "portraitPath", "savedRegion", "skipInitialCompose", "portraitMattingKey", "maskPath", "E0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Lcom/oplus/aiunit/vision/ic4;ZZLjava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c1", "y1", "d", "x1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", Constants.EXTRA_PARAMS, "G1", "(Lcom/oplus/aiunit/vision/p4h;)V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$c;", "chrome", "D1", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$c;)V", "D0", "()Landroid/graphics/Bitmap;", "N0", "I1", "J1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "d1", "j1", "t0", "u1", "placeholderItem", "allowCachedStrokeCover", "Lkotlin/Function1;", "prepareMountedItem", "N1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceWidth", "deviceHeight", "m1", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;IILjava/lang/String;)V", "Lkotlin/ParameterName;", "name", "enabled", "dofButtonEnabled", "W0", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lcom/oplus/aiunit/vision/nsh;)V", "k1", "u0", "H1", "n1", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A1", "Y0", "(IILcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;)V", "J0", "revealed", "F1", "(Z)V", "M0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lkotlin/jvm/functions/Function0;", "c", "Landroidx/lifecycle/LifecycleCoroutineScope;", "f", "Landroid/widget/FrameLayout;", "g", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/p4h;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function2;", "j", "k", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "videoEditArtifactsDir", CmcdData.OBJECT_TYPE_MANIFEST, "lastLoadKey", "n", "lastMaskApplyKey", "o", "windowRestoredForKey", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "imagePreviewApplyJob", "q", "videoComposeJob", "r", "videoComposeDebounceJob", CmcdData.STREAMING_FORMAT_SS, "placeholderAheadJob", "t", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$d;", "pendingVideoCompose", "u", "deferredVideoComposeWhileDepthApply", "v", "videoDepthApplyJob", "w", "inFlightVideoLoadKey", "x", "I", "inFlightVideoGen", "y", "videoFocusGen", "z", "siblingRefreshGen", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", "lastVideoComposeSucceeded", "", "B", "J", "focusedVideoOverlayId", "C", "videoSaveExportInFlight", "Landroid/widget/ImageView;", "D", "Landroid/widget/ImageView;", "timeOverlayView", ExifInterface.LONGITUDE_EAST, "timeOverlayAbovePortrait", UserInfo.SEX_FEMALE, "Ljava/lang/Integer;", "timeOverlayLayerZOverride", "G", "previewOverlaysRevealed", "H", "lastDeviceWidth", "lastDeviceHeight", "lastCropHostWidth", "K", "lastCropHostHeight", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController;", "L", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController;", "editPlaceholderController", "M", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$c;", "editVideoChrome", "N", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "lastEditVideoChromeTemplate", UserInfo.SEX_OTHER, "lastEditVideoChromeHostW", "P", "lastEditVideoChromeHostH", "Lcom/oplus/aiunit/vision/zr6;", "Q", "Lcom/oplus/aiunit/vision/zr6;", "I0", "()Lcom/oplus/aiunit/vision/zr6;", "E1", "(Lcom/oplus/aiunit/vision/zr6;)V", "editVideoMultiContext", "R", "Landroid/graphics/Bitmap;", "lastEditDimShade", "S", "editVideoSiblingRefreshPosted", ExifInterface.GPS_DIRECTION_TRUE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditPreviewController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPreviewController.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2638:1\n1#2:2639\n351#3,11:2640\n351#3,11:2655\n1563#4:2651\n1634#4,3:2652\n1563#4:2666\n1634#4,3:2667\n*S KotlinDebug\n*F\n+ 1 TemplateEditPreviewController.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController\n*L\n764#1:2640,11\n1700#1:2655,11\n1567#1:2651\n1567#1:2652,3\n2118#1:2666\n2118#1:2667,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController {
    public static final int U = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public boolean lastVideoComposeSucceeded;

    /* renamed from: B, reason: from kotlin metadata */
    public long focusedVideoOverlayId;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean videoSaveExportInFlight;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public ImageView timeOverlayView;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean timeOverlayAbovePortrait;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public Integer timeOverlayLayerZOverride;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean previewOverlaysRevealed;

    /* renamed from: H, reason: from kotlin metadata */
    public int lastDeviceWidth;

    /* renamed from: I, reason: from kotlin metadata */
    public int lastDeviceHeight;

    /* renamed from: J, reason: from kotlin metadata */
    public int lastCropHostWidth;

    /* renamed from: K, reason: from kotlin metadata */
    public int lastCropHostHeight;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final TemplateEditPlaceholderController editPlaceholderController;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public EditVideoChrome editVideoChrome;

    /* renamed from: N, reason: from kotlin metadata */
    @Nullable
    public TemplateImageItem lastEditVideoChromeTemplate;

    /* renamed from: O, reason: from kotlin metadata */
    public int lastEditVideoChromeHostW;

    /* renamed from: P, reason: from kotlin metadata */
    public int lastEditVideoChromeHostH;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public EditVideoMultiContext editVideoMultiContext;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public Bitmap lastEditDimShade;

    /* renamed from: S, reason: from kotlin metadata */
    public boolean editVideoSiblingRefreshPosted;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<com.heytap.health.watchface.business.creation.category.template.preview.session.a> sessionFactory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<TemplateLivephotoVideoMatting> mattingFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<TemplateVideoMattingCache> mattingCacheFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LifecycleCoroutineScope scope;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout previewHost;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final a callbacks;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public RingPreviewParams ringPreviewParams;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final Function2<com.heytap.health.watchface.business.creation.category.template.preview.session.a, Continuation<? super Unit>, Object> abRingPresentationGate;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> sessionAlive;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function0<PlayerPresentationShapeSpec> presentationShapeProvider;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String videoEditArtifactsDir;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String lastLoadKey;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String lastMaskApplyKey;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String windowRestoredForKey;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Job imagePreviewApplyJob;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Job videoComposeJob;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Job videoComposeDebounceJob;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Job placeholderAheadJob;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public PendingVideoComposeRequest pendingVideoCompose;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public PendingVideoComposeRequest deferredVideoComposeWhileDepthApply;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Job videoDepthApplyJob;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String inFlightVideoLoadKey;

    /* renamed from: x, reason: from kotlin metadata */
    public int inFlightVideoGen;

    /* renamed from: y, reason: from kotlin metadata */
    public int videoFocusGen;

    /* renamed from: z, reason: from kotlin metadata */
    public int siblingRefreshGen;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "", "", "percent", "", "e", "(I)V", "errorCode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Integer;)V", "", "fusedPath", "Lcom/oplus/aiunit/vision/s98;", "fusionMode", "videoContentKey", "b", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "maskPath", "c", "(Ljava/lang/String;)V", "d", "()V", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "f", "(II)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        static /* synthetic */ void a(a aVar, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMattingFailed");
            }
            if ((i & 1) != 0) {
                num = null;
            }
            aVar.i(num);
        }

        static /* synthetic */ Object j(a aVar, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        void b(@NotNull String fusedPath, @NotNull s98 fusionMode, @Nullable String videoContentKey);

        default void c(@NotNull String maskPath) {
            Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        }

        void d();

        void e(int percent);

        void f(int width, int height);

        default void g(@NotNull TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
        }

        @Nullable
        default Object h(@NotNull Continuation<? super Unit> continuation) {
            return j(this, continuation);
        }

        void i(@Nullable Integer errorCode);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$c;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "", "isMultiImage", "", "deviceWidth", "deviceHeight", "Landroid/graphics/Bitmap;", "shadeBackground", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;ZIILandroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "b", "Z", "e", "()Z", "c", "I", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$c, reason: from toString */
    public static final /* data */ class EditVideoChrome {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateTimeState time;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isMultiImage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int deviceWidth;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int deviceHeight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap shadeBackground;

        public EditVideoChrome() {
            this(null, false, 0, 0, null, 31, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getDeviceHeight() {
            return this.deviceHeight;
        }

        /* renamed from: b, reason: from getter */
        public final int getDeviceWidth() {
            return this.deviceWidth;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Bitmap getShadeBackground() {
            return this.shadeBackground;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final TemplateTimeState getTime() {
            return this.time;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getIsMultiImage() {
            return this.isMultiImage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditVideoChrome)) {
                return false;
            }
            EditVideoChrome editVideoChrome = (EditVideoChrome) other;
            return Intrinsics.areEqual(this.time, editVideoChrome.time) && this.isMultiImage == editVideoChrome.isMultiImage && this.deviceWidth == editVideoChrome.deviceWidth && this.deviceHeight == editVideoChrome.deviceHeight && Intrinsics.areEqual(this.shadeBackground, editVideoChrome.shadeBackground);
        }

        public int hashCode() {
            TemplateTimeState templateTimeState = this.time;
            int iHashCode = (((((((templateTimeState == null ? 0 : templateTimeState.hashCode()) * 31) + Boolean.hashCode(this.isMultiImage)) * 31) + Integer.hashCode(this.deviceWidth)) * 31) + Integer.hashCode(this.deviceHeight)) * 31;
            Bitmap bitmap = this.shadeBackground;
            return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EditVideoChrome(time=" + this.time + ", isMultiImage=" + this.isMultiImage + ", deviceWidth=" + this.deviceWidth + ", deviceHeight=" + this.deviceHeight + ", shadeBackground=" + this.shadeBackground + ")";
        }

        public EditVideoChrome(@Nullable TemplateTimeState templateTimeState, boolean z, int i, int i2, @Nullable Bitmap bitmap) {
            this.time = templateTimeState;
            this.isMultiImage = z;
            this.deviceWidth = i;
            this.deviceHeight = i2;
            this.shadeBackground = bitmap;
        }

        public /* synthetic */ EditVideoChrome(TemplateTimeState templateTimeState, boolean z, int i, int i2, Bitmap bitmap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : templateTimeState, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : bitmap);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u0019\u0010\u0010¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$d;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "", "loadKey", "editDirPath", "", "gen", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "c", "Ljava/lang/String;", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$d, reason: from toString */
    public static final /* data */ class PendingVideoComposeRequest {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateImageItem template;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.heytap.health.watchface.business.creation.category.template.preview.session.a session;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String loadKey;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String editDirPath;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int gen;

        public PendingVideoComposeRequest(@NotNull TemplateImageItem template, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a session, @NotNull String loadKey, @Nullable String str, int i) {
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(loadKey, "loadKey");
            this.template = template;
            this.session = session;
            this.loadKey = loadKey;
            this.editDirPath = str;
            this.gen = i;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getEditDirPath() {
            return this.editDirPath;
        }

        /* renamed from: b, reason: from getter */
        public final int getGen() {
            return this.gen;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getLoadKey() {
            return this.loadKey;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final com.heytap.health.watchface.business.creation.category.template.preview.session.a getSession() {
            return this.session;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final TemplateImageItem getTemplate() {
            return this.template;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingVideoComposeRequest)) {
                return false;
            }
            PendingVideoComposeRequest pendingVideoComposeRequest = (PendingVideoComposeRequest) other;
            return Intrinsics.areEqual(this.template, pendingVideoComposeRequest.template) && Intrinsics.areEqual(this.session, pendingVideoComposeRequest.session) && Intrinsics.areEqual(this.loadKey, pendingVideoComposeRequest.loadKey) && Intrinsics.areEqual(this.editDirPath, pendingVideoComposeRequest.editDirPath) && this.gen == pendingVideoComposeRequest.gen;
        }

        public int hashCode() {
            int iHashCode = ((((this.template.hashCode() * 31) + this.session.hashCode()) * 31) + this.loadKey.hashCode()) * 31;
            String str = this.editDirPath;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.gen);
        }

        @NotNull
        public String toString() {
            return "PendingVideoComposeRequest(template=" + this.template + ", session=" + this.session + ", loadKey=" + this.loadKey + ", editDirPath=" + this.editDirPath + ", gen=" + this.gen + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Function1<Throwable, Unit> {
        public final /* synthetic */ f j;

        public e(f fVar) {
            this.j = fVar;
        }

        public final void a(Throwable th) {
            TemplateEditPreviewController.this.previewHost.removeOnLayoutChangeListener(this.j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$f", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements View.OnLayoutChangeListener {
        public final /* synthetic */ CancellableContinuation<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public f(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (TemplateEditPreviewController.this.L0() && this.j.isActive()) {
                TemplateEditPreviewController.this.previewHost.removeOnLayoutChangeListener(this);
                TemplateEditPreviewController.this.Q0();
                CancellableContinuation<Unit> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$g", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "Landroid/view/View;", "view", "", "hostWidth", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "layerZ", "", "e", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "g", "Lcom/oplus/aiunit/vision/dzd;", "spec", "", "f", "(Lcom/oplus/aiunit/vision/dzd;I)J", "", "refreshKey", "overlayId", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;J)V", "c", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements TemplatePackExportOverlayBinder.a {
        public final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a a;

        public g(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar) {
            this.a = aVar;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void a(long overlayId) {
            this.a.e1(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void b(long overlayId) {
            this.a.k0(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void c(long overlayId) {
            this.a.f1(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void d(long overlayId) {
            this.a.l0(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void e(View view, int hostWidth, DepthOverlayExportTrack exportTrack, int layerZ) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.a.c0(view, hostWidth, exportTrack, layerZ);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public long f(dzd spec, int hostWidth) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            return this.a.c1(spec, hostWidth);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void g(View view, int hostWidth, DepthOverlayExportTrack exportTrack, int layerZ) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.a.S0(view, hostWidth, exportTrack, layerZ);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void h(String refreshKey, long overlayId) {
            Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
            this.a.q0(refreshKey, overlayId);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h implements Runnable {
        public final /* synthetic */ CancellableContinuation<Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public h(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.i.isActive()) {
                CancellableContinuation<Unit> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController(@NotNull Context context, @NotNull Function0<? extends com.heytap.health.watchface.business.creation.category.template.preview.session.a> sessionFactory, @NotNull Function0<TemplateLivephotoVideoMatting> mattingFactory, @NotNull Function0<TemplateVideoMattingCache> mattingCacheFactory, @NotNull LifecycleCoroutineScope scope, @NotNull FrameLayout previewHost, @NotNull a callbacks, @Nullable RingPreviewParams ringPreviewParams, @Nullable Function2<? super com.heytap.health.watchface.business.creation.category.template.preview.session.a, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Function0<Boolean> sessionAlive, @NotNull Function0<PlayerPresentationShapeSpec> presentationShapeProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionFactory, "sessionFactory");
        Intrinsics.checkNotNullParameter(mattingFactory, "mattingFactory");
        Intrinsics.checkNotNullParameter(mattingCacheFactory, "mattingCacheFactory");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(previewHost, "previewHost");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(sessionAlive, "sessionAlive");
        Intrinsics.checkNotNullParameter(presentationShapeProvider, "presentationShapeProvider");
        this.context = context;
        this.sessionFactory = sessionFactory;
        this.mattingFactory = mattingFactory;
        this.mattingCacheFactory = mattingCacheFactory;
        this.scope = scope;
        this.previewHost = previewHost;
        this.callbacks = callbacks;
        this.ringPreviewParams = ringPreviewParams;
        this.abRingPresentationGate = function2;
        this.sessionAlive = sessionAlive;
        this.presentationShapeProvider = presentationShapeProvider;
        this.inFlightVideoGen = -1;
        this.siblingRefreshGen = -1;
        this.focusedVideoOverlayId = -1L;
        this.previewOverlaysRevealed = true;
        this.editPlaceholderController = new TemplateEditPlaceholderController(context, previewHost, scope);
        this.editVideoChrome = new EditVideoChrome(null, false, 0, 0, null, 31, null);
    }

    public static final void B1(TemplateEditPreviewController templateEditPreviewController) {
        templateEditPreviewController.z1();
    }

    public static /* synthetic */ Object F0(TemplateEditPreviewController templateEditPreviewController, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, String str, ic4 ic4Var, boolean z, boolean z2, String str2, String str3, int i, Function2 function2, Continuation continuation, int i2, Object obj) {
        String str4;
        TemplateEditPreviewController templateEditPreviewController2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        TemplateImageItem templateImageItem3;
        TemplateImageItem templateImageItem4;
        String str5;
        ic4 ic4Var2;
        boolean z3;
        int i3;
        Function2 function22;
        Continuation continuation2;
        boolean z4 = (i2 & 64) != 0 ? false : z2;
        String str6 = (i2 & 128) != 0 ? null : str2;
        if ((i2 & 256) != 0) {
            str4 = null;
            aVar2 = aVar;
            templateImageItem3 = templateImageItem;
            templateImageItem4 = templateImageItem2;
            str5 = str;
            ic4Var2 = ic4Var;
            z3 = z;
            i3 = i;
            function22 = function2;
            continuation2 = continuation;
            templateEditPreviewController2 = templateEditPreviewController;
        } else {
            str4 = str3;
            templateEditPreviewController2 = templateEditPreviewController;
            aVar2 = aVar;
            templateImageItem3 = templateImageItem;
            templateImageItem4 = templateImageItem2;
            str5 = str;
            ic4Var2 = ic4Var;
            z3 = z;
            i3 = i;
            function22 = function2;
            continuation2 = continuation;
        }
        return templateEditPreviewController2.E0(aVar2, templateImageItem3, templateImageItem4, str5, ic4Var2, z3, z4, str6, str4, i3, function22, continuation2);
    }

    public static final boolean p1(TemplateEditPreviewController templateEditPreviewController, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, int i2) {
        return templateEditPreviewController.p0(aVar, i, i2);
    }

    public static final Unit q1(TemplateEditPreviewController templateEditPreviewController, long j) {
        templateEditPreviewController.focusedVideoOverlayId = j;
        return Unit.INSTANCE;
    }

    public final boolean A0(TemplateImageItem template) {
        return template.isCoop();
    }

    public final void A1() {
        if (this.editVideoSiblingRefreshPosted) {
            return;
        }
        if (this.sessionFactory.invoke().getSlotVideoDepthApplyInProgress()) {
            hnp.a("TemplateEditPreviewCtrl", "siblingRefresh defer depthApplyInProgress");
        } else {
            this.editVideoSiblingRefreshPosted = true;
            this.previewHost.post(new Runnable() { // from class: com.oplus.aiunit.vision.yrm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditPreviewController.B1(this.i);
                }
            });
        }
    }

    public final void B0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, TemplateImageItem template, String videoUri, nsh fileStore, Function2<? super Boolean, ? super Boolean, Unit> onResult) {
        int i = this.videoFocusGen;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Job job = this.videoDepthApplyJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.videoDepthApplyJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$disableVideoDepth$1(this, i, session, session.Y0(), template, onResult, videoUri, fileStore, jElapsedRealtime, null), 3, null);
    }

    public final void C0(int gen) {
        if (this.siblingRefreshGen == gen && Q1(gen)) {
            this.siblingRefreshGen = -1;
            A1();
        }
    }

    public final void C1(TemplateImageItem template, com.heytap.health.watchface.business.creation.category.template.preview.session.a session, String loadKey, String editDirPath) {
        int i = this.videoFocusGen;
        if (session.getSlotVideoDepthApplyInProgress()) {
            this.deferredVideoComposeWhileDepthApply = new PendingVideoComposeRequest(template, session, loadKey, editDirPath, i);
            hnp.a("TemplateEditPreviewCtrl", "video compose deferred, depth apply in progress loadKey=" + loadKey);
            return;
        }
        Job job = this.videoComposeJob;
        if (job == null || !job.isActive() || !Intrinsics.areEqual(loadKey, this.inFlightVideoLoadKey) || i != this.inFlightVideoGen) {
            this.pendingVideoCompose = new PendingVideoComposeRequest(template, session, loadKey, editDirPath, i);
            Job job2 = this.videoComposeDebounceJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.videoComposeDebounceJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$scheduleVideoCompose$1(this, null), 3, null);
            return;
        }
        hnp.a("TemplateEditPreviewCtrl", "video compose coalesce loadKey=" + loadKey + " gen=" + i);
    }

    @Nullable
    public final Bitmap D0() {
        Bitmap timeBp;
        TemplateTimeState time = this.editVideoChrome.getTime();
        if (time == null || (timeBp = time.getTimeBp()) == null || timeBp.isRecycled()) {
            return null;
        }
        return timeBp;
    }

    public final void D1(@NotNull EditVideoChrome chrome) {
        Intrinsics.checkNotNullParameter(chrome, "chrome");
        this.editVideoChrome = chrome;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, String str, ic4 ic4Var, boolean z, boolean z2, String str2, String str3, int i, Function2<? super Boolean, ? super Boolean, Unit> function2, Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$enableVideoDepth$1 templateEditPreviewController$enableVideoDepth$1;
        Function2<? super Boolean, ? super Boolean, Unit> function22;
        if (continuation instanceof TemplateEditPreviewController$enableVideoDepth$1) {
            templateEditPreviewController$enableVideoDepth$1 = (TemplateEditPreviewController$enableVideoDepth$1) continuation;
            int i2 = templateEditPreviewController$enableVideoDepth$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$enableVideoDepth$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$enableVideoDepth$1 = new TemplateEditPreviewController$enableVideoDepth$1(this, continuation);
            }
        }
        Object obj = templateEditPreviewController$enableVideoDepth$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateEditPreviewController$enableVideoDepth$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = this.videoDepthApplyJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            s0();
            u0();
            boolean enabled = templateImageItem.getStrokeParams().getEnabled();
            s98 s98VarE = e3n.e(templateImageItem, true, enabled);
            if (s98VarE != null || (s98VarE = d.INSTANCE.d(true, enabled, templateImageItem.getCutoutEnabled())) != null) {
                int iY0 = aVar.Y0();
                aVar.W0(true);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = TemplateImageItem.copy$default(e3n.o(templateImageItem, str, s98VarE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, true, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    objectRef.element = TemplateImageItem.copy$default((TemplateImageItem) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, str3, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -131073, 3, null);
                }
                this.videoDepthApplyJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$enableVideoDepth$2(this, i, aVar, iY0, templateImageItem, str, s98VarE, z2, z, templateImageItem2, function2, objectRef, ic4Var, str3, str2, null), 3, null);
                return Unit.INSTANCE;
            }
            hnp.b("TemplateEditPreviewCtrl", "enableVideoDepth unresolved fused mode stroke=" + enabled + " widgetId=" + templateImageItem.getWidgetId());
            templateEditPreviewController$enableVideoDepth$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            templateEditPreviewController$enableVideoDepth$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            templateEditPreviewController$enableVideoDepth$1.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            templateEditPreviewController$enableVideoDepth$1.L$3 = SpillingKt.nullOutSpilledVariable(str);
            templateEditPreviewController$enableVideoDepth$1.L$4 = SpillingKt.nullOutSpilledVariable(ic4Var);
            templateEditPreviewController$enableVideoDepth$1.L$5 = SpillingKt.nullOutSpilledVariable(str2);
            templateEditPreviewController$enableVideoDepth$1.L$6 = SpillingKt.nullOutSpilledVariable(str3);
            function22 = function2;
            templateEditPreviewController$enableVideoDepth$1.L$7 = function22;
            templateEditPreviewController$enableVideoDepth$1.L$8 = SpillingKt.nullOutSpilledVariable(this);
            templateEditPreviewController$enableVideoDepth$1.Z$0 = z;
            templateEditPreviewController$enableVideoDepth$1.Z$1 = z2;
            templateEditPreviewController$enableVideoDepth$1.I$0 = i;
            templateEditPreviewController$enableVideoDepth$1.Z$2 = enabled;
            templateEditPreviewController$enableVideoDepth$1.I$1 = 0;
            templateEditPreviewController$enableVideoDepth$1.label = 1;
            if (x1(aVar, templateImageItem2, i, templateEditPreviewController$enableVideoDepth$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function2<? super Boolean, ? super Boolean, Unit> function23 = (Function2) templateEditPreviewController$enableVideoDepth$1.L$7;
            ResultKt.throwOnFailure(obj);
            function22 = function23;
        }
        function22.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(true));
        return Unit.INSTANCE;
    }

    public final void E1(@Nullable EditVideoMultiContext editVideoMultiContext) {
        this.editVideoMultiContext = editVideoMultiContext;
    }

    public final void F1(boolean revealed) {
        if (this.previewOverlaysRevealed == revealed) {
            return;
        }
        this.previewOverlaysRevealed = revealed;
        if (this.sessionAlive.invoke().booleanValue()) {
            this.sessionFactory.invoke().m0(revealed);
        }
    }

    public final void G0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        if (this.editPlaceholderController.x()) {
            if (session.t()) {
                session.z();
            }
            if (session.O()) {
                return;
            }
            session.s(false);
            hnp.d("TemplateEditPreviewCtrl", "edit coverHold begin widget placeholderVisible=true");
        }
    }

    public final void G1(@Nullable RingPreviewParams params) {
        this.ringPreviewParams = params;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H0(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, String str, Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$ensureEditVideoAbRingReady$1 templateEditPreviewController$ensureEditVideoAbRingReady$1;
        TemplateImageItem templateImageItem2;
        if (continuation instanceof TemplateEditPreviewController$ensureEditVideoAbRingReady$1) {
            templateEditPreviewController$ensureEditVideoAbRingReady$1 = (TemplateEditPreviewController$ensureEditVideoAbRingReady$1) continuation;
            int i = templateEditPreviewController$ensureEditVideoAbRingReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$ensureEditVideoAbRingReady$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$ensureEditVideoAbRingReady$1 = new TemplateEditPreviewController$ensureEditVideoAbRingReady$1(this, continuation);
            }
        }
        TemplateEditPreviewController$ensureEditVideoAbRingReady$1 templateEditPreviewController$ensureEditVideoAbRingReady$12 = templateEditPreviewController$ensureEditVideoAbRingReady$1;
        Object objB1 = templateEditPreviewController$ensureEditVideoAbRingReady$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$ensureEditVideoAbRingReady$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB1);
            if (!t1()) {
                return Unit.INSTANCE;
            }
            l0(templateImageItem, aVar, true, str);
            Function2<com.heytap.health.watchface.business.creation.category.template.preview.session.a, Continuation<? super Unit>, Object> function2 = this.abRingPresentationGate;
            if (function2 != null) {
                templateEditPreviewController$ensureEditVideoAbRingReady$12.L$0 = aVar;
                templateEditPreviewController$ensureEditVideoAbRingReady$12.L$1 = templateImageItem;
                templateEditPreviewController$ensureEditVideoAbRingReady$12.L$2 = SpillingKt.nullOutSpilledVariable(str);
                templateEditPreviewController$ensureEditVideoAbRingReady$12.label = 1;
                if (function2.invoke(aVar, templateEditPreviewController$ensureEditVideoAbRingReady$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                templateImageItem2 = (TemplateImageItem) templateEditPreviewController$ensureEditVideoAbRingReady$12.L$1;
                ResultKt.throwOnFailure(objB1);
                if (!((Boolean) objB1).booleanValue()) {
                    hnp.g("TemplateEditPreviewCtrl", "ensureEditVideoAbRingReady timeout widgetId=" + templateImageItem2.getWidgetId());
                }
                return Unit.INSTANCE;
            }
            str = (String) templateEditPreviewController$ensureEditVideoAbRingReady$12.L$2;
            templateImageItem = (TemplateImageItem) templateEditPreviewController$ensureEditVideoAbRingReady$12.L$1;
            aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$ensureEditVideoAbRingReady$12.L$0;
            ResultKt.throwOnFailure(objB1);
        }
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = aVar;
        templateEditPreviewController$ensureEditVideoAbRingReady$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        templateEditPreviewController$ensureEditVideoAbRingReady$12.L$1 = templateImageItem;
        templateEditPreviewController$ensureEditVideoAbRingReady$12.L$2 = SpillingKt.nullOutSpilledVariable(str);
        templateEditPreviewController$ensureEditVideoAbRingReady$12.label = 2;
        objB1 = com.heytap.health.watchface.business.creation.category.template.preview.session.a.b1(aVar2, 0L, templateEditPreviewController$ensureEditVideoAbRingReady$12, 1, null);
        if (objB1 != coroutine_suspended) {
            templateImageItem2 = templateImageItem;
            if (!((Boolean) objB1).booleanValue()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void H1(int gen) {
        if (this.videoFocusGen == gen) {
            return;
        }
        this.videoFocusGen = gen;
        this.lastVideoComposeSucceeded = false;
        this.siblingRefreshGen = -1;
        u0();
        s0();
        Job job = this.videoDepthApplyJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Nullable
    /* renamed from: I0, reason: from getter */
    public final EditVideoMultiContext getEditVideoMultiContext() {
        return this.editVideoMultiContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I1(@NotNull TemplateImageItem templateImageItem, @NotNull Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$showEditPlaceholder$1 templateEditPreviewController$showEditPlaceholder$1;
        boolean z;
        if (continuation instanceof TemplateEditPreviewController$showEditPlaceholder$1) {
            templateEditPreviewController$showEditPlaceholder$1 = (TemplateEditPreviewController$showEditPlaceholder$1) continuation;
            int i = templateEditPreviewController$showEditPlaceholder$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$showEditPlaceholder$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$showEditPlaceholder$1 = new TemplateEditPreviewController$showEditPlaceholder$1(this, continuation);
            }
        }
        Object obj = templateEditPreviewController$showEditPlaceholder$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$showEditPlaceholder$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zN0 = N0();
            TemplateEditPlaceholderComposer.Request gVarQ0 = q0(templateImageItem, zN0);
            if (gVarQ0 == null) {
                return Boxing.boxBoolean(false);
            }
            TemplateEditPlaceholderController templateEditPlaceholderController = this.editPlaceholderController;
            templateEditPreviewController$showEditPlaceholder$1.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            templateEditPreviewController$showEditPlaceholder$1.L$1 = SpillingKt.nullOutSpilledVariable(gVarQ0);
            templateEditPreviewController$showEditPlaceholder$1.Z$0 = zN0;
            templateEditPreviewController$showEditPlaceholder$1.label = 1;
            Object objT = templateEditPlaceholderController.t(gVarQ0, templateEditPreviewController$showEditPlaceholder$1);
            if (objT == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objT;
            z = zN0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = templateEditPreviewController$showEditPlaceholder$1.Z$0;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && !z) {
            G0(this.sessionFactory.invoke());
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final void J0() {
        ImageView imageView = this.timeOverlayView;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
        imageView.setImageBitmap(null);
        com.heytap.health.watchface.business.creation.category.template.preview.session.a.j1(this.sessionFactory.invoke(), imageView, RangesKt.coerceAtLeast(this.previewHost.getWidth(), 1), null, O1(), 4, null);
        this.timeOverlayAbovePortrait = false;
        this.timeOverlayLayerZOverride = null;
    }

    public final void J1(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (K0(template) || this.editPlaceholderController.x()) {
            return;
        }
        Job job = this.placeholderAheadJob;
        if (job == null || !job.isActive()) {
            this.placeholderAheadJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$showEditPlaceholderAheadOfCompose$1(this, template, null), 3, null);
        }
    }

    public final boolean K0(TemplateImageItem template) {
        String strR0;
        if (this.lastVideoComposeSucceeded && (strR0 = r0(template)) != null) {
            return Intrinsics.areEqual(strR0, this.lastLoadKey);
        }
        return false;
    }

    public final Object K1(TemplateImageItem templateImageItem, Continuation<? super Unit> continuation) {
        if (this.editPlaceholderController.x()) {
            G0(this.sessionFactory.invoke());
            return Unit.INSTANCE;
        }
        Object objI1 = I1(templateImageItem, continuation);
        return objI1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI1 : Unit.INSTANCE;
    }

    public final boolean L0() {
        return this.previewHost.getWidth() > 0 && this.previewHost.getHeight() > 0;
    }

    public final Object L1(TemplateImageItem templateImageItem, Continuation<? super Boolean> continuation) {
        TemplateEditPlaceholderComposer.Request gVarQ0 = q0(templateImageItem, true);
        if (gVarQ0 == null) {
            return Boxing.boxBoolean(false);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new TemplateEditPreviewController$showLiveSlotPlaceholder$2(templateImageItem, gVarQ0, this, null), 2, null);
        return this.editPlaceholderController.t(gVarQ0, continuation);
    }

    /* renamed from: M0, reason: from getter */
    public final boolean getPreviewOverlaysRevealed() {
        return this.previewOverlaysRevealed;
    }

    public final void M1(com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        if (session.O()) {
            session.M();
        }
    }

    public final boolean N0() {
        if (!this.lastVideoComposeSucceeded) {
            return false;
        }
        Job job = this.videoComposeJob;
        if (job != null && job.isActive()) {
            return false;
        }
        Job job2 = this.videoComposeDebounceJob;
        return job2 == null || !job2.isActive();
    }

    @Nullable
    public final Object N1(@NotNull TemplateImageItem templateImageItem, @NotNull TemplateImageItem templateImageItem2, @Nullable nsh nshVar, boolean z, @NotNull Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1, @NotNull Continuation<? super TemplateImageItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new TemplateEditPreviewController$swapLiveStrokeSlot$2(this, templateImageItem2, nshVar, z, templateImageItem, function1, null), continuation);
    }

    public final void O0(PendingVideoComposeRequest request) {
        TemplateImageItem template = request.getTemplate();
        com.heytap.health.watchface.business.creation.category.template.preview.session.a session = request.getSession();
        String loadKey = request.getLoadKey();
        int gen = request.getGen();
        if (!Q1(gen)) {
            hnp.d("TemplateEditPreviewCtrl", "video compose drop gen=" + gen + " current=" + this.videoFocusGen + " widgetId=" + template.getWidgetId());
            return;
        }
        String str = this.inFlightVideoLoadKey;
        boolean z = this.inFlightVideoGen == gen && str != null && Intrinsics.areEqual(f1(loadKey), f1(str));
        this.inFlightVideoLoadKey = loadKey;
        this.inFlightVideoGen = gen;
        Job job = this.videoComposeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (z) {
            hnp.a("TemplateEditPreviewCtrl", "video compose supersede effects-only loadKey=" + loadKey);
            session.R0();
        } else {
            session.s0();
        }
        this.videoComposeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$launchVideoComposeJob$1(this, template, gen, loadKey, session, request, null), 3, null);
    }

    public final int O1() {
        Integer num = this.timeOverlayLayerZOverride;
        return num != null ? num.intValue() : jym.a.H0(PackLayerComponentId.TIME_DIGITS, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, this.timeOverlayAbovePortrait, false, false, false, null, null, false, 253, null)).getLayerZ();
    }

    public final boolean P0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, String op, TemplateImageItem template) {
        if (this.focusedVideoOverlayId < 0) {
            hnp.b("TemplateEditPreviewCtrl", op + " missing focused overlay widgetId=" + template.getWidgetId());
            return true;
        }
        if (!session.O()) {
            return false;
        }
        hnp.b("TemplateEditPreviewCtrl", op + " blocked, coldStartHold active widgetId=" + template.getWidgetId());
        return true;
    }

    public final void P1(TemplateImageItem template, com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        if (template.isMulti() || this.editVideoChrome.getIsMultiImage()) {
            return;
        }
        EditVideoMultiContext editVideoMultiContext = this.editVideoMultiContext;
        if (editVideoMultiContext == null || !editVideoMultiContext.h()) {
            OverlayBuildContext overlayBuildContextB = OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, OverlayScene.EDIT, false, template.getDofEnabled(), false, false, null, null, false, 248, null);
            jym jymVar = jym.a;
            int layerZ = jymVar.H0(PackLayerComponentId.TIME_DIGITS, overlayBuildContextB).getLayerZ();
            int layerZ2 = jymVar.H0(PackLayerComponentId.TIME_BG, overlayBuildContextB).getLayerZ();
            boolean zY = session.Y(layerZ, layerZ2);
            hnp.d("TemplateEditPreviewCtrl", "edit timeLayerZ dof=" + template.getDofEnabled() + " digitsZ=" + layerZ + " backgroundZ=" + layerZ2 + " updated=" + zY);
        }
    }

    public final void Q0() {
        hnp.a("TemplateEditPreviewCtrl", "awaitPreviewHostLayout settled=" + this.previewHost.getWidth() + "x" + this.previewHost.getHeight());
    }

    public final boolean Q1(int gen) {
        return gen == this.videoFocusGen;
    }

    public final void R0(int width, int height) {
        this.lastCropHostWidth = width;
        this.lastCropHostHeight = height;
    }

    public final float S0() {
        EditVideoMultiContext editVideoMultiContext = this.editVideoMultiContext;
        return (editVideoMultiContext == null || !editVideoMultiContext.h()) ? 0.5f : 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T0(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, boolean z, Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$mountEditVideoSlot$1 templateEditPreviewController$mountEditVideoSlot$1;
        TemplateImageItem templateImageItem2;
        dzd.MaskedSlotVideo maskedSlotVideoA;
        long j;
        if (continuation instanceof TemplateEditPreviewController$mountEditVideoSlot$1) {
            templateEditPreviewController$mountEditVideoSlot$1 = (TemplateEditPreviewController$mountEditVideoSlot$1) continuation;
            int i = templateEditPreviewController$mountEditVideoSlot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$mountEditVideoSlot$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$mountEditVideoSlot$1 = new TemplateEditPreviewController$mountEditVideoSlot$1(this, continuation);
            }
        }
        TemplateEditPreviewController$mountEditVideoSlot$1 templateEditPreviewController$mountEditVideoSlot$12 = templateEditPreviewController$mountEditVideoSlot$1;
        Object obj = templateEditPreviewController$mountEditVideoSlot$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$mountEditVideoSlot$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long j2 = this.focusedVideoOverlayId;
            if (j2 >= 0) {
                hnp.b("TemplateEditPreviewCtrl", "mountEditVideoSlot focused overlay still mounted id=" + j2 + " widgetId=" + templateImageItem.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            int width = this.previewHost.getWidth();
            int height = this.previewHost.getHeight();
            if (width <= 0 || height <= 0) {
                hnp.b("TemplateEditPreviewCtrl", "mountEditVideoSlot host empty widgetId=" + templateImageItem.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            templateImageItem2 = templateImageItem;
            maskedSlotVideoA = k1n.a.a(templateImageItem2, width, height, this.context, S0());
            if (maskedSlotVideoA == null) {
                hnp.b("TemplateEditPreviewCtrl", "mountEditVideoSlot spec missing widgetId=" + templateImageItem2.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            long jC1 = aVar.c1(maskedSlotVideoA, width);
            if (jC1 < 0) {
                hnp.b("TemplateEditPreviewCtrl", "mountEditVideoSlot add failed widgetId=" + templateImageItem2.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            aVar.i0(jC1);
            this.focusedVideoOverlayId = jC1;
            if (z) {
                P1(templateImageItem2, aVar);
            }
            templateEditPreviewController$mountEditVideoSlot$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            templateEditPreviewController$mountEditVideoSlot$12.L$1 = templateImageItem2;
            templateEditPreviewController$mountEditVideoSlot$12.L$2 = maskedSlotVideoA;
            templateEditPreviewController$mountEditVideoSlot$12.Z$0 = z;
            templateEditPreviewController$mountEditVideoSlot$12.I$0 = width;
            templateEditPreviewController$mountEditVideoSlot$12.I$1 = height;
            templateEditPreviewController$mountEditVideoSlot$12.J$0 = jC1;
            templateEditPreviewController$mountEditVideoSlot$12.label = 1;
            if (aVar.L(templateEditPreviewController$mountEditVideoSlot$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jC1;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = templateEditPreviewController$mountEditVideoSlot$12.J$0;
            dzd.MaskedSlotVideo maskedSlotVideo = (dzd.MaskedSlotVideo) templateEditPreviewController$mountEditVideoSlot$12.L$2;
            TemplateImageItem templateImageItem3 = (TemplateImageItem) templateEditPreviewController$mountEditVideoSlot$12.L$1;
            ResultKt.throwOnFailure(obj);
            maskedSlotVideoA = maskedSlotVideo;
            templateImageItem2 = templateImageItem3;
        }
        hnp.d("TemplateEditPreviewCtrl", "mountEditVideoSlot widgetId=" + templateImageItem2.getWidgetId() + " new=" + j + " dof=" + templateImageItem2.getDofEnabled() + " stroke=" + templateImageItem2.getStrokeParams().getEnabled() + " layerZ=" + maskedSlotVideoA.getLayerZ());
        return Boxing.boxBoolean(true);
    }

    public final void U0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, TemplateImageItem template, boolean targetOn, Function2<? super Boolean, ? super Boolean, Unit> onResult) {
        int i = this.videoFocusGen;
        boolean z = !targetOn;
        Job job = this.videoDepthApplyJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.videoDepthApplyJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$moveCoopMaskBand$1(this, i, session, session.Y0(), template, onResult, z, targetOn, null), 3, null);
    }

    public final boolean V0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, TemplateImageItem selected) {
        EditVideoMultiContext editVideoMultiContext = this.editVideoMultiContext;
        if (editVideoMultiContext == null || !editVideoMultiContext.h() || !selected.isCoop()) {
            hnp.b("TemplateEditPreviewCtrl", "moveCoopSiblingMaskBands missing multi widgetId=" + selected.getWidgetId());
            return false;
        }
        String widgetId = selected.getWidgetId();
        if (widgetId == null || StringsKt.isBlank(widgetId)) {
            hnp.b("TemplateEditPreviewCtrl", "moveCoopSiblingMaskBands missing widgetId");
            return false;
        }
        List<TemplateImageItem> listC = editVideoMultiContext.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (TemplateImageItem templateImageItem : listC) {
            arrayList.add(Intrinsics.areEqual(templateImageItem.getWidgetId(), widgetId) ? selected : TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, !selected.getDofEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null));
        }
        EditVideoMultiContext editVideoMultiContextB = EditVideoMultiContext.b(editVideoMultiContext, arrayList, widgetId, 0, 0, null, null, 60, null);
        int iB1 = (int) b1();
        int iA1 = (int) a1();
        if (iB1 <= 0 || iA1 <= 0) {
            hnp.b("TemplateEditPreviewCtrl", "moveCoopSiblingMaskBands host empty widgetId=" + widgetId);
            return false;
        }
        if (!vgo.a.u(this.context, session, editVideoMultiContextB, iB1, iA1)) {
            return false;
        }
        this.editVideoMultiContext = editVideoMultiContextB;
        hnp.d("TemplateEditPreviewCtrl", "moveCoopSiblingMaskBands widgetId=" + widgetId + " dof=" + selected.getDofEnabled() + " host=" + iB1 + "x" + iA1);
        return true;
    }

    public final void W0(@NotNull ImgTempEditViewModel.UIEditData state, @Nullable String templateSaveDirPath, @NotNull Function2<? super Boolean, ? super Boolean, Unit> onResult, @Nullable nsh fileStore) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        TemplateImageItem templateImageItemH = state.getTemplate();
        if (templateImageItemH == null) {
            return;
        }
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarInvoke = this.sessionFactory.invoke();
        boolean z = !state.getDof();
        if (templateImageItemH.isVideoSlot()) {
            Z0(templateImageItemH, templateSaveDirPath, aVarInvoke, z, state.getDof(), onResult, fileStore);
        } else {
            X0(aVarInvoke, z, onResult);
        }
    }

    public final void X0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, boolean targetOn, Function2<? super Boolean, ? super Boolean, Unit> onResult) {
        if (session.d0(false)) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$onImageDofClicked$1(session, targetOn, onResult, null), 3, null);
        } else {
            onResult.invoke(Boolean.valueOf(session.N()), Boolean.FALSE);
        }
    }

    public final void Y0(int width, int height, @NotNull ImgTempEditViewModel.UIEditData state) {
        TemplateImageItem templateImageItemH;
        Intrinsics.checkNotNullParameter(state, "state");
        if (width <= 0 || height <= 0 || (templateImageItemH = state.getTemplate()) == null) {
            return;
        }
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarInvoke = this.sessionFactory.invoke();
        aVarInvoke.a0(width, height);
        if (!(width == this.lastCropHostWidth && height == this.lastCropHostHeight) && L0()) {
            this.callbacks.f(width, height);
            boolean zIsVideoSlot = templateImageItemH.isVideoSlot();
            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) b1(), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) a1(), 1);
            if (zIsVideoSlot) {
                if (erm.a.E(templateImageItemH)) {
                    String str = this.videoEditArtifactsDir;
                    if (str == null || StringsKt.isBlank(str)) {
                        str = null;
                    }
                    if (templateImageItemH.isCoop() && str != null) {
                        aVarInvoke.Q(z0(templateImageItemH, str));
                    }
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$onPreviewHostResized$1(templateImageItemH, this, aVarInvoke, iCoerceAtLeast, iCoerceAtLeast2, width, height, null), 3, null);
                    return;
                }
                return;
            }
            Bitmap origin = templateImageItemH.getOrigin();
            if (origin == null) {
                return;
            }
            erm ermVar = erm.a;
            if (ermVar.E(templateImageItemH)) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$onPreviewHostResized$2(this, aVarInvoke, templateImageItemH, iCoerceAtLeast, iCoerceAtLeast2, ermVar.K(templateImageItemH, origin.getWidth() + "x" + origin.getHeight() + "|cutout=" + state.getCutout() + "|" + System.identityHashCode(state.getDofBitmap())), width, height, null), 3, null);
            }
        }
    }

    public final void Z0(TemplateImageItem template, String templateSaveDirPath, com.heytap.health.watchface.business.creation.category.template.preview.session.a session, boolean targetOn, boolean currentDof, Function2<? super Boolean, ? super Boolean, Unit> onResult, nsh fileStore) {
        String sourceUri = template.getSourceUri();
        if (sourceUri == null) {
            return;
        }
        if (A0(template)) {
            U0(session, template, targetOn, onResult);
            return;
        }
        if (!targetOn) {
            B0(session, template, sourceUri, fileStore, onResult);
            return;
        }
        if (templateSaveDirPath != null && !StringsKt.isBlank(templateSaveDirPath)) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$onVideoDofClicked$1(this, session, template, onResult, fileStore, this.videoFocusGen, templateSaveDirPath, currentDof, null), 3, null);
            return;
        }
        hnp.b("TemplateEditPreviewCtrl", "onVideoDofClicked missing saveDir widgetId=" + template.getWidgetId());
        onResult.invoke(Boolean.valueOf(session.N()), Boolean.TRUE);
    }

    public final float a1() {
        RingPreviewParams ringPreviewParams = this.ringPreviewParams;
        float height = this.previewHost.getHeight();
        return (ringPreviewParams == null || !ringPreviewParams.j()) ? height : x0(this.previewHost.getWidth(), height, ringPreviewParams);
    }

    public final float b1() {
        RingPreviewParams ringPreviewParams = this.ringPreviewParams;
        float width = this.previewHost.getWidth();
        return (ringPreviewParams == null || !ringPreviewParams.j()) ? width : y0(width, this.previewHost.getHeight(), ringPreviewParams);
    }

    public final void c1(com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        session.pause();
    }

    public final void d(com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        e(session);
        session.c();
    }

    public final void d1(@NotNull TemplateImageItem template) {
        Intrinsics.checkNotNullParameter(template, "template");
        TemplateEditPlaceholderComposer.Request gVarQ0 = q0(template, N0());
        if (gVarQ0 == null) {
            return;
        }
        this.editPlaceholderController.G(gVarQ0);
    }

    public final void e(com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        if (session.O()) {
            session.J();
            hnp.g("TemplateEditPreviewCtrl", "edit coverHold abort");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$presentSwappedSlot$1 templateEditPreviewController$presentSwappedSlot$1;
        int i2;
        if (continuation instanceof TemplateEditPreviewController$presentSwappedSlot$1) {
            templateEditPreviewController$presentSwappedSlot$1 = (TemplateEditPreviewController$presentSwappedSlot$1) continuation;
            int i3 = templateEditPreviewController$presentSwappedSlot$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$presentSwappedSlot$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$presentSwappedSlot$1 = new TemplateEditPreviewController$presentSwappedSlot$1(this, continuation);
            }
        }
        Object obj = templateEditPreviewController$presentSwappedSlot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateEditPreviewController$presentSwappedSlot$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Q1(i)) {
                y1(aVar);
                templateEditPreviewController$presentSwappedSlot$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                templateEditPreviewController$presentSwappedSlot$1.I$0 = i;
                templateEditPreviewController$presentSwappedSlot$1.label = 1;
                if (aVar.H(templateEditPreviewController$presentSwappedSlot$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            hnp.d("TemplateEditPreviewCtrl", "present slot stale gen=" + i + " current=" + this.videoFocusGen);
            return Boxing.boxBoolean(false);
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = templateEditPreviewController$presentSwappedSlot$1.I$0;
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(Q1(i2));
        }
        i = templateEditPreviewController$presentSwappedSlot$1.I$0;
        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$presentSwappedSlot$1.L$0;
        ResultKt.throwOnFailure(obj);
        if (!Q1(i)) {
            hnp.d("TemplateEditPreviewCtrl", "present slot uncover stale gen=" + i + " current=" + this.videoFocusGen);
            return Boxing.boxBoolean(false);
        }
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        TemplateEditPreviewController$presentSwappedSlot$2 templateEditPreviewController$presentSwappedSlot$2 = new TemplateEditPreviewController$presentSwappedSlot$2(this, i, null);
        templateEditPreviewController$presentSwappedSlot$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        templateEditPreviewController$presentSwappedSlot$1.I$0 = i;
        templateEditPreviewController$presentSwappedSlot$1.label = 2;
        if (BuildersKt.withContext(immediate, templateEditPreviewController$presentSwappedSlot$2, templateEditPreviewController$presentSwappedSlot$1) != coroutine_suspended) {
            i2 = i;
            return Boxing.boxBoolean(Q1(i2));
        }
        return coroutine_suspended;
    }

    public final String f1(String loadKey) {
        return StringsKt.substringBefore$default(loadKey, '|', (String) null, 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, ic4 ic4Var, Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$reapplyCropRegion$1 templateEditPreviewController$reapplyCropRegion$1;
        int i;
        int i2;
        if (continuation instanceof TemplateEditPreviewController$reapplyCropRegion$1) {
            templateEditPreviewController$reapplyCropRegion$1 = (TemplateEditPreviewController$reapplyCropRegion$1) continuation;
            int i3 = templateEditPreviewController$reapplyCropRegion$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$reapplyCropRegion$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$reapplyCropRegion$1 = new TemplateEditPreviewController$reapplyCropRegion$1(this, continuation);
            }
        }
        TemplateEditPreviewController$reapplyCropRegion$1 templateEditPreviewController$reapplyCropRegion$12 = templateEditPreviewController$reapplyCropRegion$1;
        Object obj = templateEditPreviewController$reapplyCropRegion$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateEditPreviewController$reapplyCropRegion$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            templateEditPreviewController$reapplyCropRegion$12.L$0 = aVar;
            templateEditPreviewController$reapplyCropRegion$12.L$1 = templateImageItem;
            templateEditPreviewController$reapplyCropRegion$12.L$2 = ic4Var;
            templateEditPreviewController$reapplyCropRegion$12.label = 1;
            if (m0(templateEditPreviewController$reapplyCropRegion$12) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = templateEditPreviewController$reapplyCropRegion$12.I$1;
            i = templateEditPreviewController$reapplyCropRegion$12.I$0;
            ResultKt.throwOnFailure(obj);
            this.windowRestoredForKey = null;
            if (i > 0 && i2 > 0) {
                R0(i, i2);
            }
            return Unit.INSTANCE;
        }
        ic4Var = (ic4) templateEditPreviewController$reapplyCropRegion$12.L$2;
        templateImageItem = (TemplateImageItem) templateEditPreviewController$reapplyCropRegion$12.L$1;
        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$reapplyCropRegion$12.L$0;
        ResultKt.throwOnFailure(obj);
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = aVar;
        ic4 ic4Var2 = ic4Var;
        int width = this.previewHost.getWidth();
        int height = this.previewHost.getHeight();
        templateEditPreviewController$reapplyCropRegion$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        templateEditPreviewController$reapplyCropRegion$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        templateEditPreviewController$reapplyCropRegion$12.L$2 = SpillingKt.nullOutSpilledVariable(ic4Var2);
        templateEditPreviewController$reapplyCropRegion$12.I$0 = width;
        templateEditPreviewController$reapplyCropRegion$12.I$1 = height;
        templateEditPreviewController$reapplyCropRegion$12.label = 2;
        if (aVar2.E0(templateImageItem, width, height, ic4Var2, templateEditPreviewController$reapplyCropRegion$12) != coroutine_suspended) {
            i = width;
            i2 = height;
            this.windowRestoredForKey = null;
            if (i > 0) {
                R0(i, i2);
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, ic4 ic4Var, Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1 templateEditPreviewController$reapplyCropRegionAfterDepthOff$1;
        TemplateImageItem templateImageItem2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        ic4 ic4Var2;
        long j;
        TemplateImageItem templateImageItem3;
        int width;
        long j2;
        int i;
        int i2;
        if (continuation instanceof TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1) {
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1 = (TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1) continuation;
            int i3 = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1 = new TemplateEditPreviewController$reapplyCropRegionAfterDepthOff$1(this, continuation);
            }
        }
        Object obj = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.previewHost.getWidth() <= 0 || this.previewHost.getHeight() <= 0) {
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$0 = aVar;
                templateImageItem2 = templateImageItem;
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$1 = templateImageItem2;
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$2 = ic4Var;
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.J$0 = jElapsedRealtime;
                templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.label = 1;
                if (m0(templateEditPreviewController$reapplyCropRegionAfterDepthOff$1) != coroutine_suspended) {
                    aVar2 = aVar;
                    ic4Var2 = ic4Var;
                    j = jElapsedRealtime;
                }
                return coroutine_suspended;
            }
            aVar2 = aVar;
            templateImageItem3 = templateImageItem;
            ic4Var2 = ic4Var;
            j = jElapsedRealtime;
            width = this.previewHost.getWidth();
            int height = this.previewHost.getHeight();
            if (width > 0 || height <= 0) {
                return Unit.INSTANCE;
            }
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
            erm ermVar = erm.a;
            ic4 ic4VarU = ermVar.u(templateImageItemCopy$default, width, height, null, this.context);
            ic4 ic4Var3 = ermVar.F(templateImageItemCopy$default) ? ic4.b.b : (ermVar.e(templateImageItemCopy$default) || ic4Var2 == null) ? ic4VarU : ic4Var2;
            hnp.a("TemplateEditPreviewCtrl", "reapplyCropRegionAfterDepthOff target=" + ic4Var3 + " fallback=" + ic4Var2 + " host=" + width + "x" + height);
            boolean zIsVideoSlot = templateImageItemCopy$default.isVideoSlot();
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$2 = SpillingKt.nullOutSpilledVariable(ic4Var2);
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$3 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$4 = SpillingKt.nullOutSpilledVariable(ic4VarU);
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$5 = SpillingKt.nullOutSpilledVariable(ic4Var3);
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.J$0 = j;
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.I$0 = width;
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.I$1 = height;
            templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.label = 2;
            if (aVar2.A(zIsVideoSlot, ic4Var3, templateEditPreviewController$reapplyCropRegionAfterDepthOff$1) != coroutine_suspended) {
                j2 = j;
                i = height;
                i2 = width;
                this.windowRestoredForKey = null;
                R0(i2, i);
                hnp.d("TemplateEditPreviewCtrl", "WFL.DofTogglePerf T3 cropReapplied elapsed=" + (SystemClock.elapsedRealtime() - j2) + "ms host=" + i2 + "x" + i);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.I$1;
            i2 = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.I$0;
            j2 = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.J$0;
            ResultKt.throwOnFailure(obj);
            this.windowRestoredForKey = null;
            R0(i2, i);
            hnp.d("TemplateEditPreviewCtrl", "WFL.DofTogglePerf T3 cropReapplied elapsed=" + (SystemClock.elapsedRealtime() - j2) + "ms host=" + i2 + "x" + i);
            return Unit.INSTANCE;
        }
        j = templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.J$0;
        ic4 ic4Var4 = (ic4) templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$2;
        TemplateImageItem templateImageItem4 = (TemplateImageItem) templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$1;
        aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$reapplyCropRegionAfterDepthOff$1.L$0;
        ResultKt.throwOnFailure(obj);
        ic4Var2 = ic4Var4;
        templateImageItem2 = templateImageItem4;
        templateImageItem3 = templateImageItem2;
        width = this.previewHost.getWidth();
        int height2 = this.previewHost.getHeight();
        if (width > 0) {
        }
        return Unit.INSTANCE;
    }

    public final Object i1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, Continuation<? super Unit> continuation) {
        EditVideoMultiContext editVideoMultiContext = this.editVideoMultiContext;
        if (editVideoMultiContext == null) {
            return Unit.INSTANCE;
        }
        if (!editVideoMultiContext.h() || !templateImageItem.isCoop()) {
            return Unit.INSTANCE;
        }
        String widgetId = templateImageItem.getWidgetId();
        if (widgetId == null) {
            return Unit.INSTANCE;
        }
        List<TemplateImageItem> listC = editVideoMultiContext.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (TemplateImageItem templateImageItem2 : listC) {
            arrayList.add(Intrinsics.areEqual(templateImageItem2.getWidgetId(), widgetId) ? templateImageItem : TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, !templateImageItem.getDofEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null));
        }
        EditVideoMultiContext editVideoMultiContextB = EditVideoMultiContext.b(editVideoMultiContext, arrayList, widgetId, 0, 0, null, null, 60, null);
        this.editVideoMultiContext = editVideoMultiContextB;
        int iB1 = (int) b1();
        int iA1 = (int) a1();
        if (iB1 <= 0 || iA1 <= 0) {
            return Unit.INSTANCE;
        }
        vgo vgoVar = vgo.a;
        if (!vgoVar.v(editVideoMultiContextB, iB1, iA1)) {
            return Unit.INSTANCE;
        }
        Context context = this.context;
        if (!vgoVar.g(context, aVar, editVideoMultiContextB, iB1, iA1, vgoVar.j(context))) {
            hnp.b("TemplateEditPreviewCtrl", "coop sibling rebind failed widgetId=" + widgetId);
            return Unit.INSTANCE;
        }
        hnp.d("TemplateEditPreviewCtrl", "coop sibling rebind before uncover widgetId=" + widgetId + " dof=" + templateImageItem.getDofEnabled() + " host=" + iB1 + "x" + iA1);
        Object objW0 = w0(aVar, templateImageItem, continuation);
        return objW0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objW0 : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
    
        if (r1.w0(r3, r4, r6) == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j1(@NotNull Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1 templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1;
        int i;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarInvoke;
        TemplateEditPreviewController templateEditPreviewController;
        TemplateImageItem templateImageItem;
        int i2;
        if (continuation instanceof TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1) {
            templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1 = (TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1) continuation;
            int i3 = templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1 = new TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1(this, continuation);
            }
        }
        TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1 templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12 = templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1;
        Object obj = templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateImageItem templateImageItem2 = this.lastEditVideoChromeTemplate;
            if (templateImageItem2 == null) {
                return Unit.INSTANCE;
            }
            int i5 = this.lastEditVideoChromeHostW;
            i = this.lastEditVideoChromeHostH;
            if (i5 <= 0 || i <= 0) {
                return Unit.INSTANCE;
            }
            aVarInvoke = this.sessionFactory.invoke();
            templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.L$0 = templateImageItem2;
            templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.L$1 = aVarInvoke;
            templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.I$0 = i5;
            templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.I$1 = i;
            templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.label = 1;
            templateEditPreviewController = this;
            if (templateEditPreviewController.o0(templateImageItem2, aVarInvoke, i5, i, templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12) != coroutine_suspended) {
                templateImageItem = templateImageItem2;
                i2 = i5;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        int i6 = templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.I$1;
        i2 = templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.I$0;
        aVarInvoke = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.L$1;
        templateImageItem = (TemplateImageItem) templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.L$0;
        ResultKt.throwOnFailure(obj);
        i = i6;
        templateEditPreviewController = this;
        templateEditPreviewController.p0(aVarInvoke, i2, i);
        templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.L$1 = SpillingKt.nullOutSpilledVariable(aVarInvoke);
        templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.I$0 = i2;
        templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.I$1 = i;
        templateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$12.label = 2;
    }

    public final void k1() {
        this.videoSaveExportInFlight = false;
        this.editVideoSiblingRefreshPosted = false;
        Job job = this.imagePreviewApplyJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.imagePreviewApplyJob = null;
        Job job2 = this.videoComposeJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.videoComposeJob = null;
        Job job3 = this.videoDepthApplyJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.videoDepthApplyJob = null;
        this.sessionFactory.invoke().s0();
        this.mattingFactory.invoke().w();
        this.editPlaceholderController.u();
        ImageView imageView = this.timeOverlayView;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        this.timeOverlayView = null;
    }

    public final void l0(TemplateImageItem template, com.heytap.health.watchface.business.creation.category.template.preview.session.a session, boolean force, String editDirPath) {
        Bitmap bitmapK = i1n.a.k(template);
        Bitmap bitmapM = g3n.a.m(template);
        StringBuilder sb = new StringBuilder();
        sb.append(template.getWidgetId());
        sb.append('|');
        sb.append(template.getSourceUri());
        sb.append('|');
        sb.append(System.identityHashCode(bitmapK));
        sb.append('|');
        sb.append(System.identityHashCode(bitmapM));
        sb.append('|');
        sb.append(this.ringPreviewParams != null);
        sb.append("|video=" + template.isVideoSlot());
        String string = sb.toString();
        if (force || !Intrinsics.areEqual(string, this.lastMaskApplyKey)) {
            if (template.isVideoSlot()) {
                if (template.isCoop()) {
                    bitmapK = null;
                }
                session.n1(bitmapK, null, this.ringPreviewParams);
                session.Q(template.isCoop() ? z0(template, editDirPath) : PreviewWindowPolicy.INSTANCE.b());
                session.l(false);
            } else {
                session.n1(bitmapK, bitmapM, this.ringPreviewParams);
            }
            this.lastMaskApplyKey = string;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$removeMountedEditVideoSlot$1 templateEditPreviewController$removeMountedEditVideoSlot$1;
        long j;
        if (continuation instanceof TemplateEditPreviewController$removeMountedEditVideoSlot$1) {
            templateEditPreviewController$removeMountedEditVideoSlot$1 = (TemplateEditPreviewController$removeMountedEditVideoSlot$1) continuation;
            int i = templateEditPreviewController$removeMountedEditVideoSlot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$removeMountedEditVideoSlot$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$removeMountedEditVideoSlot$1 = new TemplateEditPreviewController$removeMountedEditVideoSlot$1(this, continuation);
            }
        }
        Object obj = templateEditPreviewController$removeMountedEditVideoSlot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$removeMountedEditVideoSlot$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long j2 = this.focusedVideoOverlayId;
            if (j2 < 0) {
                hnp.b("TemplateEditPreviewCtrl", "removeMountedEditVideoSlot missing focused overlay widgetId=" + templateImageItem.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            aVar.d1(j2);
            this.focusedVideoOverlayId = -1L;
            templateEditPreviewController$removeMountedEditVideoSlot$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            templateEditPreviewController$removeMountedEditVideoSlot$1.L$1 = templateImageItem;
            templateEditPreviewController$removeMountedEditVideoSlot$1.J$0 = j2;
            templateEditPreviewController$removeMountedEditVideoSlot$1.I$0 = 0;
            templateEditPreviewController$removeMountedEditVideoSlot$1.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(templateEditPreviewController$removeMountedEditVideoSlot$1), 1);
            cancellableContinuationImpl.initCancellability();
            this.previewHost.post(new h(cancellableContinuationImpl));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(templateEditPreviewController$removeMountedEditVideoSlot$1);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = j2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = templateEditPreviewController$removeMountedEditVideoSlot$1.J$0;
            templateImageItem = (TemplateImageItem) templateEditPreviewController$removeMountedEditVideoSlot$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        hnp.d("TemplateEditPreviewCtrl", "removeMountedEditVideoSlot widgetId=" + templateImageItem.getWidgetId() + " old=" + j);
        return Boxing.boxBoolean(true);
    }

    public final Object m0(Continuation<? super Unit> continuation) {
        if (L0()) {
            Q0();
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        f fVar = new f(cancellableContinuationImpl);
        this.previewHost.addOnLayoutChangeListener(fVar);
        this.previewHost.requestLayout();
        if (L0() && cancellableContinuationImpl.isActive()) {
            this.previewHost.removeOnLayoutChangeListener(fVar);
            Q0();
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }
        cancellableContinuationImpl.invokeOnCancellation(new e(fVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void m1(@NotNull ImgTempEditViewModel.UIEditData state, int deviceWidth, int deviceHeight, @Nullable String templateSaveDirPath) {
        TemplateImageItem templateImageItemH;
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.videoSaveExportInFlight || (templateImageItemH = state.getTemplate()) == null || !templateImageItemH.isVideoSlot()) {
            return;
        }
        this.videoEditArtifactsDir = templateImageItemH.isCoop() ? templateSaveDirPath : null;
        this.lastDeviceWidth = deviceWidth;
        this.lastDeviceHeight = deviceHeight;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarInvoke = this.sessionFactory.invoke();
        aVarInvoke.B0(this.previewHost);
        r1(state, templateImageItemH, templateSaveDirPath, aVarInvoke);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n0(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$bindEditVideoChromeOnce$1 templateEditPreviewController$bindEditVideoChromeOnce$1;
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        TemplateEditPreviewController templateEditPreviewController;
        TemplateImageItem templateImageItem2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        if (continuation instanceof TemplateEditPreviewController$bindEditVideoChromeOnce$1) {
            templateEditPreviewController$bindEditVideoChromeOnce$1 = (TemplateEditPreviewController$bindEditVideoChromeOnce$1) continuation;
            int i = templateEditPreviewController$bindEditVideoChromeOnce$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$bindEditVideoChromeOnce$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$bindEditVideoChromeOnce$1 = new TemplateEditPreviewController$bindEditVideoChromeOnce$1(this, continuation);
            }
        }
        TemplateEditPreviewController$bindEditVideoChromeOnce$1 templateEditPreviewController$bindEditVideoChromeOnce$12 = templateEditPreviewController$bindEditVideoChromeOnce$1;
        Object obj = templateEditPreviewController$bindEditVideoChromeOnce$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$bindEditVideoChromeOnce$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            iCoerceAtLeast = RangesKt.coerceAtLeast((int) b1(), 1);
            iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) a1(), 1);
            templateEditPreviewController$bindEditVideoChromeOnce$12.L$0 = aVar;
            templateEditPreviewController$bindEditVideoChromeOnce$12.L$1 = templateImageItem;
            templateEditPreviewController$bindEditVideoChromeOnce$12.I$0 = iCoerceAtLeast;
            templateEditPreviewController$bindEditVideoChromeOnce$12.I$1 = iCoerceAtLeast2;
            templateEditPreviewController$bindEditVideoChromeOnce$12.label = 1;
            templateEditPreviewController = this;
            if (templateEditPreviewController.o0(templateImageItem, aVar, iCoerceAtLeast, iCoerceAtLeast2, templateEditPreviewController$bindEditVideoChromeOnce$12) != coroutine_suspended) {
                templateImageItem2 = templateImageItem;
                aVar2 = aVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        int i3 = templateEditPreviewController$bindEditVideoChromeOnce$12.I$1;
        int i4 = templateEditPreviewController$bindEditVideoChromeOnce$12.I$0;
        TemplateImageItem templateImageItem3 = (TemplateImageItem) templateEditPreviewController$bindEditVideoChromeOnce$12.L$1;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$bindEditVideoChromeOnce$12.L$0;
        ResultKt.throwOnFailure(obj);
        iCoerceAtLeast2 = i3;
        iCoerceAtLeast = i4;
        templateImageItem2 = templateImageItem3;
        aVar2 = aVar3;
        templateEditPreviewController = this;
        templateEditPreviewController$bindEditVideoChromeOnce$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
        templateEditPreviewController$bindEditVideoChromeOnce$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
        templateEditPreviewController$bindEditVideoChromeOnce$12.I$0 = iCoerceAtLeast;
        templateEditPreviewController$bindEditVideoChromeOnce$12.I$1 = iCoerceAtLeast2;
        templateEditPreviewController$bindEditVideoChromeOnce$12.label = 2;
        Object objW0 = templateEditPreviewController.w0(aVar2, templateImageItem2, templateEditPreviewController$bindEditVideoChromeOnce$12);
        return objW0 == coroutine_suspended ? coroutine_suspended : objW0;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n1(@NotNull ImgTempEditViewModel.UIEditData dVar, int i, int i2, @Nullable String str, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        TemplateEditPreviewController$renderAndAwaitVideoCompose$1 templateEditPreviewController$renderAndAwaitVideoCompose$1;
        TemplateImageItem templateImageItem;
        int i3;
        int i4;
        TemplateEditPreviewController$renderAndAwaitVideoCompose$1 templateEditPreviewController$renderAndAwaitVideoCompose$12;
        String str2;
        int i5;
        TemplateImageItem templateImageItem2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
        ImgTempEditViewModel.UIEditData dVar2;
        boolean zBooleanValue;
        if (continuation instanceof TemplateEditPreviewController$renderAndAwaitVideoCompose$1) {
            templateEditPreviewController$renderAndAwaitVideoCompose$1 = (TemplateEditPreviewController$renderAndAwaitVideoCompose$1) continuation;
            int i6 = templateEditPreviewController$renderAndAwaitVideoCompose$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$renderAndAwaitVideoCompose$1.label = i6 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$renderAndAwaitVideoCompose$1 = new TemplateEditPreviewController$renderAndAwaitVideoCompose$1(this, continuation);
            }
        }
        TemplateEditPreviewController$renderAndAwaitVideoCompose$1 templateEditPreviewController$renderAndAwaitVideoCompose$13 = templateEditPreviewController$renderAndAwaitVideoCompose$1;
        Object objD = templateEditPreviewController$renderAndAwaitVideoCompose$13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = templateEditPreviewController$renderAndAwaitVideoCompose$13.label;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(objD);
                TemplateImageItem templateImageItemH = dVar.getTemplate();
                if (templateImageItemH != null && templateImageItemH.isVideoSlot()) {
                    int i8 = this.videoFocusGen;
                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarInvoke = this.sessionFactory.invoke();
                    if (P0(aVarInvoke, "renderAndAwaitVideoCompose", templateImageItemH)) {
                        return Boxing.boxBoolean(false);
                    }
                    Job job = this.videoComposeDebounceJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.videoComposeDebounceJob = null;
                    this.pendingVideoCompose = null;
                    Job job2 = this.videoComposeJob;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    try {
                        TemplatePreviewGlGate templatePreviewGlGate = TemplatePreviewGlGate.a;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.L$0 = dVar;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.L$2 = templateImageItemH;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.L$3 = aVarInvoke;
                        i3 = i;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.I$0 = i3;
                        i4 = i2;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.I$1 = i4;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.I$2 = i8;
                        templateEditPreviewController$renderAndAwaitVideoCompose$13.label = 1;
                        templateEditPreviewController$renderAndAwaitVideoCompose$12 = templateEditPreviewController$renderAndAwaitVideoCompose$13;
                        if (TemplatePreviewGlGate.c(templatePreviewGlGate, 0L, templateEditPreviewController$renderAndAwaitVideoCompose$13, 1, null) != coroutine_suspended) {
                            str2 = str;
                            i5 = i8;
                            templateImageItem2 = templateImageItemH;
                            aVar = aVarInvoke;
                            dVar2 = dVar;
                            TemplatePreviewGlGate templatePreviewGlGate2 = TemplatePreviewGlGate.a;
                            String str3 = "editVideo_" + templateImageItem2.getWidgetId() + "#" + i5;
                            TemplatePreviewGlGate.Priority priority = TemplatePreviewGlGate.Priority.EDIT_TAB;
                            TemplateEditPreviewController$renderAndAwaitVideoCompose$2 templateEditPreviewController$renderAndAwaitVideoCompose$2 = new TemplateEditPreviewController$renderAndAwaitVideoCompose$2(this, dVar2, templateImageItem2, aVar, i5, null);
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.L$0 = SpillingKt.nullOutSpilledVariable(dVar2);
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.L$2 = templateImageItem2;
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.L$3 = SpillingKt.nullOutSpilledVariable(aVar);
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.I$0 = i3;
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.I$1 = i4;
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.I$2 = i5;
                            templateEditPreviewController$renderAndAwaitVideoCompose$12.label = 2;
                            objD = templatePreviewGlGate2.d(str3, priority, templateEditPreviewController$renderAndAwaitVideoCompose$2, templateEditPreviewController$renderAndAwaitVideoCompose$12);
                            if (objD != coroutine_suspended) {
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e2) {
                        e = e2;
                        templateImageItem = templateImageItemH;
                        hnp.b("TemplateEditPreviewCtrl", "video compose awaited error widgetId=" + templateImageItem.getWidgetId() + ": " + e);
                        zBooleanValue = false;
                        return Boxing.boxBoolean(zBooleanValue);
                    }
                }
                return Boxing.boxBoolean(false);
            }
            if (i7 == 1) {
                int i9 = templateEditPreviewController$renderAndAwaitVideoCompose$13.I$2;
                int i10 = templateEditPreviewController$renderAndAwaitVideoCompose$13.I$1;
                int i11 = templateEditPreviewController$renderAndAwaitVideoCompose$13.I$0;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$renderAndAwaitVideoCompose$13.L$3;
                TemplateImageItem templateImageItem3 = (TemplateImageItem) templateEditPreviewController$renderAndAwaitVideoCompose$13.L$2;
                str2 = (String) templateEditPreviewController$renderAndAwaitVideoCompose$13.L$1;
                ImgTempEditViewModel.UIEditData dVar3 = (ImgTempEditViewModel.UIEditData) templateEditPreviewController$renderAndAwaitVideoCompose$13.L$0;
                try {
                    ResultKt.throwOnFailure(objD);
                    i4 = i10;
                    i3 = i11;
                    aVar = aVar2;
                    templateImageItem2 = templateImageItem3;
                    i5 = i9;
                    templateEditPreviewController$renderAndAwaitVideoCompose$12 = templateEditPreviewController$renderAndAwaitVideoCompose$13;
                    dVar2 = dVar3;
                    try {
                        TemplatePreviewGlGate templatePreviewGlGate22 = TemplatePreviewGlGate.a;
                        String str32 = "editVideo_" + templateImageItem2.getWidgetId() + "#" + i5;
                        TemplatePreviewGlGate.Priority priority2 = TemplatePreviewGlGate.Priority.EDIT_TAB;
                        TemplateEditPreviewController$renderAndAwaitVideoCompose$2 templateEditPreviewController$renderAndAwaitVideoCompose$22 = new TemplateEditPreviewController$renderAndAwaitVideoCompose$2(this, dVar2, templateImageItem2, aVar, i5, null);
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.L$0 = SpillingKt.nullOutSpilledVariable(dVar2);
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.L$2 = templateImageItem2;
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.L$3 = SpillingKt.nullOutSpilledVariable(aVar);
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.I$0 = i3;
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.I$1 = i4;
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.I$2 = i5;
                        templateEditPreviewController$renderAndAwaitVideoCompose$12.label = 2;
                        objD = templatePreviewGlGate22.d(str32, priority2, templateEditPreviewController$renderAndAwaitVideoCompose$22, templateEditPreviewController$renderAndAwaitVideoCompose$12);
                        if (objD != coroutine_suspended) {
                            templateImageItem = templateImageItem2;
                            zBooleanValue = ((Boolean) objD).booleanValue();
                        }
                        return coroutine_suspended;
                    } catch (Exception e3) {
                        e = e3;
                        templateImageItem = templateImageItem2;
                        hnp.b("TemplateEditPreviewCtrl", "video compose awaited error widgetId=" + templateImageItem.getWidgetId() + ": " + e);
                        zBooleanValue = false;
                        return Boxing.boxBoolean(zBooleanValue);
                    }
                } catch (Exception e4) {
                    e = e4;
                    templateImageItem = templateImageItem3;
                    hnp.b("TemplateEditPreviewCtrl", "video compose awaited error widgetId=" + templateImageItem.getWidgetId() + ": " + e);
                    zBooleanValue = false;
                    return Boxing.boxBoolean(zBooleanValue);
                }
            }
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateImageItem = (TemplateImageItem) templateEditPreviewController$renderAndAwaitVideoCompose$13.L$2;
            try {
                ResultKt.throwOnFailure(objD);
                zBooleanValue = ((Boolean) objD).booleanValue();
            } catch (Exception e5) {
                e = e5;
                hnp.b("TemplateEditPreviewCtrl", "video compose awaited error widgetId=" + templateImageItem.getWidgetId() + ": " + e);
                zBooleanValue = false;
                return Boxing.boxBoolean(zBooleanValue);
            }
            return Boxing.boxBoolean(zBooleanValue);
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    public final Object o0(TemplateImageItem templateImageItem, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, int i2, Continuation<? super Unit> continuation) {
        Bitmap timeBp;
        EditVideoMultiContext editVideoMultiContext;
        this.lastEditVideoChromeTemplate = templateImageItem;
        this.lastEditVideoChromeHostW = i;
        this.lastEditVideoChromeHostH = i2;
        J0();
        aVar.p0();
        EditVideoChrome editVideoChrome = this.editVideoChrome;
        boolean z = templateImageItem.isMulti() || editVideoChrome.getIsMultiImage() || ((editVideoMultiContext = this.editVideoMultiContext) != null && editVideoMultiContext.h());
        TemplateTimeState time = editVideoChrome.getTime();
        if (time == null || (timeBp = time.getTimeBp()) == null || timeBp.isRecycled()) {
            timeBp = null;
        }
        boolean z2 = timeBp != null;
        Bitmap border = templateImageItem.getBorder();
        Bitmap bitmap = (border == null || border.isRecycled()) ? null : border;
        PackLayerAssignment packLayerAssignmentB = myd.b(myd.a, templateImageItem, false, z, false, 8, null);
        Integer numBoxInt = Boxing.boxInt(editVideoChrome.getDeviceWidth());
        if (numBoxInt.intValue() <= 0) {
            numBoxInt = null;
        }
        int iIntValue = numBoxInt != null ? numBoxInt.intValue() : RangesKt.coerceAtLeast(i, 1);
        Integer numBoxInt2 = Boxing.boxInt(editVideoChrome.getDeviceHeight());
        if (numBoxInt2.intValue() <= 0) {
            numBoxInt2 = null;
        }
        int iIntValue2 = numBoxInt2 != null ? numBoxInt2.intValue() : RangesKt.coerceAtLeast(i2, 1);
        boolean z3 = z2;
        TemplatePreviewFrame templatePreviewFrame = new TemplatePreviewFrame("edit_video_chrome", "", iIntValue, iIntValue2, CollectionsKt.listOf(templateImageItem), z, null, 0L, time, null, null, 1728, null);
        hnp.d("TemplateEditPreviewCtrl", "editVideoChrome bind host=" + i + "x" + i2 + " screen=" + iIntValue + "x" + iIntValue2 + " scaleX=" + (i / iIntValue) + " scaleY=" + (i2 / iIntValue2) + " hasTime=" + (time != null) + " hasBorder=" + (bitmap != null));
        g gVar = new g(aVar);
        Bitmap bitmap2 = null;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a.M0(aVar, null, 1, null);
        Bitmap bitmapV1 = v1(z, editVideoChrome.getShadeBackground(), templateImageItem);
        if (bitmap != null || time != null || bitmapV1 != null) {
            TemplatePackExportOverlayBinder templatePackExportOverlayBinder = TemplatePackExportOverlayBinder.a;
            Context context = this.previewHost.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TemplatePackExportOverlayBinder.e(templatePackExportOverlayBinder, context, templatePreviewFrame, RangesKt.coerceAtLeast(i, 1), RangesKt.coerceAtLeast(i2, 1), OverlayScene.EDIT, new TemplateEditPreviewController$bindEditVideoChromeOverlays$2(templatePackExportOverlayBinder), gVar, packLayerAssignmentB, bitmap, bitmapV1, null, 1024, null);
        }
        if (z) {
            Bitmap shadeBackground = editVideoChrome.getShadeBackground();
            if (shadeBackground == null) {
                EditVideoMultiContext editVideoMultiContext2 = this.editVideoMultiContext;
                shadeBackground = editVideoMultiContext2 != null ? editVideoMultiContext2.getShadeBackground() : null;
            }
            if (shadeBackground != null && !shadeBackground.isRecycled() && shadeBackground.getWidth() > 0 && shadeBackground.getHeight() > 0) {
                bitmap2 = shadeBackground;
            }
        }
        if (bitmap2 != null) {
            ImageView imageView = new ImageView(this.previewHost.getContext());
            imageView.setImageBitmap(bitmap2);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(RangesKt.coerceAtLeast(i, 1), RangesKt.coerceAtLeast(i2, 1)));
            gVar.b(gVar.f(new dzd.CustomView(imageView, -2, 0.0f, false, false, DepthOverlayExportTrack.PREVIEW_ONLY, 12, null), RangesKt.coerceAtLeast(i, 1)));
        }
        hnp.a("TemplateEditPreviewCtrl", "editVideoChrome attach page=" + templatePreviewFrame.getPageId() + " preserveMultiSlot=true timeBpReady=" + z3);
        return Unit.INSTANCE;
    }

    public final Object o1(final com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, boolean z, Continuation<? super Boolean> continuation) {
        final int iCoerceAtLeast = RangesKt.coerceAtLeast((int) b1(), 1);
        final int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) a1(), 1);
        return TemplateSlotPreviewPipeline.a.d(aVar, this.previewHost, templateImageItem, z, S0(), new Function0() { // from class: com.oplus.aiunit.vision.zrm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplateEditPreviewController.p1(this.i, aVar, iCoerceAtLeast, iCoerceAtLeast2));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.asm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditPreviewController.q1(this.i, ((Long) obj).longValue());
            }
        }, continuation);
    }

    public final boolean p0(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, int hostW, int hostH) {
        EditVideoMultiContext editVideoMultiContext = this.editVideoMultiContext;
        if (editVideoMultiContext == null || !editVideoMultiContext.h()) {
            vgo.a.k(session);
            return true;
        }
        vgo vgoVar = vgo.a;
        Context context = this.context;
        return vgoVar.g(context, session, editVideoMultiContext, hostW, hostH, vgoVar.j(context));
    }

    public final TemplateEditPlaceholderComposer.Request q0(TemplateImageItem item, boolean slotOnly) {
        float f2;
        float f3;
        EditVideoMultiContext editVideoMultiContext;
        EditVideoMultiContext editVideoMultiContext2;
        EditVideoMultiContext editVideoMultiContext3;
        RingPreviewParams ringPreviewParams = this.ringPreviewParams;
        if (ringPreviewParams == null) {
            return null;
        }
        int width = this.previewHost.getWidth();
        int height = this.previewHost.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        EditVideoChrome editVideoChrome = this.editVideoChrome;
        boolean z = true;
        if (!editVideoChrome.getIsMultiImage() && !item.isMulti() && ((editVideoMultiContext3 = this.editVideoMultiContext) == null || !editVideoMultiContext3.h())) {
            z = false;
        }
        boolean z2 = z;
        PlayerPresentationShapeSpec playerPresentationShapeSpecInvoke = this.presentationShapeProvider.invoke();
        if (playerPresentationShapeSpecInvoke == null) {
            playerPresentationShapeSpecInvoke = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);
        }
        float f4 = z2 ? 0.0f : 0.2f;
        PlayerPresentationShapeSpec playerPresentationShapeSpec = playerPresentationShapeSpecInvoke;
        if (z2) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            f2 = 0.0f;
            f3 = 0.5f;
        }
        TemplateTimeState time = editVideoChrome.getTime();
        int deviceWidth = (!z2 || (editVideoMultiContext2 = this.editVideoMultiContext) == null) ? editVideoChrome.getDeviceWidth() : editVideoMultiContext2.getScreenWidth();
        int deviceHeight = (!z2 || (editVideoMultiContext = this.editVideoMultiContext) == null) ? editVideoChrome.getDeviceHeight() : editVideoMultiContext.getScreenHeight();
        if (z2) {
            f2 = 0.5f;
        }
        return new TemplateEditPlaceholderComposer.Request(item, width, height, ringPreviewParams, playerPresentationShapeSpec, f4, f3, time, z2, deviceWidth, deviceHeight, f2, z2 ? this.editVideoMultiContext : null, slotOnly);
    }

    public final String r0(TemplateImageItem template) {
        String sourceUri = template.getSourceUri();
        if (sourceUri == null) {
            return null;
        }
        boolean zW1 = w1(template);
        String strJ = e3n.j(template);
        boolean z = zW1 && strJ != null;
        TemplateStrokeParams strokeParams = template.getStrokeParams();
        int iIdentityHashCode = template.isMulti() ? 0 : System.identityHashCode(template.getBorder());
        return sourceUri + "|" + (z ? strJ : null) + "|dof=" + zW1 + "|stroke=" + strokeParams.getEnabled() + "|strokeStyle=" + strokeParams.getStyle() + "|strokeWidth=" + strokeParams.getStrokeWidth() + "|strokeOffset=" + strokeParams.getStrokeOffset() + "|capStyle=" + strokeParams.getCapStyle() + "|fused=" + template.getVideoFusedUri() + "|mode=" + template.getVideoFusionModeName() + "|border=" + iIdentityHashCode;
    }

    public final void r1(ImgTempEditViewModel.UIEditData state, TemplateImageItem template, String templateSaveDirPath, com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        Job job = this.imagePreviewApplyJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.imagePreviewApplyJob = null;
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, state.getStrokeParams(), null, null, null, null, null, -1, -268435457, 3, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, state.getDof(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, w1(templateImageItemCopy$default), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        String strR0 = r0(templateImageItemCopy$default2);
        if (strR0 == null) {
            return;
        }
        if (session.getSlotVideoDepthApplyInProgress()) {
            this.deferredVideoComposeWhileDepthApply = new PendingVideoComposeRequest(templateImageItemCopy$default2, session, strR0, templateSaveDirPath, this.videoFocusGen);
            hnp.a("TemplateEditPreviewCtrl", "renderVideo deferred, depth apply in progress loadKey=" + strR0);
            return;
        }
        if (Intrinsics.areEqual(strR0, this.lastLoadKey) && this.lastVideoComposeSucceeded && session.f()) {
            this.callbacks.d();
            d1(templateImageItemCopy$default2);
        } else {
            if (!Intrinsics.areEqual(strR0, this.lastLoadKey)) {
                this.windowRestoredForKey = null;
            }
            J1(templateImageItemCopy$default2);
            C1(templateImageItemCopy$default2, session, strR0, templateSaveDirPath);
        }
    }

    public final void s0() {
        Job job = this.videoComposeDebounceJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.videoComposeDebounceJob = null;
        this.pendingVideoCompose = null;
        Job job2 = this.videoComposeJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.inFlightVideoLoadKey = null;
        this.inFlightVideoGen = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, boolean z, Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$replaceLiveEditVideoSlot$1 templateEditPreviewController$replaceLiveEditVideoSlot$1;
        long j;
        TemplateImageItem templateImageItem2;
        long j2;
        boolean zBooleanValue;
        if (continuation instanceof TemplateEditPreviewController$replaceLiveEditVideoSlot$1) {
            templateEditPreviewController$replaceLiveEditVideoSlot$1 = (TemplateEditPreviewController$replaceLiveEditVideoSlot$1) continuation;
            int i = templateEditPreviewController$replaceLiveEditVideoSlot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$replaceLiveEditVideoSlot$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$replaceLiveEditVideoSlot$1 = new TemplateEditPreviewController$replaceLiveEditVideoSlot$1(this, continuation);
            }
        }
        Object objL1 = templateEditPreviewController$replaceLiveEditVideoSlot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$replaceLiveEditVideoSlot$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objL1);
            j = this.focusedVideoOverlayId;
            templateEditPreviewController$replaceLiveEditVideoSlot$1.L$0 = aVar;
            templateEditPreviewController$replaceLiveEditVideoSlot$1.L$1 = templateImageItem;
            templateEditPreviewController$replaceLiveEditVideoSlot$1.Z$0 = z;
            templateEditPreviewController$replaceLiveEditVideoSlot$1.J$0 = j;
            templateEditPreviewController$replaceLiveEditVideoSlot$1.label = 1;
            objL1 = l1(aVar, templateImageItem, templateEditPreviewController$replaceLiveEditVideoSlot$1);
            if (objL1 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = templateEditPreviewController$replaceLiveEditVideoSlot$1.J$0;
            templateImageItem2 = (TemplateImageItem) templateEditPreviewController$replaceLiveEditVideoSlot$1.L$1;
            ResultKt.throwOnFailure(objL1);
            zBooleanValue = ((Boolean) objL1).booleanValue();
            if (zBooleanValue) {
                hnp.d("TemplateEditPreviewCtrl", "replaceLiveEditVideoSlot widgetId=" + templateImageItem2.getWidgetId() + " old=" + j2 + " new=" + this.focusedVideoOverlayId + " dof=" + templateImageItem2.getDofEnabled() + " stroke=" + templateImageItem2.getStrokeParams().getEnabled());
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        long j3 = templateEditPreviewController$replaceLiveEditVideoSlot$1.J$0;
        z = templateEditPreviewController$replaceLiveEditVideoSlot$1.Z$0;
        TemplateImageItem templateImageItem3 = (TemplateImageItem) templateEditPreviewController$replaceLiveEditVideoSlot$1.L$1;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$replaceLiveEditVideoSlot$1.L$0;
        ResultKt.throwOnFailure(objL1);
        j = j3;
        templateImageItem = templateImageItem3;
        aVar = aVar2;
        if (!((Boolean) objL1).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        templateEditPreviewController$replaceLiveEditVideoSlot$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        templateEditPreviewController$replaceLiveEditVideoSlot$1.L$1 = templateImageItem;
        templateEditPreviewController$replaceLiveEditVideoSlot$1.Z$0 = z;
        templateEditPreviewController$replaceLiveEditVideoSlot$1.J$0 = j;
        templateEditPreviewController$replaceLiveEditVideoSlot$1.label = 2;
        objL1 = T0(aVar, templateImageItem, z, templateEditPreviewController$replaceLiveEditVideoSlot$1);
        if (objL1 != coroutine_suspended) {
            templateImageItem2 = templateImageItem;
            j2 = j;
            zBooleanValue = ((Boolean) objL1).booleanValue();
            if (zBooleanValue) {
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        return coroutine_suspended;
    }

    public final void t0() {
        this.lastLoadKey = null;
        this.lastMaskApplyKey = null;
        this.videoEditArtifactsDir = null;
        this.windowRestoredForKey = null;
        Job job = this.imagePreviewApplyJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.imagePreviewApplyJob = null;
        Job job2 = this.videoComposeJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.videoComposeJob = null;
        Job job3 = this.videoComposeDebounceJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.videoComposeDebounceJob = null;
        this.pendingVideoCompose = null;
        this.deferredVideoComposeWhileDepthApply = null;
        this.inFlightVideoLoadKey = null;
        this.inFlightVideoGen = -1;
        this.siblingRefreshGen = -1;
        Job job4 = this.videoDepthApplyJob;
        if (job4 != null) {
            Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.videoDepthApplyJob = null;
        this.lastVideoComposeSucceeded = false;
        this.focusedVideoOverlayId = -1L;
        this.videoSaveExportInFlight = false;
        this.lastCropHostWidth = 0;
        this.lastCropHostHeight = 0;
        Bitmap bitmap = this.lastEditDimShade;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.lastEditDimShade = null;
        Job job5 = this.placeholderAheadJob;
        if (job5 != null) {
            Job.DefaultImpls.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        this.placeholderAheadJob = null;
        this.editPlaceholderController.u();
    }

    public final boolean t1() {
        RingPreviewParams ringPreviewParams = this.ringPreviewParams;
        return ringPreviewParams != null && ringPreviewParams.j();
    }

    public final void u0() {
        this.deferredVideoComposeWhileDepthApply = null;
    }

    public final void u1() {
        t0();
        this.sessionFactory.invoke().s0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fd, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r2, r0) == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0 A[PHI: r10 r11
  0x00c0: PHI (r10v3 com.heytap.health.watchface.business.creation.category.template.preview.session.a) = 
  (r10v0 com.heytap.health.watchface.business.creation.category.template.preview.session.a)
  (r10v2 com.heytap.health.watchface.business.creation.category.template.preview.session.a)
  (r10v9 com.heytap.health.watchface.business.creation.category.template.preview.session.a)
 binds: [B:32:0x00bb, B:30:0x00b8, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r11v3 int) = (r11v0 int), (r11v2 int), (r11v9 int) binds: [B:32:0x00bb, B:30:0x00b8, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v0(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$commitCoverHoldThenUncover$1 templateEditPreviewController$commitCoverHoldThenUncover$1;
        MainCoroutineDispatcher immediate;
        TemplateEditPreviewController$commitCoverHoldThenUncover$2 templateEditPreviewController$commitCoverHoldThenUncover$2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        int i2;
        if (continuation instanceof TemplateEditPreviewController$commitCoverHoldThenUncover$1) {
            templateEditPreviewController$commitCoverHoldThenUncover$1 = (TemplateEditPreviewController$commitCoverHoldThenUncover$1) continuation;
            int i3 = templateEditPreviewController$commitCoverHoldThenUncover$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$commitCoverHoldThenUncover$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$commitCoverHoldThenUncover$1 = new TemplateEditPreviewController$commitCoverHoldThenUncover$1(this, continuation);
            }
        }
        Object obj = templateEditPreviewController$commitCoverHoldThenUncover$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateEditPreviewController$commitCoverHoldThenUncover$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Q1(i)) {
                hnp.d("TemplateEditPreviewCtrl", "video compose uncover stale gen=" + i + " current=" + this.videoFocusGen);
                return Unit.INSTANCE;
            }
            if (aVar.O()) {
                templateEditPreviewController$commitCoverHoldThenUncover$1.L$0 = aVar;
                templateEditPreviewController$commitCoverHoldThenUncover$1.I$0 = i;
                templateEditPreviewController$commitCoverHoldThenUncover$1.label = 1;
                if (aVar.G(templateEditPreviewController$commitCoverHoldThenUncover$1) != coroutine_suspended) {
                    immediate = Dispatchers.getMain().getImmediate();
                    templateEditPreviewController$commitCoverHoldThenUncover$2 = new TemplateEditPreviewController$commitCoverHoldThenUncover$2(aVar, null);
                    templateEditPreviewController$commitCoverHoldThenUncover$1.L$0 = aVar;
                    templateEditPreviewController$commitCoverHoldThenUncover$1.I$0 = i;
                    templateEditPreviewController$commitCoverHoldThenUncover$1.label = 2;
                    if (BuildersKt.withContext(immediate, templateEditPreviewController$commitCoverHoldThenUncover$2, templateEditPreviewController$commitCoverHoldThenUncover$1) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            hnp.g("TemplateEditPreviewCtrl", "edit coverHold missing; awaitPresent without commit");
            if (!Q1(i)) {
            }
        } else {
            if (i4 == 1) {
                i = templateEditPreviewController$commitCoverHoldThenUncover$1.I$0;
                aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$commitCoverHoldThenUncover$1.L$0;
                ResultKt.throwOnFailure(obj);
                immediate = Dispatchers.getMain().getImmediate();
                templateEditPreviewController$commitCoverHoldThenUncover$2 = new TemplateEditPreviewController$commitCoverHoldThenUncover$2(aVar, null);
                templateEditPreviewController$commitCoverHoldThenUncover$1.L$0 = aVar;
                templateEditPreviewController$commitCoverHoldThenUncover$1.I$0 = i;
                templateEditPreviewController$commitCoverHoldThenUncover$1.label = 2;
                if (BuildersKt.withContext(immediate, templateEditPreviewController$commitCoverHoldThenUncover$2, templateEditPreviewController$commitCoverHoldThenUncover$1) != coroutine_suspended) {
                    if (!Q1(i)) {
                    }
                }
                return coroutine_suspended;
            }
            if (i4 == 2) {
                int i5 = templateEditPreviewController$commitCoverHoldThenUncover$1.I$0;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$commitCoverHoldThenUncover$1.L$0;
                ResultKt.throwOnFailure(obj);
                i = i5;
                aVar = aVar3;
                if (!Q1(i)) {
                    return Unit.INSTANCE;
                }
                templateEditPreviewController$commitCoverHoldThenUncover$1.L$0 = aVar;
                templateEditPreviewController$commitCoverHoldThenUncover$1.I$0 = i;
                templateEditPreviewController$commitCoverHoldThenUncover$1.label = 3;
                if (aVar.H(templateEditPreviewController$commitCoverHoldThenUncover$1) != coroutine_suspended) {
                    int i6 = i;
                    aVar2 = aVar;
                    i2 = i6;
                    if (Q1(i2)) {
                    }
                }
                return coroutine_suspended;
            }
            if (i4 != 3) {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            i2 = templateEditPreviewController$commitCoverHoldThenUncover$1.I$0;
            aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$commitCoverHoldThenUncover$1.L$0;
            ResultKt.throwOnFailure(obj);
            if (Q1(i2)) {
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher immediate2 = Dispatchers.getMain().getImmediate();
            TemplateEditPreviewController$commitCoverHoldThenUncover$3 templateEditPreviewController$commitCoverHoldThenUncover$3 = new TemplateEditPreviewController$commitCoverHoldThenUncover$3(this, i2, aVar2, null);
            templateEditPreviewController$commitCoverHoldThenUncover$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
            templateEditPreviewController$commitCoverHoldThenUncover$1.I$0 = i2;
            templateEditPreviewController$commitCoverHoldThenUncover$1.label = 4;
        }
    }

    public final Bitmap v1(boolean isMulti, Bitmap shade, TemplateImageItem template) {
        EditVideoMultiContext editVideoMultiContext;
        Bitmap bitmap = null;
        if (shade == null || shade.isRecycled()) {
            shade = null;
        }
        if (!isMulti || (editVideoMultiContext = this.editVideoMultiContext) == null) {
            return shade;
        }
        TemplateImageItem templateImageItemI = editVideoMultiContext.i();
        TemplateImageItem templateImageItem = templateImageItemI == null ? template : templateImageItemI;
        vgo vgoVar = vgo.a;
        Context context = this.context;
        if (shade == null) {
            shade = editVideoMultiContext.getShadeBackground();
        }
        Bitmap bitmapC = vgoVar.c(context, shade, templateImageItem, RangesKt.coerceAtLeast(editVideoMultiContext.getScreenWidth(), 1), RangesKt.coerceAtLeast(editVideoMultiContext.getScreenHeight(), 1), 0.5f, (64 & 64) != 0 ? vgoVar.j(context) : null);
        if (bitmapC == null) {
            return null;
        }
        Bitmap bitmap2 = this.lastEditDimShade;
        if (bitmap2 != null) {
            if (bitmap2 != bitmapC && !bitmap2.isRecycled()) {
                bitmap = bitmap2;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.lastEditDimShade = bitmapC;
        return bitmapC;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w0(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, Continuation<? super Boolean> continuation) {
        TemplateEditPreviewController$commitEditVideoOverlays$1 templateEditPreviewController$commitEditVideoOverlays$1;
        TemplateImageItem templateImageItem2;
        if (continuation instanceof TemplateEditPreviewController$commitEditVideoOverlays$1) {
            templateEditPreviewController$commitEditVideoOverlays$1 = (TemplateEditPreviewController$commitEditVideoOverlays$1) continuation;
            int i = templateEditPreviewController$commitEditVideoOverlays$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$commitEditVideoOverlays$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$commitEditVideoOverlays$1 = new TemplateEditPreviewController$commitEditVideoOverlays$1(this, continuation);
            }
        }
        TemplateEditPreviewController$commitEditVideoOverlays$1 templateEditPreviewController$commitEditVideoOverlays$12 = templateEditPreviewController$commitEditVideoOverlays$1;
        Object objT0 = templateEditPreviewController$commitEditVideoOverlays$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPreviewController$commitEditVideoOverlays$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objT0);
            templateEditPreviewController$commitEditVideoOverlays$12.L$0 = aVar;
            templateEditPreviewController$commitEditVideoOverlays$12.L$1 = templateImageItem;
            templateEditPreviewController$commitEditVideoOverlays$12.label = 1;
            if (aVar.K(templateEditPreviewController$commitEditVideoOverlays$12) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateImageItem2 = (TemplateImageItem) templateEditPreviewController$commitEditVideoOverlays$12.L$1;
            ResultKt.throwOnFailure(objT0);
            if (!((Boolean) objT0).booleanValue()) {
                hnp.g("TemplateEditPreviewCtrl", "commitEditVideoOverlays timeout widgetId=" + templateImageItem2.getWidgetId());
            }
            return Boxing.boxBoolean(true);
        }
        templateImageItem = (TemplateImageItem) templateEditPreviewController$commitEditVideoOverlays$12.L$1;
        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$commitEditVideoOverlays$12.L$0;
        ResultKt.throwOnFailure(objT0);
        aVar.P();
        templateEditPreviewController$commitEditVideoOverlays$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        templateEditPreviewController$commitEditVideoOverlays$12.L$1 = templateImageItem;
        templateEditPreviewController$commitEditVideoOverlays$12.label = 2;
        objT0 = com.heytap.health.watchface.business.creation.category.template.preview.session.a.T0(aVar, 0L, templateEditPreviewController$commitEditVideoOverlays$12, 1, null);
        if (objT0 != coroutine_suspended) {
            templateImageItem2 = templateImageItem;
            if (!((Boolean) objT0).booleanValue()) {
            }
            return Boxing.boxBoolean(true);
        }
        return coroutine_suspended;
    }

    public final boolean w1(TemplateImageItem template) {
        return g3n.a.b(template);
    }

    public final float x0(float viewW, float viewH, RingPreviewParams p) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((viewW - p.getBRingMarginLeftPx()) - p.getBRingMarginRightPx(), 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast((viewH - p.getBRingMarginTopPx()) - p.getBRingMarginBottomPx(), 1.0f);
        if (p.getBRingContentWidthPx() > 0.0f && p.getBRingContentHeightPx() > 0.0f) {
            float bRingContentWidthPx = p.getBRingContentWidthPx() / p.getBRingContentHeightPx();
            if (bRingContentWidthPx > fCoerceAtLeast / fCoerceAtLeast2) {
                return fCoerceAtLeast / bRingContentWidthPx;
            }
        }
        return fCoerceAtLeast2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b1, code lost:
    
        if (r14 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f5, code lost:
    
        if (e1(r11, r13, r0) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, int i, Continuation<? super Unit> continuation) {
        TemplateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1 templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1;
        if (continuation instanceof TemplateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1) {
            templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1 = (TemplateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1) continuation;
            int i2 = templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1 = new TemplateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1(this, continuation);
            }
        }
        Object objT0 = templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objT0);
            if (!Q1(i)) {
                hnp.d("TemplateEditPreviewCtrl", "restore playback stale gen=" + i + " current=" + this.videoFocusGen + " widgetId=" + templateImageItem.getWidgetId());
                return Unit.INSTANCE;
            }
            d(aVar);
            if (!this.sessionAlive.invoke().booleanValue()) {
                this.editPlaceholderController.y();
                return Unit.INSTANCE;
            }
            if (this.focusedVideoOverlayId < 0) {
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$0 = aVar;
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$1 = templateImageItem;
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.I$0 = i;
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.label = 1;
                objT0 = T0(aVar, templateImageItem, true, templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1);
            } else {
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.I$0 = i;
                templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.label = 2;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objT0);
            return Unit.INSTANCE;
        }
        i = templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.I$0;
        templateImageItem = (TemplateImageItem) templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$1;
        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$0;
        ResultKt.throwOnFailure(objT0);
        if (!((Boolean) objT0).booleanValue()) {
            hnp.b("TemplateEditPreviewCtrl", "restoreVideoPlayback remount failed widgetId=" + templateImageItem.getWidgetId());
            return Unit.INSTANCE;
        }
        String strR0 = r0(templateImageItem);
        if (strR0 != null) {
            this.lastLoadKey = strR0;
            this.lastVideoComposeSucceeded = true;
        }
        templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.I$0 = i;
        templateEditPreviewController$restoreVideoPlaybackAfterDepthApplyFailure$1.label = 2;
    }

    public final float y0(float viewW, float viewH, RingPreviewParams p) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((viewW - p.getBRingMarginLeftPx()) - p.getBRingMarginRightPx(), 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast((viewH - p.getBRingMarginTopPx()) - p.getBRingMarginBottomPx(), 1.0f);
        if (p.getBRingContentWidthPx() > 0.0f && p.getBRingContentHeightPx() > 0.0f) {
            float bRingContentWidthPx = p.getBRingContentWidthPx() / p.getBRingContentHeightPx();
            if (bRingContentWidthPx <= fCoerceAtLeast / fCoerceAtLeast2) {
                return fCoerceAtLeast2 * bRingContentWidthPx;
            }
        }
        return fCoerceAtLeast;
    }

    public final void y1(com.heytap.health.watchface.business.creation.category.template.preview.session.a session) {
        session.c();
        session.m1().q(0L, SeekMode.PRECISE);
        session.play();
    }

    public final PreviewWindowPolicy z0(TemplateImageItem template, String editDirPath) {
        if (editDirPath != null) {
            if (StringsKt.isBlank(editDirPath)) {
                editDirPath = null;
            }
            if (editDirPath != null) {
                com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.a aVar = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.a.a;
                if (aVar.g(editDirPath) == null) {
                    hnp.b("TemplateEditPreviewCtrl", "coop window baseline skip meta missing widgetId=" + template.getWidgetId());
                    return PreviewWindowPolicy.INSTANCE.a();
                }
                float fB = aVar.b(template, this.context, editDirPath);
                hnp.d("TemplateEditPreviewCtrl", "coop window baseline widgetId=" + template.getWidgetId() + " zoom=" + fB);
                return PreviewWindowPolicy.d(PreviewWindowPolicy.INSTANCE.a(), false, false, 0.0f, 0.0f, fB, 15, null);
            }
        }
        throw new IllegalStateException("coop edit dir missing widgetId=" + template.getWidgetId());
    }

    public final void z1() {
        EditVideoMultiContext editVideoMultiContext;
        Job job;
        TemplateImageItem templateImageItemI;
        this.editVideoSiblingRefreshPosted = false;
        if (!this.videoSaveExportInFlight && (editVideoMultiContext = this.editVideoMultiContext) != null && editVideoMultiContext.h() && this.sessionAlive.invoke().booleanValue() && this.focusedVideoOverlayId >= 0 && this.previewHost.getWidth() > 0 && this.previewHost.getHeight() > 0) {
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarInvoke = this.sessionFactory.invoke();
            if (aVarInvoke.getSlotVideoDepthApplyInProgress()) {
                hnp.a("TemplateEditPreviewCtrl", "siblingRefresh skip depthApplyInProgress");
                return;
            }
            Job job2 = this.videoComposeJob;
            if ((job2 != null && job2.isActive()) || (((job = this.videoComposeDebounceJob) != null && job.isActive()) || this.pendingVideoCompose != null)) {
                int i = this.videoFocusGen;
                this.siblingRefreshGen = i;
                hnp.a("TemplateEditPreviewCtrl", "siblingRefresh wait compose gen=" + i);
                return;
            }
            if (aVarInvoke.f()) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast((int) b1(), 1);
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) a1(), 1);
                vgo vgoVar = vgo.a;
                if (vgoVar.v(editVideoMultiContext, iCoerceAtLeast, iCoerceAtLeast2) && (templateImageItemI = editVideoMultiContext.i()) != null) {
                    Context context = this.context;
                    if (!vgoVar.g(context, aVarInvoke, editVideoMultiContext, iCoerceAtLeast, iCoerceAtLeast2, vgoVar.j(context))) {
                        hnp.b("TemplateEditPreviewCtrl", "siblingRefresh bind failed widgetId=" + templateImageItemI.getWidgetId());
                        return;
                    }
                    hnp.d("TemplateEditPreviewCtrl", "siblingRefresh rebind widgetId=" + templateImageItemI.getWidgetId() + " host=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " siblings=" + (editVideoMultiContext.c().size() - 1));
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateEditPreviewController$runEditVideoSiblingRefresh$1(this, aVarInvoke, templateImageItemI, null), 3, null);
                }
            }
        }
    }
}
