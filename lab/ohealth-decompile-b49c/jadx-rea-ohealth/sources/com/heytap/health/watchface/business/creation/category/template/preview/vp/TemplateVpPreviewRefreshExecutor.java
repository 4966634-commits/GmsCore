package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplateVpPreviewRefreshExecutor;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.VpPreviewRefreshCallbacks;
import com.oplus.aiunit.vision.VpRefreshPlan;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lqo;
import com.oplus.aiunit.vision.n4n;
import com.oplus.aiunit.vision.nqo;
import com.oplus.aiunit.vision.p4n;
import com.oplus.aiunit.vision.pqo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010 \u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J;\u0010\"\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010%J\u0015\u0010'\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010*J+\u0010-\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010+¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b1\u0010(J\u001d\u00102\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b4\u0010\u000eJ1\u00107\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b9\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R,\u0010C\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@0?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\b0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpPreviewRefreshExecutor;", "", "Lcom/oplus/aiunit/vision/p4n;", "host", "", "logTag", "<init>", "(Lcom/oplus/aiunit/vision/p4n;Ljava/lang/String;)V", "", "position", "Lcom/oplus/aiunit/vision/oqo;", "plan", "", "q", "(ILcom/oplus/aiunit/vision/oqo;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "D", "(ILcom/oplus/aiunit/vision/oqo;Lcom/oplus/aiunit/vision/azm;)V", "n", "(Lcom/oplus/aiunit/vision/oqo;Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/oqo;", "y", "(ILcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/oqo;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "z", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "holder", TtmlNode.TAG_P, "(ILcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/oplus/aiunit/vision/oqo;)V", "fallbackPlan", "reason", "u", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/oplus/aiunit/vision/oqo;Ljava/lang/String;)V", "k", "(ILcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/oqo;)V", "o", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", CmcdData.STREAM_TYPE_LIVE, "()V", "", "payloads", "r", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;ILjava/util/List;)V", "B", "(ILcom/oplus/aiunit/vision/oqo;Ljava/lang/String;)V", "w", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ILcom/oplus/aiunit/vision/azm;)V", "C", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "t", "(ILcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/p4n;", "b", "Ljava/lang/String;", "", "Lkotlin/Pair;", "", "c", "Ljava/util/Map;", "pendingPreviewRefresh", "", "d", "Ljava/util/Set;", "pendingPreviewRefreshPosted", "Lcom/oplus/aiunit/vision/mqo;", "e", "Lcom/oplus/aiunit/vision/mqo;", "refreshCallbacks", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpPreviewRefreshExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPreviewRefreshExecutor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpPreviewRefreshExecutor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,635:1\n295#2,2:636\n1869#2,2:638\n1869#2,2:640\n1869#2,2:642\n295#2,2:644\n295#2,2:646\n295#2,2:648\n1869#2,2:650\n1869#2,2:652\n295#2,2:655\n295#2,2:657\n1#3:654\n*S KotlinDebug\n*F\n+ 1 TemplateVpPreviewRefreshExecutor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpPreviewRefreshExecutor\n*L\n48#1:636,2\n103#1:638,2\n119#1:640,2\n150#1:642,2\n246#1:644,2\n266#1:646,2\n298#1:648,2\n352#1:650,2\n371#1:652,2\n448#1:655,2\n625#1:657,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPreviewRefreshExecutor {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final p4n host;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String logTag;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Pair<Boolean, Boolean>> pendingPreviewRefresh;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> pendingPreviewRefreshPosted;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final VpPreviewRefreshCallbacks refreshCallbacks;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpPreviewRefreshExecutor$a", "Ljava/lang/Runnable;", "", "run", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Runnable {
        public final /* synthetic */ TemplatePreviewViewHolder i;
        public final /* synthetic */ TemplateVpPreviewRefreshExecutor j;
        public final /* synthetic */ int k;
        public final /* synthetic */ TemplatePreviewFrame l;
        public final /* synthetic */ VpRefreshPlan m;
        public final /* synthetic */ String n;

        public a(TemplatePreviewViewHolder templatePreviewViewHolder, TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor, int i, TemplatePreviewFrame templatePreviewFrame, VpRefreshPlan vpRefreshPlan, String str) {
            this.i = templatePreviewViewHolder;
            this.j = templateVpPreviewRefreshExecutor;
            this.k = i;
            this.l = templatePreviewFrame;
            this.m = vpRefreshPlan;
            this.n = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.i.o0()) {
                this.i.itemView.post(this);
                return;
            }
            this.j.pendingPreviewRefreshPosted.remove(Integer.valueOf(this.k));
            Pair pair = (Pair) this.j.pendingPreviewRefresh.remove(Integer.valueOf(this.k));
            if (pair == null) {
                return;
            }
            TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor = this.j;
            VpRefreshPlan vpRefreshPlanD = pqo.d(this.l, ((Boolean) pair.getFirst()).booleanValue(), ((Boolean) pair.getSecond()).booleanValue(), VpLiveRecomposeTracker.a.d(), false, 16, null);
            if (vpRefreshPlanD == null) {
                vpRefreshPlanD = this.m;
            }
            VpRefreshPlan vpRefreshPlanN = templateVpPreviewRefreshExecutor.n(vpRefreshPlanD, this.l);
            if (dzm.a(this.l) && vpRefreshPlanN.getMode() == VpBindMode.BAKED_PATH && this.i.p0() && !this.i.r0() && !((Boolean) pair.getFirst()).booleanValue()) {
                hnp.a(this.j.logTag, "vp_preview skip redundant BAKED deferred pos=" + this.k + " pageId=" + this.l.getPageId() + " pathChg=" + pair.getSecond());
                return;
            }
            if (!this.i.l0().q(this.l, ((Boolean) pair.getFirst()).booleanValue(), ((Boolean) pair.getSecond()).booleanValue(), vpRefreshPlanN.getMode())) {
                this.j.B(this.k, vpRefreshPlanN, this.n);
                return;
            }
            hnp.a(this.j.logTag, "vp_preview skip redundant liveMask deferred pos=" + this.k + " pageId=" + this.l.getPageId());
            this.i.Y(this.l);
        }
    }

    public TemplateVpPreviewRefreshExecutor(@NotNull p4n host, @NotNull String logTag) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.host = host;
        this.logTag = logTag;
        this.pendingPreviewRefresh = new LinkedHashMap();
        this.pendingPreviewRefreshPosted = new LinkedHashSet();
        this.refreshCallbacks = new VpPreviewRefreshCallbacks(new TemplateVpPreviewRefreshExecutor$refreshCallbacks$1(this), new TemplateVpPreviewRefreshExecutor$refreshCallbacks$2(this), new TemplateVpPreviewRefreshExecutor$refreshCallbacks$3(this));
    }

    public static /* synthetic */ void j(TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor, int i, TemplatePreviewFrame templatePreviewFrame, TemplatePreviewViewHolder templatePreviewViewHolder, VpRefreshPlan vpRefreshPlan, String str, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str = "trackRefresh";
        }
        templateVpPreviewRefreshExecutor.i(i, templatePreviewFrame, templatePreviewViewHolder, vpRefreshPlan, str);
    }

    public static final Unit s(TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor, int i, TemplatePreviewFrame templatePreviewFrame) {
        hnp.a(templateVpPreviewRefreshExecutor.logTag, "vp_preview catalog payload defer frameSelection pos=" + i + " pageId=" + templatePreviewFrame.getPageId());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void v(TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor, int i, TemplatePreviewViewHolder templatePreviewViewHolder, TemplatePreviewFrame templatePreviewFrame, VpRefreshPlan vpRefreshPlan, String str, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str = "trackRefresh";
        }
        templateVpPreviewRefreshExecutor.u(i, templatePreviewViewHolder, templatePreviewFrame, vpRefreshPlan, str);
    }

    public final void A(int position, @NotNull TemplatePreviewFrame frame) {
        Object next;
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (position != this.host.getSelectedPageInternal()) {
            return;
        }
        Iterator<T> it = this.host.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == position) {
                    break;
                }
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
        if (templatePreviewViewHolder != null) {
            templatePreviewViewHolder.l0().h(this.host, position, frame);
            return;
        }
        hnp.a(this.logTag, "vp_preview resumeVideo deferred noHolder pos=" + position + " pageId=" + frame.getPageId());
        this.host.f().add(Integer.valueOf(position));
        this.host.d(position, "track_refresh_bind");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final void B(int position, @NotNull VpRefreshPlan plan, @NotNull String reason) {
        TemplatePreviewViewHolder next;
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (position < 0 || position >= this.host.c()) {
            return;
        }
        if (this.host.i() && !Intrinsics.areEqual(reason, "packExportStabilize")) {
            hnp.a(this.logTag, "vp_preview scheduleVpRefresh skipped packExportInFlight pos=" + position + " reason=" + reason);
            return;
        }
        if (this.host.n(position) && !Intrinsics.areEqual(reason, "videoSave")) {
            hnp.a(this.logTag, "vp_preview scheduleVpRefresh skipped videoSavePending pos=" + position + " reason=" + reason);
            return;
        }
        TemplatePreviewFrame item = this.host.getItem(position);
        Iterator it = this.host.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == position) {
                    break;
                }
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = next;
        if (templatePreviewViewHolder == null || !templatePreviewViewHolder.o0()) {
            this.pendingPreviewRefresh.remove(Integer.valueOf(position));
            i(position, item, templatePreviewViewHolder, n(plan, item), reason);
        } else {
            this.pendingPreviewRefresh.put(Integer.valueOf(position), pqo.a(this.pendingPreviewRefresh.get(Integer.valueOf(position)), plan.getMaskRevisionChanged(), plan.getPathRevisionChanged()));
            u(position, templatePreviewViewHolder, item, plan, reason);
        }
    }

    public final void C(int position, @NotNull VpRefreshPlan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        if (position < 0) {
            return;
        }
        TemplatePreviewFrame item = (position < 0 || position >= this.host.c()) ? null : this.host.getItem(position);
        this.host.f().add(Integer.valueOf(position));
        D(position, plan, item);
        hnp.a(this.logTag, "vp_preview seedPending pos=" + position + " mode=" + plan.getMode());
    }

    public final void D(int position, VpRefreshPlan plan, TemplatePreviewFrame frame) {
        VpRefreshPlan vpRefreshPlanN = n(plan, frame);
        VpRefreshPlan vpRefreshPlan = this.host.q().get(Integer.valueOf(position));
        VpRefreshPlan vpRefreshPlanA = lqo.a.a(vpRefreshPlan, vpRefreshPlanN);
        VpBindMode mode = vpRefreshPlan != null ? vpRefreshPlan.getMode() : null;
        VpBindMode vpBindMode = VpBindMode.LIVE_MASK;
        if (mode == vpBindMode && vpRefreshPlanN.getMode() != vpBindMode) {
            hnp.a(this.logTag, "vp_preview pending keep LIVE over BAKED pos=" + position);
        }
        this.host.q().put(Integer.valueOf(position), vpRefreshPlanA);
    }

    public final void i(int position, TemplatePreviewFrame frame, TemplatePreviewViewHolder holder, VpRefreshPlan plan, String reason) {
        Pair<VpRefreshPlan, Boolean> pairB = lqo.a.b(this.host.q().get(Integer.valueOf(position)), n(plan, frame));
        VpRefreshPlan vpRefreshPlanComponent1 = pairB.component1();
        if (pairB.component2().booleanValue()) {
            hnp.a(this.logTag, "vp_preview applyRefresh prefer pending LIVE over BAKED pos=" + position + " pageId=" + frame.getPageId() + " reason=" + reason);
        }
        if (vpRefreshPlanComponent1.getDeferPathUntilFrameExit()) {
            return;
        }
        if (this.host.i() && !Intrinsics.areEqual(reason, "packExportStabilize")) {
            hnp.a(this.logTag, "vp_preview applyRefresh skipped packExportInFlight pos=" + position + " reason=" + reason);
            return;
        }
        if (this.host.n(position) && !Intrinsics.areEqual(reason, "videoSave")) {
            hnp.a(this.logTag, "vp_preview applyRefresh skipped videoSavePending pos=" + position);
            return;
        }
        hnp.a(this.logTag, "vp_preview applyRefresh pos=" + position + " pageId=" + frame.getPageId() + " composition=" + vpRefreshPlanComponent1.getComposition() + " mode=" + vpRefreshPlanComponent1.getMode() + " selected=" + this.host.getSelectedPageInternal() + " reason=" + reason);
        boolean z = position == this.host.getSelectedPageInternal();
        if (holder != null && z && holder.o0()) {
            p(position, frame, holder, vpRefreshPlanComponent1);
            return;
        }
        if (holder == null) {
            k(position, frame, vpRefreshPlanComponent1);
            return;
        }
        if (z) {
            this.host.q().remove(Integer.valueOf(position));
            this.host.f().remove(Integer.valueOf(position));
        }
        holder.l0().j(this.host, position, frame, vpRefreshPlanComponent1, reason, this.refreshCallbacks);
    }

    public final void k(int position, TemplatePreviewFrame frame, VpRefreshPlan plan) {
        q(position, plan);
        this.host.d(position, plan.getMode() == VpBindMode.LIVE_MASK ? "live_mask_recompose" : "track_refresh_bind");
    }

    public final void l() {
        this.host.f().clear();
        this.host.q().clear();
        this.host.k().clear();
        this.pendingPreviewRefresh.clear();
        this.pendingPreviewRefreshPosted.clear();
    }

    public final void m(int position) {
        this.host.q().remove(Integer.valueOf(position));
        this.pendingPreviewRefresh.remove(Integer.valueOf(position));
        this.pendingPreviewRefreshPosted.remove(Integer.valueOf(position));
    }

    public final VpRefreshPlan n(VpRefreshPlan plan, TemplatePreviewFrame frame) {
        List<TemplateImageItem> listE;
        TemplateImageItem templateImageItem;
        return (VpLiveRecomposeTracker.a.d() && plan.getMode() == VpBindMode.BAKED_PATH) ? (frame == null || (listE = frame.e()) == null || (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listE)) == null) ? plan : templateImageItem.isVideoSlot() ? VpRefreshPlan.b(plan, null, VpBindMode.LIVE_MASK, false, false, false, false, 61, null) : plan : plan;
    }

    public final void o(int position, TemplatePreviewFrame frame, VpRefreshPlan plan) {
        Object next;
        q(position, plan);
        Iterator<T> it = this.host.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == position) {
                    break;
                }
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
        if (templatePreviewViewHolder == null) {
            return;
        }
        templatePreviewViewHolder.q0(frame);
        templatePreviewViewHolder.c0(frame, false, this.host.getDeviceInfo());
        hnp.a(this.logTag, "vp_preview deferOffscreenPreview pos=" + position + " pageId=" + frame.getPageId());
    }

    public final void p(int position, TemplatePreviewFrame frame, TemplatePreviewViewHolder holder, VpRefreshPlan plan) {
        this.pendingPreviewRefresh.put(Integer.valueOf(position), pqo.a(this.pendingPreviewRefresh.get(Integer.valueOf(position)), plan.getMaskRevisionChanged(), plan.getPathRevisionChanged()));
        v(this, position, holder, frame, plan, null, 16, null);
    }

    public final void q(int position, VpRefreshPlan plan) {
        this.host.f().add(Integer.valueOf(position));
        D(position, plan, (position < 0 || position >= this.host.c()) ? null : this.host.getItem(position));
    }

    public final void r(@NotNull TemplatePreviewViewHolder holder, final int position, @NotNull List<Object> payloads) {
        TemplatePreviewViewHolder templatePreviewViewHolder;
        TemplatePreviewFrame templatePreviewFrame;
        TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor;
        TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor2;
        final TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor3 = this;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        templateVpPreviewRefreshExecutor3.host.e().add(holder);
        TemplatePreviewFrame item = templateVpPreviewRefreshExecutor3.host.getItem(position);
        boolean z = position == templateVpPreviewRefreshExecutor3.host.getSelectedPageInternal();
        boolean zRemove = templateVpPreviewRefreshExecutor3.host.f().remove(Integer.valueOf(position));
        boolean zRemove2 = templateVpPreviewRefreshExecutor3.host.k().remove(Integer.valueOf(position));
        if (payloads.contains("live_mask_recompose")) {
            templateVpPreviewRefreshExecutor3.host.q().remove(Integer.valueOf(position));
            int iA = templateVpPreviewRefreshExecutor3.host.a(position);
            if (z) {
                TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) item.e());
                VpBindMode vpBindMode = (templateImageItem == null || !templateImageItem.isVideoSlot()) ? VpBindMode.BAKED_PATH : VpBindMode.LIVE_MASK;
                hnp.a(templateVpPreviewRefreshExecutor3.logTag, "vp_preview onBind LIVE_MASK recompose pos=" + position + " pageId=" + item.getPageId() + " deferredWas=" + zRemove);
                holder.z0(item, vpBindMode);
            } else {
                TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) item.e());
                if (templateImageItem2 == null || !templateImageItem2.isVideoSlot()) {
                    holder.c0(item, z, templateVpPreviewRefreshExecutor3.host.getDeviceInfo());
                } else {
                    VpRefreshPlan vpRefreshPlanE = pqo.e(item, true);
                    VpRefreshPlan vpRefreshPlanB = vpRefreshPlanE != null ? VpRefreshPlan.b(vpRefreshPlanE, null, VpBindMode.LIVE_MASK, false, false, true, false, 45, null) : null;
                    if (vpRefreshPlanB != null) {
                        hnp.a(templateVpPreviewRefreshExecutor3.logTag, "vp_preview onBind LIVE_MASK deferOffscreen pos=" + position + " pageId=" + item.getPageId());
                        templateVpPreviewRefreshExecutor3.o(position, item, vpRefreshPlanB);
                    } else {
                        holder.c0(item, z, templateVpPreviewRefreshExecutor3.host.getDeviceInfo());
                    }
                }
            }
            templateVpPreviewRefreshExecutor3.host.l(Integer.valueOf(iA), holder, item);
            for (TemplatePreviewViewHolder templatePreviewViewHolder2 : templateVpPreviewRefreshExecutor3.host.e()) {
                TemplatePreviewViewHolder.L0(templatePreviewViewHolder2, templatePreviewViewHolder2.getBindingAdapterPosition() == templateVpPreviewRefreshExecutor3.host.getSelectedPageInternal(), false, 2, null);
            }
            return;
        }
        if (zRemove && z && !payloads.contains("path_persist_export_context")) {
            if (templateVpPreviewRefreshExecutor3.host.n(position)) {
                hnp.a(templateVpPreviewRefreshExecutor3.logTag, "vp_preview holderMissing skipped videoSavePending pos=" + position + " pageId=" + item.getPageId());
                holder.M0(templateVpPreviewRefreshExecutor3.host.getDeviceInfo());
                templateVpPreviewRefreshExecutor3.host.l(Integer.valueOf(templateVpPreviewRefreshExecutor3.host.a(position)), holder, item);
                for (TemplatePreviewViewHolder templatePreviewViewHolder3 : templateVpPreviewRefreshExecutor3.host.e()) {
                    TemplatePreviewViewHolder.L0(templatePreviewViewHolder3, templatePreviewViewHolder3.getBindingAdapterPosition() == templateVpPreviewRefreshExecutor3.host.getSelectedPageInternal(), false, 2, null);
                }
                return;
            }
            hnp.a(templateVpPreviewRefreshExecutor3.logTag, "vp_preview holderMissing->onBindConsumed pos=" + position + " pageId=" + item.getPageId() + " focusRerender=" + zRemove2);
            if (zRemove2) {
                VpRefreshPlan vpRefreshPlanY = templateVpPreviewRefreshExecutor3.y(position, item);
                if (vpRefreshPlanY != null) {
                    j(templateVpPreviewRefreshExecutor3, position, item, holder, vpRefreshPlanY, null, 16, null);
                    templateVpPreviewRefreshExecutor2 = templateVpPreviewRefreshExecutor3;
                } else {
                    templateVpPreviewRefreshExecutor2 = templateVpPreviewRefreshExecutor3;
                    TemplatePreviewViewHolder.e0(holder, item, z, null, 4, null);
                }
            } else {
                templateVpPreviewRefreshExecutor2 = templateVpPreviewRefreshExecutor3;
                boolean z2 = z;
                VpRefreshPlan vpRefreshPlanY2 = templateVpPreviewRefreshExecutor2.y(position, item);
                if (vpRefreshPlanY2 != null) {
                    templateVpPreviewRefreshExecutor3 = this;
                    j(templateVpPreviewRefreshExecutor3, position, item, holder, vpRefreshPlanY2, null, 16, null);
                    templateVpPreviewRefreshExecutor2 = templateVpPreviewRefreshExecutor3;
                } else if (holder.r0()) {
                    holder.A0(item, templateVpPreviewRefreshExecutor2.host.getDeviceInfo(), templateVpPreviewRefreshExecutor2.z());
                } else {
                    TemplatePreviewViewHolder.e0(holder, item, z2, null, 4, null);
                }
            }
            for (TemplatePreviewViewHolder templatePreviewViewHolder4 : templateVpPreviewRefreshExecutor2.host.e()) {
                TemplatePreviewViewHolder.L0(templatePreviewViewHolder4, templatePreviewViewHolder4.getBindingAdapterPosition() == templateVpPreviewRefreshExecutor2.host.getSelectedPageInternal(), false, 2, null);
            }
            return;
        }
        boolean z3 = z;
        if (payloads.contains("track_refresh_bind")) {
            int iA2 = templateVpPreviewRefreshExecutor3.host.a(position);
            VpRefreshPlan vpRefreshPlanY3 = templateVpPreviewRefreshExecutor3.y(position, item);
            if (!z3 || vpRefreshPlanY3 == null) {
                templatePreviewViewHolder = holder;
                templatePreviewFrame = item;
                templateVpPreviewRefreshExecutor = templateVpPreviewRefreshExecutor3;
                templatePreviewViewHolder.c0(templatePreviewFrame, z3, templateVpPreviewRefreshExecutor.host.getDeviceInfo());
            } else {
                templatePreviewViewHolder = holder;
                templateVpPreviewRefreshExecutor = this;
                j(templateVpPreviewRefreshExecutor, position, item, templatePreviewViewHolder, vpRefreshPlanY3, null, 16, null);
                templatePreviewFrame = item;
            }
            templateVpPreviewRefreshExecutor.host.l(Integer.valueOf(iA2), templatePreviewViewHolder, templatePreviewFrame);
            return;
        }
        final TemplatePreviewFrame templatePreviewFrame2 = item;
        if (payloads.contains("focus_rerender_bind")) {
            int iA3 = templateVpPreviewRefreshExecutor3.host.a(position);
            VpRefreshPlan vpRefreshPlanE2 = pqo.e(templatePreviewFrame2, VpLiveRecomposeTracker.a.d());
            if (!z3 || vpRefreshPlanE2 == null) {
                holder.c0(templatePreviewFrame2, z3, templateVpPreviewRefreshExecutor3.host.getDeviceInfo());
            } else {
                j(templateVpPreviewRefreshExecutor3, position, templatePreviewFrame2, holder, vpRefreshPlanE2, null, 16, null);
                templatePreviewFrame2 = templatePreviewFrame2;
            }
            templateVpPreviewRefreshExecutor3.host.l(Integer.valueOf(iA3), holder, templatePreviewFrame2);
            return;
        }
        if (payloads.contains("path_persist_export_context")) {
            templateVpPreviewRefreshExecutor3.host.l(Integer.valueOf(templateVpPreviewRefreshExecutor3.host.a(position)), holder, templatePreviewFrame2);
            if (z3) {
                holder.D0(templatePreviewFrame2);
                return;
            }
            return;
        }
        if (!payloads.contains("refresh_overlay_layers")) {
            holder.c0(templatePreviewFrame2, z3, templateVpPreviewRefreshExecutor3.host.getDeviceInfo());
            int iA4 = templateVpPreviewRefreshExecutor3.host.a(position);
            templateVpPreviewRefreshExecutor3.host.j(Integer.valueOf(iA4), holder);
            templateVpPreviewRefreshExecutor3.host.l(Integer.valueOf(iA4), holder, templatePreviewFrame2);
            return;
        }
        if (!z3 && !templateVpPreviewRefreshExecutor3.host.n(position)) {
            if (holder.getPreviewSession().i1()) {
                holder.W(templatePreviewFrame2, false, new Function0() { // from class: com.oplus.aiunit.vision.o4n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TemplateVpPreviewRefreshExecutor.s(this.i, position, templatePreviewFrame2);
                    }
                });
            } else {
                hnp.a(templateVpPreviewRefreshExecutor3.logTag, "vp_preview catalog payload skip unpresented pos=" + position + " pageId=" + templatePreviewFrame2.getPageId());
            }
        }
        templateVpPreviewRefreshExecutor3.host.l(Integer.valueOf(templateVpPreviewRefreshExecutor3.host.a(position)), holder, templatePreviewFrame2);
    }

    public final void t(int position, @NotNull TemplatePreviewFrame frame, @Nullable TemplatePreviewViewHolder holder, @Nullable Proto.DeviceInfo deviceInfo) {
        TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor;
        int i;
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (holder == null || !holder.p0()) {
            return;
        }
        VpRefreshPlan vpRefreshPlanRemove = this.host.q().remove(Integer.valueOf(position));
        if (vpRefreshPlanRemove == null || !dzm.a(frame)) {
            templateVpPreviewRefreshExecutor = this;
            i = position;
            holder.l0().u(frame, true, deviceInfo);
        } else {
            VpRefreshPlan vpRefreshPlanN = n(vpRefreshPlanRemove, frame);
            hnp.a(this.logTag, "vp_preview onPageSelected pending pos=" + position + " pageId=" + frame.getPageId() + " mode=" + vpRefreshPlanN.getMode());
            templateVpPreviewRefreshExecutor = this;
            i = position;
            templateVpPreviewRefreshExecutor.i(i, frame, holder, vpRefreshPlanN, "pageSelectPending");
        }
        for (TemplatePreviewViewHolder templatePreviewViewHolder : templateVpPreviewRefreshExecutor.host.e()) {
            n4n.d(templatePreviewViewHolder.l0(), templatePreviewViewHolder.getBindingAdapterPosition() == i, false, 2, null);
        }
    }

    public final void u(int position, TemplatePreviewViewHolder holder, TemplatePreviewFrame frame, VpRefreshPlan fallbackPlan, String reason) {
        if (this.pendingPreviewRefreshPosted.contains(Integer.valueOf(position))) {
            return;
        }
        hnp.a(this.logTag, "vp_preview trackRefresh deferred bindInFlight pos=" + position + " composition=" + fallbackPlan.getComposition() + " mode=" + fallbackPlan.getMode());
        this.pendingPreviewRefreshPosted.add(Integer.valueOf(position));
        holder.itemView.post(new a(holder, this, position, frame, fallbackPlan, reason));
    }

    public final void w(int position) {
        Object next;
        TemplateImageItem templateImageItem;
        VpRefreshPlan vpRefreshPlanE;
        if (position < 0 || position >= this.host.c()) {
            return;
        }
        TemplatePreviewFrame item = this.host.getItem(position);
        Iterator<T> it = this.host.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == position) {
                    break;
                }
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
        if (templatePreviewViewHolder != null) {
            hnp.a(this.logTag, "vp_preview catalog overlays pos=" + position + " pageId=" + item.getPageId());
            TemplatePreviewViewHolder.X(templatePreviewViewHolder, item, false, null, 4, null);
            return;
        }
        this.host.f().add(Integer.valueOf(position));
        if (VpLiveRecomposeTracker.a.d() && (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) item.e())) != null && templateImageItem.isVideoSlot() && (vpRefreshPlanE = pqo.e(item, true)) != null) {
            C(position, vpRefreshPlanE);
        }
        hnp.a(this.logTag, "vp_preview holderMissing->deferredSet pos=" + position + " pageId=" + item.getPageId());
        this.host.d(position, "track_refresh_bind");
    }

    public final void x(int position) {
        TemplateVpPreviewRefreshExecutor templateVpPreviewRefreshExecutor;
        int i;
        if (position < 0 || position >= this.host.c()) {
            return;
        }
        this.host.b(position);
        TemplatePreviewFrame item = this.host.getItem(position);
        VpRefreshPlan vpRefreshPlanRemove = this.host.q().remove(Integer.valueOf(position));
        VpRefreshPlan vpRefreshPlanN = vpRefreshPlanRemove != null ? n(vpRefreshPlanRemove, item) : pqo.e(item, VpLiveRecomposeTracker.a.d());
        if (vpRefreshPlanN == null) {
            return;
        }
        for (TemplatePreviewViewHolder templatePreviewViewHolder : this.host.e()) {
            if (templatePreviewViewHolder.getBindingAdapterPosition() == this.host.getSelectedPageInternal()) {
                templateVpPreviewRefreshExecutor = this;
                i = position;
                j(templateVpPreviewRefreshExecutor, i, item, templatePreviewViewHolder, vpRefreshPlanN, null, 16, null);
            } else {
                templateVpPreviewRefreshExecutor = this;
                i = position;
            }
            this = templateVpPreviewRefreshExecutor;
            position = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final VpRefreshPlan y(int position, TemplatePreviewFrame frame) {
        VpRefreshPlan vpRefreshPlan;
        VpRefreshPlan vpRefreshPlanN;
        boolean zD = VpLiveRecomposeTracker.a.d();
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        boolean z = false;
        if (templateImageItem != null && templateImageItem.isVideoSlot()) {
            z = true;
        }
        VpRefreshPlan vpRefreshPlanRemove = this.host.q().remove(Integer.valueOf(position));
        if (vpRefreshPlanRemove != null) {
            vpRefreshPlanN = n(vpRefreshPlanRemove, frame);
        } else {
            VpRefreshPlan vpRefreshPlanE = pqo.e(frame, zD);
            if (vpRefreshPlanE == null) {
                vpRefreshPlan = null;
                if (vpRefreshPlan != null) {
                    return null;
                }
                return (zD && z && !vpRefreshPlan.getMaskRevisionChanged()) ? VpRefreshPlan.b(vpRefreshPlan, null, VpBindMode.LIVE_MASK, false, false, true, false, 45, null) : vpRefreshPlan;
            }
            vpRefreshPlanN = n(vpRefreshPlanE, frame);
        }
        vpRefreshPlan = vpRefreshPlanN;
        if (vpRefreshPlan != null) {
        }
    }

    public final VpBindMode z() {
        Object next;
        Iterator<T> it = this.host.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == this.host.getSelectedPageInternal()) {
                break;
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
        nqo nqoVar = nqo.a;
        boolean z = false;
        if (templatePreviewViewHolder != null && templatePreviewViewHolder.n0()) {
            z = true;
        }
        return nqoVar.b(z, VpLiveRecomposeTracker.a.d());
    }
}
