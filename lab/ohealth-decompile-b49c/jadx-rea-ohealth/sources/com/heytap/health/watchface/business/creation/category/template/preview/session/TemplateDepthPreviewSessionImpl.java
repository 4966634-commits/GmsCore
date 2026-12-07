package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateSlotExportPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoEditorHost;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.StaticPreviewBindLayers;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i1n;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.mpm;
import com.oplus.aiunit.vision.nwe;
import com.oplus.aiunit.vision.nxe;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.s1n;
import com.oplus.aiunit.vision.xgo;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u008a\u0001\u0010\u001c\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J/\u0010$\u001a\u00020\u00142\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0014H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0014H\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\u0014H\u0016¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u00020\u0014H\u0016¢\u0006\u0004\b7\u00104J\u0017\u00109\u001a\u00020\u00142\u0006\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0014H\u0016¢\u0006\u0004\b;\u00104J\u000f\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010=J\u0018\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u00020>H\u0096@¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u0010=J\u000f\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010=J\u000f\u0010D\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010=J\u000f\u0010E\u001a\u00020\rH\u0016¢\u0006\u0004\bE\u0010=J5\u0010H\u001a\u00020\u00142\u0006\u0010F\u001a\u00020*2\u001c\u0010G\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0016H\u0016¢\u0006\u0004\bH\u0010IJ'\u0010O\u001a\u00020\u00142\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\r2\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00142\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0014H\u0016¢\u0006\u0004\bV\u00104J\u001f\u0010W\u001a\u00020\u00142\u0006\u0010K\u001a\u00020J2\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u00142\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bY\u0010RJ\u001f\u0010[\u001a\u00020\u00142\u0006\u0010K\u001a\u00020J2\u0006\u0010Z\u001a\u00020MH\u0016¢\u0006\u0004\b[\u0010XJ\u0017\u0010\\\u001a\u00020\u00142\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\b\\\u0010RJ'\u0010^\u001a\u00020\u00142\u0006\u0010K\u001a\u00020J2\u0006\u0010Z\u001a\u00020M2\u0006\u0010]\u001a\u00020\u0010H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00142\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\b`\u0010RJ\u0019\u0010a\u001a\u0004\u0018\u00010\u00102\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\r2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0014H\u0016¢\u0006\u0004\be\u00104J\u000f\u0010f\u001a\u00020\u0014H\u0016¢\u0006\u0004\bf\u00104J\u000f\u0010g\u001a\u00020\rH\u0016¢\u0006\u0004\bg\u0010=J\u000f\u0010h\u001a\u00020\rH\u0016¢\u0006\u0004\bh\u0010=J\u000f\u0010i\u001a\u00020\rH\u0016¢\u0006\u0004\bi\u0010=J\u0017\u0010j\u001a\u00020\r2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bj\u0010dJ\u000f\u0010k\u001a\u00020\rH\u0016¢\u0006\u0004\bk\u0010=J\u000f\u0010l\u001a\u00020\rH\u0016¢\u0006\u0004\bl\u0010=J\u000f\u0010m\u001a\u00020\rH\u0016¢\u0006\u0004\bm\u0010=J\u000f\u0010n\u001a\u00020\rH\u0016¢\u0006\u0004\bn\u0010=J\u000f\u0010o\u001a\u00020\u0014H\u0016¢\u0006\u0004\bo\u00104J\u000f\u0010p\u001a\u00020\u0014H\u0016¢\u0006\u0004\bp\u00104J\u000f\u0010q\u001a\u00020\u0014H\u0016¢\u0006\u0004\bq\u00104J\u000f\u0010r\u001a\u00020\u0014H\u0016¢\u0006\u0004\br\u00104J\u000f\u0010s\u001a\u00020\rH\u0016¢\u0006\u0004\bs\u0010=J\u0017\u0010u\u001a\u00020\u00142\u0006\u0010t\u001a\u00020\rH\u0016¢\u0006\u0004\bu\u0010:J\u000f\u0010v\u001a\u00020*H\u0016¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u00020\r2\u0006\u0010F\u001a\u00020*H\u0016¢\u0006\u0004\bx\u0010yJ\u001f\u0010|\u001a\u00020\u00142\u0006\u0010z\u001a\u00020\r2\u0006\u0010{\u001a\u00020\rH\u0016¢\u0006\u0004\b|\u0010UJ\u0018\u0010}\u001a\u00020\r2\u0006\u0010?\u001a\u00020>H\u0096@¢\u0006\u0004\b}\u0010AJ\u000f\u0010~\u001a\u00020\u0014H\u0016¢\u0006\u0004\b~\u00104J\u0018\u0010\u007f\u001a\u00020\r2\u0006\u0010?\u001a\u00020>H\u0096@¢\u0006\u0004\b\u007f\u0010AJs\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0007\u0010\u0082\u0001\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0083\u0001\u001a\u00020*2\u0007\u0010\u0084\u0001\u001a\u00020*2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J7\u0010\u008a\u0001\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0007\u0010\u0088\u0001\u001a\u00020*2\u0007\u0010\u0089\u0001\u001a\u00020*H\u0096@¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001JE\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u0083\u0001\u001a\u00020*2\u0007\u0010\u0084\u0001\u001a\u00020*2\u0007\u0010\u0082\u0001\u001a\u00020\u00102\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J;\u0010\u0090\u0001\u001a\u00020\u00142\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u0083\u0001\u001a\u00020*2\u0007\u0010\u0084\u0001\u001a\u00020*2\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0096@¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J9\u0010\u0096\u0001\u001a\u00020\r2\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u0094\u0001\u001a\u00020*2\u0007\u0010\u0095\u0001\u001a\u00020*H\u0096@¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001Ja\u0010 \u0001\u001a\u00020\r2\u0006\u0010]\u001a\u00020\u00102\u0007\u0010\u0098\u0001\u001a\u00020\u00102\u0007\u0010\u0099\u0001\u001a\u00020\r2\u0007\u0010\u009a\u0001\u001a\u00020*2\u0007\u0010\u009b\u0001\u001a\u00020\r2\u0007\u0010\u009c\u0001\u001a\u00020\r2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\r\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096@¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0013\u0010¢\u0001\u001a\u00020\u0014H\u0096@¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0013\u0010¤\u0001\u001a\u00020\u0014H\u0096@¢\u0006\u0006\b¤\u0001\u0010£\u0001J\u0011\u0010¥\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¥\u0001\u00104J\u001a\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140¦\u0001H\u0096@¢\u0006\u0006\b§\u0001\u0010£\u0001J\u0011\u0010¨\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¨\u0001\u00104J\u0011\u0010©\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b©\u0001\u0010=J\u001a\u0010«\u0001\u001a\u00020\u00142\u0007\u0010ª\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b«\u0001\u0010:J\u0011\u0010¬\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¬\u0001\u00104J\u0013\u0010\u00ad\u0001\u001a\u00020\u0014H\u0096@¢\u0006\u0006\b\u00ad\u0001\u0010£\u0001J\u0011\u0010®\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b®\u0001\u00104J\u0013\u0010¯\u0001\u001a\u00020\u0014H\u0096@¢\u0006\u0006\b¯\u0001\u0010£\u0001J\u0011\u0010°\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b°\u0001\u00104J\u0011\u0010±\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b±\u0001\u0010=J\u0011\u0010²\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b²\u0001\u00104J\u0011\u0010³\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b³\u0001\u0010=J\u001d\u0010¶\u0001\u001a\u00030µ\u00012\u0007\u00100\u001a\u00030´\u0001H\u0096@¢\u0006\u0006\b¶\u0001\u0010·\u0001J$\u0010º\u0001\u001a\u00020\r2\u0007\u0010¸\u0001\u001a\u00020\r2\u0007\u0010¹\u0001\u001a\u00020\rH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0011\u0010¼\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b¼\u0001\u0010=J\u001b\u0010¾\u0001\u001a\u00020\r2\u0007\u0010½\u0001\u001a\u00020\rH\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001d\u0010Á\u0001\u001a\u00020\u00142\b\u0010À\u0001\u001a\u00030\u008e\u0001H\u0096@¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J&\u0010Å\u0001\u001a\u00020\u00142\u0007\u0010Ã\u0001\u001a\u00020\r2\b\u0010Ä\u0001\u001a\u00030\u008e\u0001H\u0096@¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J$\u0010Ç\u0001\u001a\u00020\r2\u0007\u0010Ã\u0001\u001a\u00020\r2\u0006\u0010?\u001a\u00020>H\u0096@¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0011\u0010É\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÉ\u0001\u00104J4\u0010Î\u0001\u001a\u00020\u00142\t\u0010Ê\u0001\u001a\u0004\u0018\u00010\n2\t\u0010Ë\u0001\u001a\u0004\u0018\u00010\n2\n\u0010Í\u0001\u001a\u0005\u0018\u00010Ì\u0001H\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001c\u0010Ò\u0001\u001a\u00020\u00142\b\u0010Ñ\u0001\u001a\u00030Ð\u0001H\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0011\u0010Ô\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÔ\u0001\u00104J%\u0010×\u0001\u001a\u00020\u00142\u0007\u0010Õ\u0001\u001a\u00020*2\u0007\u0010Ö\u0001\u001a\u00020*H\u0096@¢\u0006\u0006\b×\u0001\u0010Ø\u0001J$\u0010Û\u0001\u001a\u00020\u00142\u0007\u0010Ù\u0001\u001a\u00020\u00102\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u001b\u0010Ý\u0001\u001a\u00020\u00142\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u001b\u0010ß\u0001\u001a\u00020\u00142\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bß\u0001\u0010Þ\u0001J\u001b\u0010à\u0001\u001a\u00020\u00142\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bà\u0001\u0010Þ\u0001J\u001b\u0010á\u0001\u001a\u00020\u00142\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bá\u0001\u0010Þ\u0001J\u001a\u0010ã\u0001\u001a\u00020\u00142\u0007\u0010â\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bã\u0001\u0010:J\u001c\u0010ä\u0001\u001a\u00020\u00142\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\bä\u0001\u0010å\u0001J\u0011\u0010æ\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bæ\u0001\u00104J\u0011\u0010ç\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bç\u0001\u00104J&\u0010ê\u0001\u001a\u00020\u00142\u0007\u0010è\u0001\u001a\u00020\r2\t\u0010é\u0001\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0006\bê\u0001\u0010ë\u0001J\u001a\u0010ì\u0001\u001a\u00020\u00142\u0007\u0010è\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bì\u0001\u0010:J&\u0010ð\u0001\u001a\u00020\u00142\b\u0010î\u0001\u001a\u00030í\u00012\b\u0010ï\u0001\u001a\u00030í\u0001H\u0016¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u001c\u0010ó\u0001\u001a\u00020\u00142\b\u0010ò\u0001\u001a\u00030í\u0001H\u0016¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u0013\u0010õ\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\bõ\u0001\u0010ö\u0001J\u0011\u0010÷\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b÷\u0001\u00104J\u0011\u0010ø\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bø\u0001\u00104J\u0011\u0010ù\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bù\u0001\u00104J$\u0010ü\u0001\u001a\u00020>2\u0007\u00100\u001a\u00030ú\u00012\u0007\u0010û\u0001\u001a\u00020*H\u0016¢\u0006\u0006\bü\u0001\u0010ý\u0001J\u001b\u0010þ\u0001\u001a\u00020\u00142\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bþ\u0001\u0010Þ\u0001J\u001b\u0010ÿ\u0001\u001a\u00020\u00142\u0007\u0010Ú\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bÿ\u0001\u0010Þ\u0001J\u0019\u0010\u0081\u0002\u001a\t\u0012\u0004\u0012\u00020>0\u0080\u0002H\u0016¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J$\u0010\u0085\u0002\u001a\u00020\r2\u0007\u0010\u0083\u0002\u001a\u00020*2\u0007\u0010\u0084\u0002\u001a\u00020*H\u0016¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J$\u0010\u0088\u0002\u001a\u00020\r2\u0007\u0010Ú\u0001\u001a\u00020>2\u0007\u00100\u001a\u00030\u0087\u0002H\u0016¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J-\u0010\u008c\u0002\u001a\u00020\r2\u0007\u0010\u008a\u0002\u001a\u00020*2\u0007\u00100\u001a\u00030\u008b\u00022\u0007\u0010û\u0001\u001a\u00020*H\u0016¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J8\u0010\u0093\u0002\u001a\u00020\u00142\b\u0010\u008f\u0002\u001a\u00030\u008e\u00022\u0007\u0010û\u0001\u001a\u00020*2\b\u0010\u0091\u0002\u001a\u00030\u0090\u00022\u0007\u0010\u0092\u0002\u001a\u00020*H\u0016¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J8\u0010\u0095\u0002\u001a\u00020\u00142\b\u0010\u008f\u0002\u001a\u00030\u008e\u00022\u0007\u0010û\u0001\u001a\u00020*2\b\u0010\u0091\u0002\u001a\u00030\u0090\u00022\u0007\u0010\u0092\u0002\u001a\u00020*H\u0016¢\u0006\u0006\b\u0095\u0002\u0010\u0094\u0002J\u0011\u0010\u0096\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u0096\u0002\u00104J\u0013\u0010\u0098\u0002\u001a\u00030\u0097\u0002H\u0016¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J\u001a\u0010\u009a\u0002\u001a\u00020\r2\u0006\u0010?\u001a\u00020>H\u0096@¢\u0006\u0005\b\u009a\u0002\u0010AJ'\u0010\u009d\u0002\u001a\u00020\u00142\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010\u009c\u0002\u001a\u00030\u009b\u0002H\u0016¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001d\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b6\u0010\u009f\u0002\u001a\u0006\b \u0002\u0010¡\u0002R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010¢\u0002R\u001f\u0010¥\u0002\u001a\u000b £\u0002*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010¤\u0002R\u0018\u0010¨\u0002\u001a\u00030¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010§\u0002R\u0019\u0010«\u0002\u001a\u0005\u0018\u00010©\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010ª\u0002R\u0018\u0010\u00ad\u0002\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0002\u0010YR\u0018\u0010¯\u0002\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b®\u0002\u0010YR\u0017\u0010°\u0002\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010YR\u0018\u0010²\u0002\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0002\u0010YR\u0018\u0010³\u0002\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010Á\u0001R!\u0010µ\u0002\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010´\u0002R \u0010¶\u0002\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010´\u0002R\u0017\u0010¹\u0002\u001a\u00030·\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010¸\u0002R\u001b\u0010»\u0002\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010º\u0002R\u001a\u0010½\u0002\u001a\u00030\u009b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010¼\u0002¨\u0006¾\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateDepthPreviewSessionImpl;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;", "profile", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;Lkotlinx/coroutines/CoroutineScope;)V", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "dofOnly", "cutoutEnabled", "", "cutoutColorHex", "depthEnabled", "Lkotlin/Function0;", "", "applySlotMasks", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onRestoreWindow", "isCancelled", "backgroundPlate", "x1", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;", "callbacks", "p1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;)V", "onReady", "onDestroyed", "k", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ViewGroup;", "parent", "B0", "(Landroid/view/ViewGroup;)V", "", "widthPx", "heightPx", "a0", "(II)V", "Lcom/oplus/aiunit/vision/hpe;", "spec", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "y0", "()V", "d", "b", "c", "releaseGpu", "J0", "(Z)V", "release", "f", "()Z", "", "timeoutMs", "h0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "G0", "l1", "C", "generation", "block", "g0", "(ILkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "shouldPlay", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "trackMode", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "n0", "(Lcom/oplus/aiunit/vision/azm;)V", "suppressResumeCompose", ExifInterface.LONGITUDE_WEST, "(ZZ)V", UserInfo.SEX_FEMALE, "I0", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "I", "mode", "r", ExifInterface.GPS_DIRECTION_TRUE, "reason", "a1", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;Ljava/lang/String;)V", "U", "U0", "(Lcom/oplus/aiunit/vision/azm;)Ljava/lang/String;", "o0", "(Lcom/oplus/aiunit/vision/azm;)Z", "D0", "N0", ExifInterface.LONGITUDE_EAST, "g1", "R", "Q0", "K0", "n", "v", "i1", "h1", "w0", "s0", "R0", "z0", "inProgress", "W0", "Y0", "()I", "X", "(I)Z", "requireRingBeforePresent", "requireOverlayBeforePresent", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "D", "P", "y", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "windowRestoreKey", "hostWidth", "hostHeight", "windowAlreadyRestoredForKey", "C0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenWidth", "screenHeight", "A0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ic4;", "fallbackRegion", "E0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/widget/FrameLayout;", "previewHost", "screenW", "screenH", "y1", "(Landroid/widget/FrameLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageId", "timeBpReady", "topOverlayCount", "stickerPresent", "preserveMultiSlotOverlays", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", "applyOverlays", "H0", "(Ljava/lang/String;Ljava/lang/String;ZIZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/h;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "w", "Lkotlin/Result;", "o", "z", "t", "deferStaticOverlays", CmcdData.STREAMING_FORMAT_SS, "M", "G", "q", "H", "J", UserInfo.SEX_OTHER, "o1", "u", "Lcom/oplus/aiunit/vision/r98;", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "depthEffectEnabled", "outlineEffectEnabled", "B", "(ZZ)Z", "N", "requirePortraitForVideo", "d0", "(Z)Z", "region", "Z", "(Lcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVideoSlot", TypedValues.AttributesType.S_TARGET, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ZLcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S", "(ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O0", "backgroundMask", "foregroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "n1", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;)V", "Lcom/oplus/aiunit/vision/rxe;", "policy", "Q", "(Lcom/oplus/aiunit/vision/rxe;)V", "p0", "contentWidthPx", "contentHeightPx", TtmlNode.TAG_P, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshKey", "overlayId", "q0", "(Ljava/lang/String;J)V", "f1", "(J)V", "e1", "k0", "l0", "revealed", "m0", "k1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "Z0", "P0", "enabled", "colorHex", "e0", "(ZLjava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "", "dxNormalized", "dyNormalized", "b0", "(FF)V", "factor", "f0", "(F)V", "x", "()Lcom/oplus/aiunit/vision/ic4;", "play", "pause", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/dzd;", "previewHostWidthPx", "c1", "(Lcom/oplus/aiunit/vision/dzd;I)J", "i0", "d1", "", "u0", "()Ljava/util/List;", "digitsZ", "backgroundZ", "Y", "(II)Z", "Lcom/oplus/aiunit/vision/dzd$c;", "x0", "(JLcom/oplus/aiunit/vision/dzd$c;)Z", "index", "Lcom/oplus/aiunit/vision/dzd$b;", "r0", "(ILcom/oplus/aiunit/vision/dzd$b;I)Z", "Landroid/view/View;", "view", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "layerZ", "S0", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "c0", "j0", "Lcom/oplus/aiunit/vision/xgo;", "m1", "()Lcom/oplus/aiunit/vision/xgo;", "X0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;", "scene", "v0", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;", "D1", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewProfile;", "Lkotlinx/coroutines/CoroutineScope;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoEditorHost;", "host", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder;", "vpBinder", "g", "slotEditGeneration", CmcdData.STREAMING_FORMAT_HLS, "slotVideoComposeGeneration", "slotImageApplyGeneration", "j", "slotVideoDepthApplyGeneration", "slotVideoDepthApplyInProgress", "Lkotlin/jvm/functions/Function0;", "externalSurfaceReady", "externalSurfaceDestroyed", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewCommandQueue;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewCommandQueue;", "commandQueue", "Ljava/lang/String;", "lastPageId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplatePreviewScene;", "lastScene", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl implements com.heytap.health.watchface.business.creation.category.template.preview.session.a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TemplatePreviewProfile profile;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: d, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TemplateVideoEditorHost host;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final TemplateVpPageBinder vpBinder;

    /* renamed from: g, reason: from kotlin metadata */
    public int slotEditGeneration;

    /* renamed from: h, reason: from kotlin metadata */
    public int slotVideoComposeGeneration;

    /* renamed from: i, reason: from kotlin metadata */
    public int slotImageApplyGeneration;

    /* renamed from: j, reason: from kotlin metadata */
    public int slotVideoDepthApplyGeneration;

    /* renamed from: k, reason: from kotlin metadata */
    public volatile boolean slotVideoDepthApplyInProgress;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> externalSurfaceReady;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> externalSurfaceDestroyed;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final PreviewCommandQueue commandQueue;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String lastPageId;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public TemplatePreviewScene lastScene;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/session/TemplateDepthPreviewSessionImpl$a", "Lcom/oplus/aiunit/vision/nwe;", "", "b", "()V", "c", "", "enabled", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements nwe {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.nwe
        public void a(boolean enabled) {
            TemplateDepthPreviewSessionImpl.w1(TemplateDepthPreviewSessionImpl.this);
        }

        @Override // com.oplus.aiunit.vision.nwe
        public void b() {
            TemplateDepthPreviewSessionImpl.w1(TemplateDepthPreviewSessionImpl.this);
        }

        @Override // com.oplus.aiunit.vision.nwe
        public void c() {
            TemplateDepthPreviewSessionImpl.w1(TemplateDepthPreviewSessionImpl.this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplatePreviewProfile.values().length];
            try {
                iArr[TemplatePreviewProfile.VP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplatePreviewProfile.SLOT_EDIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TemplateDepthPreviewSessionImpl(@NotNull Context context, @NotNull TemplatePreviewProfile profile, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.profile = profile;
        this.scope = scope;
        this.appContext = context.getApplicationContext();
        TemplateVideoEditorHost templateVideoEditorHost = new TemplateVideoEditorHost(context);
        this.host = templateVideoEditorHost;
        this.vpBinder = getProfile() == TemplatePreviewProfile.VP ? new TemplateVpPageBinder(this, scope, "TemplateEditActivity") : null;
        this.commandQueue = new PreviewCommandQueue(scope, new Function0() { // from class: com.oplus.aiunit.vision.gpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplateDepthPreviewSessionImpl.B1(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.hpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(TemplateDepthPreviewSessionImpl.C1(this.i));
            }
        });
        this.lastScene = TemplatePreviewScene.EMPTY;
        if (getProfile() == TemplatePreviewProfile.SLOT_EDIT) {
            templateVideoEditorHost.I0(false);
        }
        templateVideoEditorHost.L0(new Function0() { // from class: com.oplus.aiunit.vision.ipm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateDepthPreviewSessionImpl.t1(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.jpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateDepthPreviewSessionImpl.u1(this.i);
            }
        });
        templateVideoEditorHost.getDepthPreview().E(new a());
    }

    public static final boolean A1(int i, TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        TemplateVpPageBinder templateVpPageBinder = templateDepthPreviewSessionImpl.vpBinder;
        return i != (templateVpPageBinder != null ? templateVpPageBinder.getBindGeneration() : -1);
    }

    public static final boolean B1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        return templateDepthPreviewSessionImpl.host.V();
    }

    public static final int C1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        int i = b.$EnumSwitchMapping$0[templateDepthPreviewSessionImpl.getProfile().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return templateDepthPreviewSessionImpl.slotEditGeneration;
            }
            throw new NoWhenBranchMatchedException();
        }
        TemplateVpPageBinder templateVpPageBinder = templateDepthPreviewSessionImpl.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.getBindGeneration();
        }
        return 0;
    }

    public static final Unit t1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        templateDepthPreviewSessionImpl.commandQueue.h();
        Function0<Unit> function0 = templateDepthPreviewSessionImpl.externalSurfaceReady;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit u1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        templateDepthPreviewSessionImpl.commandQueue.g();
        Function0<Unit> function0 = templateDepthPreviewSessionImpl.externalSurfaceDestroyed;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ nxe w1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        templateDepthPreviewSessionImpl.getClass();
        return null;
    }

    public static final Unit z1(TemplateImageItem templateImageItem, TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl) {
        com.heytap.health.watchface.business.creation.category.template.preview.session.a.L0(templateDepthPreviewSessionImpl, i1n.a.k(templateImageItem), s1n.a.c(templateImageItem), null, 4, null);
        templateDepthPreviewSessionImpl.l(true);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object A(boolean z, @NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        Object objJ0 = this.host.j0(z, ic4Var, continuation);
        return objJ0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJ0 : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object A0(@NotNull Bitmap bitmap, @Nullable Bitmap bitmap2, int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        this.lastScene = TemplatePreviewScene.IMAGE_STATIC;
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new TemplateDepthPreviewSessionImpl$bindVpPresetFlatPreview$2(this, bitmap, (bitmap2 == null || bitmap2.isRecycled()) ? false : true, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean B(boolean depthEffectEnabled, boolean outlineEffectEnabled) {
        return this.host.X(depthEffectEnabled, outlineEffectEnabled);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void B0(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.host.o(parent);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean C() {
        return this.host.S();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C0(@NotNull final TemplateImageItem templateImageItem, @NotNull Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull String str, boolean z, @Nullable String str2, int i, int i2, @Nullable String str3, @Nullable Bitmap bitmap3, @NotNull Continuation<? super String> continuation) {
        TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1 templateDepthPreviewSessionImpl$bindVpStaticPreview$1;
        Bitmap bitmap4;
        StaticPreviewBindLayers staticPreviewBindLayers;
        if (continuation instanceof TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1) {
            templateDepthPreviewSessionImpl$bindVpStaticPreview$1 = (TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1) continuation;
            int i3 = templateDepthPreviewSessionImpl$bindVpStaticPreview$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateDepthPreviewSessionImpl$bindVpStaticPreview$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateDepthPreviewSessionImpl$bindVpStaticPreview$1 = new TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1(this, continuation);
            }
        }
        TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1 templateDepthPreviewSessionImpl$bindVpStaticPreview$12 = templateDepthPreviewSessionImpl$bindVpStaticPreview$1;
        Object obj = templateDepthPreviewSessionImpl$bindVpStaticPreview$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateDepthPreviewSessionImpl$bindVpStaticPreview$12.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$3;
            ResultKt.throwOnFailure(obj);
            return str4;
        }
        ResultKt.throwOnFailure(obj);
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        boolean z2 = false;
        final int bindGeneration = templateVpPageBinder != null ? templateVpPageBinder.getBindGeneration() : 0;
        if (i > 0 && i2 > 0) {
            a0(i, i2);
        }
        Bitmap origin = templateImageItem.getOrigin();
        Bitmap bitmap5 = origin == null ? bitmap : origin;
        if (templateImageItem.getStrokeParams().getEnabled()) {
            bitmap4 = bitmap;
            staticPreviewBindLayers = mpm.c(templateImageItem, bitmap5);
        } else {
            Bitmap bitmap6 = (templateImageItem.getDofEnabled() || templateImageItem.getCutoutEnabled()) ? bitmap2 == null ? bitmap5 : bitmap2 : bitmap;
            if (templateImageItem.getDofEnabled() && (bitmap2 != null || templateImageItem.getCutoutEnabled())) {
                z2 = true;
            }
            bitmap4 = bitmap;
            staticPreviewBindLayers = new StaticPreviewBindLayers(bitmap4, bitmap6, z2, "vp_pass_through");
        }
        String mode = staticPreviewBindLayers.getMode();
        boolean dofEnabled = templateImageItem.getDofEnabled();
        boolean depthEnabled = staticPreviewBindLayers.getDepthEnabled();
        boolean enabled = templateImageItem.getStrokeParams().getEnabled();
        String widgetId = templateImageItem.getWidgetId();
        Integer numBoxInt = bitmap3 != null ? Boxing.boxInt(bitmap3.getWidth()) : null;
        Integer numBoxInt2 = bitmap3 != null ? Boxing.boxInt(bitmap3.getHeight()) : null;
        StringBuilder sb = new StringBuilder();
        Bitmap bitmap7 = bitmap5;
        sb.append("bindVpStaticPreview mode=");
        sb.append(mode);
        sb.append(" userDof=");
        sb.append(dofEnabled);
        sb.append(" depthForRender=");
        sb.append(depthEnabled);
        sb.append(" stroke=");
        sb.append(enabled);
        sb.append(" widgetId=");
        sb.append(widgetId);
        sb.append(" plate=");
        sb.append(numBoxInt);
        sb.append("x");
        sb.append(numBoxInt2);
        hnp.d("strokePreview", sb.toString());
        Bitmap background = staticPreviewBindLayers.getBackground();
        Bitmap foreground = staticPreviewBindLayers.getForeground();
        boolean cutoutEnabled = templateImageItem.getCutoutEnabled();
        boolean depthEnabled2 = staticPreviewBindLayers.getDepthEnabled();
        Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.kpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateDepthPreviewSessionImpl.z1(templateImageItem, this);
            }
        };
        Function1<? super Continuation<? super Unit>, ? extends Object> templateDepthPreviewSessionImpl$bindVpStaticPreview$3 = new TemplateDepthPreviewSessionImpl$bindVpStaticPreview$3(this, templateImageItem, i, i2, str, str3, null);
        Function0<Boolean> function02 = new Function0() { // from class: com.oplus.aiunit.vision.lpm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplateDepthPreviewSessionImpl.A1(bindGeneration, this));
            }
        };
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$1 = SpillingKt.nullOutSpilledVariable(bitmap4);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap2);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$3 = str;
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$4 = SpillingKt.nullOutSpilledVariable(str2);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$5 = SpillingKt.nullOutSpilledVariable(str3);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$6 = SpillingKt.nullOutSpilledVariable(bitmap3);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap7);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.L$8 = SpillingKt.nullOutSpilledVariable(staticPreviewBindLayers);
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.Z$0 = z;
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.I$0 = i;
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.I$1 = i2;
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.I$2 = bindGeneration;
        templateDepthPreviewSessionImpl$bindVpStaticPreview$12.label = 1;
        return x1(background, foreground, z, cutoutEnabled, str2, depthEnabled2, function0, templateDepthPreviewSessionImpl$bindVpStaticPreview$3, function02, bitmap3, templateDepthPreviewSessionImpl$bindVpStaticPreview$12) == coroutine_suspended ? coroutine_suspended : str;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object D(long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.host.t(j, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void D0() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.e0();
        }
    }

    @NotNull
    /* renamed from: D1, reason: from getter */
    public TemplatePreviewProfile getProfile() {
        return this.profile;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean E() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.getPendingRecreateAfterRecycle();
        }
        return false;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object E0(@NotNull TemplateImageItem templateImageItem, int i, int i2, @Nullable ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        TemplateImageItem templateImageItem2;
        if (i <= 0 || i2 <= 0) {
            return Unit.INSTANCE;
        }
        if (ic4Var == null) {
            erm ermVar = erm.a;
            if (!ermVar.e(templateImageItem)) {
                return Unit.INSTANCE;
            }
            Pair<Integer, Integer> pairZ = ermVar.z(this.appContext, templateImageItem);
            Pair<Integer, Integer> pairA = ermVar.A(templateImageItem, i, i2);
            templateImageItem2 = templateImageItem;
            ic4Var = ermVar.u(templateImageItem2, pairA.component1().intValue(), pairA.component2().intValue(), pairZ, this.appContext);
        } else {
            templateImageItem2 = templateImageItem;
        }
        Object objA = A(templateImageItem2.isVideoSlot(), ic4Var, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void F() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.b1();
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object G(@NotNull Continuation<? super Unit> continuation) {
        Object objG0 = this.host.g0(continuation);
        return objG0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG0 : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean G0() {
        return this.host.U();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object H(@NotNull Continuation<? super Unit> continuation) {
        Object objQ = this.host.q(continuation);
        return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object H0(@NotNull String str, @NotNull String str2, boolean z, int i, boolean z2, boolean z3, @NotNull VpOverlayRefreshPlan vpOverlayRefreshPlan, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Boolean> continuation) {
        this.lastPageId = str2;
        return this.host.k0(str, str2, z, i, z2, z3, vpOverlayRefreshPlan, function0, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void I(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.J0(frame);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void I0(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.a1(frame, trackMode);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void J() {
        this.host.c();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void J0(boolean releaseGpu) {
        this.host.d0(releaseGpu);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object K(@NotNull Continuation<? super Unit> continuation) {
        Object objQ0 = this.host.Q0(continuation);
        return objQ0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ0 : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean K0() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.H0();
        }
        return false;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object L(@NotNull Continuation<? super Unit> continuation) {
        Object objS0 = this.host.S0(continuation);
        return objS0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objS0 : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void M() {
        this.host.O0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean N() {
        return this.host.R();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void N0() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.e1();
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean O() {
        return this.host.Q();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void O0() {
        this.host.F0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void P() {
        this.host.E();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void P0() {
        this.host.v0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void Q(@NotNull PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        this.host.M0(policy);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean Q0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.F1(frame);
        }
        return false;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean R() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.K0();
        }
        return true;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void R0() {
        int i = this.slotVideoComposeGeneration + 1;
        this.slotVideoComposeGeneration = i;
        this.slotEditGeneration = i;
        this.commandQueue.d();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object S(boolean z, long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.host.s(z, j, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void S0(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        this.host.m0(view, previewHostWidthPx, exportTrack, layerZ);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void T(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.f1(frame);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void U(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.U(frame);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public String U0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        return templateVpPageBinder == null ? "noVpBinder" : templateVpPageBinder.J1(frame);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void V(boolean requireRingBeforePresent, boolean requireOverlayBeforePresent) {
        this.host.i0(requireRingBeforePresent, requireOverlayBeforePresent);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void W(boolean shouldPlay, boolean suppressResumeCompose) {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.G1(shouldPlay, suppressResumeCompose);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void W0(boolean inProgress) {
        this.slotVideoDepthApplyInProgress = inProgress;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean X(int generation) {
        return generation == this.slotVideoDepthApplyGeneration;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object X0(long j, @NotNull Continuation<? super Boolean> continuation) {
        TemplateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1 templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1;
        if (continuation instanceof TemplateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1) {
            templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1 = (TemplateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1) continuation;
            int i = templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1.label = i - Integer.MIN_VALUE;
            } else {
                templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1 = new TemplateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1(this, continuation);
            }
        }
        Object objZ = templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1.label;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZ);
            TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
            if (templateVpPageBinder != null) {
                templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1.J$0 = j;
                templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1.label = 1;
                objZ = templateVpPageBinder.Z(j, templateDepthPreviewSessionImpl$awaitVpPreviewRenderComplete$1);
                if (objZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZ);
        if (((Boolean) objZ).booleanValue()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean Y(int digitsZ, int backgroundZ) {
        return this.host.V0(digitsZ, backgroundZ);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public int Y0() {
        int i = this.slotVideoComposeGeneration + 1;
        this.slotVideoComposeGeneration = i;
        this.slotEditGeneration = i;
        int i2 = this.slotVideoDepthApplyGeneration + 1;
        this.slotVideoDepthApplyGeneration = i2;
        return i2;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object Z(@NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        Object objJ = this.host.j(ic4Var, continuation);
        return objJ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJ : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void Z0() {
        this.host.w0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void a() {
        this.host.E0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void a0(int widthPx, int heightPx) {
        this.host.U0(widthPx, heightPx);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void a1(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.d1(frame, mode, reason);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void b() {
        this.host.a0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void b0(float dxNormalized, float dyNormalized) {
        this.host.e0(dxNormalized, dyNormalized);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void c() {
        this.host.b0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void c0(@NotNull View view, int previewHostWidthPx, @NotNull DepthOverlayExportTrack exportTrack, int layerZ) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        this.host.l0(view, previewHostWidthPx, exportTrack, layerZ);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public long c1(@NotNull dzd spec, int previewHostWidthPx) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return this.host.i(spec, previewHostWidthPx);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void d() {
        this.host.c0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean d0(boolean requirePortraitForVideo) {
        return this.host.y(requirePortraitForVideo);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void d1(long overlayId) {
        this.host.B0(overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object e(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation) {
        return this.host.k(fusedStageApplySpec, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void e0(boolean enabled, @Nullable String colorHex) {
        this.host.P0(enabled, colorHex);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void e1(long overlayId) {
        this.host.o0(overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean f() {
        return this.host.V();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void f0(float factor) {
        this.host.H0(factor);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void f1(long overlayId) {
        this.host.s0(overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void g0(int generation, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (getProfile() == TemplatePreviewProfile.SLOT_EDIT) {
            this.slotEditGeneration = generation;
        }
        this.commandQueue.e(generation, block);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean g1() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.l1();
        }
        return true;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object h0(long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.host.r(j, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void h1() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.O0();
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean i() {
        return this.host.W();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void i0(long overlayId) {
        this.host.q0(overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean i1() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        return templateVpPageBinder != null && templateVpPageBinder.x0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void j0() {
        this.host.B();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void k(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed) {
        this.externalSurfaceReady = onReady;
        this.externalSurfaceDestroyed = onDestroyed;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void k0(long overlayId) {
        this.host.r0(overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void k1(@NotNull VpOverlayRefreshPlan refreshPlan) {
        Intrinsics.checkNotNullParameter(refreshPlan, "refreshPlan");
        this.host.x0(refreshPlan);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void l(boolean enabled) {
        this.host.N0(enabled);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void l0(long overlayId) {
        this.host.n0(overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean l1() {
        return this.host.getSuppressSurfaceDestroyCallbacks();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void m(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.a0(frame, shouldPlay, trackMode);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void m0(boolean revealed) {
        this.host.K0(revealed);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @NotNull
    public xgo m1() {
        return this.host.K();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean n() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.G0();
        }
        return false;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void n0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.q1(frame);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void n1(@Nullable Bitmap backgroundMask, @Nullable Bitmap foregroundMask, @Nullable RingPreviewParams ringPreviewParams) {
        this.host.m(backgroundMask, foregroundMask, ringPreviewParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(@NotNull Continuation<? super Result<Unit>> continuation) {
        TemplateDepthPreviewSessionImpl$commitPresentationMutation$1 templateDepthPreviewSessionImpl$commitPresentationMutation$1;
        if (continuation instanceof TemplateDepthPreviewSessionImpl$commitPresentationMutation$1) {
            templateDepthPreviewSessionImpl$commitPresentationMutation$1 = (TemplateDepthPreviewSessionImpl$commitPresentationMutation$1) continuation;
            int i = templateDepthPreviewSessionImpl$commitPresentationMutation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateDepthPreviewSessionImpl$commitPresentationMutation$1.label = i - Integer.MIN_VALUE;
            } else {
                templateDepthPreviewSessionImpl$commitPresentationMutation$1 = new TemplateDepthPreviewSessionImpl$commitPresentationMutation$1(this, continuation);
            }
        }
        Object obj = templateDepthPreviewSessionImpl$commitPresentationMutation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateDepthPreviewSessionImpl$commitPresentationMutation$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        TemplateVideoEditorHost templateVideoEditorHost = this.host;
        templateDepthPreviewSessionImpl$commitPresentationMutation$1.label = 1;
        Object objG = templateVideoEditorHost.G(templateDepthPreviewSessionImpl$commitPresentationMutation$1);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean o0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        return templateVpPageBinder != null && templateVpPageBinder.V(frame);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void o1() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.z1();
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object p(int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        Object objH0 = this.host.h0(i, i2, continuation);
        return objH0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH0 : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void p0() {
        this.host.C();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void p1(@NotNull i callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.y1(callbacks);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void pause() {
        this.host.a0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void play() {
        this.host.f0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void q() {
        this.host.D();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void q0(@NotNull String refreshKey, long overlayId) {
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        this.host.t0(refreshKey, overlayId);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void r(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            TemplateVpPageBinder.Z0(templateVpPageBinder, frame, mode, null, 4, null);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean r0(int index, @NotNull dzd.Image spec, int previewHostWidthPx) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return this.host.D0(index, spec, previewHostWidthPx);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void release() {
        this.commandQueue.d();
        this.host.u0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void s(boolean deferStaticOverlays) {
        this.host.u(deferStaticOverlays);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void s0() {
        int i = this.slotVideoComposeGeneration + 1;
        this.slotVideoComposeGeneration = i;
        this.slotImageApplyGeneration++;
        this.slotEditGeneration = i;
        this.commandQueue.d();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.host.J0(spec);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean t() {
        return this.host.T();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t0(@NotNull TemplateImageItem templateImageItem, int i, int i2, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super String> continuation) {
        TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1 templateDepthPreviewSessionImpl$restoreCropFromTemplate$1;
        TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl;
        if (continuation instanceof TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1) {
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$1 = (TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1) continuation;
            int i3 = templateDepthPreviewSessionImpl$restoreCropFromTemplate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateDepthPreviewSessionImpl$restoreCropFromTemplate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateDepthPreviewSessionImpl$restoreCropFromTemplate$1 = new TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1(this, continuation);
            }
        }
        TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1 templateDepthPreviewSessionImpl$restoreCropFromTemplate$12 = templateDepthPreviewSessionImpl$restoreCropFromTemplate$1;
        Object objF0 = templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objF0);
            if (Intrinsics.areEqual(str2, str) || !erm.a.E(templateImageItem)) {
                return str;
            }
            if (i <= 0 || i2 <= 0) {
                return str2;
            }
            boolean zIsVideoSlot = templateImageItem.isVideoSlot();
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$0 = templateImageItem;
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$1 = str;
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$2 = str2;
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.I$0 = i;
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.I$1 = i2;
            templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.label = 1;
            templateDepthPreviewSessionImpl = this;
            objF0 = com.heytap.health.watchface.business.creation.category.template.preview.session.a.F0(templateDepthPreviewSessionImpl, zIsVideoSlot, 0L, templateDepthPreviewSessionImpl$restoreCropFromTemplate$12, 2, null);
            if (objF0 != coroutine_suspended) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$1;
            ResultKt.throwOnFailure(objF0);
            return str3;
        }
        i2 = templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.I$1;
        i = templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.I$0;
        str2 = (String) templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$2;
        str = (String) templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$1;
        templateImageItem = (TemplateImageItem) templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$0;
        ResultKt.throwOnFailure(objF0);
        templateDepthPreviewSessionImpl = this;
        String str4 = str2;
        Object obj = objF0;
        String str5 = str;
        int i5 = i2;
        int i6 = i;
        if (!((Boolean) obj).booleanValue()) {
            return str4;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2 templateDepthPreviewSessionImpl$restoreCropFromTemplate$2 = new TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$2(templateImageItem, templateDepthPreviewSessionImpl, i6, i5, null);
        templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
        templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$1 = str5;
        templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.L$2 = SpillingKt.nullOutSpilledVariable(str4);
        templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.I$0 = i6;
        templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.I$1 = i5;
        templateDepthPreviewSessionImpl$restoreCropFromTemplate$12.label = 2;
        return BuildersKt.withContext(main, templateDepthPreviewSessionImpl$restoreCropFromTemplate$2, templateDepthPreviewSessionImpl$restoreCropFromTemplate$12) == coroutine_suspended ? coroutine_suspended : str5;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean u() {
        return this.host.M();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @NotNull
    public List<Long> u0() {
        return this.host.Z();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean v() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            return templateVpPageBinder.F0();
        }
        return false;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void v0(@Nullable String pageId, @NotNull TemplatePreviewScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.lastPageId = pageId;
        this.lastScene = scene;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void w() {
        this.host.v();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void w0() {
        TemplateVpPageBinder templateVpPageBinder = this.vpBinder;
        if (templateVpPageBinder != null) {
            templateVpPageBinder.N0();
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @NotNull
    public ic4 x() {
        return this.host.z();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public boolean x0(long overlayId, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return this.host.T0(overlayId, spec);
    }

    public final Object x1(Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, String str, boolean z3, Function0<Unit> function0, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function0<Boolean> function02, Bitmap bitmap3, Continuation<? super Unit> continuation) {
        this.lastScene = TemplatePreviewScene.IMAGE_STATIC;
        Object objN = this.host.n(bitmap, bitmap2, z, z2, str, z3, function0, function1, function02, bitmap3, continuation);
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    @Nullable
    public Object y(long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.host.p(j, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void y0() {
        this.host.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y1(@NotNull FrameLayout frameLayout, @NotNull TemplateImageItem templateImageItem, int i, int i2, @NotNull Continuation<? super Boolean> continuation) {
        TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1 templateDepthPreviewSessionImpl$bindSlotBeforeExport$1;
        TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl;
        TemplateImageItem templateImageItem2;
        if (continuation instanceof TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1) {
            templateDepthPreviewSessionImpl$bindSlotBeforeExport$1 = (TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1) continuation;
            int i3 = templateDepthPreviewSessionImpl$bindSlotBeforeExport$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateDepthPreviewSessionImpl$bindSlotBeforeExport$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateDepthPreviewSessionImpl$bindSlotBeforeExport$1 = new TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1(this, continuation);
            }
        }
        TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1 templateDepthPreviewSessionImpl$bindSlotBeforeExport$12 = templateDepthPreviewSessionImpl$bindSlotBeforeExport$1;
        Object objA = templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            TemplateSlotExportPipeline templateSlotExportPipeline = TemplateSlotExportPipeline.a;
            templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.L$0 = SpillingKt.nullOutSpilledVariable(frameLayout);
            templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.L$1 = templateImageItem;
            templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.I$0 = i;
            templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.I$1 = i2;
            templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.label = 1;
            templateDepthPreviewSessionImpl = this;
            objA = templateSlotExportPipeline.a(templateDepthPreviewSessionImpl, frameLayout, templateImageItem, i, i2, templateDepthPreviewSessionImpl$bindSlotBeforeExport$12);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            templateImageItem2 = templateImageItem;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateImageItem2 = (TemplateImageItem) templateDepthPreviewSessionImpl$bindSlotBeforeExport$12.L$1;
            ResultKt.throwOnFailure(objA);
            templateDepthPreviewSessionImpl = this;
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        if (zBooleanValue && templateImageItem2.isVideoSlot()) {
            templateDepthPreviewSessionImpl.lastScene = TemplatePreviewScene.VIDEO;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    public void z() {
        this.host.d();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.a
    /* renamed from: z0, reason: from getter */
    public boolean getSlotVideoDepthApplyInProgress() {
        return this.slotVideoDepthApplyInProgress;
    }
}
