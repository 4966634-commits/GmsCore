package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportContext;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportSnapshot;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.e4n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.mym;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\f\u001a\u00020\tH\u0082@¢\u0006\u0004\b!\u0010\u001fJ\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020 H\u0082@¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u001e\u0010)\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0'H\u0086@¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b/\u00100J\"\u00103\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0086@¢\u0006\u0004\b3\u00104J\"\u00106\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\b\b\u0002\u00105\u001a\u00020\rH\u0086@¢\u0006\u0004\b6\u0010\u0011J\u0018\u00107\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0004\b7\u0010\u001fJ\"\u00108\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\b\b\u0002\u00105\u001a\u00020\rH\u0086@¢\u0006\u0004\b8\u0010\u0011J\u0017\u0010:\u001a\u00020\u000f2\b\b\u0002\u00109\u001a\u00020\r¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u000f¢\u0006\u0004\b>\u0010,J\u001f\u0010?\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020 ¢\u0006\u0004\b?\u0010@J'\u0010A\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000f¢\u0006\u0004\bC\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER \u0010I\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR.\u0010O\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150M0L0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010HR\u0018\u0010R\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\t0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010QR$\u0010\\\u001a\u00020\r2\u0006\u0010X\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u0010Y\u001a\u0004\bZ\u0010[R$\u0010^\u001a\u00020\r2\u0006\u0010X\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010Y\u001a\u0004\b]\u0010[¨\u0006_"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate;", "", "Lcom/oplus/aiunit/vision/mym;", "host", "<init>", "(Lcom/oplus/aiunit/vision/mym;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate$a;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate$a;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()I", "position", "", "awaitRender", "", "C", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "slotIndex", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILcom/oplus/aiunit/vision/azm;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "j", "(Lcom/oplus/aiunit/vision/azm;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "z", "(Lcom/oplus/aiunit/vision/azm;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "r", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", ExifInterface.LONGITUDE_EAST, "holder", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "(I)Ljava/lang/Integer;", "", "videoSlotIndices", "y", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "()V", "D", "(I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "t", "(I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "", "timeoutMs", "g", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRendering", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAMING_FORMAT_SS, "x", "skipResumePaused", TtmlNode.TAG_P, "(Z)V", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;)V", "k", "(Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/oplus/aiunit/vision/azm;)V", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/mym;", "", "b", "Ljava/util/Map;", "exportSnapshots", "c", "exportContexts", "", "Lkotlinx/coroutines/CompletableDeferred;", "d", "contextWaiters", "e", "Ljava/lang/Integer;", "packExportPausedPosition", "", "f", "Ljava/util/Set;", "deferredExportContextSlots", "packExportResumeSelectedPage", "value", "Z", "w", "()Z", "packExportInFlight", "getVpReleasedForSequenceExport", "vpReleasedForSequenceExport", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePackExportVpGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePackExportVpGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,569:1\n1869#2,2:570\n295#2,2:572\n295#2,2:575\n295#2,2:577\n295#2,2:586\n295#2,2:588\n295#2,2:590\n1056#2:592\n1869#2:593\n1869#2,2:594\n1870#2:596\n1869#2,2:597\n1869#2,2:599\n295#2,2:601\n295#2,2:603\n295#2,2:605\n295#2,2:607\n295#2,2:609\n295#2,2:611\n295#2,2:613\n1#3:574\n382#4,7:579\n*S KotlinDebug\n*F\n+ 1 TemplatePackExportVpGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate\n*L\n58#1:570,2\n66#1:572,2\n122#1:575,2\n135#1:577,2\n215#1:586,2\n228#1:588,2\n258#1:590,2\n320#1:592\n344#1:593\n346#1:594,2\n344#1:596\n399#1:597,2\n408#1:599,2\n424#1:601,2\n468#1:603,2\n479#1:605,2\n524#1:607,2\n547#1:609,2\n551#1:611,2\n564#1:613,2\n161#1:579,7\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final mym host;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, TemplatePackExportSnapshot> exportSnapshots;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, TemplatePackExportContext> exportContexts;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, List<CompletableDeferred<TemplatePackExportContext>>> contextWaiters;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Integer packExportPausedPosition;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> deferredExportContextSlots;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Integer packExportResumeSelectedPage;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean packExportInFlight;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean vpReleasedForSequenceExport;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate$a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "holder", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final TemplatePreviewViewHolder holder;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Bitmap bitmap;

        public a(@NotNull TemplatePreviewViewHolder holder, @NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.holder = holder;
            this.bitmap = bitmap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TemplatePreviewViewHolder getHolder() {
            return this.holder;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplatePackExportVpGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate\n*L\n1#1,328:1\n320#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((Number) t).intValue() == this.i ? 0 : 1), Integer.valueOf(((Number) t2).intValue() == this.i ? 0 : 1));
        }
    }

    public TemplatePackExportVpGate(@NotNull mym host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.exportSnapshots = new LinkedHashMap();
        this.exportContexts = new LinkedHashMap();
        this.contextWaiters = new LinkedHashMap();
        this.deferredExportContextSlots = new LinkedHashSet();
    }

    public static /* synthetic */ void q(TemplatePackExportVpGate templatePackExportVpGate, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        templatePackExportVpGate.p(z);
    }

    public final int A() {
        Integer num = this.packExportResumeSelectedPage;
        return (num == null || !RangesKt.until(0, this.host.c()).contains(num.intValue())) ? RangesKt.coerceIn(this.host.getSelectedPageInternal(), 0, RangesKt.coerceAtLeast(this.host.c() - 1, 0)) : num.intValue();
    }

    public final Integer B(int slotIndex) {
        Integer next;
        String str = "PageId" + (slotIndex + 1);
        Iterator<Integer> it = RangesKt.until(0, this.host.c()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(this.host.getItem(next.intValue()).getPageId(), str)) {
                break;
            }
        }
        Integer num = next;
        if (num != null) {
            return num;
        }
        Integer numValueOf = Integer.valueOf(slotIndex);
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue >= this.host.c()) {
            return null;
        }
        return numValueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a9, code lost:
    
        if (r2 != r4) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ee A[EDGE_INSN: B:102:0x01ee->B:86:0x01ee BREAK  A[LOOP:0: B:81:0x01da->B:104:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c A[PHI: r1 r14
  0x016c: PHI (r1v6 int) = (r1v3 int), (r1v14 int) binds: [B:63:0x0169, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r14v5 boolean) = (r14v3 boolean), (r14v7 boolean) binds: [B:63:0x0169, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(int i, boolean z, Continuation<? super Unit> continuation) {
        TemplatePackExportVpGate$resumeVpAfterPackExport$1 templatePackExportVpGate$resumeVpAfterPackExport$1;
        Object next;
        boolean z2;
        TemplatePreviewViewHolder templatePreviewViewHolder;
        int i2;
        TemplatePreviewViewHolder templatePreviewViewHolder2;
        boolean z3;
        Iterator<T> it;
        Object next2;
        TemplatePreviewViewHolder templatePreviewViewHolder3;
        Iterator<T> it2;
        TemplatePreviewViewHolder templatePreviewViewHolder4;
        int i3 = i;
        if (continuation instanceof TemplatePackExportVpGate$resumeVpAfterPackExport$1) {
            templatePackExportVpGate$resumeVpAfterPackExport$1 = (TemplatePackExportVpGate$resumeVpAfterPackExport$1) continuation;
            int i4 = templatePackExportVpGate$resumeVpAfterPackExport$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$resumeVpAfterPackExport$1.label = i4 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$resumeVpAfterPackExport$1 = new TemplatePackExportVpGate$resumeVpAfterPackExport$1(this, continuation);
            }
        }
        Object objB0 = templatePackExportVpGate$resumeVpAfterPackExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = templatePackExportVpGate$resumeVpAfterPackExport$1.label;
        Object obj = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objB0);
            if (i3 < 0 || i3 >= this.host.c()) {
                return Unit.INSTANCE;
            }
            Iterator<T> it3 = this.host.e().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == i3) {
                    break;
                }
            }
            TemplatePreviewViewHolder templatePreviewViewHolder5 = (TemplatePreviewViewHolder) next;
            if (templatePreviewViewHolder5 == null || !templatePreviewViewHolder5.p0()) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                TemplatePackExportVpGate$resumeVpAfterPackExport$2 templatePackExportVpGate$resumeVpAfterPackExport$2 = new TemplatePackExportVpGate$resumeVpAfterPackExport$2(this, i3, null);
                templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder5);
                templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
                z2 = z;
                templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
                templatePackExportVpGate$resumeVpAfterPackExport$1.label = 1;
                if (BuildersKt.withContext(main, templatePackExportVpGate$resumeVpAfterPackExport$2, templatePackExportVpGate$resumeVpAfterPackExport$1) != coroutine_suspended) {
                    templatePreviewViewHolder = templatePreviewViewHolder5;
                }
                return coroutine_suspended;
            }
            TemplatePreviewFrame item = this.host.getItem(i3);
            if (!dzm.a(item)) {
                templatePreviewViewHolder5.D0(item);
            }
            TemplatePreviewViewHolder.L0(templatePreviewViewHolder5, i3 == this.host.getSelectedPageInternal(), false, 2, null);
            if (i3 == this.host.getSelectedPageInternal()) {
                this.host.h(i3);
            }
            hnp.d("TemplateEditActivity", "packExport vp resumed pos=" + i3);
            return Unit.INSTANCE;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                z3 = templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0;
                i2 = templatePackExportVpGate$resumeVpAfterPackExport$1.I$0;
                templatePreviewViewHolder2 = (TemplatePreviewViewHolder) templatePackExportVpGate$resumeVpAfterPackExport$1.L$0;
                ResultKt.throwOnFailure(objB0);
                z2 = z3;
                i3 = i2;
                templatePreviewViewHolder = templatePreviewViewHolder2;
                templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
                templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
                templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
                templatePackExportVpGate$resumeVpAfterPackExport$1.label = 3;
                if (r(i3, templatePackExportVpGate$resumeVpAfterPackExport$1) != coroutine_suspended) {
                    it = this.host.e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    templatePreviewViewHolder3 = (TemplatePreviewViewHolder) next2;
                    if (templatePreviewViewHolder3 != null) {
                        templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder3);
                        templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
                        templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
                        templatePackExportVpGate$resumeVpAfterPackExport$1.label = 4;
                        objB0 = templatePreviewViewHolder3.b0(DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, templatePackExportVpGate$resumeVpAfterPackExport$1);
                    }
                    it2 = this.host.e().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                        }
                    }
                    templatePreviewViewHolder4 = (TemplatePreviewViewHolder) obj;
                    if (templatePreviewViewHolder4 == null) {
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            if (i5 == 3) {
                boolean z4 = templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0;
                int i6 = templatePackExportVpGate$resumeVpAfterPackExport$1.I$0;
                ResultKt.throwOnFailure(objB0);
                z2 = z4;
                i3 = i6;
                it = this.host.e().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    if (((TemplatePreviewViewHolder) next2).getBindingAdapterPosition() == i3) {
                        break;
                    }
                }
                templatePreviewViewHolder3 = (TemplatePreviewViewHolder) next2;
                if (templatePreviewViewHolder3 != null && !templatePreviewViewHolder3.p0()) {
                    templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder3);
                    templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
                    templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
                    templatePackExportVpGate$resumeVpAfterPackExport$1.label = 4;
                    objB0 = templatePreviewViewHolder3.b0(DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, templatePackExportVpGate$resumeVpAfterPackExport$1);
                }
                it2 = this.host.e().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                    }
                }
                templatePreviewViewHolder4 = (TemplatePreviewViewHolder) obj;
                if (templatePreviewViewHolder4 == null) {
                    hnp.g("TemplateEditActivity", "packExport vp not ready after resume pos=" + i3);
                }
                return Unit.INSTANCE;
            }
            if (i5 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = templatePackExportVpGate$resumeVpAfterPackExport$1.I$0;
            ResultKt.throwOnFailure(objB0);
            hnp.d("TemplateEditActivity", "packExportResume awaitRender pos=" + i3 + " ready=" + ((Boolean) objB0).booleanValue());
            it2 = this.host.e().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next3 = it2.next();
                if (((TemplatePreviewViewHolder) next3).getBindingAdapterPosition() == i3) {
                    obj = next3;
                    break;
                }
            }
            templatePreviewViewHolder4 = (TemplatePreviewViewHolder) obj;
            if (templatePreviewViewHolder4 == null || !templatePreviewViewHolder4.p0()) {
                hnp.g("TemplateEditActivity", "packExport vp not ready after resume pos=" + i3);
            } else {
                if (i3 == this.host.getSelectedPageInternal()) {
                    this.host.h(i3);
                }
                hnp.d("TemplateEditActivity", "packExport vp ready after resume pos=" + i3 + " active=" + (i3 == this.host.getSelectedPageInternal()));
            }
            return Unit.INSTANCE;
        }
        boolean z5 = templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0;
        int i7 = templatePackExportVpGate$resumeVpAfterPackExport$1.I$0;
        templatePreviewViewHolder = (TemplatePreviewViewHolder) templatePackExportVpGate$resumeVpAfterPackExport$1.L$0;
        ResultKt.throwOnFailure(objB0);
        z2 = z5;
        i3 = i7;
        hnp.d("TemplateEditActivity", "packExport vp resume rebind scheduled pos=" + i3 + " awaitRender=" + z2);
        if (!z2) {
            return Unit.INSTANCE;
        }
        if (i3 == this.host.getSelectedPageInternal()) {
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            TemplatePackExportVpGate$resumeVpAfterPackExport$3 templatePackExportVpGate$resumeVpAfterPackExport$3 = new TemplatePackExportVpGate$resumeVpAfterPackExport$3(this, i3, null);
            templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
            templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
            templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
            templatePackExportVpGate$resumeVpAfterPackExport$1.label = 2;
            if (BuildersKt.withContext(main2, templatePackExportVpGate$resumeVpAfterPackExport$3, templatePackExportVpGate$resumeVpAfterPackExport$1) != coroutine_suspended) {
                i2 = i3;
                templatePreviewViewHolder2 = templatePreviewViewHolder;
                z3 = z2;
                z2 = z3;
                i3 = i2;
                templatePreviewViewHolder = templatePreviewViewHolder2;
                templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
                templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
                templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
                templatePackExportVpGate$resumeVpAfterPackExport$1.label = 3;
                if (r(i3, templatePackExportVpGate$resumeVpAfterPackExport$1) != coroutine_suspended) {
                }
            }
        } else {
            templatePackExportVpGate$resumeVpAfterPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
            templatePackExportVpGate$resumeVpAfterPackExport$1.I$0 = i3;
            templatePackExportVpGate$resumeVpAfterPackExport$1.Z$0 = z2;
            templatePackExportVpGate$resumeVpAfterPackExport$1.label = 3;
            if (r(i3, templatePackExportVpGate$resumeVpAfterPackExport$1) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Nullable
    public final TemplatePackExportSnapshot D(int slotIndex) {
        Integer numB;
        Object next;
        if (!this.vpReleasedForSequenceExport && (numB = B(slotIndex)) != null) {
            int iIntValue = numB.intValue();
            Iterator<T> it = this.host.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == iIntValue) {
                    break;
                }
            }
            TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
            if (templatePreviewViewHolder != null) {
                l(Integer.valueOf(slotIndex), templatePreviewViewHolder);
            }
            return this.exportSnapshots.get(Integer.valueOf(slotIndex));
        }
        return this.exportSnapshots.get(Integer.valueOf(slotIndex));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(int i, Continuation<? super TemplatePreviewViewHolder> continuation) {
        TemplatePackExportVpGate$waitForHolder$1 templatePackExportVpGate$waitForHolder$1;
        long jCurrentTimeMillis;
        if (continuation instanceof TemplatePackExportVpGate$waitForHolder$1) {
            templatePackExportVpGate$waitForHolder$1 = (TemplatePackExportVpGate$waitForHolder$1) continuation;
            int i2 = templatePackExportVpGate$waitForHolder$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$waitForHolder$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$waitForHolder$1 = new TemplatePackExportVpGate$waitForHolder$1(this, continuation);
            }
        }
        Object obj = templatePackExportVpGate$waitForHolder$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templatePackExportVpGate$waitForHolder$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = templatePackExportVpGate$waitForHolder$1.J$0;
            i = templatePackExportVpGate$waitForHolder$1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            Object obj2 = null;
            if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                for (Object obj3 : this.host.e()) {
                    if (((TemplatePreviewViewHolder) obj3).getBindingAdapterPosition() == i) {
                        return obj3;
                    }
                }
                return null;
            }
            Iterator<T> it = this.host.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == i) {
                    obj2 = next;
                    break;
                }
            }
            TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) obj2;
            if (templatePreviewViewHolder != null) {
                return templatePreviewViewHolder;
            }
            templatePackExportVpGate$waitForHolder$1.I$0 = i;
            templatePackExportVpGate$waitForHolder$1.J$0 = jCurrentTimeMillis;
            templatePackExportVpGate$waitForHolder$1.label = 1;
        } while (DelayKt.delay(50L, templatePackExportVpGate$waitForHolder$1) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(TemplatePreviewViewHolder templatePreviewViewHolder, Continuation<? super Unit> continuation) {
        TemplatePackExportVpGate$waitUntilPreviewReady$1 templatePackExportVpGate$waitUntilPreviewReady$1;
        long jCurrentTimeMillis;
        if (continuation instanceof TemplatePackExportVpGate$waitUntilPreviewReady$1) {
            templatePackExportVpGate$waitUntilPreviewReady$1 = (TemplatePackExportVpGate$waitUntilPreviewReady$1) continuation;
            int i = templatePackExportVpGate$waitUntilPreviewReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$waitUntilPreviewReady$1.label = i - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$waitUntilPreviewReady$1 = new TemplatePackExportVpGate$waitUntilPreviewReady$1(this, continuation);
            }
        }
        Object obj = templatePackExportVpGate$waitUntilPreviewReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templatePackExportVpGate$waitUntilPreviewReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = templatePackExportVpGate$waitUntilPreviewReady$1.J$0;
            templatePreviewViewHolder = (TemplatePreviewViewHolder) templatePackExportVpGate$waitUntilPreviewReady$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis && !templatePreviewViewHolder.p0()) {
            templatePackExportVpGate$waitUntilPreviewReady$1.L$0 = templatePreviewViewHolder;
            templatePackExportVpGate$waitUntilPreviewReady$1.J$0 = jCurrentTimeMillis;
            templatePackExportVpGate$waitUntilPreviewReady$1.label = 1;
            if (DelayKt.delay(50L, templatePackExportVpGate$waitUntilPreviewReady$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i, long j, @NotNull Continuation<? super TemplatePackExportContext> continuation) {
        TemplatePackExportVpGate$awaitExportContextForSlot$1 templatePackExportVpGate$awaitExportContextForSlot$1;
        long jCoerceAtLeast;
        CompletableDeferred<TemplatePackExportContext> completableDeferred;
        if (continuation instanceof TemplatePackExportVpGate$awaitExportContextForSlot$1) {
            templatePackExportVpGate$awaitExportContextForSlot$1 = (TemplatePackExportVpGate$awaitExportContextForSlot$1) continuation;
            int i2 = templatePackExportVpGate$awaitExportContextForSlot$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$awaitExportContextForSlot$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$awaitExportContextForSlot$1 = new TemplatePackExportVpGate$awaitExportContextForSlot$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = templatePackExportVpGate$awaitExportContextForSlot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templatePackExportVpGate$awaitExportContextForSlot$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            TemplatePackExportContext templatePackExportContextT = t(i);
            if (templatePackExportContextT != null) {
                return templatePackExportContextT;
            }
            CompletableDeferred<TemplatePackExportContext> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            Map<Integer, List<CompletableDeferred<TemplatePackExportContext>>> map = this.contextWaiters;
            Integer numBoxInt = Boxing.boxInt(i);
            List<CompletableDeferred<TemplatePackExportContext>> arrayList = map.get(numBoxInt);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(numBoxInt, arrayList);
            }
            List<CompletableDeferred<TemplatePackExportContext>> list = arrayList;
            list.add(completableDeferredCompletableDeferred$default);
            jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            TemplatePackExportVpGate$awaitExportContextForSlot$result$1 templatePackExportVpGate$awaitExportContextForSlot$result$1 = new TemplatePackExportVpGate$awaitExportContextForSlot$result$1(completableDeferredCompletableDeferred$default, null);
            templatePackExportVpGate$awaitExportContextForSlot$1.L$0 = completableDeferredCompletableDeferred$default;
            templatePackExportVpGate$awaitExportContextForSlot$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
            templatePackExportVpGate$awaitExportContextForSlot$1.I$0 = i;
            templatePackExportVpGate$awaitExportContextForSlot$1.J$0 = j;
            templatePackExportVpGate$awaitExportContextForSlot$1.J$1 = jCoerceAtLeast;
            templatePackExportVpGate$awaitExportContextForSlot$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, templatePackExportVpGate$awaitExportContextForSlot$result$1, templatePackExportVpGate$awaitExportContextForSlot$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            completableDeferred = completableDeferredCompletableDeferred$default;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = templatePackExportVpGate$awaitExportContextForSlot$1.J$1;
            int i4 = templatePackExportVpGate$awaitExportContextForSlot$1.I$0;
            completableDeferred = (CompletableDeferred) templatePackExportVpGate$awaitExportContextForSlot$1.L$0;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            jCoerceAtLeast = j2;
            i = i4;
        }
        TemplatePackExportContext templatePackExportContext = (TemplatePackExportContext) objWithTimeoutOrNull;
        List<CompletableDeferred<TemplatePackExportContext>> list2 = this.contextWaiters.get(Boxing.boxInt(i));
        if (list2 != null) {
            Boxing.boxBoolean(list2.remove(completableDeferred));
        }
        List<CompletableDeferred<TemplatePackExportContext>> list3 = this.contextWaiters.get(Boxing.boxInt(i));
        if (list3 == null || list3.isEmpty()) {
            this.contextWaiters.remove(Boxing.boxInt(i));
        }
        if (templatePackExportContext == null) {
            hnp.g("TemplateEditActivity", "packExport context wait timeout slot=" + i + " timeoutMs=" + jCoerceAtLeast);
        }
        return templatePackExportContext == null ? t(i) : templatePackExportContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if (x(r6, r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(int i, boolean z, @NotNull Continuation<? super Unit> continuation) {
        TemplatePackExportVpGate$beginPackExport$1 templatePackExportVpGate$beginPackExport$1;
        if (continuation instanceof TemplatePackExportVpGate$beginPackExport$1) {
            templatePackExportVpGate$beginPackExport$1 = (TemplatePackExportVpGate$beginPackExport$1) continuation;
            int i2 = templatePackExportVpGate$beginPackExport$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$beginPackExport$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$beginPackExport$1 = new TemplatePackExportVpGate$beginPackExport$1(this, continuation);
            }
        }
        Object obj = templatePackExportVpGate$beginPackExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templatePackExportVpGate$beginPackExport$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.vpReleasedForSequenceExport) {
                templatePackExportVpGate$beginPackExport$1.I$0 = i;
                templatePackExportVpGate$beginPackExport$1.Z$0 = z;
                templatePackExportVpGate$beginPackExport$1.label = 1;
                if (s(i, templatePackExportVpGate$beginPackExport$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            hnp.d("TemplateEditActivity", "packExport skip beginPackExport slot=" + i + " vpReleased=true");
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        z = templatePackExportVpGate$beginPackExport$1.Z$0;
        i = templatePackExportVpGate$beginPackExport$1.I$0;
        ResultKt.throwOnFailure(obj);
        templatePackExportVpGate$beginPackExport$1.I$0 = i;
        templatePackExportVpGate$beginPackExport$1.Z$0 = z;
        templatePackExportVpGate$beginPackExport$1.label = 2;
    }

    public final TemplatePackExportContext i(int slotIndex, TemplatePreviewFrame frame) {
        TemplateImageItem templateImageItemZ = z(frame, slotIndex);
        if (templateImageItemZ == null) {
            return null;
        }
        return TemplatePackExportContext.INSTANCE.a(slotIndex, templateImageItemZ);
    }

    public final TemplatePackExportSnapshot j(TemplatePreviewFrame frame) {
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        if (templateImageItem == null) {
            return null;
        }
        return TemplatePackExportSnapshot.INSTANCE.b(templateImageItem);
    }

    public final void k(@Nullable Integer slotIndex, @NotNull TemplatePreviewViewHolder holder, @NotNull TemplatePreviewFrame frame) {
        TemplatePackExportSnapshot templatePackExportSnapshotJ;
        TemplatePackExportContext.SourceState sourceState;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (slotIndex != null) {
            int iIntValue = slotIndex.intValue();
            e4n e4nVarV0 = holder.v0();
            if ((e4nVarV0 == null || (templatePackExportSnapshotJ = e4nVarV0.e()) == null) && (templatePackExportSnapshotJ = this.exportSnapshots.get(slotIndex)) == null && (templatePackExportSnapshotJ = j(frame)) == null) {
                return;
            }
            TemplatePackExportSnapshot templatePackExportSnapshot = templatePackExportSnapshotJ;
            TemplateImageItem templateImageItemZ = z(frame, iIntValue);
            TemplatePackExportContext templatePackExportContextA = templateImageItemZ != null ? TemplatePackExportContext.INSTANCE.a(iIntValue, templateImageItemZ) : null;
            long editVersion = templateImageItemZ != null ? templateImageItemZ.getEditVersion() : frame.getImagesRevision();
            if (templatePackExportContextA == null || (sourceState = templatePackExportContextA.getSourceState()) == null) {
                sourceState = new TemplatePackExportContext.SourceState(false, false, false, false);
            }
            TemplatePackExportContext templatePackExportContext = new TemplatePackExportContext(iIntValue, editVersion, templatePackExportSnapshot, sourceState);
            this.exportContexts.put(slotIndex, templatePackExportContext);
            long contextVersion = templatePackExportContext.getContextVersion();
            TemplatePackExportContext.SourceState sourceState2 = templatePackExportContext.getSourceState();
            VpLiveRecomposeTracker vpLiveRecomposeTracker = VpLiveRecomposeTracker.a;
            hnp.a("TemplateEditActivity", "packExport context update slot=" + iIntValue + " version=" + contextVersion + " state=" + sourceState2 + " frameSelection=" + vpLiveRecomposeTracker.d());
            if (vpLiveRecomposeTracker.d()) {
                this.deferredExportContextSlots.add(slotIndex);
                return;
            }
            List<CompletableDeferred<TemplatePackExportContext>> listRemove = this.contextWaiters.remove(slotIndex);
            if (listRemove != null) {
                Iterator<T> it = listRemove.iterator();
                while (it.hasNext()) {
                    CompletableDeferred completableDeferred = (CompletableDeferred) it.next();
                    if (!completableDeferred.isCompleted()) {
                        completableDeferred.complete(templatePackExportContext);
                    }
                }
            }
        }
    }

    public final void l(@Nullable Integer slotIndex, @NotNull TemplatePreviewViewHolder holder) {
        e4n e4nVarV0;
        TemplatePackExportSnapshot templatePackExportSnapshotE;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (slotIndex == null || (e4nVarV0 = holder.v0()) == null || (templatePackExportSnapshotE = e4nVarV0.e()) == null) {
            return;
        }
        this.exportSnapshots.put(slotIndex, templatePackExportSnapshotE);
    }

    public final a m() {
        int selectedPageInternal = this.host.getSelectedPageInternal();
        TemplatePreviewFrame templatePreviewFrameR = this.host.r(selectedPageInternal);
        if (templatePreviewFrameR == null || !dzm.a(templatePreviewFrameR)) {
            return null;
        }
        TemplatePreviewViewHolder templatePreviewViewHolderO = this.host.o(selectedPageInternal);
        if (templatePreviewViewHolderO == null) {
            throw new IllegalStateException("pack export freeze holder missing pos=" + selectedPageInternal);
        }
        Bitmap bitmapG0 = templatePreviewViewHolderO.g0();
        if (bitmapG0 != null) {
            return new a(templatePreviewViewHolderO, bitmapG0);
        }
        throw new IllegalStateException("pack export freeze frame missing pos=" + selectedPageInternal);
    }

    public final void n() {
        mym mymVar = this.host;
        TemplatePreviewAdapter templatePreviewAdapter = mymVar instanceof TemplatePreviewAdapter ? (TemplatePreviewAdapter) mymVar : null;
        if (templatePreviewAdapter != null) {
            templatePreviewAdapter.y();
        }
    }

    public final void o() {
        for (CompletableDeferred completableDeferred : CollectionsKt.flatten(this.contextWaiters.values())) {
            if (!completableDeferred.isCompleted()) {
                completableDeferred.complete(null);
            }
        }
        this.contextWaiters.clear();
        this.exportSnapshots.clear();
        this.exportContexts.clear();
        this.deferredExportContextSlots.clear();
        this.vpReleasedForSequenceExport = false;
        this.packExportResumeSelectedPage = null;
    }

    public final void p(boolean skipResumePaused) {
        int iIntValue;
        Object next;
        Integer num = this.packExportPausedPosition;
        this.packExportInFlight = false;
        if (!skipResumePaused && num != null && (iIntValue = num.intValue()) >= 0 && iIntValue < this.host.c()) {
            Iterator<T> it = this.host.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == iIntValue) {
                        break;
                    }
                }
            }
            TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
            if (templatePreviewViewHolder != null) {
                l(Integer.valueOf(this.host.a(iIntValue)), templatePreviewViewHolder);
                templatePreviewViewHolder.G0();
            }
        }
        this.packExportPausedPosition = null;
        hnp.d("TemplateEditActivity", "packExport gate close pausedPos=" + num + " skipResume=" + skipResumePaused);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r10 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d9, code lost:
    
        if (F(r2, r0) != r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(int i, Continuation<? super Unit> continuation) {
        TemplatePackExportVpGate$ensureHolderReady$1 templatePackExportVpGate$ensureHolderReady$1;
        Object next;
        TemplatePreviewViewHolder templatePreviewViewHolder;
        if (continuation instanceof TemplatePackExportVpGate$ensureHolderReady$1) {
            templatePackExportVpGate$ensureHolderReady$1 = (TemplatePackExportVpGate$ensureHolderReady$1) continuation;
            int i2 = templatePackExportVpGate$ensureHolderReady$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$ensureHolderReady$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$ensureHolderReady$1 = new TemplatePackExportVpGate$ensureHolderReady$1(this, continuation);
            }
        }
        Object objE = templatePackExportVpGate$ensureHolderReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templatePackExportVpGate$ensureHolderReady$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            if (i < 0 || i >= this.host.c()) {
                return Unit.INSTANCE;
            }
            Iterator<T> it = this.host.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == i) {
                    break;
                }
            }
            templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
            if (templatePreviewViewHolder == null) {
                this.host.f().add(Boxing.boxInt(i));
                mym.m(this.host, i, null, 2, null);
                templatePackExportVpGate$ensureHolderReady$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
                templatePackExportVpGate$ensureHolderReady$1.I$0 = i;
                templatePackExportVpGate$ensureHolderReady$1.label = 1;
                objE = E(i, templatePackExportVpGate$ensureHolderReady$1);
            } else {
                if (templatePreviewViewHolder != null || templatePreviewViewHolder.p0()) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                TemplatePackExportVpGate$ensureHolderReady$2 templatePackExportVpGate$ensureHolderReady$2 = new TemplatePackExportVpGate$ensureHolderReady$2(this, i, null);
                templatePackExportVpGate$ensureHolderReady$1.L$0 = templatePreviewViewHolder;
                templatePackExportVpGate$ensureHolderReady$1.I$0 = i;
                templatePackExportVpGate$ensureHolderReady$1.label = 2;
                if (BuildersKt.withContext(main, templatePackExportVpGate$ensureHolderReady$2, templatePackExportVpGate$ensureHolderReady$1) != coroutine_suspended) {
                    templatePackExportVpGate$ensureHolderReady$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
                    templatePackExportVpGate$ensureHolderReady$1.I$0 = i;
                    templatePackExportVpGate$ensureHolderReady$1.label = 3;
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            i = templatePackExportVpGate$ensureHolderReady$1.I$0;
            ResultKt.throwOnFailure(objE);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
                return Unit.INSTANCE;
            }
            i = templatePackExportVpGate$ensureHolderReady$1.I$0;
            templatePreviewViewHolder = (TemplatePreviewViewHolder) templatePackExportVpGate$ensureHolderReady$1.L$0;
            ResultKt.throwOnFailure(objE);
            templatePackExportVpGate$ensureHolderReady$1.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewViewHolder);
            templatePackExportVpGate$ensureHolderReady$1.I$0 = i;
            templatePackExportVpGate$ensureHolderReady$1.label = 3;
        }
        templatePreviewViewHolder = (TemplatePreviewViewHolder) objE;
        if (templatePreviewViewHolder != null) {
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object s(int i, @NotNull Continuation<? super Unit> continuation) {
        if (this.packExportResumeSelectedPage == null) {
            Integer numBoxInt = Boxing.boxInt(this.host.getSelectedPageInternal());
            this.packExportResumeSelectedPage = numBoxInt;
            hnp.d("TemplateEditActivity", "packExport capture selectedPage=" + numBoxInt + " for resume");
        }
        this.packExportInFlight = true;
        hnp.d("TemplateEditActivity", "packExport gate open slot=" + i);
        return Unit.INSTANCE;
    }

    @Nullable
    public final TemplatePackExportContext t(int slotIndex) {
        Object next;
        TemplatePackExportContext templatePackExportContextI;
        if (this.vpReleasedForSequenceExport) {
            return this.exportContexts.get(Integer.valueOf(slotIndex));
        }
        Integer numB = B(slotIndex);
        if (numB != null) {
            Iterator<T> it = this.host.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == numB.intValue()) {
                    break;
                }
            }
            TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
            TemplatePreviewFrame item = this.host.getItem(numB.intValue());
            if (templatePreviewViewHolder != null) {
                k(Integer.valueOf(slotIndex), templatePreviewViewHolder, item);
            }
            if (this.exportContexts.get(Integer.valueOf(slotIndex)) == null && (templatePackExportContextI = i(slotIndex, item)) != null) {
                this.exportContexts.put(Integer.valueOf(slotIndex), templatePackExportContextI);
                hnp.d("TemplateEditActivity", "packExport context fallback slot=" + slotIndex + " version=" + templatePackExportContextI.getContextVersion() + " state=" + templatePackExportContextI.getSourceState());
            }
        }
        return this.exportContexts.get(Integer.valueOf(slotIndex));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(@NotNull Continuation<? super Unit> continuation) {
        TemplatePackExportVpGate$finishPackExport$1 templatePackExportVpGate$finishPackExport$1;
        boolean z;
        int iA;
        Integer num;
        LinkedHashSet linkedHashSet;
        int iIntValue;
        Integer num2;
        boolean z2;
        LinkedHashSet linkedHashSet2;
        Iterator it;
        List list;
        boolean z3;
        LinkedHashSet linkedHashSet3;
        Integer num3;
        if (continuation instanceof TemplatePackExportVpGate$finishPackExport$1) {
            templatePackExportVpGate$finishPackExport$1 = (TemplatePackExportVpGate$finishPackExport$1) continuation;
            int i = templatePackExportVpGate$finishPackExport$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$finishPackExport$1.label = i - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$finishPackExport$1 = new TemplatePackExportVpGate$finishPackExport$1(this, continuation);
            }
        }
        Object obj = templatePackExportVpGate$finishPackExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templatePackExportVpGate$finishPackExport$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            z = this.vpReleasedForSequenceExport;
            this.vpReleasedForSequenceExport = false;
            iA = A();
            if (this.host.getSelectedPageInternal() != iA && iA >= 0 && iA < this.host.c()) {
                hnp.g("TemplateEditActivity", "packExport restore selectedPage " + this.host.getSelectedPageInternal() + "->" + iA);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                TemplatePackExportVpGate$finishPackExport$2 templatePackExportVpGate$finishPackExport$2 = new TemplatePackExportVpGate$finishPackExport$2(this, iA, null);
                templatePackExportVpGate$finishPackExport$1.Z$0 = z;
                templatePackExportVpGate$finishPackExport$1.I$0 = iA;
                templatePackExportVpGate$finishPackExport$1.label = 1;
                if (BuildersKt.withContext(main, templatePackExportVpGate$finishPackExport$2, templatePackExportVpGate$finishPackExport$1) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iA = templatePackExportVpGate$finishPackExport$1.I$0;
                z3 = templatePackExportVpGate$finishPackExport$1.Z$0;
                it = (Iterator) templatePackExportVpGate$finishPackExport$1.L$3;
                list = (List) templatePackExportVpGate$finishPackExport$1.L$2;
                linkedHashSet3 = (LinkedHashSet) templatePackExportVpGate$finishPackExport$1.L$1;
                num3 = (Integer) templatePackExportVpGate$finishPackExport$1.L$0;
                ResultKt.throwOnFailure(obj);
                while (it.hasNext()) {
                    int iIntValue2 = ((Number) it.next()).intValue();
                    boolean z4 = iIntValue2 == iA;
                    templatePackExportVpGate$finishPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(num3);
                    templatePackExportVpGate$finishPackExport$1.L$1 = SpillingKt.nullOutSpilledVariable(linkedHashSet3);
                    templatePackExportVpGate$finishPackExport$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                    templatePackExportVpGate$finishPackExport$1.L$3 = it;
                    templatePackExportVpGate$finishPackExport$1.Z$0 = z3;
                    templatePackExportVpGate$finishPackExport$1.I$0 = iA;
                    templatePackExportVpGate$finishPackExport$1.I$1 = iIntValue2;
                    templatePackExportVpGate$finishPackExport$1.label = 3;
                    if (C(iIntValue2, z4, templatePackExportVpGate$finishPackExport$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (!z3) {
                    n();
                }
                return Unit.INSTANCE;
            }
            iA = templatePackExportVpGate$finishPackExport$1.I$0;
            z2 = templatePackExportVpGate$finishPackExport$1.Z$0;
            linkedHashSet2 = (LinkedHashSet) templatePackExportVpGate$finishPackExport$1.L$1;
            num2 = (Integer) templatePackExportVpGate$finishPackExport$1.L$0;
            ResultKt.throwOnFailure(obj);
            linkedHashSet = linkedHashSet2;
            num = num2;
            z = z2;
            p(z);
            hnp.d("TemplateEditActivity", "packExport resume scheduled positions=" + linkedHashSet + " selectedForResume=" + iA + " keepCover=" + z);
            List listSortedWith = CollectionsKt.sortedWith(linkedHashSet, new b(iA));
            it = listSortedWith.iterator();
            list = listSortedWith;
            z3 = z;
            linkedHashSet3 = linkedHashSet;
            num3 = num;
            while (it.hasNext()) {
            }
            if (!z3) {
            }
            return Unit.INSTANCE;
        }
        iA = templatePackExportVpGate$finishPackExport$1.I$0;
        z = templatePackExportVpGate$finishPackExport$1.Z$0;
        ResultKt.throwOnFailure(obj);
        this.packExportResumeSelectedPage = null;
        num = this.packExportPausedPosition;
        linkedHashSet = new LinkedHashSet();
        if (!z) {
            if (num != null && (iIntValue = num.intValue()) >= 0 && iIntValue < this.host.c()) {
                linkedHashSet.add(Boxing.boxInt(iIntValue));
            }
            if (iA >= 0 && iA < this.host.c()) {
                linkedHashSet.add(Boxing.boxInt(iA));
            }
            p(z);
            hnp.d("TemplateEditActivity", "packExport resume scheduled positions=" + linkedHashSet + " selectedForResume=" + iA + " keepCover=" + z);
            List listSortedWith2 = CollectionsKt.sortedWith(linkedHashSet, new b(iA));
            it = listSortedWith2.iterator();
            list = listSortedWith2;
            z3 = z;
            linkedHashSet3 = linkedHashSet;
            num3 = num;
            while (it.hasNext()) {
            }
            if (!z3) {
            }
            return Unit.INSTANCE;
        }
        int iC = this.host.c();
        for (int i3 = 0; i3 < iC; i3++) {
            if (dzm.a(this.host.getItem(i3))) {
                linkedHashSet.add(Boxing.boxInt(i3));
            }
        }
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        TemplatePackExportVpGate$finishPackExport$3 templatePackExportVpGate$finishPackExport$3 = new TemplatePackExportVpGate$finishPackExport$3(this, null);
        templatePackExportVpGate$finishPackExport$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
        templatePackExportVpGate$finishPackExport$1.L$1 = linkedHashSet;
        templatePackExportVpGate$finishPackExport$1.Z$0 = z;
        templatePackExportVpGate$finishPackExport$1.I$0 = iA;
        templatePackExportVpGate$finishPackExport$1.label = 2;
        Object objWithContext = BuildersKt.withContext(main2, templatePackExportVpGate$finishPackExport$3, templatePackExportVpGate$finishPackExport$1);
        if (objWithContext != coroutine_suspended) {
            boolean z5 = z;
            num2 = num;
            obj = objWithContext;
            z2 = z5;
            linkedHashSet2 = linkedHashSet;
            linkedHashSet = linkedHashSet2;
            num = num2;
            z = z2;
            p(z);
            hnp.d("TemplateEditActivity", "packExport resume scheduled positions=" + linkedHashSet + " selectedForResume=" + iA + " keepCover=" + z);
            List listSortedWith22 = CollectionsKt.sortedWith(linkedHashSet, new b(iA));
            it = listSortedWith22.iterator();
            list = listSortedWith22;
            z3 = z;
            linkedHashSet3 = linkedHashSet;
            num3 = num;
            while (it.hasNext()) {
            }
            if (!z3) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void v() {
        List<CompletableDeferred<TemplatePackExportContext>> listRemove;
        List list = CollectionsKt.toList(this.deferredExportContextSlots);
        this.deferredExportContextSlots.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TemplatePackExportContext templatePackExportContext = this.exportContexts.get(Integer.valueOf(iIntValue));
            if (templatePackExportContext != null && (listRemove = this.contextWaiters.remove(Integer.valueOf(iIntValue))) != null) {
                Iterator<T> it2 = listRemove.iterator();
                while (it2.hasNext()) {
                    CompletableDeferred completableDeferred = (CompletableDeferred) it2.next();
                    if (!completableDeferred.isCompleted()) {
                        completableDeferred.complete(templatePackExportContext);
                    }
                }
            }
        }
    }

    /* renamed from: w, reason: from getter */
    public final boolean getPackExportInFlight() {
        return this.packExportInFlight;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(int i, boolean z, @NotNull Continuation<? super Unit> continuation) {
        TemplatePackExportVpGate$pauseVisiblePreviewForPackExport$1 templatePackExportVpGate$pauseVisiblePreviewForPackExport$1;
        int i2;
        int i3;
        Object obj;
        Object next;
        if (continuation instanceof TemplatePackExportVpGate$pauseVisiblePreviewForPackExport$1) {
            templatePackExportVpGate$pauseVisiblePreviewForPackExport$1 = (TemplatePackExportVpGate$pauseVisiblePreviewForPackExport$1) continuation;
            int i4 = templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.label = i4 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$pauseVisiblePreviewForPackExport$1 = new TemplatePackExportVpGate$pauseVisiblePreviewForPackExport$1(this, continuation);
            }
        }
        Object obj2 = templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj2);
            Integer numB = B(i);
            if (numB == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = numB.intValue();
            templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.I$0 = i;
            templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.Z$0 = z;
            templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.I$1 = iIntValue;
            templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.label = 1;
            if (r(iIntValue, templatePackExportVpGate$pauseVisiblePreviewForPackExport$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i;
            i3 = iIntValue;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.I$1;
            z = templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.Z$0;
            i2 = templatePackExportVpGate$pauseVisiblePreviewForPackExport$1.I$0;
            ResultKt.throwOnFailure(obj2);
        }
        Iterator<T> it = this.host.e().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == i3) {
                break;
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
        if (templatePreviewViewHolder == null) {
            return Unit.INSTANCE;
        }
        boolean zP0 = templatePreviewViewHolder.p0();
        if (!zP0) {
            hnp.g("TemplateEditActivity", "packExport pause previewNotReady pos=" + i3 + " slot=" + i2 + " willPausePlayback=true");
        }
        Integer num = this.packExportPausedPosition;
        if (num == null || num.intValue() != i3) {
            Integer num2 = this.packExportPausedPosition;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                Iterator<T> it2 = this.host.e().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((TemplatePreviewViewHolder) next2).getBindingAdapterPosition() == iIntValue2) {
                        obj = next2;
                        break;
                    }
                }
                TemplatePreviewViewHolder templatePreviewViewHolder2 = (TemplatePreviewViewHolder) obj;
                if (templatePreviewViewHolder2 != null) {
                    l(Boxing.boxInt(this.host.a(iIntValue2)), templatePreviewViewHolder2);
                    templatePreviewViewHolder2.G0();
                }
            }
            templatePreviewViewHolder.x0();
            if (z && zP0) {
                templatePreviewViewHolder.f0();
            }
            this.packExportPausedPosition = Boxing.boxInt(i3);
        }
        if (zP0) {
            l(Boxing.boxInt(i2), templatePreviewViewHolder);
        }
        hnp.d("TemplateEditActivity", "packExport vp paused slot=" + i2 + " pos=" + i3 + " cancelRendering=" + z + " previewReady=" + zP0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1 A[Catch: all -> 0x00d2, LOOP:0: B:40:0x00bb->B:42:0x00c1, LOOP_END, TryCatch #1 {all -> 0x00d2, blocks: (B:39:0x00b4, B:40:0x00bb, B:42:0x00c1, B:45:0x00d7, B:47:0x00e0, B:49:0x00ec, B:50:0x00fe, B:52:0x0104, B:56:0x0114, B:58:0x0118, B:59:0x0126, B:64:0x0130), top: B:96:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0 A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:39:0x00b4, B:40:0x00bb, B:42:0x00c1, B:45:0x00d7, B:47:0x00e0, B:49:0x00ec, B:50:0x00fe, B:52:0x0104, B:56:0x0114, B:58:0x0118, B:59:0x0126, B:64:0x0130), top: B:96:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a6  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(@NotNull List<Integer> list, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        TemplatePackExportVpGate$prepareVpReleaseForParallelExport$1 templatePackExportVpGate$prepareVpReleaseForParallelExport$1;
        List<Integer> list2;
        a aVar;
        Ref.BooleanRef booleanRef;
        a aVar2;
        Ref.BooleanRef booleanRef2;
        List<Integer> list3;
        Ref.BooleanRef booleanRef3;
        Iterator<T> it;
        int iC;
        int i;
        MainCoroutineDispatcher main;
        TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3 templatePackExportVpGate$prepareVpReleaseForParallelExport$3;
        Object next;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        if (continuation instanceof TemplatePackExportVpGate$prepareVpReleaseForParallelExport$1) {
            templatePackExportVpGate$prepareVpReleaseForParallelExport$1 = (TemplatePackExportVpGate$prepareVpReleaseForParallelExport$1) continuation;
            int i2 = templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1 = new TemplatePackExportVpGate$prepareVpReleaseForParallelExport$1(this, continuation);
            }
        }
        Object objWithContext = templatePackExportVpGate$prepareVpReleaseForParallelExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                if (list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                TemplatePackExportVpGate$prepareVpReleaseForParallelExport$freeze$1 templatePackExportVpGate$prepareVpReleaseForParallelExport$freeze$1 = new TemplatePackExportVpGate$prepareVpReleaseForParallelExport$freeze$1(this, null);
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$0 = list;
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label = 1;
                objWithContext = BuildersKt.withContext(main2, templatePackExportVpGate$prepareVpReleaseForParallelExport$freeze$1, templatePackExportVpGate$prepareVpReleaseForParallelExport$1);
                if (objWithContext != coroutine_suspended) {
                    list2 = list;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef2 = (Ref.BooleanRef) templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$2;
                    aVar2 = (a) templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$1;
                    try {
                        ResultKt.throwOnFailure(objWithContext);
                        this.vpReleasedForSequenceExport = true;
                        this.packExportPausedPosition = null;
                        if (!booleanRef2.element && aVar2 != null && (bitmap3 = aVar2.getBitmap()) != null) {
                            bitmap2 = bitmap3.isRecycled() ? null : bitmap3;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        if (!booleanRef2.element && aVar2 != null && (bitmap = aVar2.getBitmap()) != null) {
                            bitmap2 = bitmap.isRecycled() ? null : bitmap;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        throw th;
                    }
                }
                booleanRef3 = (Ref.BooleanRef) templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$2;
                a aVar3 = (a) templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$1;
                list3 = (List) templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    aVar = aVar3;
                    try {
                        it = list3.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            D(iIntValue);
                            t(iIntValue);
                        }
                        iC = this.host.c();
                        for (i = 0; i < iC; i++) {
                            TemplatePreviewFrame item = this.host.getItem(i);
                            if (dzm.a(item)) {
                                int iA = this.host.a(i);
                                Iterator<T> it2 = this.host.e().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == i) {
                                        break;
                                    }
                                }
                                TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
                                if (templatePreviewViewHolder != null) {
                                    l(Boxing.boxInt(iA), templatePreviewViewHolder);
                                    k(Boxing.boxInt(iA), templatePreviewViewHolder, item);
                                }
                            }
                        }
                        hnp.d("TemplateEditActivity", "packExport vpRelease prepare slots=" + list3 + " frozen=" + (aVar == null) + " overlaySsot=true");
                        main = Dispatchers.getMain();
                        templatePackExportVpGate$prepareVpReleaseForParallelExport$3 = new TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3(this, aVar, booleanRef3, null);
                        templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$0 = SpillingKt.nullOutSpilledVariable(list3);
                        templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$1 = aVar;
                        templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$2 = booleanRef3;
                        templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label = 3;
                        if (BuildersKt.withContext(main, templatePackExportVpGate$prepareVpReleaseForParallelExport$3, templatePackExportVpGate$prepareVpReleaseForParallelExport$1) != coroutine_suspended) {
                            booleanRef2 = booleanRef3;
                            aVar2 = aVar;
                            this.vpReleasedForSequenceExport = true;
                            this.packExportPausedPosition = null;
                            if (!booleanRef2.element) {
                                if (bitmap3.isRecycled()) {
                                }
                                if (bitmap2 != null) {
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        booleanRef2 = booleanRef3;
                        aVar2 = aVar;
                        if (!booleanRef2.element) {
                            if (bitmap.isRecycled()) {
                            }
                            if (bitmap2 != null) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    booleanRef2 = booleanRef3;
                    aVar2 = aVar3;
                    if (!booleanRef2.element) {
                    }
                    throw th;
                }
            }
            list2 = (List) templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            int iIntValue2 = ((Number) CollectionsKt.first((List) list2)).intValue();
            templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$0 = list2;
            templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$1 = aVar;
            templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$2 = booleanRef;
            templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label = 2;
            if (s(iIntValue2, templatePackExportVpGate$prepareVpReleaseForParallelExport$1) != coroutine_suspended) {
                list3 = list2;
                booleanRef3 = booleanRef;
                it = list3.iterator();
                while (it.hasNext()) {
                }
                iC = this.host.c();
                while (i < iC) {
                }
                if (aVar == null) {
                }
                hnp.d("TemplateEditActivity", "packExport vpRelease prepare slots=" + list3 + " frozen=" + (aVar == null) + " overlaySsot=true");
                main = Dispatchers.getMain();
                templatePackExportVpGate$prepareVpReleaseForParallelExport$3 = new TemplatePackExportVpGate$prepareVpReleaseForParallelExport$3(this, aVar, booleanRef3, null);
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$0 = SpillingKt.nullOutSpilledVariable(list3);
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$1 = aVar;
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.L$2 = booleanRef3;
                templatePackExportVpGate$prepareVpReleaseForParallelExport$1.label = 3;
                if (BuildersKt.withContext(main, templatePackExportVpGate$prepareVpReleaseForParallelExport$3, templatePackExportVpGate$prepareVpReleaseForParallelExport$1) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            aVar2 = aVar;
            booleanRef2 = booleanRef;
            if (!booleanRef2.element) {
            }
            throw th;
        }
        aVar = (a) objWithContext;
        booleanRef = new Ref.BooleanRef();
    }

    public final TemplateImageItem z(TemplatePreviewFrame frame, int slotIndex) {
        if (frame.e().isEmpty()) {
            return null;
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(frame.e(), slotIndex);
        return templateImageItem == null ? (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e()) : templateImageItem;
    }
}
