package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.business.view.WfPreviewImageView;
import com.heytap.health.watch.watchface.business.view.a;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.FilteredTextOverlayView;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.FilteredTimeOverlayView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplatePreviewProfile;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPreviewScene;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpOverlayRefreshPlan;
import com.heytap.health.watchface.business.creation.category.template.preview.session.a;
import com.heytap.health.watchface.business.creation.category.template.preview.session.i;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.p003static.TemplateVpStaticTrackHolder;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.e4n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k4n;
import com.oplus.aiunit.vision.l4n;
import com.oplus.aiunit.vision.m4n;
import com.oplus.aiunit.vision.myd;
import com.oplus.aiunit.vision.q4n;
import com.oplus.aiunit.vision.r4n;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.s4n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BA\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010*J\u0019\u0010,\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u001b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u001b¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u001b¢\u0006\u0004\b6\u00105J\u0018\u00109\u001a\u00020\u001b2\u0006\u00108\u001a\u000207H\u0086@¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001b¢\u0006\u0004\b;\u00105J/\u0010?\u001a\u00020>2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u001b2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bA\u0010-J\u001f\u0010C\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u001b2\b\b\u0002\u0010B\u001a\u00020\u001b¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0011¢\u0006\u0004\bE\u0010\u0013J\r\u0010F\u001a\u00020\u0011¢\u0006\u0004\bF\u0010\u0013J\r\u0010G\u001a\u00020\u0011¢\u0006\u0004\bG\u0010\u0013J\r\u0010H\u001a\u00020\u001b¢\u0006\u0004\bH\u00105J'\u0010K\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u001b2\b\b\u0002\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u001b¢\u0006\u0004\bM\u00105J)\u0010N\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010J\u001a\u00020I¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bP\u0010QJ\u001d\u0010S\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010R\u001a\u00020I¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bU\u0010QJ\u0015\u0010V\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bV\u0010QJ\r\u0010W\u001a\u00020\u0011¢\u0006\u0004\bW\u0010\u0013J\r\u0010X\u001a\u00020\u0011¢\u0006\u0004\bX\u0010\u0013J\r\u0010Y\u001a\u00020\u0011¢\u0006\u0004\bY\u0010\u0013J\u000f\u0010Z\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\u00112\u0006\u0010\\\u001a\u00020\u000b¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\u0011¢\u0006\u0004\b_\u0010\u0013J\r\u0010`\u001a\u00020\u0011¢\u0006\u0004\b`\u0010\u0013J\r\u0010a\u001a\u00020\u0011¢\u0006\u0004\ba\u0010\u0013J\u000f\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bc\u0010dJ6\u0010g\u001a\u00020\u001b2\u0006\u0010e\u001a\u00020b2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u001b2\u0006\u0010e\u001a\u00020bH\u0016¢\u0006\u0004\bi\u0010jJ\u001f\u0010m\u001a\u00020\u00112\u0006\u0010k\u001a\u00020\n2\u0006\u0010l\u001a\u00020\nH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010o\u001a\u00020\u001b2\u0006\u0010e\u001a\u00020bH\u0016¢\u0006\u0004\bo\u0010jJ\u001f\u0010q\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\bq\u0010rJ'\u0010s\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u0011H\u0016¢\u0006\u0004\bu\u0010\u0013J\u000f\u0010v\u001a\u00020\u0011H\u0016¢\u0006\u0004\bv\u0010\u0013J\u000f\u0010w\u001a\u00020\u0011H\u0016¢\u0006\u0004\bw\u0010\u0013J\u000f\u0010x\u001a\u00020\nH\u0016¢\u0006\u0004\bx\u0010*J\u0017\u0010z\u001a\u00020\u00112\u0006\u0010y\u001a\u00020\nH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\u0011H\u0016¢\u0006\u0004\b|\u0010\u0013J\u0017\u0010}\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b}\u0010QJ\u0010\u0010~\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0013J\u0012\u0010\u0081\u0001\u001a\u00020\u0011H\u0096@¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ\u0011\u0010\u0082\u0001\u001a\u00020\u001bH\u0016¢\u0006\u0005\b\u0082\u0001\u00105J(\u0010\u0083\u0001\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J/\u0010\u0088\u0001\u001a\u00020\u00112\b\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0019\u0010\u008a\u0001\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008a\u0001\u0010QJ\u0011\u0010\u008b\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u008b\u0001\u0010*J\u0011\u0010\u008c\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u008c\u0001\u0010*J$\u0010\u008f\u0001\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0019\u0010\u0091\u0001\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u0091\u0001\u0010QR(\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0094\u0001R\u001f\u0010\u0099\u0001\u001a\u00030\u0095\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b+\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u009e\u0001\u001a\u00030\u009a\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010 \u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0096\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R \u0010¨\u0001\u001a\u00030¥\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010¦\u0001\u001a\u0006\b\u009f\u0001\u0010§\u0001R)\u0010¬\u0001\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\bm\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0005\b¢\u0001\u0010-R\u0017\u0010¯\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010®\u0001R\u0017\u0010²\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bo\u0010±\u0001R \u0010·\u0001\u001a\u00030³\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bª\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R,\u0010½\u0001\u001a\u00030¸\u00012\b\u0010¹\u0001\u001a\u00030¸\u00018\u0000@BX\u0080.¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001b\u0010À\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010¿\u0001R\u001b\u0010Ã\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010Â\u0001R\u0018\u0010Å\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b)\u0010Ä\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;", "Lcom/oplus/aiunit/vision/l4n;", "Lcom/oplus/aiunit/vision/k4n;", "Landroid/view/View;", "itemView", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lkotlin/Function2;", "", "Landroid/graphics/Bitmap;", "chromePlaceholderProvider", "Lkotlin/Function0;", "selectedPageProvider", "<init>", "(Landroid/view/View;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "", "t0", "()V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "slotId", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "E0", "(Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "", "play", "H0", "(Lcom/oplus/aiunit/vision/azm;Z)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "N0", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "overlay", "Landroid/graphics/Typeface;", "F0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Landroid/graphics/Typeface;", "weight", "s0", "(Ljava/lang/Integer;)I", "w", "()I", "k", "e", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/oplus/aiunit/vision/e4n;", "v0", "()Lcom/oplus/aiunit/vision/e4n;", "shouldPlay", "c0", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "m0", "()Z", "p0", "", "timeoutMs", "b0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o0", "videoSave", "onFullDeferred", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/CatalogRefreshResult;", ExifInterface.LONGITUDE_WEST, "(Lcom/oplus/aiunit/vision/azm;ZLkotlin/jvm/functions/Function0;)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/CatalogRefreshResult;", "M0", "suppressResumeCompose", "K0", "(ZZ)V", "w0", "u0", "B0", "r0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "trackMode", "d0", "(Lcom/oplus/aiunit/vision/azm;ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "n0", "A0", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "q0", "(Lcom/oplus/aiunit/vision/azm;)V", "mode", "z0", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)V", "Y", "D0", "f0", "x0", "G0", "g0", "()Landroid/graphics/Bitmap;", "bitmap", "J0", "(Landroid/graphics/Bitmap;)V", "y0", "h0", "C0", "Lcom/heytap/health/watch/watchface/business/view/a$a;", "b", "()Lcom/heytap/health/watch/watchface/business/view/a$a;", "metrics", "isStillCurrent", "C", "(Lcom/heytap/health/watch/watchface/business/view/a$a;Lkotlin/jvm/functions/Function0;Lcom/oplus/aiunit/vision/azm;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "(Lcom/heytap/health/watch/watchface/business/view/a$a;)Z", "hostWidth", "hostHeight", TtmlNode.TAG_P, "(II)V", "r", "argb", "a0", "(ILcom/oplus/aiunit/vision/azm;)V", "Z", "(ILjava/lang/String;Lcom/oplus/aiunit/vision/azm;)V", "k0", "j0", "i0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "generation", "c", "(I)V", "q", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "o", "g", ExifInterface.LONGITUDE_EAST, "(Lcom/oplus/aiunit/vision/azm;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "scene", "shouldRun", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;ZLcom/oplus/aiunit/vision/azm;)V", "j", "y", "t", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", "f", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "D", "()Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "previewImage", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "d", "()Landroid/widget/FrameLayout;", "previewHost", CmcdData.OBJECT_TYPE_MANIFEST, "previewBorder", "Lkotlinx/coroutines/CoroutineScope;", "n", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "previewSession", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "boundDeviceInfo", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/static/TemplateVpStaticTrackHolder;", "staticTrackHolder", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "videoTrackHolder", "Lcom/oplus/aiunit/vision/r4n;", "Lcom/oplus/aiunit/vision/r4n;", "x", "()Lcom/oplus/aiunit/vision/r4n;", "trackSwitcher", "Lcom/oplus/aiunit/vision/m4n;", "value", "Lcom/oplus/aiunit/vision/m4n;", "l0", "()Lcom/oplus/aiunit/vision/m4n;", "mainTrack", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTimeOverlayView;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTimeOverlayView;", "liveTimeTintView", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTextOverlayView;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTextOverlayView;", "liveTextTintView", "I", "liveTintEpoch", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewViewHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,856:1\n1#2:857\n351#3,11:858\n774#4:869\n865#4,2:870\n295#4,2:872\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewViewHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder\n*L\n420#1:858,11\n598#1:869\n598#1:870,2\n602#1:872,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewViewHolder extends RecyclerView.ViewHolder implements i, l4n, k4n {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, Integer, Bitmap> chromePlaceholderProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> selectedPageProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final WfPreviewImageView previewImage;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout previewHost;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final WfPreviewImageView previewBorder;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.watchface.business.creation.category.template.preview.session.a previewSession;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo boundDeviceInfo;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpStaticTrackHolder staticTrackHolder;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpVideoTrackHolder videoTrackHolder;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final r4n trackSwitcher;

    /* renamed from: t, reason: from kotlin metadata */
    public m4n mainTrack;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public FilteredTimeOverlayView liveTimeTintView;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public FilteredTextOverlayView liveTextTintView;

    /* renamed from: w, reason: from kotlin metadata */
    public int liveTintEpoch;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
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
    public static final class b implements Function1<Throwable, Unit> {
        public final /* synthetic */ c j;

        public b(c cVar) {
            this.j = cVar;
        }

        public final void a(Throwable th) {
            TemplatePreviewViewHolder.this.getPreviewImage().removeOnLayoutChangeListener(this.j);
            TemplatePreviewViewHolder.this.getPreviewHost().removeOnLayoutChangeListener(this.j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder$c", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements View.OnLayoutChangeListener {
        public final /* synthetic */ a.C0424a j;
        public final /* synthetic */ CancellableContinuation<Boolean> k;

        /* JADX WARN: Multi-variable type inference failed */
        public c(a.C0424a c0424a, CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.j = c0424a;
            this.k = cancellableContinuation;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (TemplatePreviewViewHolder.this.r(this.j) && this.k.isActive()) {
                TemplatePreviewViewHolder.this.getPreviewImage().removeOnLayoutChangeListener(this);
                TemplatePreviewViewHolder.this.getPreviewHost().removeOnLayoutChangeListener(this);
                CancellableContinuation<Boolean> cancellableContinuation = this.k;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }
    }

    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder$d", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "Landroid/view/View;", "view", "", "hostWidth", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "layerZ", "", "e", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "g", "Lcom/oplus/aiunit/vision/dzd;", "spec", "", "f", "(Lcom/oplus/aiunit/vision/dzd;I)J", "", "refreshKey", "overlayId", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;J)V", "c", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements TemplatePackExportOverlayBinder.a {
        public d() {
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void a(long overlayId) {
            TemplatePreviewViewHolder.this.getPreviewSession().e1(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void b(long overlayId) {
            TemplatePreviewViewHolder.this.getPreviewSession().k0(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void c(long overlayId) {
            TemplatePreviewViewHolder.this.getPreviewSession().f1(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void d(long overlayId) {
            TemplatePreviewViewHolder.this.getPreviewSession().l0(overlayId);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void e(View view, int hostWidth, DepthOverlayExportTrack exportTrack, int layerZ) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            TemplatePreviewViewHolder.this.getPreviewSession().c0(view, hostWidth, exportTrack, layerZ);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public long f(dzd spec, int hostWidth) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            return TemplatePreviewViewHolder.this.getPreviewSession().c1(spec, hostWidth);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void g(View view, int hostWidth, DepthOverlayExportTrack exportTrack, int layerZ) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            TemplatePreviewViewHolder.this.getPreviewSession().S0(view, hostWidth, exportTrack, layerZ);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder.a
        public void h(String refreshKey, long overlayId) {
            Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
            TemplatePreviewViewHolder.this.getPreviewSession().q0(refreshKey, overlayId);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [T, com.oplus.aiunit.vision.r4n] */
    public TemplatePreviewViewHolder(@NotNull View itemView, @Nullable Proto.DeviceInfo deviceInfo, @NotNull Function2<? super Integer, ? super Integer, Bitmap> chromePlaceholderProvider, @NotNull Function0<Integer> selectedPageProvider) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(chromePlaceholderProvider, "chromePlaceholderProvider");
        Intrinsics.checkNotNullParameter(selectedPageProvider, "selectedPageProvider");
        this.chromePlaceholderProvider = chromePlaceholderProvider;
        this.selectedPageProvider = selectedPageProvider;
        View viewFindViewById = itemView.findViewById(R$id.iv_template_preview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.previewImage = (WfPreviewImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R$id.preview_host);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.previewHost = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R$id.iv_template_preview_border);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.previewBorder = (WfPreviewImageView) viewFindViewById3;
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        this.scope = coroutineScopeMainScope;
        a.Companion companion = com.heytap.health.watchface.business.creation.category.template.preview.session.a.INSTANCE;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.previewSession = companion.a(context, TemplatePreviewProfile.VP, coroutineScopeMainScope);
        this.boundDeviceInfo = deviceInfo;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TemplateVpStaticTrackHolder templateVpStaticTrackHolder = new TemplateVpStaticTrackHolder(this, getPreviewSession(), coroutineScopeMainScope, new Function0() { // from class: com.oplus.aiunit.vision.mzm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplatePreviewViewHolder.O(objectRef));
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.nzm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TemplatePreviewViewHolder.P(this.i, (TemplatePreviewFrame) obj, (VpBindMode) obj2);
            }
        });
        this.staticTrackHolder = templateVpStaticTrackHolder;
        TemplateVpVideoTrackHolder templateVpVideoTrackHolder = new TemplateVpVideoTrackHolder(this, getPreviewSession(), chromePlaceholderProvider, coroutineScopeMainScope, new Function0() { // from class: com.oplus.aiunit.vision.ozm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplatePreviewViewHolder.Q(objectRef));
            }
        });
        this.videoTrackHolder = templateVpVideoTrackHolder;
        templateVpVideoTrackHolder.b0(new Function0() { // from class: com.oplus.aiunit.vision.pzm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplatePreviewViewHolder.R(this.i);
            }
        });
        this.trackSwitcher = new r4n(this, templateVpStaticTrackHolder, templateVpVideoTrackHolder);
        objectRef.element = getTrackSwitcher();
        this.mainTrack = new m4n(new q4n(this, templateVpStaticTrackHolder, "TemplateEditActivity"), new s4n(this, templateVpVideoTrackHolder, "TemplateEditActivity"), new Function0() { // from class: com.oplus.aiunit.vision.qzm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplatePreviewViewHolder.S(this.i));
            }
        });
        getPreviewImage().setBorderColor(0);
        getPreviewImage().setInterBorderColor(0);
        q();
        e(deviceInfo);
        getPreviewSession().p1(this);
        getPreviewSession().k(new Function0() { // from class: com.oplus.aiunit.vision.rzm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplatePreviewViewHolder.T(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.szm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplatePreviewViewHolder.U(this.i);
            }
        });
    }

    public static final void I0(Function0 function0, TemplatePreviewViewHolder templatePreviewViewHolder, TemplatePreviewFrame templatePreviewFrame) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            VpBindMode vpBindMode = templatePreviewViewHolder.getPreviewSession().v() ? VpBindMode.LIVE_MASK : VpBindMode.BAKED_PATH;
            hnp.a("TemplateEditActivity", "vp_preview composeFailure recreate page=" + templatePreviewFrame.getPageId() + " mode=" + vpBindMode);
            templatePreviewViewHolder.getPreviewSession().I0(templatePreviewFrame, vpBindMode);
        }
    }

    public static /* synthetic */ void L0(TemplatePreviewViewHolder templatePreviewViewHolder, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        templatePreviewViewHolder.K0(z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean O(Ref.ObjectRef objectRef) {
        r4n r4nVar;
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("switcherRef");
            r4nVar = null;
        } else {
            r4nVar = (r4n) t;
        }
        return r4nVar.getBoundRequiresLibVideo();
    }

    public static final Unit P(TemplatePreviewViewHolder templatePreviewViewHolder, TemplatePreviewFrame frame, VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        if (templatePreviewViewHolder.mainTrack != null) {
            templatePreviewViewHolder.l0().m(frame, templatePreviewViewHolder.getBindingAdapterPosition() == templatePreviewViewHolder.k(), trackMode);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean Q(Ref.ObjectRef objectRef) {
        r4n r4nVar;
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("switcherRef");
            r4nVar = null;
        } else {
            r4nVar = (r4n) t;
        }
        return r4nVar.getBoundRequiresLibVideo();
    }

    public static final Unit R(TemplatePreviewViewHolder templatePreviewViewHolder) {
        templatePreviewViewHolder.getPreviewSession().o1();
        return Unit.INSTANCE;
    }

    public static final boolean S(TemplatePreviewViewHolder templatePreviewViewHolder) {
        return templatePreviewViewHolder.getTrackSwitcher().getBoundRequiresLibVideo();
    }

    public static final Unit T(TemplatePreviewViewHolder templatePreviewViewHolder) {
        templatePreviewViewHolder.getPreviewSession().h1();
        return Unit.INSTANCE;
    }

    public static final Unit U(TemplatePreviewViewHolder templatePreviewViewHolder) {
        templatePreviewViewHolder.getPreviewSession().w0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CatalogRefreshResult X(TemplatePreviewViewHolder templatePreviewViewHolder, TemplatePreviewFrame templatePreviewFrame, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return templatePreviewViewHolder.W(templatePreviewFrame, z, function0);
    }

    public static /* synthetic */ void e0(TemplatePreviewViewHolder templatePreviewViewHolder, TemplatePreviewFrame templatePreviewFrame, boolean z, VpBindMode vpBindMode, int i, Object obj) {
        if ((i & 4) != 0) {
            vpBindMode = VpBindMode.BAKED_PATH;
        }
        templatePreviewViewHolder.d0(templatePreviewFrame, z, vpBindMode);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void A(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        a.C0424a c0424aB = b();
        if (!r(c0424aB)) {
            v(c0424aB);
        }
        this.videoTrackHolder.B(frame);
    }

    public final void A0(@NotNull TemplatePreviewFrame frame, @Nullable Proto.DeviceInfo deviceInfo, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        this.videoTrackHolder.e0(frame);
        l0().s(frame, deviceInfo, trackMode);
    }

    public final void B0() {
        i0();
        this.videoTrackHolder.x();
        l0().F();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    @Nullable
    public Object C(@NotNull a.C0424a c0424a, @NotNull Function0<Boolean> function0, @NotNull TemplatePreviewFrame templatePreviewFrame, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        if (r(c0424a)) {
            return Boxing.boxBoolean(true);
        }
        if (!function0.invoke().booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        c cVar = new c(c0424a, cancellableContinuationImpl);
        getPreviewImage().addOnLayoutChangeListener(cVar);
        getPreviewHost().addOnLayoutChangeListener(cVar);
        getPreviewImage().requestLayout();
        getPreviewHost().requestLayout();
        if (r(c0424a) && cancellableContinuationImpl.isActive()) {
            getPreviewImage().removeOnLayoutChangeListener(cVar);
            getPreviewHost().removeOnLayoutChangeListener(cVar);
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(true)));
        }
        cancellableContinuationImpl.invokeOnCancellation(new b(cVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void C0() {
        i0();
        FilteredTimeOverlayView filteredTimeOverlayView = this.liveTimeTintView;
        if (filteredTimeOverlayView != null) {
            ViewParent parent = filteredTimeOverlayView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(filteredTimeOverlayView);
            }
        }
        this.liveTimeTintView = null;
        FilteredTextOverlayView filteredTextOverlayView = this.liveTextTintView;
        if (filteredTextOverlayView != null) {
            ViewParent parent2 = filteredTextOverlayView.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(filteredTextOverlayView);
            }
        }
        this.liveTextTintView = null;
        this.videoTrackHolder.x();
        l0().y();
        getPreviewSession().release();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.l4n
    @NotNull
    /* renamed from: D, reason: from getter */
    public WfPreviewImageView getPreviewImage() {
        return this.previewImage;
    }

    public final void D0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        l0().T(frame);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void E(@NotNull final TemplatePreviewFrame frame, @NotNull final Function0<Boolean> isStillCurrent) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(isStillCurrent, "isStillCurrent");
        getPreviewHost().post(new Runnable() { // from class: com.oplus.aiunit.vision.lzm
            @Override // java.lang.Runnable
            public final void run() {
                TemplatePreviewViewHolder.I0(isStillCurrent, this, frame);
            }
        });
    }

    public final TemplateTopOverlayData E0(TemplatePreviewFrame frame, String slotId) {
        List<TemplateTopOverlayData> listM = frame.m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            TemplateTopOverlayData templateTopOverlayData = (TemplateTopOverlayData) obj;
            String imagePath = templateTopOverlayData.getImagePath();
            if (imagePath == null || StringsKt.isBlank(imagePath)) {
                String text = templateTopOverlayData.getText();
                if (text != null && !StringsKt.isBlank(text)) {
                    arrayList.add(obj);
                }
            }
        }
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateTopOverlayData) next).getSlotId(), slotId)) {
                obj2 = next;
                break;
            }
        }
        TemplateTopOverlayData templateTopOverlayData2 = (TemplateTopOverlayData) obj2;
        return templateTopOverlayData2 == null ? (TemplateTopOverlayData) CollectionsKt.firstOrNull((List) arrayList) : templateTopOverlayData2;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void F(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        getPreviewSession().Z0();
        getPreviewSession().P0();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(getPreviewHost().getWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(getPreviewHost().getHeight(), 1);
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        TemplateImageItem templateImageItemA = templateImageItem != null ? rtm.a(templateImageItem) : null;
        PackLayerAssignment packLayerAssignmentC = myd.a.c(frame);
        TemplatePackExportOverlayBinder templatePackExportOverlayBinder = TemplatePackExportOverlayBinder.a;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TemplatePackExportOverlayBinder.c(templatePackExportOverlayBinder, context, templateImageItemA != null ? templateImageItemA.getBorder() : null, iCoerceAtLeast, iCoerceAtLeast2, packLayerAssignmentC, N0(), null, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface F0(TemplateTopOverlayData overlay) {
        Typeface typefaceM4889constructorimpl;
        Object objM4889constructorimpl;
        Typeface typeface = overlay.getTypeface();
        if (typeface == null) {
            String fontFamily = overlay.getFontFamily();
            if (fontFamily == null) {
                typeface = null;
            } else {
                if (StringsKt.isBlank(fontFamily)) {
                    fontFamily = null;
                }
                if (fontFamily != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(fontFamily, 0));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    typeface = (Typeface) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
                }
            }
        }
        int iS0 = s0(overlay.getFontWeight());
        try {
            Result.Companion companion3 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(typeface, iS0, false));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(typefaceM4889constructorimpl) == null) {
            typeface = typefaceM4889constructorimpl;
        }
        return typeface;
    }

    public final void G0() {
        l0().g();
    }

    public final void H0(TemplatePreviewFrame frame, boolean play) {
        if (frame != null && this.videoTrackHolder.f0(frame)) {
            this.videoTrackHolder.y(frame, play);
            return;
        }
        getPreviewSession().c();
        if (play) {
            getPreviewSession().play();
        }
    }

    public final void J0(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (getTrackSwitcher().getBoundRequiresLibVideo()) {
            this.videoTrackHolder.c0(bitmap);
        }
    }

    public final void K0(boolean shouldPlay, boolean suppressResumeCompose) {
        l0().l(shouldPlay, suppressResumeCompose);
    }

    public final void M0(@Nullable Proto.DeviceInfo deviceInfo) {
        n(deviceInfo);
        e(deviceInfo);
    }

    public final TemplatePackExportOverlayBinder.a N0() {
        return new d();
    }

    @NotNull
    public final CatalogRefreshResult W(@NotNull TemplatePreviewFrame frame, boolean videoSave, @Nullable Function0<Unit> onFullDeferred) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (getPreviewSession().Q0(frame)) {
            return CatalogRefreshResult.Incremental;
        }
        if (onFullDeferred != null && VpLiveRecomposeTracker.a.d() && getPreviewSession().u()) {
            onFullDeferred.invoke();
            return CatalogRefreshResult.Deferred;
        }
        this.videoTrackHolder.e0(frame);
        l0().k(frame, videoSave);
        return CatalogRefreshResult.Remounted;
    }

    public final void Y(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        l0().U(frame);
    }

    public void Z(int argb, @NotNull String slotId, @NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateTopOverlayData templateTopOverlayDataE0 = E0(frame, slotId);
        if (templateTopOverlayDataE0 == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(getPreviewHost().getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(getPreviewImage().getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return;
            }
        }
        int iIntValue = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(getPreviewHost().getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(getPreviewImage().getHeight());
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                return;
            }
        }
        int iIntValue2 = numValueOf2.intValue();
        int left = (getPreviewHost().getWidth() > 0 ? getPreviewHost() : getPreviewImage()).getLeft();
        int top = (getPreviewHost().getHeight() > 0 ? getPreviewHost() : getPreviewImage()).getTop();
        View view = this.itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        FilteredTextOverlayView filteredTextOverlayView = this.liveTextTintView;
        if (filteredTextOverlayView == null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FilteredTextOverlayView filteredTextOverlayView2 = new FilteredTextOverlayView(context, null, 0, 6, null);
            this.liveTextTintView = filteredTextOverlayView2;
            viewGroup.addView(filteredTextOverlayView2);
            filteredTextOverlayView = filteredTextOverlayView2;
        }
        ViewGroup.LayoutParams layoutParams = filteredTextOverlayView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iIntValue, iIntValue2);
        }
        layoutParams2.width = iIntValue;
        layoutParams2.height = iIntValue2;
        layoutParams2.leftMargin = left;
        layoutParams2.topMargin = top;
        layoutParams2.gravity = 0;
        filteredTextOverlayView.setLayoutParams(layoutParams2);
        Typeface typeface = templateTopOverlayDataE0.getTypeface();
        if (typeface == null) {
            typeface = F0(templateTopOverlayDataE0);
        }
        FilteredTextOverlayView filteredTextOverlayView3 = filteredTextOverlayView;
        filteredTextOverlayView3.a(templateTopOverlayDataE0, typeface, frame.getScreenWidth(), frame.getScreenHeight(), argb);
        filteredTextOverlayView3.setVisibility(0);
        filteredTextOverlayView3.bringToFront();
        t0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i, com.oplus.aiunit.vision.l4n
    /* renamed from: a, reason: from getter */
    public int getLiveTintEpoch() {
        return this.liveTintEpoch;
    }

    public void a0(int argb, @NotNull TemplatePreviewFrame frame) {
        Bitmap timeBp;
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateTimeState time = frame.getTime();
        if (time == null || (timeBp = time.getTimeBp()) == null) {
            return;
        }
        if (timeBp.isRecycled()) {
            timeBp = null;
        }
        if (timeBp == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(getPreviewHost().getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(getPreviewImage().getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return;
            }
        }
        int iIntValue = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(getPreviewHost().getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(getPreviewImage().getHeight());
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                return;
            }
        }
        int iIntValue2 = numValueOf2.intValue();
        int left = (getPreviewHost().getWidth() > 0 ? getPreviewHost() : getPreviewImage()).getLeft();
        int top = (getPreviewHost().getHeight() > 0 ? getPreviewHost() : getPreviewImage()).getTop();
        float fCoerceAtLeast = iIntValue / RangesKt.coerceAtLeast(frame.getScreenWidth(), 1);
        float fCoerceAtLeast2 = iIntValue2 / RangesKt.coerceAtLeast(frame.getScreenHeight(), 1);
        Float width = time.getWidth();
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) ((width != null ? width.floatValue() : timeBp.getWidth()) * fCoerceAtLeast), 1);
        Float height = time.getHeight();
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) ((height != null ? height.floatValue() : timeBp.getHeight()) * fCoerceAtLeast2), 1);
        Float startX = time.getStartX();
        int iFloatValue = left + ((int) ((startX != null ? startX.floatValue() : 0.0f) * fCoerceAtLeast));
        Float startY = time.getStartY();
        int iFloatValue2 = top + ((int) ((startY != null ? startY.floatValue() : 0.0f) * fCoerceAtLeast2));
        View view = this.itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        FilteredTimeOverlayView filteredTimeOverlayView = this.liveTimeTintView;
        if (filteredTimeOverlayView == null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FilteredTimeOverlayView filteredTimeOverlayView2 = new FilteredTimeOverlayView(context, null, 0, 6, null);
            this.liveTimeTintView = filteredTimeOverlayView2;
            viewGroup.addView(filteredTimeOverlayView2);
            filteredTimeOverlayView = filteredTimeOverlayView2;
        }
        ViewGroup.LayoutParams layoutParams = filteredTimeOverlayView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iCoerceAtLeast, iCoerceAtLeast2);
        }
        layoutParams2.width = iCoerceAtLeast;
        layoutParams2.height = iCoerceAtLeast2;
        layoutParams2.leftMargin = iFloatValue;
        layoutParams2.topMargin = iFloatValue2;
        layoutParams2.gravity = 0;
        filteredTimeOverlayView.setLayoutParams(layoutParams2);
        filteredTimeOverlayView.setOverlayBitmap(timeBp);
        filteredTimeOverlayView.setTintColor(Integer.valueOf(argb));
        filteredTimeOverlayView.setVisibility(0);
        filteredTimeOverlayView.bringToFront();
        t0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i, com.oplus.aiunit.vision.l4n
    @NotNull
    public a.C0424a b() {
        if (getPreviewImage().getWidth() <= 0 || getPreviewImage().getHeight() <= 0) {
            getPreviewImage().requestLayout();
        }
        Integer numValueOf = Integer.valueOf(getPreviewImage().getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(getPreviewImage().getMinimumWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                a.C0424a c0424aK = getPreviewImage().k(RangesKt.coerceAtLeast(getPreviewImage().getLayoutParams().width, 1));
                Intrinsics.checkNotNullExpressionValue(c0424aK, "resolvePreviewMetrics(...)");
                return c0424aK;
            }
        }
        a.C0424a c0424aK2 = getPreviewImage().k(RangesKt.coerceAtLeast(numValueOf.intValue(), 1));
        ViewGroup.LayoutParams layoutParams = getPreviewHost().getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(c0424aK2.c, c0424aK2.d);
        }
        int i = layoutParams2.width;
        int i2 = c0424aK2.c;
        if (i != i2 || layoutParams2.height != c0424aK2.d) {
            layoutParams2.width = i2;
            layoutParams2.height = c0424aK2.d;
            layoutParams2.gravity = 17;
            getPreviewHost().setLayoutParams(layoutParams2);
            getPreviewHost().requestLayout();
        }
        Intrinsics.checkNotNull(c0424aK2);
        return c0424aK2;
    }

    @Nullable
    public final Object b0(long j, @NotNull Continuation<? super Boolean> continuation) {
        return l0().a(j, continuation);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i, com.oplus.aiunit.vision.l4n
    public void c(int generation) {
        if (generation != this.liveTintEpoch) {
            return;
        }
        i0();
    }

    public final void c0(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @Nullable Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.videoTrackHolder.e0(frame);
        l0().i(frame, shouldPlay, deviceInfo);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i, com.oplus.aiunit.vision.l4n
    @NotNull
    /* renamed from: d, reason: from getter */
    public FrameLayout getPreviewHost() {
        return this.previewHost;
    }

    public final void d0(@NotNull TemplatePreviewFrame frame, boolean shouldPlay, @NotNull VpBindMode trackMode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(trackMode, "trackMode");
        this.videoTrackHolder.e0(frame);
        l0().m(frame, shouldPlay, trackMode);
    }

    @Override // com.oplus.aiunit.vision.k4n
    public void e(@Nullable Proto.DeviceInfo deviceInfo) {
        q();
        if (deviceInfo != null) {
            getPreviewImage().setDeviceInfo(deviceInfo);
            this.previewBorder.setDeviceInfo(deviceInfo);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void f(@NotNull TemplatePreviewFrame frame, @NotNull VpOverlayRefreshPlan refreshPlan) {
        TemplatePackExportOverlayBinder.a aVar;
        TemplatePackExportOverlayBinder templatePackExportOverlayBinder;
        int i;
        Context context;
        Bitmap border;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(refreshPlan, "refreshPlan");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(getPreviewHost().getWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(getPreviewHost().getHeight(), 1);
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        TemplateImageItem templateImageItemA = templateImageItem != null ? rtm.a(templateImageItem) : null;
        PackLayerAssignment packLayerAssignmentC = myd.a.c(frame);
        Bitmap bitmapK = TemplateSlotPreviewPipeline.a.k((templateImageItemA == null || frame.getIsMultiImage()) ? null : templateImageItemA, RangesKt.coerceAtLeast(frame.getScreenWidth(), 1), RangesKt.coerceAtLeast(frame.getScreenHeight(), 1), true, frame.getIsMultiImage(), frame.d());
        TemplatePackExportOverlayBinder templatePackExportOverlayBinder2 = TemplatePackExportOverlayBinder.a;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TemplateImageItem templateImageItem2 = templateImageItemA;
        OverlayScene overlayScene = OverlayScene.VP;
        TemplatePreviewViewHolder$buildOverlayLayers$1 templatePreviewViewHolder$buildOverlayLayers$1 = new TemplatePreviewViewHolder$buildOverlayLayers$1(this);
        TemplatePackExportOverlayBinder.a aVarN0 = N0();
        if (templateImageItem2 != null) {
            border = templateImageItem2.getBorder();
            aVar = aVarN0;
            templatePackExportOverlayBinder = templatePackExportOverlayBinder2;
            i = iCoerceAtLeast;
            context = context2;
        } else {
            aVar = aVarN0;
            templatePackExportOverlayBinder = templatePackExportOverlayBinder2;
            i = iCoerceAtLeast;
            context = context2;
            border = null;
        }
        templatePackExportOverlayBinder.d(context, frame, i, iCoerceAtLeast2, overlayScene, templatePreviewViewHolder$buildOverlayLayers$1, aVar, packLayerAssignmentC, border, bitmapK, refreshPlan);
    }

    public final void f0() {
        l0().o();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public boolean g() {
        return this.videoTrackHolder.D();
    }

    @Nullable
    public final Bitmap g0() {
        if (getTrackSwitcher().getBoundRequiresLibVideo()) {
            return this.videoTrackHolder.u();
        }
        return null;
    }

    public final void h0() {
        if (getTrackSwitcher().getBoundRequiresLibVideo()) {
            this.videoTrackHolder.w();
        }
    }

    public void i0() {
        k0();
        j0();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void j(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        getTrackSwitcher().b(dzm.a(frame));
        this.videoTrackHolder.N(frame);
    }

    public void j0() {
        FilteredTextOverlayView filteredTextOverlayView = this.liveTextTintView;
        if (filteredTextOverlayView != null) {
            filteredTextOverlayView.setVisibility(8);
        }
    }

    @Override // com.oplus.aiunit.vision.k4n
    public int k() {
        return this.selectedPageProvider.invoke().intValue();
    }

    public void k0() {
        FilteredTimeOverlayView filteredTimeOverlayView = this.liveTimeTintView;
        if (filteredTimeOverlayView != null) {
            filteredTimeOverlayView.setVisibility(8);
            filteredTimeOverlayView.setTintColor(null);
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void l(@NotNull TemplateVpPreviewScene scene, boolean shouldRun, @Nullable TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!shouldRun) {
            this.videoTrackHolder.M();
            getPreviewSession().b();
            return;
        }
        if (getPreviewSession().G0() && getPreviewSession().f()) {
            getPreviewSession().d();
            int i = a.$EnumSwitchMapping$0[scene.ordinal()];
            if (i == 1) {
                H0(frame, true);
            } else if (i == 2) {
                H0(frame, frame != null && dzm.a(frame) && frame.getIsMultiImage());
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @NotNull
    public final m4n l0() {
        m4n m4nVar = this.mainTrack;
        if (m4nVar != null) {
            return m4nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainTrack");
        return null;
    }

    @Override // com.oplus.aiunit.vision.k4n
    @NotNull
    /* renamed from: m, reason: from getter */
    public com.heytap.health.watchface.business.creation.category.template.preview.session.a getPreviewSession() {
        return this.previewSession;
    }

    public final boolean m0() {
        return l0().E();
    }

    @Override // com.oplus.aiunit.vision.k4n
    public void n(@Nullable Proto.DeviceInfo deviceInfo) {
        this.boundDeviceInfo = deviceInfo;
    }

    public final boolean n0() {
        return l0().v();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) {
        Object objK = this.videoTrackHolder.K(continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public final boolean o0() {
        return l0().n();
    }

    @Override // com.oplus.aiunit.vision.l4n
    public void p(int hostWidth, int hostHeight) {
        View childAt;
        if (hostWidth <= 0 || hostHeight <= 0 || (childAt = getPreviewHost().getChildAt(0)) == null) {
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(hostWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(hostHeight, 1073741824));
        childAt.layout(0, 0, hostWidth, hostHeight);
        getPreviewHost().invalidate();
    }

    public final boolean p0() {
        return l0().f();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void q() {
        if (!getTrackSwitcher().getBoundRequiresLibVideo()) {
            if (getPreviewImage().getDrawable() == null) {
                getPreviewImage().setImageResource(R$drawable.watch_face_album_error_photo);
                return;
            }
            return;
        }
        if (this.videoTrackHolder.F()) {
            hnp.a("TemplateEditActivity", "vp_preview ensureChrome coverHolding keepCover awaitReveal=" + this.videoTrackHolder.H() + " bindInFlight=" + o0() + " ready=" + getPreviewSession().f());
            return;
        }
        if (this.videoTrackHolder.E()) {
            hnp.a("TemplateEditActivity", "vp_preview ensureChrome black blackHolding=true bindInFlight=" + o0() + " ready=" + getPreviewSession().f());
            this.videoTrackHolder.A();
            return;
        }
        hnp.a("TemplateEditActivity", "vp_preview ensureChrome transparent bindInFlight=" + o0() + " ready=" + getPreviewSession().f());
        this.videoTrackHolder.n();
    }

    public final void q0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.videoTrackHolder.e0(frame);
        l0().I(frame);
    }

    @Override // com.oplus.aiunit.vision.l4n
    public boolean r(@NotNull a.C0424a metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return getPreviewImage().getWidth() > 0 && getPreviewImage().getHeight() > 0 && getPreviewHost().getWidth() == metrics.c && getPreviewHost().getHeight() == metrics.d;
    }

    public final boolean r0() {
        return l0().R();
    }

    @Override // com.oplus.aiunit.vision.k4n
    @Nullable
    /* renamed from: s, reason: from getter */
    public Proto.DeviceInfo getBoundDeviceInfo() {
        return this.boundDeviceInfo;
    }

    public final int s0(Integer weight) {
        return d4n.a.q(weight);
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public int t() {
        return this.selectedPageProvider.invoke().intValue();
    }

    public final void t0() {
        this.liveTintEpoch++;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    @Nullable
    public Object u(@NotNull Continuation<? super Boolean> continuation) {
        a.C0424a c0424aB = b();
        return (r(c0424aB) || v(c0424aB)) ? this.videoTrackHolder.o(continuation) : Boxing.boxBoolean(false);
    }

    public final void u0() {
        this.videoTrackHolder.x();
        l0().c();
    }

    @Override // com.oplus.aiunit.vision.l4n
    public boolean v(@NotNull a.C0424a metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        if (r(metrics)) {
            return true;
        }
        int i = metrics.c;
        int i2 = metrics.d;
        if (i > 0 && i2 > 0 && getPreviewImage().getWidth() > 0 && getPreviewImage().getHeight() > 0) {
            ViewParent parent = getPreviewHost().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                return false;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(viewGroup.getWidth(), getPreviewImage().getWidth());
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(viewGroup.getHeight(), getPreviewImage().getHeight());
            if (iCoerceAtLeast > 0 && iCoerceAtLeast2 > 0) {
                getPreviewHost().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
                int i3 = (iCoerceAtLeast - i) / 2;
                int i4 = (iCoerceAtLeast2 - i2) / 2;
                getPreviewHost().layout(i3, i4, i + i3, i2 + i4);
                return r(metrics);
            }
        }
        return false;
    }

    @Nullable
    public final e4n v0() {
        return l0().x();
    }

    @Override // com.oplus.aiunit.vision.k4n
    public int w() {
        return getBindingAdapterPosition();
    }

    public final void w0() {
        this.videoTrackHolder.M();
        l0().b();
    }

    @Override // com.oplus.aiunit.vision.k4n
    @NotNull
    /* renamed from: x, reason: from getter */
    public r4n getTrackSwitcher() {
        return this.trackSwitcher;
    }

    public final void x0() {
        l0().p();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public int y() {
        return getBindingAdapterPosition();
    }

    public final void y0() {
        if (getTrackSwitcher().getBoundRequiresLibVideo()) {
            this.videoTrackHolder.Q();
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.preview.session.i
    public void z() {
        this.videoTrackHolder.a0();
    }

    public final void z0(@NotNull TemplatePreviewFrame frame, @NotNull VpBindMode mode) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.videoTrackHolder.e0(frame);
        l0().r(frame, mode);
    }
}
