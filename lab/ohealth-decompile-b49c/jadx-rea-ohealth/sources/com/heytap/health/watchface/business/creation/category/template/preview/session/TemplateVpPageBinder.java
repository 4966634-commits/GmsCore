package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.business.view.a;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplatePreviewGlGate;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder;
import com.oplus.aiunit.vision.ChromeRefreshDecision;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.j1p;
import com.oplus.aiunit.vision.jym;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.pyd;
import com.oplus.aiunit.vision.rqo;
import com.oplus.aiunit.vision.stm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010$\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u0000 \u009a\u00022\u00020\u0001:\u0004¯\u0001\u00ad\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\fJ(\u00100\u001a\u00020\u00192\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020&H\u0082@¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u00107J\u0017\u0010;\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b;\u00107J\u0017\u0010<\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b<\u00107J\u0017\u0010=\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u00107J\u0017\u0010>\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b>\u00107J\u0017\u0010?\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bA\u0010@J\u0017\u0010B\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bB\u0010@J\u001f\u0010C\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DJ'\u0010E\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bG\u0010HJ(\u0010I\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bK\u0010HJ'\u0010L\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010\u000fJ\u001f\u0010O\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u00109J)\u0010P\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bP\u0010QJ3\u0010S\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010R\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bS\u0010TJ>\u0010U\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010R\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\bU\u0010VJ!\u0010Y\u001a\u00020 2\b\u0010W\u001a\u0004\u0018\u00010\u00102\u0006\u0010X\u001a\u00020\u0010H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b[\u0010\\J/\u0010_\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\nH\u0002¢\u0006\u0004\ba\u0010\fJ\u000f\u0010b\u001a\u00020\u0019H\u0002¢\u0006\u0004\bb\u0010cJ \u0010d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\bd\u0010)J*\u0010h\u001a\u0004\u0018\u00010g2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0006\u0010f\u001a\u00020eH\u0082@¢\u0006\u0004\bh\u0010iJJ\u0010m\u001a\u00020\u00192\u0006\u0010f\u001a\u00020e2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0006\u0010j\u001a\u00020\u00192\u0006\u0010k\u001a\u00020&2\u0006\u0010l\u001a\u00020&H\u0082@¢\u0006\u0004\bm\u0010nJ'\u0010o\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bo\u0010pJ \u0010q\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\bq\u0010)J\u0018\u0010s\u001a\u00020\u00192\u0006\u0010r\u001a\u000202H\u0082@¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bu\u00107J)\u0010x\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\b\u0010w\u001a\u0004\u0018\u00010vH\u0002¢\u0006\u0004\bx\u0010yJ)\u0010{\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010z\u001a\u00020\u0019H\u0002¢\u0006\u0004\b{\u0010|J2\u0010\u007f\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0010\b\u0002\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\u00192\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J)\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0005\b\u0083\u0001\u0010pJ\u001a\u0010\u0084\u0001\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0086\u0001\u0010@J!\u0010\u0087\u0001\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0087\u0001\u00109J!\u0010\u0088\u0001\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0088\u0001\u00109J\u0019\u0010\u008a\u0001\u001a\u00020\n2\u0007\u0010\u0089\u0001\u001a\u00020]¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u008c\u0001\u0010cJ\u000f\u0010\u008d\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u008d\u0001\u0010cJ\u000f\u0010\u008e\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u008e\u0001\u0010cJ\u000f\u0010\u008f\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u008f\u0001\u0010cJ\u000f\u0010\u0090\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u0090\u0001\u0010cJ\u000f\u0010\u0091\u0001\u001a\u00020\n¢\u0006\u0005\b\u0091\u0001\u0010\fJ\u000f\u0010\u0092\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u0092\u0001\u0010cJ\u000f\u0010\u0093\u0001\u001a\u00020\u0019¢\u0006\u0005\b\u0093\u0001\u0010cJ\u000f\u0010\u0094\u0001\u001a\u00020\n¢\u0006\u0005\b\u0094\u0001\u0010\fJ\u000f\u0010\u0095\u0001\u001a\u00020\n¢\u0006\u0005\b\u0095\u0001\u0010\fJ\u000f\u0010\u0096\u0001\u001a\u00020\n¢\u0006\u0005\b\u0096\u0001\u0010\fJ,\u0010\u0099\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0007\u0010\u0097\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u0098\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J'\u0010\u009b\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0005\b\u009b\u0001\u0010\u001fJ\u0017\u0010\u009c\u0001\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0005\b\u009c\u0001\u00107J$\u0010\u009e\u0001\u001a\u00020\n2\u0007\u0010\u0097\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u009d\u0001\u001a\u00020\u0019¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u000f\u0010 \u0001\u001a\u00020\n¢\u0006\u0005\b \u0001\u0010\fJ\"\u0010¡\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\t\b\u0002\u0010\u0098\u0001\u001a\u00020\u0012¢\u0006\u0005\b¡\u0001\u0010\u0015J\u0017\u0010¢\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0005\b¢\u0001\u0010@J)\u0010£\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u0006¢\u0006\u0005\b£\u0001\u0010\u001fJ\u000f\u0010¤\u0001\u001a\u00020\u0019¢\u0006\u0005\b¤\u0001\u0010cJ\u0017\u0010¥\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0005\b¥\u0001\u0010@J\u0017\u0010¦\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0005\b¦\u0001\u0010@J\u001a\u0010§\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0017\u0010©\u0001\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0005\b©\u0001\u00107J\u0017\u0010ª\u0001\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0005\bª\u0001\u0010@J\u001a\u0010«\u0001\u001a\u00020\u00192\u0006\u0010r\u001a\u000202H\u0086@¢\u0006\u0005\b«\u0001\u0010tJ\u000f\u0010¬\u0001\u001a\u00020\n¢\u0006\u0005\b¬\u0001\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R*\u0010¾\u0001\u001a\u00020&2\u0007\u0010¹\u0001\u001a\u00020&8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R)\u0010Á\u0001\u001a\u00020\u00192\u0007\u0010¹\u0001\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¿\u0001\u0010«\u0001\u001a\u0005\bÀ\u0001\u0010cR)\u0010Ä\u0001\u001a\u00020\u00192\u0007\u0010¹\u0001\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÂ\u0001\u0010«\u0001\u001a\u0005\bÃ\u0001\u0010cR)\u0010Ç\u0001\u001a\u00020\u00192\u0007\u0010¹\u0001\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÅ\u0001\u0010«\u0001\u001a\u0005\bÆ\u0001\u0010cR.\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÈ\u0001\u0010²\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R.\u0010Ð\u0001\u001a\u0004\u0018\u00010e2\t\u0010¹\u0001\u001a\u0004\u0018\u00010e8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010²\u0001R*\u0010Ú\u0001\u001a\u00020\u00122\u0007\u0010¹\u0001\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R\u0019\u0010Ü\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010«\u0001R\u0019\u0010ß\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R)\u0010â\u0001\u001a\u00020\u00192\u0007\u0010¹\u0001\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bà\u0001\u0010«\u0001\u001a\u0005\bá\u0001\u0010cR\u0019\u0010å\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010ç\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010«\u0001R\u0019\u0010é\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010«\u0001R\u0019\u0010ë\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010«\u0001R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ò\u0001R&\u0010ñ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002020î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R&\u0010ó\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ð\u0001R&\u0010õ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ð\u0001R&\u0010÷\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010ð\u0001R\u0019\u0010ù\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010«\u0001R&\u0010û\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010ð\u0001R&\u0010ý\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ð\u0001R\u001c\u0010ÿ\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010·\u0001R\u0019\u0010\u0081\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010«\u0001R\u001b\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010Ò\u0001R\u001b\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010×\u0001R\u0019\u0010\u0087\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010²\u0001R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010Ò\u0001R\u0018\u0010\u008b\u0002\u001a\u00030\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010\u008a\u0002R\u001b\u0010\u008e\u0002\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0019\u0010\u0090\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010«\u0001R\u001c\u0010\u0092\u0002\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010·\u0001R\u0019\u0010\u0094\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010»\u0001R\u0018\u0010\u0096\u0002\u001a\u00030\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u008a\u0002R\u0019\u0010\u0098\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010«\u0001R\u0018\u0010\u0099\u0002\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010Þ\u0001¨\u0006\u009b\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "logTag", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;)V", "", "f0", "()V", "trigger", "x1", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "mode", ExifInterface.LONGITUDE_WEST, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "Landroid/view/View;", "host", "Lkotlin/Function0;", "", "isStillCurrent", "X", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "k0", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "i0", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "", "generation", "j1", "(Lcom/oplus/aiunit/vision/azm;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o0", "p0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "hostWidth", "hostHeight", "n1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "maskRev", "M0", "(Lcom/oplus/aiunit/vision/azm;J)V", "b0", "(Lcom/oplus/aiunit/vision/azm;)Z", "C1", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;)Z", "z0", "C0", "y0", "D0", "B0", "h0", "(Lcom/oplus/aiunit/vision/azm;)V", "g0", "u1", "c1", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;)V", "I0", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;I)V", "r1", "(Lcom/oplus/aiunit/vision/azm;I)V", "W0", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q0", "P0", "(Lcom/oplus/aiunit/vision/azm;ILjava/lang/String;)V", "o1", "k1", "t1", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "preserveMultiSlotOverlays", "v1", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "T0", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;IZLcom/heytap/health/watchface/business/creation/category/template/preview/session/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previous", "current", "m1", "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "c0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;", "cb", "p1", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/preview/session/i;)V", "E1", "A1", "()Z", "g1", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "scene", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$b;", "R0", "(Lcom/oplus/aiunit/vision/azm;ILcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "liveMask", "previewHostWidth", "previewHostHeight", "i1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IZIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s1", "(Lcom/oplus/aiunit/vision/azm;ILcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;)V", "h1", "timeoutMs", "Y", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L0", "Landroid/graphics/Bitmap;", "shadeOrBackplate", "S", "(Lcom/oplus/aiunit/vision/azm;ILandroid/graphics/Bitmap;)Z", "allowEmptyWhenShade", "Q", "(Lcom/oplus/aiunit/vision/azm;IZ)Z", "", "changedKeys", "H1", "(Lcom/oplus/aiunit/vision/azm;ILjava/util/Set;)Z", "E0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "m0", "j0", "(Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/azm;", "n0", "B1", "D1", "callbacks", "y1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;)V", "A0", "l1", "K0", "H0", "d0", "e0", "G0", "x0", "e1", "N0", "O0", "shouldPlay", "trackMode", "a0", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "d1", "F1", "suppressResumeCompose", "G1", "(ZZ)V", "b1", "a1", "J0", "Y0", "F0", "f1", "U", "J1", "(Lcom/oplus/aiunit/vision/azm;)Ljava/lang/String;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "q1", "Z", "z1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "b", "Lkotlinx/coroutines/CoroutineScope;", "c", "Ljava/lang/String;", "d", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;", "Lkotlinx/coroutines/Job;", "e", "Lkotlinx/coroutines/Job;", "bindJob", "value", "f", "I", "s0", "()I", "bindGeneration", "g", "r0", "active", CmcdData.STREAMING_FORMAT_HLS, "v0", "pendingRecreateAfterRecycle", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "w0", "renderCompletedForBind", "j", "getLastRenderedPageId", "()Ljava/lang/String;", "lastRenderedPageId", "k", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "u0", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "lastRenderedScene", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/azm;", "boundFrame", CmcdData.OBJECT_TYPE_MANIFEST, "pendingFirstFrameReplayPageId", "n", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "t0", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "bindMode", "o", "lastPrepareFailedDueToSurfaceDefer", TtmlNode.TAG_P, "J", "lastComposeFailureRecreateAtMs", "q", "getPendingOverlayRefresh", "pendingOverlayRefresh", "r", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "pendingOverlayRefreshPlan", CmcdData.STREAMING_FORMAT_SS, "pendingColdStartChromeSettle", "t", "coldStartChromeMountedInMutation", "u", "pendingVideoSaveSlotRebuild", "v", "pendingVideoSaveFrame", "", "w", "Ljava/util/Map;", "lastRenderedSlotEditVersions", "x", "lastRenderedSlotOverlaySignatures", "y", "lastRenderedSlotContentKeys", "z", "lastRenderedSlotFusedIdentity", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "videoSaveOverlayRebuildInFlight", "B", "lastRenderedSlotHadVideo", "C", "lastRenderedImageSlotPaths", "D", "surfaceReplayFallbackJob", ExifInterface.LONGITUDE_EAST, "relinquishedToStaticTrack", UserInfo.SEX_FEMALE, "pendingPreviewAfterBindFrame", "G", "pendingPreviewAfterBindMode", "H", "pendingPreviewAfterBindReason", "lastOverlayFrame", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "overlayReapplyMutex", "K", "Ljava/lang/Long;", "lastIncrementalLiveMaskRevision", "L", "liveMaskPresentationMutationInFlight", "M", "liveMaskMutationJob", "N", "liveMaskMutationGeneration", UserInfo.SEX_OTHER, "liveMaskMutationMutex", "P", "recreateBindingActive", "recreateRequestRevision", "R", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,3048:1\n1#2:3049\n1#2:3086\n1#2:3102\n1#2:3115\n1#2:3128\n1#2:3141\n1#2:3154\n1#2:3193\n1#2:3206\n351#3,11:3050\n1761#4,3:3061\n1761#4,3:3064\n1761#4,3:3067\n1761#4,3:3070\n1761#4,3:3073\n1617#4,9:3076\n1869#4:3085\n1870#4:3087\n1626#4:3088\n1761#4,3:3089\n1617#4,9:3092\n1869#4:3101\n1870#4:3103\n1626#4:3104\n1617#4,9:3105\n1869#4:3114\n1870#4:3116\n1626#4:3117\n1617#4,9:3118\n1869#4:3127\n1870#4:3129\n1626#4:3130\n1617#4,9:3131\n1869#4:3140\n1870#4:3142\n1626#4:3143\n1617#4,9:3144\n1869#4:3153\n1870#4:3155\n1626#4:3156\n774#4:3157\n865#4,2:3158\n1761#4,3:3166\n1761#4,3:3169\n1869#4,2:3172\n1878#4,3:3174\n1761#4,3:3177\n1761#4,3:3180\n1617#4,9:3183\n1869#4:3192\n1870#4:3194\n1626#4:3195\n1617#4,9:3196\n1869#4:3205\n1870#4:3207\n1626#4:3208\n256#5,2:3160\n256#5,2:3162\n256#5,2:3164\n*S KotlinDebug\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder\n*L\n1431#1:3086\n1442#1:3102\n1448#1:3115\n1454#1:3128\n1463#1:3141\n1467#1:3154\n2802#1:3193\n2806#1:3206\n490#1:3050,11\n1379#1:3061,3\n1391#1:3064,3\n1400#1:3067,3\n1412#1:3070,3\n1414#1:3073,3\n1431#1:3076,9\n1431#1:3085\n1431#1:3087\n1431#1:3088\n1436#1:3089,3\n1442#1:3092,9\n1442#1:3101\n1442#1:3103\n1442#1:3104\n1448#1:3105,9\n1448#1:3114\n1448#1:3116\n1448#1:3117\n1454#1:3118,9\n1454#1:3127\n1454#1:3129\n1454#1:3130\n1463#1:3131,9\n1463#1:3140\n1463#1:3142\n1463#1:3143\n1467#1:3144,9\n1467#1:3153\n1467#1:3155\n1467#1:3156\n1487#1:3157\n1487#1:3158,2\n2461#1:3166,3\n2594#1:3169,3\n2639#1:3172,2\n2685#1:3174,3\n2741#1:3177,3\n2742#1:3180,3\n2802#1:3183,9\n2802#1:3192\n2802#1:3194\n2802#1:3195\n2806#1:3196,9\n2806#1:3205\n2806#1:3207\n2806#1:3208\n1783#1:3160,2\n2308#1:3162,2\n2323#1:3164,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder {

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int S = 8;

    @NotNull
    public static final Set<String> T = SetsKt.setOf((Object[]) new String[]{"finishRenderPass", "updateActive", "trackRefresh", "resumeSelectedPage", "surfaceReady", "refreshOverlayLayers", "coldStartPresentedSettle"});

    @NotNull
    public static final Set<String> U = SetsKt.setOf((Object[]) new String[]{"finishRenderPass", "updateActive", "trackRefresh", "resumeSelectedPage", "surfaceReady", "refreshOverlayLayers", "flushPendingOverlayRefresh"});

    @NotNull
    public static final Set<String> V = SetsKt.setOf((Object[]) new String[]{"finishRenderPass", "flushPendingOverlayRefresh", "coldStartPresentedSettle"});

    @NotNull
    public static final Set<String> W = SetsKt.setOf((Object[]) new String[]{"finishRenderPass", "updateActive", "resumeSelectedPage", "flushPendingOverlayRefresh", "coldStartPresentedSettle"});

    /* renamed from: A, reason: from kotlin metadata */
    public boolean videoSaveOverlayRebuildInFlight;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public Map<String, Boolean> lastRenderedSlotHadVideo;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public Map<String, String> lastRenderedImageSlotPaths;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Job surfaceReplayFallbackJob;

    /* renamed from: E, reason: from kotlin metadata */
    public volatile boolean relinquishedToStaticTrack;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TemplatePreviewFrame pendingPreviewAfterBindFrame;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public VpBindMode pendingPreviewAfterBindMode;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public String pendingPreviewAfterBindReason;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public TemplatePreviewFrame lastOverlayFrame;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Mutex overlayReapplyMutex;

    /* renamed from: K, reason: from kotlin metadata */
    @Nullable
    public Long lastIncrementalLiveMaskRevision;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean liveMaskPresentationMutationInFlight;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public Job liveMaskMutationJob;

    /* renamed from: N, reason: from kotlin metadata */
    public int liveMaskMutationGeneration;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final Mutex liveMaskMutationMutex;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean recreateBindingActive;

    /* renamed from: Q, reason: from kotlin metadata */
    public long recreateRequestRevision;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final a session;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String logTag;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public i callbacks;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Job bindJob;

    /* renamed from: f, reason: from kotlin metadata */
    public int bindGeneration;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean active;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean pendingRecreateAfterRecycle;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean renderCompletedForBind;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String lastRenderedPageId;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TemplateVpPreviewScene lastRenderedScene;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public TemplatePreviewFrame boundFrame;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String pendingFirstFrameReplayPageId;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public VpBindMode bindMode;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean lastPrepareFailedDueToSurfaceDefer;

    /* renamed from: p, reason: from kotlin metadata */
    public long lastComposeFailureRecreateAtMs;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean pendingOverlayRefresh;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public VpOverlayRefreshPlan pendingOverlayRefreshPlan;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean pendingColdStartChromeSettle;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean coldStartChromeMountedInMutation;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean pendingVideoSaveSlotRebuild;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TemplatePreviewFrame pendingVideoSaveFrame;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public Map<String, Long> lastRenderedSlotEditVersions;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public Map<String, String> lastRenderedSlotOverlaySignatures;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public Map<String, String> lastRenderedSlotContentKeys;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public Map<String, String> lastRenderedSlotFusedIdentity;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "scene", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "logTag", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "", "COMPOSE_FAILURE_RECREATE_DEBOUNCE_MS", "J", "SURFACE_REPLAY_FALLBACK_TIMEOUT_MS", "", "CHROME_ONLY_OVERLAY_REASONS", "Ljava/util/Set;", "FRAME_SELECTION_SKIP_CHROME_REASONS", "BIND_COMPLETION_OVERLAY_REASONS", "MAIN_TRACK_RESUME_AFTER_OVERLAY_REASONS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0454a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TemplateVpPreviewScene.values().length];
                try {
                    iArr[TemplateVpPreviewScene.EMPTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TemplateVpPreviewScene.IMAGE_STATIC.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TemplateVpPreviewScene.VIDEO.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TemplatePreviewScene a(@NotNull TemplateVpPreviewScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            int i = C0454a.$EnumSwitchMapping$0[scene.ordinal()];
            if (i == 1) {
                return TemplatePreviewScene.EMPTY;
            }
            if (i == 2) {
                return TemplatePreviewScene.IMAGE_STATIC;
            }
            if (i == 3) {
                return TemplatePreviewScene.VIDEO;
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final TemplateVpPreviewScene b(@Nullable TemplateImageItem item, @NotNull String logTag) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            if (item == null) {
                return TemplateVpPreviewScene.EMPTY;
            }
            if (!item.isVideoSlot()) {
                return TemplateVpPreviewScene.IMAGE_STATIC;
            }
            String sourceUri = item.getSourceUri();
            if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
                return TemplateVpPreviewScene.VIDEO;
            }
            hnp.g(logTag, "vp_preview video slot missing sourceUri widgetId=" + item.getWidgetId() + ", fallback IMAGE_STATIC");
            return TemplateVpPreviewScene.IMAGE_STATIC;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$b;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$b, reason: from toString */
    public static final /* data */ class PreparedPreviewHost {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int height;

        public PreparedPreviewHost(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: b, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreparedPreviewHost)) {
                return false;
            }
            PreparedPreviewHost preparedPreviewHost = (PreparedPreviewHost) other;
            return this.width == preparedPreviewHost.width && this.height == preparedPreviewHost.height;
        }

        public int hashCode() {
            return (Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height);
        }

        @NotNull
        public String toString() {
            return "PreparedPreviewHost(width=" + this.width + ", height=" + this.height + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateVpPreviewScene.values().length];
            try {
                iArr[TemplateVpPreviewScene.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateVpPreviewScene.IMAGE_STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateVpPreviewScene.EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function1<Throwable, Unit> {
        public final /* synthetic */ View i;
        public final /* synthetic */ e j;

        public d(View view, e eVar) {
            this.i = view;
            this.j = eVar;
        }

        public final void a(Throwable th) {
            this.i.removeOnLayoutChangeListener(this.j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$e", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements View.OnLayoutChangeListener {
        public final /* synthetic */ CancellableContinuation<Boolean> i;
        public final /* synthetic */ Function0<Boolean> j;
        public final /* synthetic */ View k;
        public final /* synthetic */ View l;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CancellableContinuation<? super Boolean> cancellableContinuation, Function0<Boolean> function0, View view, View view2) {
            this.i = cancellableContinuation;
            this.j = function0;
            this.k = view;
            this.l = view2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (this.i.isActive()) {
                if (!this.j.invoke().booleanValue()) {
                    this.k.removeOnLayoutChangeListener(this);
                    CancellableContinuation<Boolean> cancellableContinuation = this.i;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
                    return;
                }
                if (this.l.getWidth() <= 0 || this.l.getHeight() <= 0) {
                    return;
                }
                this.k.removeOnLayoutChangeListener(this);
                CancellableContinuation<Boolean> cancellableContinuation2 = this.i;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }
    }

    public TemplateVpPageBinder(@NotNull a session, @NotNull CoroutineScope scope, @NotNull String logTag) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.session = session;
        this.scope = scope;
        this.logTag = logTag;
        this.bindMode = VpBindMode.BAKED_PATH;
        this.pendingOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        this.lastRenderedSlotEditVersions = MapsKt.emptyMap();
        this.lastRenderedSlotOverlaySignatures = MapsKt.emptyMap();
        this.lastRenderedSlotContentKeys = MapsKt.emptyMap();
        this.lastRenderedSlotFusedIdentity = MapsKt.emptyMap();
        this.lastRenderedSlotHadVideo = MapsKt.emptyMap();
        this.lastRenderedImageSlotPaths = MapsKt.emptyMap();
        this.pendingPreviewAfterBindReason = "";
        this.overlayReapplyMutex = MutexKt.Mutex$default(false, 1, null);
        this.liveMaskMutationMutex = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean I1(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, int i, Set set, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            set = null;
        }
        return templateVpPageBinder.H1(templatePreviewFrame, i, set);
    }

    public static final void Q0(int i, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, String str, i iVar) {
        if (i != templateVpPageBinder.bindGeneration) {
            return;
        }
        if (!templateVpPageBinder.session.f() || templateVpPageBinder.pendingRecreateAfterRecycle) {
            hnp.a(templateVpPageBinder.logTag, "vp_preview overlaySync deferred surfaceLost page=" + templatePreviewFrame.getPageId() + " ready=" + templateVpPageBinder.session.f() + " pendingRecycle=" + templateVpPageBinder.pendingRecreateAfterRecycle);
            templateVpPageBinder.pendingFirstFrameReplayPageId = templatePreviewFrame.getPageId();
            templateVpPageBinder.x1("overlaySync");
            return;
        }
        if (templateVpPageBinder.session.O()) {
            hnp.a(templateVpPageBinder.logTag, "vp_preview overlaySync skipped coldStartHold page=" + templatePreviewFrame.getPageId() + " reason=" + str);
            return;
        }
        templateVpPageBinder.session.a();
        if (templateVpPageBinder.active) {
            hnp.a(templateVpPageBinder.logTag, "vp_preview overlayExoStart page=" + templatePreviewFrame.getPageId() + " reason=" + str);
            TemplateVpPreviewScene templateVpPreviewScene = templateVpPageBinder.lastRenderedScene;
            if (templateVpPreviewScene == null) {
                templateVpPreviewScene = TemplateVpPreviewScene.IMAGE_STATIC;
            }
            iVar.l(templateVpPreviewScene, true, templatePreviewFrame);
        }
        templateVpPageBinder.r1(templatePreviewFrame, i);
    }

    public static /* synthetic */ boolean R(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return templateVpPageBinder.Q(templatePreviewFrame, i, z);
    }

    public static final boolean S0(int i, TemplateVpPageBinder templateVpPageBinder) {
        return i == templateVpPageBinder.bindGeneration;
    }

    public static /* synthetic */ Object U0(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, String str, int i, boolean z, VpOverlayRefreshPlan vpOverlayRefreshPlan, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = templateVpPageBinder.bindGeneration;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            vpOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        }
        return templateVpPageBinder.T0(templatePreviewFrame, str, i3, z2, vpOverlayRefreshPlan, continuation);
    }

    public static final Unit V0(boolean z, VpOverlayRefreshPlan vpOverlayRefreshPlan, TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, int i, i iVar) {
        TemplatePreviewFrame templatePreviewFrame2;
        if (!z && vpOverlayRefreshPlan.n() && templateVpPageBinder.L0(templatePreviewFrame)) {
            templatePreviewFrame2 = templatePreviewFrame;
            R(templateVpPageBinder, templatePreviewFrame2, i, false, 4, null);
        } else {
            templatePreviewFrame2 = templatePreviewFrame;
            if (vpOverlayRefreshPlan.getSlotMedia() && !templateVpPageBinder.H1(templatePreviewFrame2, i, vpOverlayRefreshPlan.f())) {
                hnp.b(templateVpPageBinder.logTag, "vp_preview slotOverlay incremental failed page=" + templatePreviewFrame2.getPageId() + " (no stage rebuild)");
            }
        }
        iVar.f(templatePreviewFrame2, vpOverlayRefreshPlan);
        return Unit.INSTANCE;
    }

    public static final Unit X0(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, int i, i iVar) {
        R(templateVpPageBinder, templatePreviewFrame, i, false, 4, null);
        i.i(iVar, templatePreviewFrame, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Z0(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, VpBindMode vpBindMode, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "recompose";
        }
        templateVpPageBinder.Y0(templatePreviewFrame, vpBindMode, str);
    }

    public static /* synthetic */ void l0(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, VpBindMode vpBindMode, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        templateVpPageBinder.k0(templatePreviewFrame, vpBindMode, str);
    }

    public static /* synthetic */ void w1(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, String str, boolean z, VpOverlayRefreshPlan vpOverlayRefreshPlan, int i, Object obj) {
        if ((i & 4) != 0) {
            z = templateVpPageBinder.B1(templatePreviewFrame, str);
        }
        if ((i & 8) != 0) {
            vpOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        }
        templateVpPageBinder.v1(templatePreviewFrame, str, z, vpOverlayRefreshPlan);
    }

    /* renamed from: A0, reason: from getter */
    public final boolean getPendingRecreateAfterRecycle() {
        return this.pendingRecreateAfterRecycle;
    }

    public final boolean A1() {
        return this.pendingFirstFrameReplayPageId != null || this.pendingRecreateAfterRecycle;
    }

    public final boolean B0(TemplatePreviewFrame frame) {
        String sourceUri;
        if (this.lastRenderedSlotHadVideo.isEmpty()) {
            return false;
        }
        List<TemplateImageItem> listE = frame.e();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) it.next();
            String widgetId = templateImageItem.getWidgetId();
            Pair pair = widgetId == null ? null : TuplesKt.to(widgetId, Boolean.valueOf((!templateImageItem.isVideoSlot() || (sourceUri = templateImageItem.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) ? false : true));
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        Set<String> setPlus = SetsKt.plus((Set) this.lastRenderedSlotHadVideo.keySet(), (Iterable) map.keySet());
        if ((setPlus instanceof Collection) && setPlus.isEmpty()) {
            return false;
        }
        for (String str : setPlus) {
            if (!Intrinsics.areEqual(this.lastRenderedSlotHadVideo.get(str), map.get(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r5.equals("surfaceReady") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r5.equals("refreshOverlayLayers") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        if (r5.equals("trackRefresh") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        if (r5.equals("resumeSelectedPage") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
    
        if (com.oplus.aiunit.vision.dzm.a(r4) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a1, code lost:
    
        if (r3.renderCompletedForBind == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
    
        if (d0() == false) goto L53;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B1(TemplatePreviewFrame frame, String reason) {
        if (B0(frame)) {
            hnp.a(this.logTag, "vp_preview multiSlotOverlay topologyChanged page=" + frame.getPageId() + " reason=" + reason);
            return false;
        }
        if (D0(frame) || this.pendingRecreateAfterRecycle || this.pendingFirstFrameReplayPageId != null) {
            return false;
        }
        if ((VpLiveRecomposeTracker.a.d() && dzm.a(frame)) || !T.contains(reason) || !L0(frame)) {
            return false;
        }
        switch (reason.hashCode()) {
            case -1983622969:
                if (!reason.equals("coldStartPresentedSettle")) {
                }
                break;
            case -1474280297:
                break;
            case -1471207121:
                if (!reason.equals("updateActive")) {
                }
                break;
            case -1079361776:
                break;
            case -993467753:
                break;
            case -541925130:
                break;
            case 1272540090:
                if (!reason.equals("finishRenderPass")) {
                }
                break;
        }
        return false;
    }

    public final boolean C0(TemplatePreviewFrame frame) {
        if (this.lastRenderedSlotEditVersions.isEmpty()) {
            return false;
        }
        List<TemplateImageItem> listE = frame.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        for (TemplateImageItem templateImageItem : listE) {
            String widgetId = templateImageItem.getWidgetId();
            if (widgetId != null && templateImageItem.isVideoSlot()) {
                Long l = this.lastRenderedSlotEditVersions.get(widgetId);
                long editVersion = templateImageItem.getEditVersion();
                if (l == null || l.longValue() != editVersion) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean C1(TemplatePreviewFrame frame, String reason) {
        if (!Intrinsics.areEqual(reason, "videoSave") || !frame.getIsMultiImage() || !dzm.a(frame) || l1() || !this.session.i() || !this.session.f() || !this.renderCompletedForBind || !Intrinsics.areEqual(this.lastRenderedPageId, frame.getPageId())) {
            return false;
        }
        if ((!C0(frame) && !D0(frame)) || z0(frame)) {
            return false;
        }
        if (this.lastRenderedScene == TemplateVpPreviewScene.IMAGE_STATIC) {
            return true;
        }
        return this.renderCompletedForBind;
    }

    public final boolean D0(TemplatePreviewFrame frame) {
        String sourceUri;
        String strC;
        String sourceUri2;
        if (this.lastRenderedSlotOverlaySignatures.isEmpty()) {
            List<TemplateImageItem> listE = frame.e();
            if ((listE instanceof Collection) && listE.isEmpty()) {
                return false;
            }
            for (TemplateImageItem templateImageItem : listE) {
                if (templateImageItem.isVideoSlot() && (sourceUri2 = templateImageItem.getSourceUri()) != null && !StringsKt.isBlank(sourceUri2)) {
                    return true;
                }
            }
            return false;
        }
        List<TemplateImageItem> listE2 = frame.e();
        if ((listE2 instanceof Collection) && listE2.isEmpty()) {
            return false;
        }
        for (TemplateImageItem templateImageItem2 : listE2) {
            String widgetId = templateImageItem2.getWidgetId();
            if (widgetId != null && templateImageItem2.isVideoSlot() && (sourceUri = templateImageItem2.getSourceUri()) != null && !StringsKt.isBlank(sourceUri) && (strC = d4n.a.C(templateImageItem2)) != null && !Intrinsics.areEqual(this.lastRenderedSlotOverlaySignatures.get(widgetId), strC)) {
                return true;
            }
        }
        return false;
    }

    public final boolean D1(TemplatePreviewFrame frame, String reason) {
        if (B1(frame, reason)) {
            return true;
        }
        return !frame.getIsMultiImage() && dzm.a(frame) && T.contains(reason) && this.renderCompletedForBind && d0();
    }

    public final boolean E0(TemplateImageItem item) {
        if (item.isVideoSlot()) {
            return false;
        }
        String widgetId = item.getWidgetId();
        if (widgetId == null) {
            return true;
        }
        Long l = this.lastRenderedSlotEditVersions.get(widgetId);
        long editVersion = item.getEditVersion();
        if (l == null || l.longValue() != editVersion) {
            return true;
        }
        String strL = stm.a.l(item);
        if (strL == null) {
            strL = "";
        }
        return !Intrinsics.areEqual(this.lastRenderedImageSlotPaths.get(widgetId), strL);
    }

    public final void E1() {
        i iVar = this.callbacks;
        if (iVar == null || iVar.y() == -1 || iVar.y() != iVar.t() || this.active) {
            return;
        }
        this.active = true;
        String str = this.logTag;
        TemplatePreviewFrame templatePreviewFrame = this.boundFrame;
        String pageId = templatePreviewFrame != null ? templatePreviewFrame.getPageId() : null;
        hnp.a(str, "vp_preview promoteActive page=" + pageId + " pos=" + iVar.y());
    }

    public final boolean F0() {
        return this.bindMode == VpBindMode.LIVE_MASK;
    }

    public final boolean F1(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        ChromeRefreshDecision chromeRefreshDecisionN = pyd.a.n(this.lastOverlayFrame, frame);
        if (!this.session.u() || chromeRefreshDecisionN.getStageRebuild()) {
            return false;
        }
        T(frame, chromeRefreshDecisionN.getPlan());
        return true;
    }

    public final boolean G0() {
        Job job = this.bindJob;
        return job != null && job.isActive();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(boolean shouldPlay, boolean suppressResumeCompose) {
        TemplateVpPageBinder templateVpPageBinder;
        Job job;
        this.active = shouldPlay;
        if (!shouldPlay || suppressResumeCompose || this.pendingVideoSaveSlotRebuild || this.videoSaveOverlayRebuildInFlight) {
            templateVpPageBinder = this;
        } else {
            TemplatePreviewFrame templatePreviewFrame = this.boundFrame;
            if (templatePreviewFrame != null && k1(templatePreviewFrame, "updateActive")) {
                i iVar = this.callbacks;
                if (iVar != null) {
                    TemplateVpPreviewScene templateVpPreviewScene = this.lastRenderedScene;
                    if (templateVpPreviewScene == null) {
                        templateVpPreviewScene = TemplateVpPreviewScene.IMAGE_STATIC;
                    }
                    iVar.l(templateVpPreviewScene, shouldPlay, templatePreviewFrame);
                    return;
                }
                return;
            }
            o1("updateActive");
            TemplatePreviewFrame templatePreviewFrame2 = this.boundFrame;
            if (templatePreviewFrame2 != null && d0() && ((job = this.bindJob) == null || !job.isActive())) {
                templateVpPageBinder = this;
                w1(templateVpPageBinder, templatePreviewFrame2, "updateActive", false, this.pendingOverlayRefresh ? this.pendingOverlayRefreshPlan : m1(this.lastOverlayFrame, templatePreviewFrame2), 4, null);
            }
        }
        i iVar2 = templateVpPageBinder.callbacks;
        if (iVar2 != null) {
            TemplateVpPreviewScene templateVpPreviewScene2 = templateVpPageBinder.lastRenderedScene;
            if (templateVpPreviewScene2 == null) {
                templateVpPreviewScene2 = TemplateVpPreviewScene.IMAGE_STATIC;
            }
            iVar2.l(templateVpPreviewScene2, shouldPlay, templateVpPageBinder.boundFrame);
        }
    }

    public final boolean H0() {
        return this.session.G0() && !this.pendingRecreateAfterRecycle && this.renderCompletedForBind && this.session.f();
    }

    public final boolean H1(TemplatePreviewFrame frame, int generation, Set<String> changedKeys) {
        i iVar;
        String sourceUri;
        boolean z;
        String sourceUri2;
        if (generation != this.bindGeneration || (iVar = this.callbacks) == null) {
            return false;
        }
        List<Long> listU0 = this.session.u0();
        if (listU0.isEmpty()) {
            return false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iVar.getPreviewHost().getWidth(), 1);
        List listE = k1n.e(k1n.a, frame, iCoerceAtLeast, RangesKt.coerceAtLeast(iVar.getPreviewHost().getHeight(), 1), iVar.getPreviewHost().getContext(), false, null, false, 112, null);
        if (listE.size() != listU0.size()) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        for (Object obj : listE) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            TemplateImageItem templateImageItem = (TemplateImageItem) pair.component1();
            dzd dzdVar = (dzd) pair.component2();
            if (changedKeys == null || CollectionsKt.contains(changedKeys, templateImageItem.getWidgetId())) {
                if (dzdVar instanceof dzd.MaskedSlotVideo) {
                    if (!this.session.x0(listU0.get(i).longValue(), (dzd.MaskedSlotVideo) dzdVar)) {
                        hnp.b(this.logTag, "vp_preview slotOverlayInPlace failed widgetId=" + templateImageItem.getWidgetId() + " id=" + listU0.get(i));
                        return false;
                    }
                    i2++;
                    hnp.a(this.logTag, "vp_preview slotOverlayInPlace widgetId=" + templateImageItem.getWidgetId() + " id=" + listU0.get(i) + " page=" + frame.getPageId());
                } else {
                    if (!(dzdVar instanceof dzd.Image)) {
                        hnp.b(this.logTag, "vp_preview slotOverlayInPlace unsupported spec widgetId=" + templateImageItem.getWidgetId() + " spec=" + dzdVar.getClass().getSimpleName());
                        return false;
                    }
                    if (changedKeys == null && !E0(templateImageItem)) {
                        hnp.a(this.logTag, "vp_preview slotOverlayInPlace skip image widgetId=" + templateImageItem.getWidgetId());
                    } else {
                        if (!this.session.r0(i, (dzd.Image) dzdVar, iCoerceAtLeast)) {
                            hnp.b(this.logTag, "vp_preview slotOverlayInPlace image replace failed widgetId=" + templateImageItem.getWidgetId() + " index=" + i);
                            return false;
                        }
                        hnp.a(this.logTag, "vp_preview slotOverlayInPlace image replaced widgetId=" + templateImageItem.getWidgetId() + " index=" + i + " page=" + frame.getPageId());
                    }
                }
            }
            i = i3;
        }
        if (changedKeys == null) {
            List<TemplateImageItem> listE2 = frame.e();
            if (!(listE2 instanceof Collection) || !listE2.isEmpty()) {
                for (TemplateImageItem templateImageItem2 : listE2) {
                    if (templateImageItem2.isVideoSlot() && (sourceUri2 = templateImageItem2.getSourceUri()) != null && !StringsKt.isBlank(sourceUri2)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        } else {
            List<TemplateImageItem> listE3 = frame.e();
            if (!(listE3 instanceof Collection) || !listE3.isEmpty()) {
                for (TemplateImageItem templateImageItem3 : listE3) {
                    if (CollectionsKt.contains(changedKeys, templateImageItem3.getWidgetId()) && templateImageItem3.isVideoSlot() && (sourceUri = templateImageItem3.getSourceUri()) != null && !StringsKt.isBlank(sourceUri)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        if (i2 != 0 || !z) {
            return true;
        }
        hnp.b(this.logTag, "vp_preview slotOverlayInPlace no MaskedSlot page=" + frame.getPageId());
        return false;
    }

    public final void I0(TemplatePreviewFrame frame, String reason, int generation) {
        hnp.a(this.logTag, "vp_preview videoSave slotOverlayOnly page=" + frame.getPageId() + " reason=" + reason + " gen=" + generation);
        this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1(this, frame, reason, generation, null), 3, null);
    }

    public final void J0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.boundFrame = frame;
        e0();
        this.pendingRecreateAfterRecycle = true;
        this.renderCompletedForBind = false;
        hnp.a(this.logTag, "vp_preview markPendingPreviewRefresh page=" + frame.getPageId());
    }

    @Nullable
    public final String J1(@NotNull TemplatePreviewFrame frame) {
        String widgetId;
        String strB;
        String sourceUri;
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (!this.session.G0()) {
            return "sessionDetached";
        }
        if (this.pendingRecreateAfterRecycle || !this.renderCompletedForBind) {
            return "sessionCold";
        }
        if (!this.session.f()) {
            return "surfaceNotReady";
        }
        if (this.session.O()) {
            return "coldStartHold";
        }
        if (!Intrinsics.areEqual(this.lastRenderedPageId, frame.getPageId())) {
            return "pageMismatch";
        }
        if (this.lastRenderedSlotOverlaySignatures.isEmpty()) {
            return "noPriorSignature";
        }
        if (this.lastRenderedSlotContentKeys.isEmpty()) {
            return "noPriorContentKey";
        }
        if (this.lastRenderedSlotFusedIdentity.isEmpty()) {
            return "noPriorFusedIdentity";
        }
        if (B0(frame)) {
            return "topologyChanged";
        }
        List<TemplateImageItem> listE = frame.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (templateImageItem.isVideoSlot() && (sourceUri = templateImageItem.getSourceUri()) != null && !StringsKt.isBlank(sourceUri)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return "noVideoSlot";
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                return null;
            }
            TemplateImageItem templateImageItem2 = (TemplateImageItem) it.next();
            widgetId = templateImageItem2.getWidgetId();
            if (widgetId == null) {
                return "missingWidgetId";
            }
            d4n d4nVar = d4n.a;
            String strC = d4nVar.C(templateImageItem2);
            if (strC == null) {
                return "missingSignature";
            }
            String videoContentKey = templateImageItem2.getVideoContentKey();
            if (videoContentKey == null) {
                return "contentKeyMissing";
            }
            String str = StringsKt.isBlank(videoContentKey) ? null : videoContentKey;
            if (str == null) {
                return "contentKeyMissing";
            }
            strB = d4nVar.B(templateImageItem2);
            if (strB == null) {
                return "fusedIdentityMissing";
            }
            if (!Intrinsics.areEqual(this.lastRenderedSlotOverlaySignatures.get(widgetId), strC)) {
                return "signatureChanged";
            }
            if (!Intrinsics.areEqual(this.lastRenderedSlotContentKeys.get(widgetId), str)) {
                return "contentKeyChanged";
            }
        } while (Intrinsics.areEqual(this.lastRenderedSlotFusedIdentity.get(widgetId), strB));
        return "fusedIdentityChanged";
    }

    public final boolean K0() {
        return (!l1() && this.renderCompletedForBind && this.session.f()) ? false : true;
    }

    public final boolean L0(TemplatePreviewFrame frame) {
        String sourceUri;
        if (frame.getIsMultiImage()) {
            return true;
        }
        List<TemplateImageItem> listE = frame.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        for (TemplateImageItem templateImageItem : listE) {
            if (templateImageItem.isVideoSlot() && (sourceUri = templateImageItem.getSourceUri()) != null && !StringsKt.isBlank(sourceUri)) {
                return true;
            }
        }
        return false;
    }

    public final void M0(TemplatePreviewFrame frame, long maskRev) {
        VpLiveRecomposeTracker vpLiveRecomposeTracker = VpLiveRecomposeTracker.a;
        if (vpLiveRecomposeTracker.d()) {
            vpLiveRecomposeTracker.e(vpLiveRecomposeTracker.i(frame.getPageId()));
            vpLiveRecomposeTracker.f(vpLiveRecomposeTracker.i(frame.getPageId()), true, Long.valueOf(maskRev));
        }
    }

    public final void N0() {
        String pageId;
        if (this.relinquishedToStaticTrack || this.session.l1()) {
            return;
        }
        TemplatePreviewFrame templatePreviewFrame = this.boundFrame;
        this.pendingRecreateAfterRecycle = true;
        this.renderCompletedForBind = false;
        if (templatePreviewFrame != null && (pageId = templatePreviewFrame.getPageId()) != null) {
            this.pendingFirstFrameReplayPageId = pageId;
        }
        Job job = this.bindJob;
        if (job != null && job.isActive()) {
            hnp.a(this.logTag, "vp_preview surface destroyed cancel inFlight page=" + (templatePreviewFrame != null ? templatePreviewFrame.getPageId() : null));
        }
        e0();
        hnp.a(this.logTag, "vp_preview surface destroyed defer page=" + (templatePreviewFrame != null ? templatePreviewFrame.getPageId() : null));
        x1("surfaceDestroyed");
    }

    public final void O0() {
        TemplatePreviewFrame templatePreviewFrame;
        if (this.relinquishedToStaticTrack || (templatePreviewFrame = this.boundFrame) == null) {
            return;
        }
        E1();
        if (!this.active) {
            hnp.a(this.logTag, "vp_preview surface ready ignored inactive page=" + templatePreviewFrame.getPageId());
            return;
        }
        Job job = this.bindJob;
        if (job != null && job.isActive()) {
            if (!A1()) {
                hnp.a(this.logTag, "vp_preview surface ready ignored renderInFlight page=" + templatePreviewFrame.getPageId());
                return;
            }
            hnp.a(this.logTag, "vp_preview surface ready cancel stale inFlight page=" + templatePreviewFrame.getPageId());
            Job job2 = this.bindJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.bindJob = null;
        }
        if (k1(templatePreviewFrame, "surfaceReady")) {
            return;
        }
        if (!this.pendingRecreateAfterRecycle && this.renderCompletedForBind) {
            hnp.a(this.logTag, "vp_preview surface ready reapplyOverlays page=" + templatePreviewFrame.getPageId());
            w1(this, templatePreviewFrame, "surfaceReady", false, null, 12, null);
            return;
        }
        hnp.a(this.logTag, "vp_preview surface ready resumeCompose page=" + templatePreviewFrame.getPageId() + " pendingRecycle=" + this.pendingRecreateAfterRecycle + " renderDone=" + this.renderCompletedForBind);
        o1("surfaceReady");
    }

    public final void P0(final TemplatePreviewFrame frame, final int generation, final String reason) {
        final i iVar = this.callbacks;
        if (iVar == null) {
            return;
        }
        iVar.getPreviewHost().post(new Runnable() { // from class: com.oplus.aiunit.vision.i4n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateVpPageBinder.Q0(generation, this, frame, reason, iVar);
            }
        });
    }

    public final boolean Q(TemplatePreviewFrame frame, int generation, boolean allowEmptyWhenShade) {
        i iVar;
        if (generation != this.bindGeneration || (iVar = this.callbacks) == null) {
            return false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iVar.getPreviewHost().getWidth(), 1);
        List<Pair> listE = k1n.e(k1n.a, frame, iCoerceAtLeast, RangesKt.coerceAtLeast(iVar.getPreviewHost().getHeight(), 1), iVar.getPreviewHost().getContext(), false, null, false, 112, null);
        if (listE.isEmpty() && frame.d().isEmpty() && frame.e().isEmpty()) {
            return true;
        }
        if (listE.isEmpty()) {
            return allowEmptyWhenShade || !frame.d().isEmpty() || frame.e().isEmpty();
        }
        int i = 0;
        for (Pair pair : listE) {
            TemplateImageItem templateImageItem = (TemplateImageItem) pair.component1();
            long jC1 = this.session.c1((dzd) pair.component2(), iCoerceAtLeast);
            this.session.i0(jC1);
            if (jC1 >= 0) {
                i++;
                hnp.a(this.logTag, "vp_preview slotOverlay widgetId=" + templateImageItem.getWidgetId() + " video=" + templateImageItem.isVideoSlot() + " page=" + frame.getPageId() + " multi=" + frame.getIsMultiImage());
            } else {
                hnp.g(this.logTag, "vp_preview slotOverlay add failed widgetId=" + templateImageItem.getWidgetId() + " video=" + templateImageItem.isVideoSlot() + " page=" + frame.getPageId());
            }
        }
        return i > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R0(TemplatePreviewFrame templatePreviewFrame, int i, TemplateVpPreviewScene templateVpPreviewScene, Continuation<? super PreparedPreviewHost> continuation) {
        TemplateVpPageBinder$preparePreviewHost$1 templateVpPageBinder$preparePreviewHost$1;
        i iVar;
        Object obj;
        a.C0424a c0424a;
        TemplatePreviewFrame templatePreviewFrame2;
        final int i2 = i;
        TemplateVpPreviewScene templateVpPreviewScene2 = templateVpPreviewScene;
        if (continuation instanceof TemplateVpPageBinder$preparePreviewHost$1) {
            templateVpPageBinder$preparePreviewHost$1 = (TemplateVpPageBinder$preparePreviewHost$1) continuation;
            int i3 = templateVpPageBinder$preparePreviewHost$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$preparePreviewHost$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$preparePreviewHost$1 = new TemplateVpPageBinder$preparePreviewHost$1(this, continuation);
            }
        }
        TemplateVpPageBinder$preparePreviewHost$1 templateVpPageBinder$preparePreviewHost$12 = templateVpPageBinder$preparePreviewHost$1;
        Object obj2 = templateVpPageBinder$preparePreviewHost$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateVpPageBinder$preparePreviewHost$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
            iVar = this.callbacks;
            if (iVar == null || i2 != this.bindGeneration) {
                return null;
            }
            TemplateVpPreviewScene templateVpPreviewScene3 = TemplateVpPreviewScene.EMPTY;
            if (templateVpPreviewScene2 == templateVpPreviewScene3) {
                iVar.getPreviewHost().setAlpha(1.0f);
                iVar.getPreviewHost().setVisibility(8);
                iVar.q();
                this.session.J0(true);
                this.lastRenderedScene = templateVpPreviewScene3;
                this.renderCompletedForBind = false;
                hnp.a(this.logTag, "vp_preview render page=" + templatePreviewFrame.getPageId() + " active=" + this.active + " scene=EMPTY (no image for current category, chrome only)");
                return new PreparedPreviewHost(0, 0);
            }
            iVar.getPreviewHost().setAlpha(0.0f);
            iVar.getPreviewHost().setVisibility(0);
            iVar.q();
            a.C0424a c0424aB = iVar.b();
            Function0<Boolean> function0 = new Function0() { // from class: com.oplus.aiunit.vision.g4n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TemplateVpPageBinder.S0(i2, this));
                }
            };
            boolean z = this.active;
            templateVpPageBinder$preparePreviewHost$12.L$0 = templatePreviewFrame;
            templateVpPageBinder$preparePreviewHost$12.L$1 = templateVpPreviewScene2;
            templateVpPageBinder$preparePreviewHost$12.L$2 = iVar;
            templateVpPageBinder$preparePreviewHost$12.L$3 = c0424aB;
            templateVpPageBinder$preparePreviewHost$12.I$0 = i2;
            templateVpPageBinder$preparePreviewHost$12.label = 1;
            Object objC = iVar.C(c0424aB, function0, templatePreviewFrame, z, templateVpPageBinder$preparePreviewHost$12);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objC;
            c0424a = c0424aB;
            templatePreviewFrame2 = templatePreviewFrame;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = templateVpPageBinder$preparePreviewHost$12.I$0;
            a.C0424a c0424a2 = (a.C0424a) templateVpPageBinder$preparePreviewHost$12.L$3;
            i iVar2 = (i) templateVpPageBinder$preparePreviewHost$12.L$2;
            TemplateVpPreviewScene templateVpPreviewScene4 = (TemplateVpPreviewScene) templateVpPageBinder$preparePreviewHost$12.L$1;
            templatePreviewFrame2 = (TemplatePreviewFrame) templateVpPageBinder$preparePreviewHost$12.L$0;
            ResultKt.throwOnFailure(obj2);
            c0424a = c0424a2;
            templateVpPreviewScene2 = templateVpPreviewScene4;
            iVar = iVar2;
            obj = obj2;
        }
        if (!((Boolean) obj).booleanValue()) {
            if (templateVpPreviewScene2 == TemplateVpPreviewScene.VIDEO && this.active) {
                this.pendingFirstFrameReplayPageId = templatePreviewFrame2.getPageId();
                this.pendingRecreateAfterRecycle = true;
                this.lastPrepareFailedDueToSurfaceDefer = true;
                hnp.a(this.logTag, "vp_preview chromeDefer page=" + templatePreviewFrame2.getPageId() + " active=" + this.active + " scene=" + templateVpPreviewScene2);
            }
            return null;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(iVar.getPreviewHost().getWidth(), c0424a.c), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(iVar.getPreviewHost().getHeight(), c0424a.d), 1);
        if (i2 != this.bindGeneration) {
            return null;
        }
        PlayerPresentationShapeSpec playerPresentationShapeSpecD = j1p.a.d(c0424a, iCoerceAtLeast);
        i iVar3 = iVar;
        TemplatePreviewFrame templatePreviewFrame3 = templatePreviewFrame2;
        int i5 = i2;
        hnp.a(this.logTag, "vp_preview render page=" + templatePreviewFrame2.getPageId() + " active=" + this.active + " scene=" + templateVpPreviewScene2 + " previewHost=" + iVar.getPreviewHost().getWidth() + "x" + iVar.getPreviewHost().getHeight() + " appliedHost=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " cornerApplied=" + playerPresentationShapeSpecD.getCornerRadiusPx() + " shape=" + playerPresentationShapeSpecD.getShape());
        this.session.setPresentationShape(playerPresentationShapeSpecD);
        this.session.B0(iVar3.getPreviewHost());
        this.session.a0(iCoerceAtLeast, iCoerceAtLeast2);
        if (i5 != this.bindGeneration) {
            return null;
        }
        if (this.session.f()) {
            this.pendingFirstFrameReplayPageId = null;
            if (i5 != this.bindGeneration) {
                return null;
            }
            iVar3.getPreviewHost().setAlpha(1.0f);
            this.session.y0();
            this.session.v0(templatePreviewFrame3.getPageId(), INSTANCE.a(templateVpPreviewScene2));
            return new PreparedPreviewHost(iCoerceAtLeast, iCoerceAtLeast2);
        }
        hnp.a(this.logTag, "vp_preview surfaceDefer page=" + templatePreviewFrame3.getPageId() + " active=" + this.active);
        this.pendingFirstFrameReplayPageId = templatePreviewFrame3.getPageId();
        this.pendingRecreateAfterRecycle = true;
        this.lastPrepareFailedDueToSurfaceDefer = true;
        return null;
    }

    public final boolean S(TemplatePreviewFrame frame, int generation, Bitmap shadeOrBackplate) {
        if (generation != this.bindGeneration) {
            return false;
        }
        Bitmap bitmap = null;
        if (shadeOrBackplate != null && !shadeOrBackplate.isRecycled() && shadeOrBackplate.getWidth() > 0 && shadeOrBackplate.getHeight() > 0) {
            bitmap = shadeOrBackplate;
        }
        boolean z = bitmap != null;
        if (shadeOrBackplate != null) {
            shadeOrBackplate.recycle();
        }
        return Q(frame, generation, z);
    }

    public final void T(TemplatePreviewFrame frame, VpOverlayRefreshPlan refreshPlan) {
        this.boundFrame = frame;
        if (refreshPlan.d()) {
            return;
        }
        Set<String> setG = refreshPlan.g();
        if (setG == null && refreshPlan.getTopOverlays()) {
            hnp.a(this.logTag, "vp_preview topOverlayRefresh all page=" + frame.getPageId());
        } else {
            Set<String> set = setG;
            if (set != null && !set.isEmpty()) {
                hnp.a(this.logTag, "vp_preview topOverlayRefresh keys=" + setG + " page=" + frame.getPageId());
            }
        }
        if (refreshPlan.getSlotMedia()) {
            hnp.a(this.logTag, "vp_preview slotOverlay incremental keys=" + refreshPlan.f() + " page=" + frame.getPageId());
        }
        this.pendingOverlayRefreshPlan = refreshPlan;
        this.pendingOverlayRefresh = true;
        if (c0(refreshPlan)) {
            if (refreshPlan.getMask() && dzm.a(frame) && !frame.getIsMultiImage()) {
                U(frame);
            }
            t1(frame, "refreshOverlayLayers", VpOverlayRefreshPlan.c(refreshPlan, false, false, false, false, refreshPlan.getBorder() && !refreshPlan.getMask(), false, false, null, null, 495, null));
            return;
        }
        hnp.a(this.logTag, "vp_preview refreshOverlays defer page=" + frame.getPageId() + " active=" + this.active + " pendingRecycle=" + this.pendingRecreateAfterRecycle + " renderDone=" + this.renderCompletedForBind + " surfaceValid=" + this.session.f() + " presented=" + this.session.u());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T0(final TemplatePreviewFrame templatePreviewFrame, String str, final int i, final boolean z, final VpOverlayRefreshPlan vpOverlayRefreshPlan, Continuation<? super Unit> continuation) {
        TemplateVpPageBinder$reapplyPreviewOverlaysInternal$1 templateVpPageBinder$reapplyPreviewOverlaysInternal$1;
        final i iVar;
        TemplateVpPageBinder templateVpPageBinder;
        TemplatePreviewFrame templatePreviewFrame2;
        String str2;
        int i2;
        boolean z2;
        int i3;
        i iVar2;
        if (continuation instanceof TemplateVpPageBinder$reapplyPreviewOverlaysInternal$1) {
            templateVpPageBinder$reapplyPreviewOverlaysInternal$1 = (TemplateVpPageBinder$reapplyPreviewOverlaysInternal$1) continuation;
            int i4 = templateVpPageBinder$reapplyPreviewOverlaysInternal$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$reapplyPreviewOverlaysInternal$1.label = i4 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$reapplyPreviewOverlaysInternal$1 = new TemplateVpPageBinder$reapplyPreviewOverlaysInternal$1(this, continuation);
            }
        }
        TemplateVpPageBinder$reapplyPreviewOverlaysInternal$1 templateVpPageBinder$reapplyPreviewOverlaysInternal$12 = templateVpPageBinder$reapplyPreviewOverlaysInternal$1;
        Object objH0 = templateVpPageBinder$reapplyPreviewOverlaysInternal$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = templateVpPageBinder$reapplyPreviewOverlaysInternal$12.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objH0);
            if (i == this.bindGeneration && c0(vpOverlayRefreshPlan) && (iVar = this.callbacks) != null) {
                int liveTintEpoch = iVar.getLiveTintEpoch();
                if (z) {
                    hnp.a(this.logTag, "vp_preview reapplyChromeOverlays page=" + templatePreviewFrame.getPageId() + " reason=" + str);
                }
                a aVar = this.session;
                String pageId = templatePreviewFrame.getPageId();
                TemplateTimeState time = templatePreviewFrame.getTime();
                boolean z3 = (time != null ? time.getTimeBp() : null) != null;
                int size = templatePreviewFrame.m().size();
                boolean z4 = templatePreviewFrame.getSticker() != null;
                Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.f4n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateVpPageBinder.V0(z, vpOverlayRefreshPlan, this, templatePreviewFrame, i, iVar);
                    }
                };
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$0 = templatePreviewFrame;
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$1 = str;
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$2 = SpillingKt.nullOutSpilledVariable(vpOverlayRefreshPlan);
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$3 = iVar;
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.I$0 = i;
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.Z$0 = z;
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.I$1 = liveTintEpoch;
                templateVpPageBinder$reapplyPreviewOverlaysInternal$12.label = 1;
                templateVpPageBinder = this;
                objH0 = aVar.H0(str, pageId, z3, size, z4, z, vpOverlayRefreshPlan, function0, templateVpPageBinder$reapplyPreviewOverlaysInternal$12);
                if (objH0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                templatePreviewFrame2 = templatePreviewFrame;
                str2 = str;
                i2 = i;
                z2 = z;
                i3 = liveTintEpoch;
                iVar2 = iVar;
            }
            return Unit.INSTANCE;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i3 = templateVpPageBinder$reapplyPreviewOverlaysInternal$12.I$1;
        z2 = templateVpPageBinder$reapplyPreviewOverlaysInternal$12.Z$0;
        i2 = templateVpPageBinder$reapplyPreviewOverlaysInternal$12.I$0;
        iVar2 = (i) templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$3;
        str2 = (String) templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$1;
        templatePreviewFrame2 = (TemplatePreviewFrame) templateVpPageBinder$reapplyPreviewOverlaysInternal$12.L$0;
        ResultKt.throwOnFailure(objH0);
        templateVpPageBinder = this;
        if (!((Boolean) objH0).booleanValue() || i2 != templateVpPageBinder.bindGeneration) {
            return Unit.INSTANCE;
        }
        if (!templateVpPageBinder.session.t()) {
            iVar2.c(i3);
        }
        templateVpPageBinder.pendingOverlayRefresh = false;
        templateVpPageBinder.pendingOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        templateVpPageBinder.lastOverlayFrame = templatePreviewFrame2;
        templateVpPageBinder.p1(templatePreviewFrame2, str2, i2, iVar2);
        if (z2 && templatePreviewFrame2.getIsMultiImage() && dzm.a(templatePreviewFrame2) && templateVpPageBinder.active) {
            if (templateVpPageBinder.session.O()) {
                hnp.a(templateVpPageBinder.logTag, "vp_preview overlayExoStart skipped blackHolding page=" + templatePreviewFrame2.getPageId() + " reason=" + str2);
            } else {
                hnp.a(templateVpPageBinder.logTag, "vp_preview overlayExoStart page=" + templatePreviewFrame2.getPageId() + " reason=" + str2);
                TemplateVpPreviewScene templateVpPreviewScene = templateVpPageBinder.lastRenderedScene;
                if (templateVpPreviewScene == null) {
                    templateVpPreviewScene = TemplateVpPreviewScene.IMAGE_STATIC;
                }
                iVar2.l(templateVpPreviewScene, true, templatePreviewFrame2);
            }
        }
        return Unit.INSTANCE;
    }

    public final void U(@NotNull TemplatePreviewFrame frame) {
        TemplateImageItem templateImageItem;
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.boundFrame = frame;
        if (this.active && dzm.a(frame) && (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e())) != null && this.session.f()) {
            long jE = com.heytap.health.watchface.business.creation.category.template.preview.g.a.e(frame);
            Long l = this.lastIncrementalLiveMaskRevision;
            if (l != null && l.longValue() == jE) {
                hnp.a(this.logTag, "vp_preview applyLiveMaskOverlayOnly skip sameMaskRev page=" + frame.getPageId() + " rev=" + jE + " inFlight=" + this.liveMaskPresentationMutationInFlight);
                if (this.liveMaskPresentationMutationInFlight || this.session.t()) {
                    return;
                }
                M0(frame, jE);
                return;
            }
            if (this.liveMaskPresentationMutationInFlight || this.session.t()) {
                hnp.a(this.logTag, "vp_preview applyLiveMaskOverlayOnly abort inFlight for newRev page=" + frame.getPageId());
                Job job = this.liveMaskMutationJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.liveMaskMutationJob = null;
                this.liveMaskMutationGeneration++;
                this.liveMaskPresentationMutationInFlight = false;
            }
            this.lastIncrementalLiveMaskRevision = Long.valueOf(jE);
            this.liveMaskPresentationMutationInFlight = true;
            i iVar = this.callbacks;
            int i = this.bindGeneration;
            int i2 = this.liveMaskMutationGeneration + 1;
            this.liveMaskMutationGeneration = i2;
            if (L0(frame)) {
                this.liveMaskMutationJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$applyLiveMaskOverlayOnly$1(this, i2, i, frame, jE, iVar, null), 3, null);
            } else {
                this.liveMaskMutationJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$applyLiveMaskOverlayOnly$2(this, i2, i, frame, jE, templateImageItem, iVar, null), 3, null);
            }
        }
    }

    public final boolean V(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        String strJ1 = J1(frame);
        if (strJ1 != null) {
            hnp.b(this.logTag, "vp_preview videoSave WarmInPlace rejected page=" + frame.getPageId() + " reason=" + strJ1);
            return false;
        }
        this.boundFrame = frame;
        this.active = true;
        int i = this.bindGeneration;
        Job job = this.liveMaskMutationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        int i2 = this.liveMaskMutationGeneration + 1;
        this.liveMaskMutationGeneration = i2;
        this.liveMaskPresentationMutationInFlight = true;
        this.liveMaskMutationJob = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain().getImmediate(), null, new TemplateVpPageBinder$applyVideoSaveWarmInPlace$1(this, i2, i, frame, null), 2, null);
        return true;
    }

    public final void W(TemplatePreviewFrame frame, VpBindMode mode) {
        e0();
        this.session.j0();
        this.pendingRecreateAfterRecycle = false;
        this.pendingFirstFrameReplayPageId = null;
        int i = this.bindGeneration + 1;
        this.bindGeneration = i;
        hnp.a(this.logTag, "vp_preview bindPage awaitChrome page=" + frame.getPageId() + " mode=" + mode + " gen=" + i);
        this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$awaitChromeThenRecreate$1(this, i, frame, mode, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object W0(final TemplatePreviewFrame templatePreviewFrame, String str, int i, Continuation<? super Boolean> continuation) {
        TemplateVpPageBinder$rebuildMultiSlotMediaOverlays$1 templateVpPageBinder$rebuildMultiSlotMediaOverlays$1;
        a aVar;
        boolean z;
        a aVar2;
        int i2;
        boolean z2;
        boolean z3;
        Object objV0;
        i iVar;
        int i3;
        final int i4 = i;
        if (continuation instanceof TemplateVpPageBinder$rebuildMultiSlotMediaOverlays$1) {
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$1 = (TemplateVpPageBinder$rebuildMultiSlotMediaOverlays$1) continuation;
            int i5 = templateVpPageBinder$rebuildMultiSlotMediaOverlays$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$rebuildMultiSlotMediaOverlays$1.label = i5 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$rebuildMultiSlotMediaOverlays$1 = new TemplateVpPageBinder$rebuildMultiSlotMediaOverlays$1(this, continuation);
            }
        }
        TemplateVpPageBinder$rebuildMultiSlotMediaOverlays$1 templateVpPageBinder$rebuildMultiSlotMediaOverlays$12 = templateVpPageBinder$rebuildMultiSlotMediaOverlays$1;
        Object obj = templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i4 != this.bindGeneration) {
                return Boxing.boxBoolean(false);
            }
            if (!this.session.G0() || !this.session.f()) {
                hnp.g(this.logTag, "vp_preview videoSave slotRebuild skip surface page=" + templatePreviewFrame.getPageId() + " attached=" + this.session.G0() + " ready=" + this.session.f());
                return Boxing.boxBoolean(false);
            }
            this.boundFrame = templatePreviewFrame;
            final i iVar2 = this.callbacks;
            if (iVar2 == null) {
                return Boxing.boxBoolean(false);
            }
            int liveTintEpoch = iVar2.getLiveTintEpoch();
            a aVar3 = this.session;
            String pageId = templatePreviewFrame.getPageId();
            TemplateTimeState time = templatePreviewFrame.getTime();
            if ((time != null ? time.getTimeBp() : null) != null) {
                aVar = aVar3;
                z = true;
            } else {
                aVar = aVar3;
                z = false;
            }
            int size = templatePreviewFrame.m().size();
            if (templatePreviewFrame.getSticker() != null) {
                aVar2 = aVar;
                i2 = size;
                z2 = true;
            } else {
                aVar2 = aVar;
                i2 = size;
                z2 = false;
            }
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.h4n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TemplateVpPageBinder.X0(this.i, templatePreviewFrame, i4, iVar2);
                }
            };
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.L$2 = iVar2;
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.I$0 = i4;
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.I$1 = liveTintEpoch;
            templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.label = 1;
            z3 = true;
            objV0 = a.V0(aVar2, str, pageId, z, i2, z2, false, null, function0, templateVpPageBinder$rebuildMultiSlotMediaOverlays$12, 64, null);
            if (objV0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            iVar = iVar2;
            i3 = liveTintEpoch;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.I$1;
            i4 = templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.I$0;
            iVar = (i) templateVpPageBinder$rebuildMultiSlotMediaOverlays$12.L$2;
            ResultKt.throwOnFailure(obj);
            objV0 = obj;
            i3 = i7;
            z3 = true;
        }
        if (!((Boolean) objV0).booleanValue() || i4 != this.bindGeneration) {
            return Boxing.boxBoolean(false);
        }
        if (!this.session.t()) {
            iVar.c(i3);
        }
        return Boxing.boxBoolean(z3);
    }

    public final Object X(View view, Function0<Boolean> function0, Continuation<? super Boolean> continuation) {
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            return Boxing.boxBoolean(true);
        }
        if (!function0.invoke().booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            view2 = view;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        e eVar = new e(cancellableContinuationImpl, function0, view2, view);
        view2.addOnLayoutChangeListener(eVar);
        view2.requestLayout();
        if (cancellableContinuationImpl.isActive()) {
            if (function0.invoke().booleanValue()) {
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    view2.removeOnLayoutChangeListener(eVar);
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(true)));
                }
                cancellableContinuationImpl.invokeOnCancellation(new d(view2, eVar));
            } else {
                view2.removeOnLayoutChangeListener(eVar);
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Y(long j, Continuation<? super Boolean> continuation) {
        TemplateVpPageBinder$awaitPreviewRenderForPackExport$1 templateVpPageBinder$awaitPreviewRenderForPackExport$1;
        if (continuation instanceof TemplateVpPageBinder$awaitPreviewRenderForPackExport$1) {
            templateVpPageBinder$awaitPreviewRenderForPackExport$1 = (TemplateVpPageBinder$awaitPreviewRenderForPackExport$1) continuation;
            int i = templateVpPageBinder$awaitPreviewRenderForPackExport$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$awaitPreviewRenderForPackExport$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$awaitPreviewRenderForPackExport$1 = new TemplateVpPageBinder$awaitPreviewRenderForPackExport$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = templateVpPageBinder$awaitPreviewRenderForPackExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVpPageBinder$awaitPreviewRenderForPackExport$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            TemplateVpPageBinder$awaitPreviewRenderForPackExport$completed$1 templateVpPageBinder$awaitPreviewRenderForPackExport$completed$1 = new TemplateVpPageBinder$awaitPreviewRenderForPackExport$completed$1(this, null);
            templateVpPageBinder$awaitPreviewRenderForPackExport$1.J$0 = j;
            templateVpPageBinder$awaitPreviewRenderForPackExport$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, templateVpPageBinder$awaitPreviewRenderForPackExport$completed$1, templateVpPageBinder$awaitPreviewRenderForPackExport$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        return Boxing.boxBoolean(((Unit) objWithTimeoutOrNull) != null && this.renderCompletedForBind);
    }

    public final void Y0(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode, @NotNull String reason) {
        TemplateVpPageBinder templateVpPageBinder;
        TemplatePreviewFrame templatePreviewFrame;
        Job job;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        VpBindMode vpBindModeI0 = i0(frame, mode);
        this.boundFrame = frame;
        this.bindMode = vpBindModeI0;
        this.active = true;
        this.pendingOverlayRefresh = false;
        if (l1() || !this.session.G0()) {
            hnp.a(this.logTag, "vp_preview recomposePreviewBind recreate page=" + frame.getPageId() + " mode=" + vpBindModeI0);
            a1(frame, vpBindModeI0);
            return;
        }
        if (!this.session.f() || !Intrinsics.areEqual(this.lastRenderedPageId, frame.getPageId()) || !this.renderCompletedForBind) {
            if (this.session.f()) {
                l0(this, frame, vpBindModeI0, null, 4, null);
                return;
            } else {
                this.pendingFirstFrameReplayPageId = frame.getPageId();
                a0(frame, this.active, vpBindModeI0);
                return;
            }
        }
        Job job2 = this.bindJob;
        if (job2 != null && job2.isActive()) {
            hnp.a(this.logTag, "vp_preview recomposePreviewBind deferred bindInFlight page=" + frame.getPageId());
            return;
        }
        if (frame.getIsMultiImage() && B0(frame)) {
            hnp.a(this.logTag, "vp_preview recomposePreviewBind topologyChanged fullRender page=" + frame.getPageId() + " reason=" + reason);
            k0(frame, vpBindModeI0, reason);
            return;
        }
        if (b0(frame)) {
            hnp.a(this.logTag, "vp_preview recomposePreviewBind incrementalMaskBorder page=" + frame.getPageId() + " reason=" + reason + " mode=" + vpBindModeI0);
            U(frame);
            return;
        }
        if (!D1(frame, reason)) {
            l0(this, frame, vpBindModeI0, null, 4, null);
            return;
        }
        if (frame.getIsMultiImage() && dzm.a(frame) && D0(frame)) {
            if (!this.videoSaveOverlayRebuildInFlight && ((job = this.bindJob) == null || !job.isActive())) {
                hnp.a(this.logTag, "vp_preview recomposePreviewBind slotOverlayRebuild page=" + frame.getPageId() + " reason=" + reason);
                c1(frame, reason);
                return;
            }
            String str = this.logTag;
            String pageId = frame.getPageId();
            boolean z = this.videoSaveOverlayRebuildInFlight;
            Job job3 = this.bindJob;
            hnp.a(str, "vp_preview recomposePreviewBind slotOverlayRebuild defer page=" + pageId + " reason=" + reason + " videoSave=" + z + " bindInFlight=" + (job3 != null && job3.isActive()));
            u1(frame);
            return;
        }
        hnp.a(this.logTag, "vp_preview recomposePreviewBind overlayOnly page=" + frame.getPageId() + " reason=" + reason);
        if (dzm.a(frame) && !frame.getIsMultiImage()) {
            U(frame);
            return;
        }
        if (frame.getIsMultiImage() && y0(frame)) {
            templateVpPageBinder = this;
            templatePreviewFrame = frame;
            if (I1(this, frame, this.bindGeneration, null, 4, null)) {
                templateVpPageBinder.g0(templatePreviewFrame);
            } else {
                hnp.b(templateVpPageBinder.logTag, "vp_preview imageSlot inplace failed page=" + templatePreviewFrame.getPageId() + " reason=" + reason);
            }
        } else {
            templateVpPageBinder = this;
            templatePreviewFrame = frame;
        }
        w1(templateVpPageBinder, templatePreviewFrame, reason, true, null, 8, null);
    }

    @Nullable
    public final Object Z(long j, @NotNull Continuation<? super Boolean> continuation) {
        return Y(j, continuation);
    }

    public final void a0(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        f0();
        VpBindMode vpBindModeI0 = i0(frame, trackMode);
        this.boundFrame = frame;
        this.bindMode = vpBindModeI0;
        this.active = shouldPlay;
        if (this.session.f()) {
            if (l1()) {
                a1(frame, vpBindModeI0);
                return;
            }
            e0();
            this.pendingFirstFrameReplayPageId = null;
            this.session.j0();
            this.pendingRecreateAfterRecycle = false;
            int i = this.bindGeneration + 1;
            this.bindGeneration = i;
            hnp.a(this.logTag, "vp_preview bindPage page=" + frame.getPageId() + " mode=" + vpBindModeI0 + " gen=" + i + " surfaceReady=" + this.session.f() + " gpuAlive=" + this.session.i());
            this.session.g0(i, new TemplateVpPageBinder$bindPage$2(i, this, frame, null));
            return;
        }
        if (frame.getIsMultiImage() && dzm.a(frame)) {
            hnp.a(this.logTag, "vp_preview bindPage recreate multi surfaceNotReady page=" + frame.getPageId());
            a1(frame, vpBindModeI0);
            return;
        }
        if (shouldPlay && !this.session.G0()) {
            W(frame, vpBindModeI0);
            return;
        }
        this.pendingFirstFrameReplayPageId = frame.getPageId();
        e0();
        this.session.j0();
        this.pendingRecreateAfterRecycle = false;
        int i2 = this.bindGeneration + 1;
        this.bindGeneration = i2;
        hnp.a(this.logTag, "vp_preview bindPage deferred surfaceNotReady page=" + frame.getPageId() + " mode=" + vpBindModeI0 + " gen=" + i2);
        this.session.g0(i2, new TemplateVpPageBinder$bindPage$1(i2, this, frame, null));
    }

    public final void a1(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode trackMode) {
        Job job;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        f0();
        this.recreateRequestRevision++;
        VpBindMode vpBindModeI0 = i0(frame, trackMode);
        VpBindMode vpBindMode = this.bindMode;
        this.bindMode = vpBindModeI0;
        this.boundFrame = frame;
        E1();
        if (this.recreateBindingActive && (job = this.bindJob) != null && job.isActive()) {
            hnp.a(this.logTag, "vp_preview recreate coalesce absorbed page=" + frame.getPageId() + " mode=" + vpBindModeI0 + " gen=" + this.bindGeneration);
            i iVar = this.callbacks;
            if (iVar != null) {
                iVar.A(frame);
                return;
            }
            return;
        }
        Job job2 = this.bindJob;
        if (job2 != null && job2.isActive()) {
            hnp.a(this.logTag, "vp_preview recreate coalesce inFlight page=" + frame.getPageId() + " gen=" + this.bindGeneration);
        }
        e0();
        this.pendingFirstFrameReplayPageId = null;
        this.pendingRecreateAfterRecycle = false;
        this.renderCompletedForBind = false;
        i iVar2 = this.callbacks;
        if (iVar2 != null) {
            iVar2.A(frame);
        }
        int i = this.bindGeneration + 1;
        this.bindGeneration = i;
        this.recreateBindingActive = true;
        this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$recreateAndBind$1(i, this, vpBindModeI0, vpBindMode, frame, null), 3, null);
    }

    public final boolean b0(TemplatePreviewFrame frame) {
        boolean z;
        boolean z2;
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        rqo rqoVar = rqo.a;
        boolean zA = dzm.a(frame);
        boolean isMultiImage = frame.getIsMultiImage();
        boolean zF = this.session.f();
        boolean z3 = this.renderCompletedForBind;
        boolean zL1 = l1();
        boolean zAreEqual = Intrinsics.areEqual(this.lastRenderedPageId, frame.getPageId());
        Job job = this.bindJob;
        boolean z4 = false;
        boolean z5 = true;
        if (job == null || !job.isActive()) {
            z = false;
        } else {
            z = false;
            z4 = true;
        }
        if (this.lastRenderedScene == TemplateVpPreviewScene.VIDEO || this.bindMode == VpBindMode.LIVE_MASK) {
            z2 = true;
        } else {
            z2 = true;
            z5 = z;
        }
        String sourceUri = templateImageItem != null ? templateImageItem.getSourceUri() : null;
        if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
            z = z2;
        }
        return rqoVar.a(zA, isMultiImage, zF, z3, zL1, zAreEqual, z4, z5, !z);
    }

    public final void b1() {
        e0();
        this.active = false;
        this.pendingRecreateAfterRecycle = true;
        this.renderCompletedForBind = false;
        this.session.b();
        this.session.J0(true);
    }

    public final boolean c0(VpOverlayRefreshPlan refreshPlan) {
        if (d0()) {
            return true;
        }
        return !refreshPlan.n() && !refreshPlan.d() && this.session.G0() && !this.pendingRecreateAfterRecycle && this.session.f() && (this.renderCompletedForBind || this.session.u());
    }

    public final void c1(TemplatePreviewFrame frame, String reason) {
        this.boundFrame = frame;
        this.active = true;
        if (Intrinsics.areEqual(reason, "videoSave") || StringsKt.contains$default((CharSequence) reason, (CharSequence) "videoSave", false, 2, (Object) null)) {
            this.videoSaveOverlayRebuildInFlight = true;
        }
        if (D0(frame) || this.lastRenderedSlotOverlaySignatures.isEmpty() || !this.renderCompletedForBind) {
            Job job = this.bindJob;
            if (job == null || !job.isActive()) {
                I0(frame, reason, this.bindGeneration);
                return;
            } else {
                u1(frame);
                return;
            }
        }
        hnp.a(this.logTag, "vp_preview slotRebuild skip upToDate page=" + frame.getPageId() + " reason=" + reason);
        this.videoSaveOverlayRebuildInFlight = false;
        P0(frame, this.bindGeneration, reason);
    }

    public final boolean d0() {
        TemplateVpPreviewScene templateVpPreviewScene;
        return this.session.G0() && this.renderCompletedForBind && (templateVpPreviewScene = this.lastRenderedScene) != null && templateVpPreviewScene != TemplateVpPreviewScene.EMPTY && this.session.f();
    }

    public final void d1(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode, @NotNull String reason) {
        TemplateVpPreviewScene templateVpPreviewScene;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        VpBindMode vpBindModeI0 = i0(frame, mode);
        this.boundFrame = frame;
        this.bindMode = vpBindModeI0;
        boolean z = true;
        this.active = true;
        this.pendingOverlayRefresh = false;
        this.pendingColdStartChromeSettle = false;
        this.coldStartChromeMountedInMutation = false;
        TemplateVpPreviewScene templateVpPreviewSceneB = frame.getIsMultiImage() ? (frame.e().isEmpty() && frame.d().isEmpty()) ? TemplateVpPreviewScene.EMPTY : TemplateVpPreviewScene.IMAGE_STATIC : INSTANCE.b((TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e()), this.logTag);
        if (templateVpPreviewSceneB != TemplateVpPreviewScene.VIDEO || ((templateVpPreviewScene = this.lastRenderedScene) != TemplateVpPreviewScene.IMAGE_STATIC && templateVpPreviewScene != null && templateVpPreviewScene != TemplateVpPreviewScene.EMPTY)) {
            z = false;
        }
        hnp.a(this.logTag, "vp_preview refreshPreviewBind page=" + frame.getPageId() + " mode=" + vpBindModeI0 + " reason=" + reason + " gpuRecreate=" + l1() + " surfaceReady=" + this.session.f() + " targetScene=" + templateVpPreviewSceneB + " lastScene=" + this.lastRenderedScene + " videoTransition=" + z);
        if (C1(frame, reason)) {
            c1(frame, reason);
            return;
        }
        if (z) {
            if (this.session.f()) {
                a1(frame, vpBindModeI0);
                return;
            } else {
                this.pendingFirstFrameReplayPageId = frame.getPageId();
                a0(frame, this.active, vpBindModeI0);
                return;
            }
        }
        if (l1() || !this.session.G0()) {
            a1(frame, vpBindModeI0);
            return;
        }
        if (!this.session.f()) {
            this.pendingFirstFrameReplayPageId = frame.getPageId();
            a0(frame, this.active, vpBindModeI0);
        } else if (Intrinsics.areEqual(this.lastRenderedPageId, frame.getPageId()) && this.renderCompletedForBind) {
            Y0(frame, vpBindModeI0, reason);
        } else {
            k0(frame, vpBindModeI0, reason);
        }
    }

    public final void e0() {
        Job job = this.surfaceReplayFallbackJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.surfaceReplayFallbackJob = null;
        Job job2 = this.bindJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.bindJob = null;
        this.bindGeneration++;
        Job job3 = this.liveMaskMutationJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.liveMaskMutationJob = null;
        this.liveMaskMutationGeneration++;
        this.liveMaskPresentationMutationInFlight = false;
        this.lastIncrementalLiveMaskRevision = null;
        if (this.session.t()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.session.z();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.recreateBindingActive = false;
        this.renderCompletedForBind = false;
        this.pendingColdStartChromeSettle = false;
        this.coldStartChromeMountedInMutation = false;
        this.lastRenderedSlotEditVersions = MapsKt.emptyMap();
        this.lastRenderedSlotOverlaySignatures = MapsKt.emptyMap();
        this.lastRenderedSlotContentKeys = MapsKt.emptyMap();
        this.lastRenderedSlotFusedIdentity = MapsKt.emptyMap();
        this.lastRenderedSlotHadVideo = MapsKt.emptyMap();
        this.lastRenderedImageSlotPaths = MapsKt.emptyMap();
        this.session.b();
    }

    public final void e1() {
        this.relinquishedToStaticTrack = true;
        this.active = false;
        e0();
        this.pendingFirstFrameReplayPageId = null;
        this.pendingRecreateAfterRecycle = true;
        hnp.a(this.logTag, "vp_preview relinquish video main track for static");
    }

    public final void f0() {
        this.relinquishedToStaticTrack = false;
    }

    public final void f1(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        d1(frame, VpBindMode.BAKED_PATH, "reloadPaths");
    }

    public final void g0(TemplatePreviewFrame frame) {
        String widgetId;
        Pair pair;
        List<TemplateImageItem> listE = frame.e();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) it.next();
            String widgetId2 = templateImageItem.getWidgetId();
            Pair pair2 = widgetId2 != null ? TuplesKt.to(widgetId2, Long.valueOf(templateImageItem.getEditVersion())) : null;
            if (pair2 != null) {
                arrayList.add(pair2);
            }
        }
        this.lastRenderedSlotEditVersions = MapsKt.toMap(arrayList);
        List<TemplateImageItem> listE2 = frame.e();
        ArrayList arrayList2 = new ArrayList();
        for (TemplateImageItem templateImageItem2 : listE2) {
            if (templateImageItem2.isVideoSlot() || (widgetId = templateImageItem2.getWidgetId()) == null) {
                pair = null;
            } else {
                String strL = stm.a.l(templateImageItem2);
                if (strL == null) {
                    strL = "";
                }
                pair = TuplesKt.to(widgetId, strL);
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        this.lastRenderedImageSlotPaths = MapsKt.toMap(arrayList2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x0376, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r0, r8) == r9) goto L134;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g1(TemplatePreviewFrame templatePreviewFrame, int i, Continuation<? super Unit> continuation) throws Throwable {
        TemplateVpPageBinder$render$1 templateVpPageBinder$render$1;
        boolean isMultiImage;
        TemplateImageItem templateImageItem;
        TemplateVpPageBinder templateVpPageBinder;
        TemplatePreviewFrame templatePreviewFrame2;
        TemplateVpPreviewScene templateVpPreviewScene;
        int i2;
        TemplateVpPreviewScene templateVpPreviewScene2;
        Object obj;
        String str;
        PreparedPreviewHost preparedPreviewHost;
        TemplateImageItem templateImageItem2;
        int i3;
        TemplateVpPreviewScene templateVpPreviewScene3;
        TemplatePreviewFrame templatePreviewFrame3;
        boolean z;
        TemplateImageItem templateImageItem3;
        int i4;
        PreparedPreviewHost preparedPreviewHost2;
        Boolean boolBoxBoolean;
        TemplateStrokeParams strokeParams;
        TemplateVpPageBinder templateVpPageBinder2;
        boolean zBooleanValue;
        TemplateVpPageBinder templateVpPageBinder3;
        TemplateVpPageBinder templateVpPageBinder4;
        boolean z2;
        int i5;
        TemplateVpPageBinder templateVpPageBinder5;
        TemplateVpPageBinder templateVpPageBinder6 = this;
        if (continuation instanceof TemplateVpPageBinder$render$1) {
            templateVpPageBinder$render$1 = (TemplateVpPageBinder$render$1) continuation;
            int i6 = templateVpPageBinder$render$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$render$1.label = i6 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$render$1 = new TemplateVpPageBinder$render$1(templateVpPageBinder6, continuation);
            }
        }
        TemplateVpPageBinder$render$1 templateVpPageBinder$render$12 = templateVpPageBinder$render$1;
        Object objWithContext = templateVpPageBinder$render$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = templateVpPageBinder$render$12.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (templateVpPageBinder6.relinquishedToStaticTrack || i != templateVpPageBinder6.bindGeneration) {
                return Unit.INSTANCE;
            }
            templateVpPageBinder6.E1();
            isMultiImage = templatePreviewFrame.getIsMultiImage();
            TemplateImageItem templateImageItem4 = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e());
            TemplateVpPreviewScene templateVpPreviewSceneB = isMultiImage ? (templatePreviewFrame.e().isEmpty() && templatePreviewFrame.d().isEmpty()) ? TemplateVpPreviewScene.EMPTY : TemplateVpPreviewScene.IMAGE_STATIC : INSTANCE.b(templateImageItem4, templateVpPageBinder6.logTag);
            if (!templateVpPageBinder6.active && templateVpPreviewSceneB == TemplateVpPreviewScene.VIDEO) {
                templateVpPageBinder6.pendingRecreateAfterRecycle = true;
                Job job = templateVpPageBinder6.bindJob;
                if (job != null && job.isActive()) {
                    templateVpPageBinder6.e0();
                }
                hnp.a(templateVpPageBinder6.logTag, "vp_preview defer compose page=" + templatePreviewFrame.getPageId() + " active=false scene=" + templateVpPreviewSceneB);
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            templateImageItem = templateImageItem4;
            TemplateVpPageBinder$render$preparedHost$1 templateVpPageBinder$render$preparedHost$1 = new TemplateVpPageBinder$render$preparedHost$1(this, templatePreviewFrame, i, templateVpPreviewSceneB, null);
            templateVpPageBinder = this;
            templateVpPageBinder$render$12.L$0 = templatePreviewFrame;
            templateVpPageBinder$render$12.L$1 = templateImageItem;
            templateVpPageBinder$render$12.L$2 = templateVpPreviewSceneB;
            templateVpPageBinder$render$12.I$0 = i;
            templateVpPageBinder$render$12.Z$0 = isMultiImage;
            templateVpPageBinder$render$12.label = 1;
            objWithContext = BuildersKt.withContext(main, templateVpPageBinder$render$preparedHost$1, templateVpPageBinder$render$12);
            if (objWithContext != coroutine_suspended) {
                templatePreviewFrame2 = templatePreviewFrame;
                templateVpPreviewScene = templateVpPreviewSceneB;
                i2 = i;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            boolean z3 = templateVpPageBinder$render$12.Z$0;
            int i8 = templateVpPageBinder$render$12.I$0;
            TemplateVpPreviewScene templateVpPreviewScene4 = (TemplateVpPreviewScene) templateVpPageBinder$render$12.L$2;
            TemplateImageItem templateImageItem5 = (TemplateImageItem) templateVpPageBinder$render$12.L$1;
            TemplatePreviewFrame templatePreviewFrame4 = (TemplatePreviewFrame) templateVpPageBinder$render$12.L$0;
            ResultKt.throwOnFailure(objWithContext);
            isMultiImage = z3;
            templateVpPreviewScene = templateVpPreviewScene4;
            i2 = i8;
            templatePreviewFrame2 = templatePreviewFrame4;
            templateImageItem = templateImageItem5;
            templateVpPageBinder = templateVpPageBinder6;
        } else {
            if (i7 == 2) {
                i4 = templateVpPageBinder$render$12.I$1;
                z = templateVpPageBinder$render$12.Z$0;
                i2 = templateVpPageBinder$render$12.I$0;
                preparedPreviewHost2 = (PreparedPreviewHost) templateVpPageBinder$render$12.L$3;
                templateVpPreviewScene3 = (TemplateVpPreviewScene) templateVpPageBinder$render$12.L$2;
                templateImageItem3 = (TemplateImageItem) templateVpPageBinder$render$12.L$1;
                templatePreviewFrame3 = (TemplatePreviewFrame) templateVpPageBinder$render$12.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str = " deferRetry=true";
                i3 = 1;
                templateVpPageBinder2 = templateVpPageBinder6;
                zBooleanValue = ((Boolean) objWithContext).booleanValue();
                templateVpPageBinder4 = templateVpPageBinder2;
                TemplateVpPreviewScene templateVpPreviewScene5 = templateVpPreviewScene3;
                z2 = zBooleanValue;
                i5 = i2;
                boolean z4 = z;
                PreparedPreviewHost preparedPreviewHost3 = preparedPreviewHost2;
                TemplateImageItem templateImageItem6 = templateImageItem3;
                TemplatePreviewFrame templatePreviewFrame5 = templatePreviewFrame3;
                int i9 = i4;
                if (z2) {
                }
                if (i5 == templateVpPageBinder4.bindGeneration) {
                }
                return Unit.INSTANCE;
            }
            if (i7 == 3) {
                i4 = templateVpPageBinder$render$12.I$1;
                z = templateVpPageBinder$render$12.Z$0;
                i2 = templateVpPageBinder$render$12.I$0;
                preparedPreviewHost2 = (PreparedPreviewHost) templateVpPageBinder$render$12.L$3;
                templateVpPreviewScene3 = (TemplateVpPreviewScene) templateVpPageBinder$render$12.L$2;
                templateImageItem3 = (TemplateImageItem) templateVpPageBinder$render$12.L$1;
                templatePreviewFrame3 = (TemplatePreviewFrame) templateVpPageBinder$render$12.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str = " deferRetry=true";
                i3 = 1;
                templateVpPageBinder3 = templateVpPageBinder6;
                zBooleanValue = ((Boolean) objWithContext).booleanValue();
                templateVpPageBinder4 = templateVpPageBinder3;
                TemplateVpPreviewScene templateVpPreviewScene52 = templateVpPreviewScene3;
                z2 = zBooleanValue;
                i5 = i2;
                boolean z42 = z;
                PreparedPreviewHost preparedPreviewHost32 = preparedPreviewHost2;
                TemplateImageItem templateImageItem62 = templateImageItem3;
                TemplatePreviewFrame templatePreviewFrame52 = templatePreviewFrame3;
                int i92 = i4;
                if (z2) {
                }
                if (i5 == templateVpPageBinder4.bindGeneration) {
                }
                return Unit.INSTANCE;
            }
            if (i7 != 4) {
                if (i7 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                return Unit.INSTANCE;
            }
            i4 = templateVpPageBinder$render$12.I$1;
            z = templateVpPageBinder$render$12.Z$0;
            i2 = templateVpPageBinder$render$12.I$0;
            preparedPreviewHost2 = (PreparedPreviewHost) templateVpPageBinder$render$12.L$3;
            templateVpPreviewScene3 = (TemplateVpPreviewScene) templateVpPageBinder$render$12.L$2;
            templateImageItem3 = (TemplateImageItem) templateVpPageBinder$render$12.L$1;
            templatePreviewFrame3 = (TemplatePreviewFrame) templateVpPageBinder$render$12.L$0;
            ResultKt.throwOnFailure(objWithContext);
            str = " deferRetry=true";
            i3 = 1;
            templateVpPageBinder5 = templateVpPageBinder6;
            zBooleanValue = ((Boolean) objWithContext).booleanValue();
            templateVpPageBinder4 = templateVpPageBinder5;
            TemplateVpPreviewScene templateVpPreviewScene522 = templateVpPreviewScene3;
            z2 = zBooleanValue;
            i5 = i2;
            boolean z422 = z;
            PreparedPreviewHost preparedPreviewHost322 = preparedPreviewHost2;
            TemplateImageItem templateImageItem622 = templateImageItem3;
            TemplatePreviewFrame templatePreviewFrame522 = templatePreviewFrame3;
            int i922 = i4;
            if (z2 || i5 != templateVpPageBinder4.bindGeneration) {
                if (i5 == templateVpPageBinder4.bindGeneration) {
                    int i10 = c.$EnumSwitchMapping$0[templateVpPreviewScene522.ordinal()];
                    if (i10 != i3) {
                        if (i10 == 2) {
                            templateVpPageBinder4.pendingFirstFrameReplayPageId = templatePreviewFrame522.getPageId();
                            templateVpPageBinder4.renderCompletedForBind = false;
                            hnp.g(templateVpPageBinder4.logTag, "vp_preview staticStage bind failed page=" + templatePreviewFrame522.getPageId() + str);
                        }
                    } else if (templateVpPageBinder4.lastPrepareFailedDueToSurfaceDefer) {
                        templateVpPageBinder4.pendingFirstFrameReplayPageId = templatePreviewFrame522.getPageId();
                        templateVpPageBinder4.renderCompletedForBind = false;
                    } else {
                        templateVpPageBinder4.s1(templatePreviewFrame522, i5, templateVpPreviewScene522);
                    }
                }
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            TemplateVpPageBinder$render$2 templateVpPageBinder$render$2 = new TemplateVpPageBinder$render$2(i5, this, templatePreviewFrame522, templateVpPreviewScene522, null);
            templateVpPageBinder$render$12.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame522);
            templateVpPageBinder$render$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem622);
            templateVpPageBinder$render$12.L$2 = SpillingKt.nullOutSpilledVariable(templateVpPreviewScene522);
            templateVpPageBinder$render$12.L$3 = SpillingKt.nullOutSpilledVariable(preparedPreviewHost322);
            templateVpPageBinder$render$12.I$0 = i5;
            templateVpPageBinder$render$12.Z$0 = z422;
            templateVpPageBinder$render$12.I$1 = i922;
            templateVpPageBinder$render$12.Z$1 = z2;
            templateVpPageBinder$render$12.label = 5;
        }
        PreparedPreviewHost preparedPreviewHost4 = (PreparedPreviewHost) objWithContext;
        if (preparedPreviewHost4 == null || i2 != templateVpPageBinder.bindGeneration) {
            TemplateVpPreviewScene templateVpPreviewScene6 = templateVpPreviewScene;
            int i11 = templateVpPageBinder.bindGeneration;
            if (i2 == i11 && templateVpPageBinder.lastPrepareFailedDueToSurfaceDefer) {
                templateVpPageBinder.pendingFirstFrameReplayPageId = templatePreviewFrame2.getPageId();
                templateVpPageBinder.renderCompletedForBind = false;
                hnp.a(templateVpPageBinder.logTag, "vp_preview prepare surfaceDefer page=" + templatePreviewFrame2.getPageId() + " scene=" + templateVpPreviewScene6 + " deferRetry=true");
            } else if (i2 == i11) {
                templateVpPageBinder.s1(templatePreviewFrame2, i2, templateVpPreviewScene6);
            }
            return Unit.INSTANCE;
        }
        ?? r5 = templateVpPageBinder.bindMode == VpBindMode.LIVE_MASK ? 1 : 0;
        TemplateVpPreviewScene templateVpPreviewScene7 = TemplateVpPreviewScene.VIDEO;
        if (templateVpPreviewScene == templateVpPreviewScene7) {
            i3 = 1;
            String str2 = templateVpPageBinder.logTag;
            String pageId = templatePreviewFrame2.getPageId();
            VpBindMode vpBindMode = templateVpPageBinder.bindMode;
            Boolean boolBoxBoolean2 = templateImageItem != null ? Boxing.boxBoolean(templateImageItem.getDofEnabled()) : null;
            if (templateImageItem == null || (strokeParams = templateImageItem.getStrokeParams()) == null) {
                preparedPreviewHost = preparedPreviewHost4;
                boolBoxBoolean = null;
            } else {
                preparedPreviewHost = preparedPreviewHost4;
                boolBoxBoolean = Boxing.boxBoolean(strokeParams.getEnabled());
            }
            String bgPath = templateImageItem != null ? templateImageItem.getBgPath() : null;
            templateImageItem2 = templateImageItem;
            boolean z5 = !(bgPath == null || StringsKt.isBlank(bgPath));
            String videoFusedUri = templateImageItem2 != null ? templateImageItem2.getVideoFusedUri() : null;
            str = " deferRetry=true";
            boolean z6 = !(videoFusedUri == null || StringsKt.isBlank(videoFusedUri));
            String bgShadeMask = templateImageItem2 != null ? templateImageItem2.getBgShadeMask() : null;
            templateVpPreviewScene2 = templateVpPreviewScene7;
            boolean z7 = !(bgShadeMask == null || StringsKt.isBlank(bgShadeMask));
            obj = coroutine_suspended;
            hnp.a(str2, "fact vp_preview renderVideoPreview page=" + pageId + " mode=" + vpBindMode + " liveMask=" + ((boolean) r5) + " dof=" + boolBoxBoolean2 + " stroke=" + boolBoxBoolean + " bgPath=" + z5 + " fused=" + z6 + " shade=" + z7 + " (binder?pixels)");
        } else {
            templateVpPreviewScene2 = templateVpPreviewScene7;
            obj = coroutine_suspended;
            str = " deferRetry=true";
            preparedPreviewHost = preparedPreviewHost4;
            templateImageItem2 = templateImageItem;
            i3 = 1;
        }
        if (templatePreviewFrame2.getIsMultiImage() && templateVpPreviewScene == TemplateVpPreviewScene.IMAGE_STATIC) {
            templateVpPageBinder$render$12.L$0 = templatePreviewFrame2;
            templateVpPageBinder$render$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            templateVpPageBinder$render$12.L$2 = templateVpPreviewScene;
            templateVpPageBinder$render$12.L$3 = SpillingKt.nullOutSpilledVariable(preparedPreviewHost);
            templateVpPageBinder$render$12.I$0 = i2;
            templateVpPageBinder$render$12.Z$0 = isMultiImage;
            templateVpPageBinder$render$12.I$1 = r5;
            templateVpPageBinder$render$12.label = 2;
            TemplateVpPageBinder templateVpPageBinder7 = this;
            objWithContext = templateVpPageBinder7.h1(templatePreviewFrame2, i2, templateVpPageBinder$render$12);
            coroutine_suspended = obj;
            if (objWithContext != coroutine_suspended) {
                boolean z8 = isMultiImage;
                templatePreviewFrame3 = templatePreviewFrame2;
                z = z8;
                templateImageItem3 = templateImageItem2;
                templateVpPreviewScene3 = templateVpPreviewScene;
                i4 = r5;
                preparedPreviewHost2 = preparedPreviewHost;
                templateVpPageBinder2 = templateVpPageBinder7;
                zBooleanValue = ((Boolean) objWithContext).booleanValue();
                templateVpPageBinder4 = templateVpPageBinder2;
                TemplateVpPreviewScene templateVpPreviewScene5222 = templateVpPreviewScene3;
                z2 = zBooleanValue;
                i5 = i2;
                boolean z4222 = z;
                PreparedPreviewHost preparedPreviewHost3222 = preparedPreviewHost2;
                TemplateImageItem templateImageItem6222 = templateImageItem3;
                TemplatePreviewFrame templatePreviewFrame5222 = templatePreviewFrame3;
                int i9222 = i4;
                if (z2) {
                }
                if (i5 == templateVpPageBinder4.bindGeneration) {
                }
                return Unit.INSTANCE;
            }
        } else {
            TemplateVpPageBinder templateVpPageBinder8 = this;
            coroutine_suspended = obj;
            if (templateVpPreviewScene == templateVpPreviewScene2) {
                templateVpPageBinder$render$12.L$0 = templatePreviewFrame2;
                templateVpPageBinder$render$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                templateVpPageBinder$render$12.L$2 = templateVpPreviewScene;
                templateVpPageBinder$render$12.L$3 = SpillingKt.nullOutSpilledVariable(preparedPreviewHost);
                templateVpPageBinder$render$12.I$0 = i2;
                templateVpPageBinder$render$12.Z$0 = isMultiImage;
                templateVpPageBinder$render$12.I$1 = r5;
                templateVpPageBinder$render$12.label = 3;
                objWithContext = templateVpPageBinder8.h1(templatePreviewFrame2, i2, templateVpPageBinder$render$12);
                if (objWithContext != coroutine_suspended) {
                    boolean z9 = isMultiImage;
                    templatePreviewFrame3 = templatePreviewFrame2;
                    z = z9;
                    templateImageItem3 = templateImageItem2;
                    templateVpPreviewScene3 = templateVpPreviewScene;
                    i4 = r5;
                    preparedPreviewHost2 = preparedPreviewHost;
                    templateVpPageBinder3 = templateVpPageBinder8;
                    zBooleanValue = ((Boolean) objWithContext).booleanValue();
                    templateVpPageBinder4 = templateVpPageBinder3;
                    TemplateVpPreviewScene templateVpPreviewScene52222 = templateVpPreviewScene3;
                    z2 = zBooleanValue;
                    i5 = i2;
                    boolean z42222 = z;
                    PreparedPreviewHost preparedPreviewHost32222 = preparedPreviewHost2;
                    TemplateImageItem templateImageItem62222 = templateImageItem3;
                    TemplatePreviewFrame templatePreviewFrame52222 = templatePreviewFrame3;
                    int i92222 = i4;
                    if (z2) {
                    }
                    if (i5 == templateVpPageBinder4.bindGeneration) {
                    }
                    return Unit.INSTANCE;
                }
            } else {
                int width = preparedPreviewHost.getWidth();
                int height = preparedPreviewHost.getHeight();
                templateVpPageBinder$render$12.L$0 = templatePreviewFrame2;
                templateVpPageBinder$render$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                templateVpPageBinder$render$12.L$2 = templateVpPreviewScene;
                templateVpPageBinder$render$12.L$3 = SpillingKt.nullOutSpilledVariable(preparedPreviewHost);
                templateVpPageBinder$render$12.I$0 = i2;
                templateVpPageBinder$render$12.Z$0 = isMultiImage;
                templateVpPageBinder$render$12.I$1 = r5;
                templateVpPageBinder$render$12.label = 4;
                TemplateVpPreviewScene templateVpPreviewScene8 = templateVpPreviewScene;
                TemplateImageItem templateImageItem7 = templateImageItem2;
                Object objI1 = templateVpPageBinder8.i1(templateVpPreviewScene8, templateImageItem7, templatePreviewFrame2, i2, r5, width, height, templateVpPageBinder$render$12);
                if (objI1 != coroutine_suspended) {
                    templateVpPreviewScene3 = templateVpPreviewScene8;
                    objWithContext = objI1;
                    boolean z10 = isMultiImage;
                    templatePreviewFrame3 = templatePreviewFrame2;
                    z = z10;
                    templateImageItem3 = templateImageItem7;
                    i4 = r5;
                    preparedPreviewHost2 = preparedPreviewHost;
                    templateVpPageBinder5 = templateVpPageBinder8;
                    zBooleanValue = ((Boolean) objWithContext).booleanValue();
                    templateVpPageBinder4 = templateVpPageBinder5;
                    TemplateVpPreviewScene templateVpPreviewScene522222 = templateVpPreviewScene3;
                    z2 = zBooleanValue;
                    i5 = i2;
                    boolean z422222 = z;
                    PreparedPreviewHost preparedPreviewHost322222 = preparedPreviewHost2;
                    TemplateImageItem templateImageItem622222 = templateImageItem3;
                    TemplatePreviewFrame templatePreviewFrame522222 = templatePreviewFrame3;
                    int i922222 = i4;
                    if (z2) {
                    }
                    if (i5 == templateVpPageBinder4.bindGeneration) {
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(TemplatePreviewFrame frame) {
        String strB;
        String videoContentKey;
        Pair pair;
        String strC;
        List<TemplateImageItem> listE = frame.e();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (true) {
            Pair pair2 = null;
            if (!it.hasNext()) {
                break;
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) it.next();
            String widgetId = templateImageItem.getWidgetId();
            if (widgetId != null && (strC = d4n.a.C(templateImageItem)) != null) {
                pair2 = TuplesKt.to(widgetId, strC);
            }
            if (pair2 != null) {
                arrayList.add(pair2);
            }
        }
        this.lastRenderedSlotOverlaySignatures = MapsKt.toMap(arrayList);
        List<TemplateImageItem> listE2 = frame.e();
        ArrayList arrayList2 = new ArrayList();
        for (TemplateImageItem templateImageItem2 : listE2) {
            String widgetId2 = templateImageItem2.getWidgetId();
            if (widgetId2 != null && templateImageItem2.isVideoSlot() && (videoContentKey = templateImageItem2.getVideoContentKey()) != null) {
                if (StringsKt.isBlank(videoContentKey)) {
                    videoContentKey = null;
                }
                pair = videoContentKey == null ? null : TuplesKt.to(widgetId2, videoContentKey);
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        this.lastRenderedSlotContentKeys = MapsKt.toMap(arrayList2);
        List<TemplateImageItem> listE3 = frame.e();
        ArrayList arrayList3 = new ArrayList();
        for (TemplateImageItem templateImageItem3 : listE3) {
            String widgetId3 = templateImageItem3.getWidgetId();
            Pair pair3 = (widgetId3 == null || (strB = d4n.a.B(templateImageItem3)) == null) ? null : TuplesKt.to(widgetId3, strB);
            if (pair3 != null) {
                arrayList3.add(pair3);
            }
        }
        this.lastRenderedSlotFusedIdentity = MapsKt.toMap(arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h1(TemplatePreviewFrame templatePreviewFrame, int i, Continuation<? super Boolean> continuation) throws Throwable {
        TemplateVpPageBinder$renderCarrierWithSlotOverlays$1 templateVpPageBinder$renderCarrierWithSlotOverlays$1;
        Throwable th;
        int i2;
        Ref.BooleanRef booleanRef;
        int i3;
        boolean z;
        MainCoroutineDispatcher main;
        TemplateVpPageBinder$renderCarrierWithSlotOverlays$2 templateVpPageBinder$renderCarrierWithSlotOverlays$2;
        int i4;
        int i5;
        int i6;
        TemplateImageItem templateImageItem;
        TemplatePreviewFrame templatePreviewFrame2;
        Ref.ObjectRef objectRef;
        Bitmap bitmap;
        boolean z2;
        int i7;
        int i8;
        Ref.ObjectRef objectRef2;
        TemplateImageItem templateImageItem2;
        TemplatePreviewFrame templatePreviewFrame3;
        int i9;
        Ref.BooleanRef booleanRef2;
        int i10;
        int i11;
        int i12;
        int i13;
        TemplatePreviewFrame templatePreviewFrame4;
        MainCoroutineDispatcher main2;
        TemplateVpPageBinder$renderCarrierWithSlotOverlays$5 templateVpPageBinder$renderCarrierWithSlotOverlays$5;
        TemplatePreviewFrame templatePreviewFrame5;
        Ref.BooleanRef booleanRef3;
        Bitmap bitmap2;
        if (continuation instanceof TemplateVpPageBinder$renderCarrierWithSlotOverlays$1) {
            templateVpPageBinder$renderCarrierWithSlotOverlays$1 = (TemplateVpPageBinder$renderCarrierWithSlotOverlays$1) continuation;
            int i14 = templateVpPageBinder$renderCarrierWithSlotOverlays$1.label;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$renderCarrierWithSlotOverlays$1.label = i14 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$renderCarrierWithSlotOverlays$1 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$1(this, continuation);
            }
        }
        TemplateVpPageBinder$renderCarrierWithSlotOverlays$1 templateVpPageBinder$renderCarrierWithSlotOverlays$12 = templateVpPageBinder$renderCarrierWithSlotOverlays$1;
        Object obj = templateVpPageBinder$renderCarrierWithSlotOverlays$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i15 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.label;
        boolean z3 = false;
        try {
            if (i15 == 0) {
                ResultKt.throwOnFailure(obj);
                int screenWidth = templatePreviewFrame.getScreenWidth();
                int screenHeight = templatePreviewFrame.getScreenHeight();
                if (screenWidth <= 0 || screenHeight <= 0) {
                    hnp.g(this.logTag, "vp_preview stageSlotOverlay invalidSize page=" + templatePreviewFrame.getPageId() + " " + screenWidth + "x" + screenHeight);
                    return Boxing.boxBoolean(false);
                }
                TemplateImageItem templateImageItem3 = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e());
                if (templateImageItem3 == null || templatePreviewFrame.getIsMultiImage()) {
                    templateImageItem3 = null;
                }
                TemplateImageItem templateImageItem4 = templateImageItem3;
                Bitmap bitmapK = TemplateSlotPreviewPipeline.a.k(templateImageItem4, screenWidth, screenHeight, true, templatePreviewFrame.getIsMultiImage(), templatePreviewFrame.d());
                i2 = screenHeight;
                booleanRef = new Ref.BooleanRef();
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                if (dzm.a(templatePreviewFrame)) {
                    i3 = screenWidth;
                    z = true;
                    if (z) {
                    }
                    main = Dispatchers.getMain();
                    templateVpPageBinder$renderCarrierWithSlotOverlays$2 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$2(i, this, bitmapK, i3, i2, z, templatePreviewFrame, booleanRef, objectRef3, null);
                    boolean z4 = z;
                    i4 = i3;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0 = templatePreviewFrame;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2 = bitmapK;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3 = booleanRef;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4 = objectRef3;
                    i5 = i;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0 = i5;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1 = i4;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2 = i2;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3 = z4 ? 1 : 0;
                    templateVpPageBinder$renderCarrierWithSlotOverlays$12.label = 1;
                    if (BuildersKt.withContext(main, templateVpPageBinder$renderCarrierWithSlotOverlays$2, templateVpPageBinder$renderCarrierWithSlotOverlays$12) != coroutine_suspended) {
                    }
                } else {
                    List<TemplateImageItem> listE = templatePreviewFrame.e();
                    if (!(listE instanceof Collection) || !listE.isEmpty()) {
                        Iterator<T> it = listE.iterator();
                        while (it.hasNext()) {
                            if (((TemplateImageItem) it.next()).isVideoSlot()) {
                                i3 = screenWidth;
                                z = true;
                                break;
                            }
                        }
                    }
                    i3 = screenWidth;
                    z = false;
                    if (z) {
                        this.coldStartChromeMountedInMutation = false;
                    }
                    try {
                        main = Dispatchers.getMain();
                        templateVpPageBinder$renderCarrierWithSlotOverlays$2 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$2(i, this, bitmapK, i3, i2, z, templatePreviewFrame, booleanRef, objectRef3, null);
                        boolean z42 = z;
                        i4 = i3;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0 = templatePreviewFrame;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2 = bitmapK;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3 = booleanRef;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4 = objectRef3;
                        i5 = i;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0 = i5;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1 = i4;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2 = i2;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3 = z42 ? 1 : 0;
                        templateVpPageBinder$renderCarrierWithSlotOverlays$12.label = 1;
                        if (BuildersKt.withContext(main, templateVpPageBinder$renderCarrierWithSlotOverlays$2, templateVpPageBinder$renderCarrierWithSlotOverlays$12) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i6 = z42 ? 1 : 0;
                        templateImageItem = templateImageItem4;
                        templatePreviewFrame2 = templatePreviewFrame;
                        objectRef = objectRef3;
                        bitmap = bitmapK;
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = false;
                    }
                }
                String str = this.logTag;
                String pageId = templatePreviewFrame2.getPageId();
                boolean isMultiImage = templatePreviewFrame2.getIsMultiImage();
                int size = templatePreviewFrame2.e().size();
                if (bitmap != null) {
                }
                hnp.a(str, "vp_preview stageSlotOverlay page=" + pageId + " multi=" + isMultiImage + " slots=" + size + " staticLayer=" + z + " layerZ=" + jym.a.H0(PackLayerComponentId.MULTI_SLOT, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, true, false, false, false, null, null, false, 253, null)).getLayerZ());
                return Boxing.boxBoolean(z2);
            }
            if (i15 != 1) {
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0;
                    booleanRef3 = (Ref.BooleanRef) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$5;
                    bitmap2 = (Bitmap) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2;
                    templatePreviewFrame5 = (TemplatePreviewFrame) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    z2 = true;
                    if (i8 == this.bindGeneration) {
                        z3 = false;
                        this.coldStartChromeMountedInMutation = false;
                        return Boxing.boxBoolean(false);
                    }
                    if (!booleanRef3.element) {
                        this.coldStartChromeMountedInMutation = false;
                        return Boxing.boxBoolean(false);
                    }
                    bitmap = bitmap2;
                    templatePreviewFrame2 = templatePreviewFrame5;
                    String str2 = this.logTag;
                    String pageId2 = templatePreviewFrame2.getPageId();
                    boolean isMultiImage2 = templatePreviewFrame2.getIsMultiImage();
                    int size2 = templatePreviewFrame2.e().size();
                    boolean z5 = bitmap != null ? z2 : false;
                    hnp.a(str2, "vp_preview stageSlotOverlay page=" + pageId2 + " multi=" + isMultiImage2 + " slots=" + size2 + " staticLayer=" + z5 + " layerZ=" + jym.a.H0(PackLayerComponentId.MULTI_SLOT, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, true, false, false, false, null, null, false, 253, null)).getLayerZ());
                    return Boxing.boxBoolean(z2);
                }
                i6 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3;
                i12 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2;
                i13 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1;
                i11 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0;
                objectRef = (Ref.ObjectRef) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4;
                booleanRef = (Ref.BooleanRef) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3;
                bitmap = (Bitmap) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2;
                templateImageItem = (TemplateImageItem) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1;
                templatePreviewFrame4 = (TemplatePreviewFrame) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0;
                ResultKt.throwOnFailure(obj);
                booleanRef2 = booleanRef;
                templatePreviewFrame3 = templatePreviewFrame4;
                i10 = i12;
                objectRef2 = objectRef;
                templateImageItem2 = templateImageItem;
                i7 = i6;
                i9 = i13;
                i8 = i11;
                Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                main2 = Dispatchers.getMain();
                z2 = true;
                templateVpPageBinder$renderCarrierWithSlotOverlays$5 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$5(i8, this, templatePreviewFrame3, objectRef2, booleanRef4, null);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0 = templatePreviewFrame3;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2 = bitmap;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4 = SpillingKt.nullOutSpilledVariable(objectRef2);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$5 = booleanRef4;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0 = i8;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1 = i9;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2 = i10;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3 = i7;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.label = 3;
                if (BuildersKt.withContext(main2, templateVpPageBinder$renderCarrierWithSlotOverlays$5, templateVpPageBinder$renderCarrierWithSlotOverlays$12) != coroutine_suspended) {
                    templatePreviewFrame5 = templatePreviewFrame3;
                    booleanRef3 = booleanRef4;
                    bitmap2 = bitmap;
                    if (i8 == this.bindGeneration) {
                    }
                }
                return coroutine_suspended;
            }
            i6 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3;
            int i16 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2;
            int i17 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1;
            int i18 = templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0;
            objectRef = (Ref.ObjectRef) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4;
            booleanRef = (Ref.BooleanRef) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3;
            bitmap = (Bitmap) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2;
            templateImageItem = (TemplateImageItem) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1;
            templatePreviewFrame2 = (TemplatePreviewFrame) templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i16;
            i5 = i18;
            i4 = i17;
            if (i5 != this.bindGeneration) {
                this.coldStartChromeMountedInMutation = false;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.session.z();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th3));
                }
                return Boxing.boxBoolean(false);
            }
            if (!booleanRef.element) {
                hnp.g(this.logTag, "vp_preview stageSlotOverlay failed page=" + templatePreviewFrame2.getPageId());
                this.coldStartChromeMountedInMutation = false;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    this.session.z();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th4));
                }
                return Boxing.boxBoolean(false);
            }
            if (i6 == 0) {
                z2 = true;
                String str22 = this.logTag;
                String pageId22 = templatePreviewFrame2.getPageId();
                boolean isMultiImage22 = templatePreviewFrame2.getIsMultiImage();
                int size22 = templatePreviewFrame2.e().size();
                if (bitmap != null) {
                }
                hnp.a(str22, "vp_preview stageSlotOverlay page=" + pageId22 + " multi=" + isMultiImage22 + " slots=" + size22 + " staticLayer=" + z5 + " layerZ=" + jym.a.H0(PackLayerComponentId.MULTI_SLOT, OverlayBuildContext.Companion.b(OverlayBuildContext.INSTANCE, null, true, false, false, false, null, null, false, 253, null)).getLayerZ());
                return Boxing.boxBoolean(z2);
            }
            i iVar = this.callbacks;
            if (iVar == null) {
                Ref.ObjectRef objectRef4 = objectRef;
                i7 = i6;
                i8 = i5;
                objectRef2 = objectRef4;
                templateImageItem2 = templateImageItem;
                templatePreviewFrame3 = templatePreviewFrame2;
                i9 = i4;
                booleanRef2 = booleanRef;
                i10 = i2;
                Ref.BooleanRef booleanRef42 = new Ref.BooleanRef();
                main2 = Dispatchers.getMain();
                z2 = true;
                templateVpPageBinder$renderCarrierWithSlotOverlays$5 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$5(i8, this, templatePreviewFrame3, objectRef2, booleanRef42, null);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0 = templatePreviewFrame3;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2 = bitmap;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4 = SpillingKt.nullOutSpilledVariable(objectRef2);
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$5 = booleanRef42;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0 = i8;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1 = i9;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2 = i10;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3 = i7;
                templateVpPageBinder$renderCarrierWithSlotOverlays$12.label = 3;
                if (BuildersKt.withContext(main2, templateVpPageBinder$renderCarrierWithSlotOverlays$5, templateVpPageBinder$renderCarrierWithSlotOverlays$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0 = templatePreviewFrame2;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2 = bitmap;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef);
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4 = objectRef;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0 = i5;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1 = i4;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2 = i2;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3 = i6;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.label = 2;
            if (iVar.o(templateVpPageBinder$renderCarrierWithSlotOverlays$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
            int i19 = i4;
            i11 = i5;
            i12 = i2;
            i13 = i19;
            templatePreviewFrame4 = templatePreviewFrame2;
            booleanRef2 = booleanRef;
            templatePreviewFrame3 = templatePreviewFrame4;
            i10 = i12;
            objectRef2 = objectRef;
            templateImageItem2 = templateImageItem;
            i7 = i6;
            i9 = i13;
            i8 = i11;
            Ref.BooleanRef booleanRef422 = new Ref.BooleanRef();
            main2 = Dispatchers.getMain();
            z2 = true;
            templateVpPageBinder$renderCarrierWithSlotOverlays$5 = new TemplateVpPageBinder$renderCarrierWithSlotOverlays$5(i8, this, templatePreviewFrame3, objectRef2, booleanRef422, null);
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$0 = templatePreviewFrame3;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$2 = bitmap;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$3 = SpillingKt.nullOutSpilledVariable(booleanRef2);
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$4 = SpillingKt.nullOutSpilledVariable(objectRef2);
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.L$5 = booleanRef422;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$0 = i8;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$1 = i9;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$2 = i10;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.I$3 = i7;
            templateVpPageBinder$renderCarrierWithSlotOverlays$12.label = 3;
            if (BuildersKt.withContext(main2, templateVpPageBinder$renderCarrierWithSlotOverlays$5, templateVpPageBinder$renderCarrierWithSlotOverlays$12) != coroutine_suspended) {
            }
            return coroutine_suspended;
            th = th2;
            z3 = false;
        } catch (Throwable th5) {
            th = th5;
        }
        this.coldStartChromeMountedInMutation = z3;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            this.session.z();
            Result.m4889constructorimpl(Unit.INSTANCE);
            throw th;
        } catch (Throwable th6) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th6));
            throw th;
        }
    }

    public final VpBindMode i0(TemplatePreviewFrame frame, VpBindMode mode) {
        if (!frame.getIsMultiImage() || mode != VpBindMode.LIVE_MASK) {
            return mode;
        }
        hnp.g(this.logTag, "vp_preview multi downgrade LIVE_MASK->BAKED page=" + frame.getPageId());
        return VpBindMode.BAKED_PATH;
    }

    public final Object i1(TemplateVpPreviewScene templateVpPreviewScene, TemplateImageItem templateImageItem, TemplatePreviewFrame templatePreviewFrame, int i, boolean z, int i2, int i3, Continuation<? super Boolean> continuation) {
        int i4 = c.$EnumSwitchMapping$0[templateVpPreviewScene.ordinal()];
        if (i4 == 1) {
            return h1(templatePreviewFrame, i, continuation);
        }
        if (i4 == 2) {
            return templateImageItem == null ? Boxing.boxBoolean(false) : TemplateSlotPreviewPipeline.a.i(this.session, templateImageItem, templatePreviewFrame, this.logTag, z, i2, i3, continuation);
        }
        if (i4 == 3) {
            return Boxing.boxBoolean(true);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final TemplatePreviewFrame j0(TemplatePreviewFrame frame) {
        TemplatePreviewFrame templatePreviewFrame = this.boundFrame;
        if (templatePreviewFrame != null) {
            if (!Intrinsics.areEqual(templatePreviewFrame.getPageId(), frame.getPageId())) {
                templatePreviewFrame = null;
            }
            if (templatePreviewFrame != null) {
                return templatePreviewFrame;
            }
        }
        return frame;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j1(TemplatePreviewFrame templatePreviewFrame, int i, Continuation<? super Unit> continuation) {
        TemplateVpPageBinder$renderWithGlGate$1 templateVpPageBinder$renderWithGlGate$1;
        TemplatePreviewGlGate.Priority priority;
        TemplatePreviewFrame templatePreviewFrame2;
        int i2;
        if (continuation instanceof TemplateVpPageBinder$renderWithGlGate$1) {
            templateVpPageBinder$renderWithGlGate$1 = (TemplateVpPageBinder$renderWithGlGate$1) continuation;
            int i3 = templateVpPageBinder$renderWithGlGate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$renderWithGlGate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$renderWithGlGate$1 = new TemplateVpPageBinder$renderWithGlGate$1(this, continuation);
            }
        }
        Object obj = templateVpPageBinder$renderWithGlGate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateVpPageBinder$renderWithGlGate$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            priority = this.active ? TemplatePreviewGlGate.Priority.VP_VISIBLE : TemplatePreviewGlGate.Priority.VP_OFFSCREEN;
            TemplatePreviewGlGate templatePreviewGlGate = TemplatePreviewGlGate.a;
            String str = "vpRender_" + templatePreviewFrame.getPageId();
            TemplateVpPageBinder$renderWithGlGate$2 templateVpPageBinder$renderWithGlGate$2 = new TemplateVpPageBinder$renderWithGlGate$2(this, templatePreviewFrame, i, null);
            templateVpPageBinder$renderWithGlGate$1.L$0 = templatePreviewFrame;
            templateVpPageBinder$renderWithGlGate$1.L$1 = SpillingKt.nullOutSpilledVariable(priority);
            templateVpPageBinder$renderWithGlGate$1.I$0 = i;
            templateVpPageBinder$renderWithGlGate$1.label = 1;
            if (templatePreviewGlGate.d(str, priority, templateVpPageBinder$renderWithGlGate$2, templateVpPageBinder$renderWithGlGate$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = templateVpPageBinder$renderWithGlGate$1.I$0;
            templatePreviewFrame2 = (TemplatePreviewFrame) templateVpPageBinder$renderWithGlGate$1.L$0;
            ResultKt.throwOnFailure(obj);
            q0(templatePreviewFrame2, i2);
            o0();
            return Unit.INSTANCE;
        }
        i = templateVpPageBinder$renderWithGlGate$1.I$0;
        TemplatePreviewGlGate.Priority priority2 = (TemplatePreviewGlGate.Priority) templateVpPageBinder$renderWithGlGate$1.L$1;
        TemplatePreviewFrame templatePreviewFrame3 = (TemplatePreviewFrame) templateVpPageBinder$renderWithGlGate$1.L$0;
        ResultKt.throwOnFailure(obj);
        priority = priority2;
        templatePreviewFrame = templatePreviewFrame3;
        if (i != this.bindGeneration) {
            return Unit.INSTANCE;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        TemplateVpPageBinder$renderWithGlGate$3 templateVpPageBinder$renderWithGlGate$3 = new TemplateVpPageBinder$renderWithGlGate$3(i, this, templatePreviewFrame, null);
        templateVpPageBinder$renderWithGlGate$1.L$0 = templatePreviewFrame;
        templateVpPageBinder$renderWithGlGate$1.L$1 = SpillingKt.nullOutSpilledVariable(priority);
        templateVpPageBinder$renderWithGlGate$1.I$0 = i;
        templateVpPageBinder$renderWithGlGate$1.label = 2;
        if (BuildersKt.withContext(main, templateVpPageBinder$renderWithGlGate$3, templateVpPageBinder$renderWithGlGate$1) != coroutine_suspended) {
            int i5 = i;
            templatePreviewFrame2 = templatePreviewFrame;
            i2 = i5;
            q0(templatePreviewFrame2, i2);
            o0();
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void k0(TemplatePreviewFrame frame, VpBindMode mode, String reason) {
        Job job = this.bindJob;
        if (job != null && job.isActive()) {
            if (C1(frame, reason)) {
                u1(frame);
                return;
            }
            this.pendingPreviewAfterBindFrame = frame;
            this.pendingPreviewAfterBindMode = mode;
            this.pendingPreviewAfterBindReason = reason;
            hnp.a(this.logTag, "vp_preview enqueuePreviewRender deferred bindInFlight page=" + frame.getPageId());
            return;
        }
        if (mode == VpBindMode.LIVE_MASK) {
            VpLiveRecomposeTracker vpLiveRecomposeTracker = VpLiveRecomposeTracker.a;
            vpLiveRecomposeTracker.e(vpLiveRecomposeTracker.i(frame.getPageId()));
        }
        int i = this.bindGeneration + 1;
        this.bindGeneration = i;
        hnp.a(this.logTag, "vp_preview enqueuePreviewRender page=" + frame.getPageId() + " mode=" + mode + " gen=" + i);
        if (Intrinsics.areEqual(reason, "videoSave")) {
            this.videoSaveOverlayRebuildInFlight = true;
        }
        E1();
        this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$enqueuePreviewRender$1(this, frame, i, null), 3, null);
    }

    public final boolean k1(TemplatePreviewFrame frame, String reason) {
        if (!Intrinsics.areEqual(this.pendingFirstFrameReplayPageId, frame.getPageId()) || !this.session.f()) {
            return false;
        }
        Job job = this.bindJob;
        if (job != null && job.isActive()) {
            hnp.a(this.logTag, "vp_preview cancel stale bindJob for surfaceReadyReplay page=" + frame.getPageId() + " reason=" + reason);
            Job job2 = this.bindJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.bindJob = null;
        }
        if ((frame.getIsMultiImage() ? TemplateVpPreviewScene.IMAGE_STATIC : INSTANCE.b((TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e()), this.logTag)) != TemplateVpPreviewScene.VIDEO && (this.bindMode == VpBindMode.LIVE_MASK || VpLiveRecomposeTracker.a.d())) {
            hnp.a(this.logTag, "vp_preview skip surfaceReadyReplay liveMask/frameSelection page=" + frame.getPageId() + " reason=" + reason + " mode=" + this.bindMode);
            this.pendingFirstFrameReplayPageId = null;
            l0(this, frame, this.bindMode, null, 4, null);
            return true;
        }
        this.pendingFirstFrameReplayPageId = null;
        this.pendingRecreateAfterRecycle = false;
        this.renderCompletedForBind = false;
        int i = this.bindGeneration + 1;
        this.bindGeneration = i;
        hnp.a(this.logTag, "vp_preview surfaceReadyReplay page=" + frame.getPageId() + " reason=" + reason + " gen=" + i);
        this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$replayPendingFirstFrameIfNeeded$1(this, frame, i, null), 3, null);
        return true;
    }

    public final boolean l1() {
        return !this.session.i() || this.pendingRecreateAfterRecycle;
    }

    public final void m0(TemplatePreviewFrame frame, int generation, TemplateVpPreviewScene scene) {
        String sourceUri;
        if (generation != this.bindGeneration) {
            return;
        }
        if (!this.session.f()) {
            this.pendingFirstFrameReplayPageId = frame.getPageId();
            this.pendingRecreateAfterRecycle = true;
            this.renderCompletedForBind = false;
            x1("finishRenderPassNotReady");
            return;
        }
        this.lastRenderedPageId = frame.getPageId();
        this.lastRenderedScene = scene;
        this.pendingFirstFrameReplayPageId = null;
        i iVar = this.callbacks;
        if (iVar == null) {
            return;
        }
        boolean z = iVar.y() != -1 && iVar.y() == iVar.t();
        this.active = z;
        hnp.a(this.logTag, "vp_preview render done page=" + frame.getPageId() + " isCurrentPage=" + z + " adapterPos=" + iVar.y() + " selectedPage=" + iVar.t() + " scene=" + scene);
        if (this.session.O()) {
            hnp.a(this.logTag, "vp_preview finishRenderPass lifecycle deferred coldStartHold page=" + frame.getPageId());
        } else {
            iVar.l(scene, z, frame);
        }
        if (scene != TemplateVpPreviewScene.EMPTY) {
            this.pendingRecreateAfterRecycle = false;
            this.renderCompletedForBind = true;
            List<TemplateImageItem> listE = frame.e();
            ArrayList arrayList = new ArrayList();
            for (TemplateImageItem templateImageItem : listE) {
                String widgetId = templateImageItem.getWidgetId();
                Pair pair = widgetId == null ? null : TuplesKt.to(widgetId, Long.valueOf(templateImageItem.getEditVersion()));
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            this.lastRenderedSlotEditVersions = MapsKt.toMap(arrayList);
            List<TemplateImageItem> listE2 = frame.e();
            ArrayList arrayList2 = new ArrayList();
            for (TemplateImageItem templateImageItem2 : listE2) {
                String widgetId2 = templateImageItem2.getWidgetId();
                Pair pair2 = widgetId2 == null ? null : TuplesKt.to(widgetId2, Boolean.valueOf((!templateImageItem2.isVideoSlot() || (sourceUri = templateImageItem2.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) ? false : true));
                if (pair2 != null) {
                    arrayList2.add(pair2);
                }
            }
            this.lastRenderedSlotHadVideo = MapsKt.toMap(arrayList2);
            h0(frame);
            g0(frame);
            this.videoSaveOverlayRebuildInFlight = false;
        }
        if (scene == TemplateVpPreviewScene.VIDEO || (scene == TemplateVpPreviewScene.IMAGE_STATIC && dzm.a(frame))) {
            iVar.j(frame);
        }
        this.lastOverlayFrame = j0(frame);
        VpBindMode vpBindMode = this.bindMode;
        VpBindMode vpBindMode2 = VpBindMode.LIVE_MASK;
        if (vpBindMode == vpBindMode2 || VpLiveRecomposeTracker.a.d()) {
            VpLiveRecomposeTracker vpLiveRecomposeTracker = VpLiveRecomposeTracker.a;
            vpLiveRecomposeTracker.f(vpLiveRecomposeTracker.i(frame.getPageId()), this.bindMode == vpBindMode2, Long.valueOf(com.heytap.health.watchface.business.creation.category.template.preview.g.a.e(frame)));
        }
        n0(frame);
    }

    public final VpOverlayRefreshPlan m1(TemplatePreviewFrame previous, TemplatePreviewFrame current) {
        ChromeRefreshDecision chromeRefreshDecisionN = pyd.a.n(previous, current);
        if (chromeRefreshDecisionN.getStageRebuild()) {
            return chromeRefreshDecisionN.getPlan();
        }
        Set<String> setG = chromeRefreshDecisionN.getPlan().g();
        if (setG == null && chromeRefreshDecisionN.getPlan().getTopOverlays()) {
            hnp.a(this.logTag, "vp_preview topOverlayRefresh all page=" + current.getPageId());
        } else {
            Set<String> set = setG;
            if (set != null && !set.isEmpty()) {
                hnp.a(this.logTag, "vp_preview topOverlayRefresh keys=" + setG + " page=" + current.getPageId());
            }
        }
        return chromeRefreshDecisionN.getPlan();
    }

    public final void n0(TemplatePreviewFrame frame) {
        TemplatePreviewFrame templatePreviewFrameJ0 = j0(frame);
        if (!this.session.O()) {
            if (!this.pendingOverlayRefresh || !d0()) {
                w1(this, templatePreviewFrameJ0, "finishRenderPass", B1(templatePreviewFrameJ0, "finishRenderPass"), null, 8, null);
                return;
            }
            hnp.a(this.logTag, "vp_preview flush pending overlay refresh page=" + templatePreviewFrameJ0.getPageId());
            this.pendingOverlayRefresh = false;
            w1(this, templatePreviewFrameJ0, "flushPendingOverlayRefresh", false, this.pendingOverlayRefreshPlan, 4, null);
            return;
        }
        if (this.coldStartChromeMountedInMutation) {
            hnp.a(this.logTag, "vp_preview finishRenderPass overlay settle skip chromeInMutation page=" + templatePreviewFrameJ0.getPageId());
            return;
        }
        this.pendingColdStartChromeSettle = true;
        hnp.a(this.logTag, "vp_preview finishRenderPass overlay settle deferred coldStartHold page=" + templatePreviewFrameJ0.getPageId());
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0101, code lost:
    
        if (r0.A(r4, r1, r10) == r5) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n1(TemplateImageItem templateImageItem, int i, int i2, Continuation<? super Boolean> continuation) {
        TemplateVpPageBinder$restoreWindowAfterLiveMaskChange$1 templateVpPageBinder$restoreWindowAfterLiveMaskChange$1;
        TemplateImageItem templateImageItem2;
        int i3;
        FrameLayout previewHost;
        int i4 = i;
        if (continuation instanceof TemplateVpPageBinder$restoreWindowAfterLiveMaskChange$1) {
            templateVpPageBinder$restoreWindowAfterLiveMaskChange$1 = (TemplateVpPageBinder$restoreWindowAfterLiveMaskChange$1) continuation;
            int i5 = templateVpPageBinder$restoreWindowAfterLiveMaskChange$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                templateVpPageBinder$restoreWindowAfterLiveMaskChange$1.label = i5 - Integer.MIN_VALUE;
            } else {
                templateVpPageBinder$restoreWindowAfterLiveMaskChange$1 = new TemplateVpPageBinder$restoreWindowAfterLiveMaskChange$1(this, continuation);
            }
        }
        TemplateVpPageBinder$restoreWindowAfterLiveMaskChange$1 templateVpPageBinder$restoreWindowAfterLiveMaskChange$12 = templateVpPageBinder$restoreWindowAfterLiveMaskChange$1;
        Object objF0 = templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objF0);
            if (i4 <= 0 || i2 <= 0) {
                this.session.O0();
                return Boxing.boxBoolean(false);
            }
            if (!erm.a.E(templateImageItem)) {
                this.session.O0();
                return Boxing.boxBoolean(false);
            }
            a aVar = this.session;
            boolean zIsVideoSlot = templateImageItem.isVideoSlot();
            templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.L$0 = templateImageItem;
            templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.I$0 = i4;
            templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.I$1 = i2;
            templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.label = 1;
            objF0 = a.F0(aVar, zIsVideoSlot, 0L, templateVpPageBinder$restoreWindowAfterLiveMaskChange$12, 2, null);
            if (objF0 != coroutine_suspended) {
                templateImageItem2 = templateImageItem;
                i3 = i2;
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF0);
            return Boxing.boxBoolean(true);
        }
        int i7 = templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.I$1;
        i4 = templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.I$0;
        TemplateImageItem templateImageItem3 = (TemplateImageItem) templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.L$0;
        ResultKt.throwOnFailure(objF0);
        i3 = i7;
        templateImageItem2 = templateImageItem3;
        int i8 = i4;
        if (!((Boolean) objF0).booleanValue()) {
            hnp.g(this.logTag, "vp_preview restoreWindowAfterLiveMask notReady widgetId=" + templateImageItem2.getWidgetId());
            this.session.O0();
            return Boxing.boxBoolean(false);
        }
        erm ermVar = erm.a;
        i iVar = this.callbacks;
        ic4 ic4VarV = erm.v(ermVar, templateImageItem2, i8, i3, null, (iVar == null || (previewHost = iVar.getPreviewHost()) == null) ? null : previewHost.getContext(), 8, null);
        a aVar2 = this.session;
        boolean zIsVideoSlot2 = templateImageItem2.isVideoSlot();
        templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
        templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.L$1 = SpillingKt.nullOutSpilledVariable(ic4VarV);
        templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.I$0 = i8;
        templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.I$1 = i3;
        templateVpPageBinder$restoreWindowAfterLiveMaskChange$12.label = 2;
    }

    public final void o0() {
        if (this.pendingPreviewAfterBindFrame == null) {
            return;
        }
        Job job = this.bindJob;
        if (job == null || !job.isActive()) {
            p0();
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain(), null, new TemplateVpPageBinder$flushPendingPreviewAfterBind$1(this, null), 2, null);
        }
    }

    public final void o1(String reason) {
        TemplatePreviewFrame templatePreviewFrame = this.boundFrame;
        if (templatePreviewFrame == null) {
            return;
        }
        E1();
        if (this.active && !k1(templatePreviewFrame, reason)) {
            if (this.pendingRecreateAfterRecycle || !this.renderCompletedForBind) {
                Job job = this.bindJob;
                if (job != null && job.isActive()) {
                    if (!A1()) {
                        hnp.a(this.logTag, "vp_preview compose resume skipped renderInFlight page=" + templatePreviewFrame.getPageId() + " reason=" + reason);
                        return;
                    }
                    hnp.a(this.logTag, "vp_preview compose resume cancel stale inFlight page=" + templatePreviewFrame.getPageId() + " reason=" + reason);
                    Job job2 = this.bindJob;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    this.bindJob = null;
                }
                if (this.session.f()) {
                    if (l1()) {
                        hnp.a(this.logTag, "vp_preview compose resume recreate page=" + templatePreviewFrame.getPageId() + " reason=" + reason);
                        a1(templatePreviewFrame, this.bindMode);
                        return;
                    }
                    hnp.a(this.logTag, "vp_preview surface ready resume page=" + templatePreviewFrame.getPageId() + " reason=" + reason);
                    this.pendingRecreateAfterRecycle = false;
                    e0();
                    int i = this.bindGeneration + 1;
                    this.bindGeneration = i;
                    this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$resumeComposeIfNeeded$1(this, templatePreviewFrame, i, null), 3, null);
                }
            }
        }
    }

    public final void p0() {
        VpBindMode vpBindMode;
        TemplatePreviewFrame templatePreviewFrame = this.pendingPreviewAfterBindFrame;
        if (templatePreviewFrame == null || (vpBindMode = this.pendingPreviewAfterBindMode) == null) {
            return;
        }
        String str = this.pendingPreviewAfterBindReason;
        if (StringsKt.isBlank(str)) {
            str = "deferredAfterBind";
        }
        this.pendingPreviewAfterBindFrame = null;
        this.pendingPreviewAfterBindMode = null;
        this.pendingPreviewAfterBindReason = "";
        hnp.a(this.logTag, "vp_preview flushDeferredPreview page=" + templatePreviewFrame.getPageId() + " reason=" + str);
        k0(templatePreviewFrame, vpBindMode, str);
    }

    public final void p1(TemplatePreviewFrame frame, String reason, int generation, i cb) {
        if (generation == this.bindGeneration && this.active) {
            TemplateVpPreviewScene templateVpPreviewScene = this.lastRenderedScene;
            TemplateVpPreviewScene templateVpPreviewScene2 = TemplateVpPreviewScene.VIDEO;
            if (templateVpPreviewScene == templateVpPreviewScene2 && W.contains(reason)) {
                hnp.a(this.logTag, "vp_preview resumeVideoAfterOverlays page=" + frame.getPageId() + " reason=" + reason + " topOverlays=" + frame.m().size());
                cb.l(templateVpPreviewScene2, true, frame);
            }
        }
    }

    public final void q0(TemplatePreviewFrame frame, int generation) {
        if (this.pendingVideoSaveSlotRebuild) {
            this.pendingVideoSaveSlotRebuild = false;
            TemplatePreviewFrame templatePreviewFrame = this.pendingVideoSaveFrame;
            if (templatePreviewFrame != null || (templatePreviewFrame = this.boundFrame) != null) {
                frame = templatePreviewFrame;
            }
            this.pendingVideoSaveFrame = null;
            this.boundFrame = frame;
            if (!D0(frame)) {
                hnp.a(this.logTag, "vp_preview videoSave slotRebuild flush skip upToDate page=" + frame.getPageId() + " gen=" + generation);
                return;
            }
            hnp.a(this.logTag, "vp_preview videoSave slotRebuild flushAfterBind page=" + frame.getPageId() + " gen=" + generation);
            I0(frame, "videoSaveCoalesced", generation);
        }
    }

    public final void q1(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.boundFrame = frame;
        this.active = true;
        i iVar = this.callbacks;
        if (iVar == null) {
            return;
        }
        boolean z = !frame.e().isEmpty() || (frame.getIsMultiImage() && !frame.d().isEmpty());
        iVar.getPreviewHost().setVisibility(z && dzm.a(frame) ? 0 : 8);
        if (!z) {
            iVar.q();
            return;
        }
        if (!this.session.G0() || !Intrinsics.areEqual(this.lastRenderedPageId, frame.getPageId()) || l1()) {
            hnp.a(this.logTag, "vp_preview resumeSelected recreate page=" + frame.getPageId() + " mode=" + this.bindMode + " attached=" + this.session.G0() + " pendingRecycle=" + this.pendingRecreateAfterRecycle + " gpuAlive=" + this.session.i() + " renderDone=" + this.renderCompletedForBind);
            a1(frame, this.bindMode);
            return;
        }
        if (this.pendingRecreateAfterRecycle || !this.renderCompletedForBind) {
            o1("resumeSelectedPage");
            Job job = this.bindJob;
            if (job != null && job.isActive()) {
                return;
            }
        }
        Job job2 = this.bindJob;
        if (((job2 == null || !job2.isActive()) && !this.liveMaskPresentationMutationInFlight) || !(this.videoSaveOverlayRebuildInFlight || this.pendingVideoSaveSlotRebuild || this.bindMode == VpBindMode.LIVE_MASK || VpLiveRecomposeTracker.a.d())) {
            Job job3 = this.bindJob;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            int i = this.bindGeneration + 1;
            this.bindGeneration = i;
            this.bindJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$resumeSelectedPage$1(this, i, frame, null), 3, null);
            return;
        }
        hnp.a(this.logTag, "vp_preview resumeSelected defer bindInFlight page=" + frame.getPageId() + " videoSave=" + this.videoSaveOverlayRebuildInFlight + " pendingSlotRebuild=" + this.pendingVideoSaveSlotRebuild + " mode=" + this.bindMode + " frameSelection=" + VpLiveRecomposeTracker.a.d() + " liveMask=" + this.liveMaskPresentationMutationInFlight);
    }

    /* renamed from: r0, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    public final void r1(TemplatePreviewFrame frame, int generation) {
        if (generation != this.bindGeneration) {
            return;
        }
        if (this.pendingRecreateAfterRecycle || !this.session.f()) {
            hnp.a(this.logTag, "vp_preview videoSave overlayDone surfaceRecover page=" + frame.getPageId() + " pendingRecycle=" + this.pendingRecreateAfterRecycle + " ready=" + this.session.f());
            if (!this.session.f()) {
                this.pendingFirstFrameReplayPageId = frame.getPageId();
            }
            o1("videoSaveOverlayDone");
        }
    }

    /* renamed from: s0, reason: from getter */
    public final int getBindGeneration() {
        return this.bindGeneration;
    }

    public final void s1(TemplatePreviewFrame frame, int generation, TemplateVpPreviewScene scene) {
        if (scene != TemplateVpPreviewScene.VIDEO) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.lastComposeFailureRecreateAtMs < 300) {
            hnp.a(this.logTag, "vp_preview composeFailure recreate debounced page=" + frame.getPageId());
            return;
        }
        Job job = this.bindJob;
        if (job == null || !job.isActive()) {
            this.lastComposeFailureRecreateAtMs = jElapsedRealtime;
            hnp.g(this.logTag, "vp_preview composeFailure recreate page=" + frame.getPageId() + " scene=" + scene);
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain(), null, new TemplateVpPageBinder$scheduleComposeFailureRecreateIfNeeded$1(generation, this, frame, null), 2, null);
        }
    }

    @NotNull
    /* renamed from: t0, reason: from getter */
    public final VpBindMode getBindMode() {
        return this.bindMode;
    }

    public final void t1(TemplatePreviewFrame frame, String reason, VpOverlayRefreshPlan refreshPlan) {
        Job job = this.bindJob;
        if (job == null || !job.isActive() || this.renderCompletedForBind) {
            w1(this, frame, reason, false, refreshPlan, 4, null);
            return;
        }
        hnp.a(this.logTag, "vp_preview refreshOverlays pending mainTrackInFlight page=" + frame.getPageId());
    }

    @Nullable
    /* renamed from: u0, reason: from getter */
    public final TemplateVpPreviewScene getLastRenderedScene() {
        return this.lastRenderedScene;
    }

    public final void u1(TemplatePreviewFrame frame) {
        this.pendingVideoSaveSlotRebuild = true;
        this.pendingVideoSaveFrame = frame;
        this.boundFrame = frame;
        hnp.a(this.logTag, "vp_preview videoSave slotRebuild coalesce bindInFlight page=" + frame.getPageId());
    }

    public final boolean v0() {
        return this.pendingRecreateAfterRecycle;
    }

    public final void v1(TemplatePreviewFrame frame, String reason, boolean preserveMultiSlotOverlays, VpOverlayRefreshPlan refreshPlan) {
        TemplatePreviewFrame templatePreviewFrameJ0 = j0(frame);
        if (VpLiveRecomposeTracker.a.d() && dzm.a(templatePreviewFrameJ0) && U.contains(reason)) {
            hnp.a(this.logTag, "vp_preview reapplyOverlays skip frameSelection page=" + templatePreviewFrameJ0.getPageId() + " reason=" + reason);
            return;
        }
        Job job = this.bindJob;
        boolean z = false;
        boolean z2 = job != null && job.isActive();
        if (z2 && !V.contains(reason)) {
            z = true;
        }
        if (!this.videoSaveOverlayRebuildInFlight && !z) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1(this, this.bindGeneration, templatePreviewFrameJ0, reason, preserveMultiSlotOverlays, refreshPlan, null), 3, null);
            return;
        }
        this.pendingOverlayRefresh = true;
        hnp.a(this.logTag, "vp_preview reapplyOverlays defer page=" + templatePreviewFrameJ0.getPageId() + " reason=" + reason + " videoSave=" + this.videoSaveOverlayRebuildInFlight + " bindInFlight=" + z2);
    }

    /* renamed from: w0, reason: from getter */
    public final boolean getRenderCompletedForBind() {
        return this.renderCompletedForBind;
    }

    public final boolean x0() {
        return this.renderCompletedForBind;
    }

    public final void x1(String trigger) {
        if (this.boundFrame != null && this.active) {
            Job job = this.surfaceReplayFallbackJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.surfaceReplayFallbackJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpPageBinder$scheduleSurfaceReplayFallback$1(this, trigger, null), 3, null);
        }
    }

    public final boolean y0(TemplatePreviewFrame frame) {
        String widgetId;
        if (this.lastRenderedSlotEditVersions.isEmpty()) {
            return false;
        }
        List<TemplateImageItem> listE = frame.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        for (TemplateImageItem templateImageItem : listE) {
            if (!templateImageItem.isVideoSlot() && (widgetId = templateImageItem.getWidgetId()) != null) {
                Long l = this.lastRenderedSlotEditVersions.get(widgetId);
                long editVersion = templateImageItem.getEditVersion();
                if (l == null || l.longValue() != editVersion) {
                    return true;
                }
                String strL = stm.a.l(templateImageItem);
                if (strL == null) {
                    strL = "";
                }
                if (!Intrinsics.areEqual(this.lastRenderedImageSlotPaths.get(widgetId), strL)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void y1(@NotNull i callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.callbacks = callbacks;
    }

    public final boolean z0(TemplatePreviewFrame frame) {
        String sourceUri;
        if (this.lastRenderedSlotHadVideo.isEmpty() && this.lastRenderedSlotEditVersions.isEmpty()) {
            return dzm.a(frame);
        }
        List<TemplateImageItem> listE = frame.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        for (TemplateImageItem templateImageItem : listE) {
            String widgetId = templateImageItem.getWidgetId();
            if (widgetId != null && templateImageItem.isVideoSlot() && (sourceUri = templateImageItem.getSourceUri()) != null && !StringsKt.isBlank(sourceUri) && !Intrinsics.areEqual(this.lastRenderedSlotHadVideo.get(widgetId), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final void z1() {
        if (this.coldStartChromeMountedInMutation) {
            this.coldStartChromeMountedInMutation = false;
            this.pendingColdStartChromeSettle = false;
            String str = this.logTag;
            TemplatePreviewFrame templatePreviewFrame = this.boundFrame;
            hnp.a(str, "vp_preview settleOverlaysAfterColdStartPresented skip chromeInMutation page=" + (templatePreviewFrame != null ? templatePreviewFrame.getPageId() : null));
            return;
        }
        if (this.pendingColdStartChromeSettle) {
            this.pendingColdStartChromeSettle = false;
            TemplatePreviewFrame templatePreviewFrame2 = this.boundFrame;
            if (templatePreviewFrame2 != null && d0()) {
                hnp.a(this.logTag, "vp_preview settleOverlaysAfterColdStartPresented page=" + templatePreviewFrame2.getPageId());
                w1(this, templatePreviewFrame2, "coldStartPresentedSettle", B1(templatePreviewFrame2, "coldStartPresentedSettle"), null, 8, null);
            }
        }
    }
}
