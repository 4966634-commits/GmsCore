package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.ListAdapter;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewAdapter;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.VpRefreshPlan;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.mym;
import com.oplus.aiunit.vision.p4n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B'\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001cH\u0016¢\u0006\u0004\b \u0010\u001eJ\u001b\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u00101J)\u00103\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104J'\u00108\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\u0006\u00105\u001a\u00020\"2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010?\u001a\u00020\u00032\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010BJ-\u0010E\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00130CH\u0016¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\bG\u0010;J\u0019\u0010H\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010\u0012J\u0019\u0010I\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0003H\u0016¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\bP\u0010QJ'\u0010S\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\t2\u0006\u0010R\u001a\u0002062\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\bU\u0010;J\u0017\u0010V\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\bV\u0010;J\r\u0010W\u001a\u00020\u0015¢\u0006\u0004\bW\u0010+J\r\u0010X\u001a\u00020\u0015¢\u0006\u0004\bX\u0010+J\u0017\u0010Y\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\bY\u0010;J\r\u0010Z\u001a\u00020\u0015¢\u0006\u0004\bZ\u0010+J\r\u0010[\u001a\u00020\u0015¢\u0006\u0004\b[\u0010+J\r\u0010\\\u001a\u00020\u0015¢\u0006\u0004\b\\\u0010+J\u0017\u0010]\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b]\u0010;J\u0017\u0010^\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b^\u0010;J\r\u0010_\u001a\u00020\u0015¢\u0006\u0004\b_\u0010+R \u0010a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010`R\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010cR\u0014\u0010g\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010fR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010hR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\t0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010hR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\t0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010hR \u0010n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010mR\u0016\u0010o\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010ZR \u0010p\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020'0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010mR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010y\u001a\u00020\t2\u0006\u0010v\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bw\u0010\u000f\"\u0004\bx\u0010;R\u0014\u0010|\u001a\u00020b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006}"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/oplus/aiunit/vision/azm;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "Lcom/oplus/aiunit/vision/mym;", "Lcom/oplus/aiunit/vision/p4n;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lkotlin/Function1;", "", "", "isVpRefreshDeferred", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lkotlin/jvm/functions/Function1;)V", "c", "()I", "position", "getItem", "(I)Lcom/oplus/aiunit/vision/azm;", "", "payload", "", "d", "(ILjava/lang/Object;)V", "n", "(I)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "", "e", "()Ljava/util/Set;", "f", "k", "", "Lcom/oplus/aiunit/vision/oqo;", "q", "()Ljava/util/Map;", "widthPx", "heightPx", "Landroid/graphics/Bitmap;", "C", "(II)Landroid/graphics/Bitmap;", "z", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "slotIndex", "holder", "j", "(Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;)V", TypedValues.AttributesType.S_FRAME, CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Integer;Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;Lcom/oplus/aiunit/vision/azm;)V", "plan", "", "reason", TtmlNode.TAG_P, "(ILcom/oplus/aiunit/vision/oqo;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "Landroid/view/ViewGroup;", "parent", "viewType", UserInfo.SEX_FEMALE, "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "D", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;I)V", "", "payloads", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;ILjava/util/List;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "r", "o", "(I)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;", "L", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewViewHolder;)V", "R", "(ILcom/oplus/aiunit/vision/azm;)V", "argb", "v", "(II)V", "slotId", "u", "(ILjava/lang/String;I)V", "x", "onPageSelected", "w", "M", "Q", "I", "N", "y", "J", "P", UserInfo.SEX_OTHER, "Lkotlin/jvm/functions/Function1;", "vpRefreshDeferredPredicate", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate;", "packExportGate", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpPreviewRefreshExecutor;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateVpPreviewRefreshExecutor;", "refreshExecutor", "Ljava/util/Set;", "activeHolders", CmcdData.OBJECT_TYPE_MANIFEST, "deferredPreviewPages", "deferredFocusRerenderPages", "Ljava/util/Map;", "pendingVpRefreshPlans", "selectedPageInternal", "sharedVideoChromePlaceholders", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "setDeviceInfo", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "value", "g", "b", "selectedPage", "B", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePackExportVpGate;", "packExportGateAccessor", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,304:1\n1#2:305\n1869#3,2:306\n295#3,2:308\n295#3,2:310\n1869#3,2:312\n1869#3,2:314\n1869#3,2:316\n1869#3,2:318\n1869#3,2:320\n1869#3,2:322\n1869#3,2:324\n1869#3,2:326\n1869#3,2:328\n1869#3,2:330\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter\n*L\n78#1:306,2\n163#1:308,2\n200#1:310,2\n204#1:312,2\n233#1:314,2\n238#1:316,2\n244#1:318,2\n251#1:320,2\n258#1:322,2\n263#1:324,2\n268#1:326,2\n287#1:328,2\n297#1:330,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewAdapter extends ListAdapter<TemplatePreviewFrame, TemplatePreviewViewHolder> implements mym, p4n {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Boolean> vpRefreshDeferredPredicate;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TemplatePackExportVpGate packExportGate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpPreviewRefreshExecutor refreshExecutor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<TemplatePreviewViewHolder> activeHolders;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> deferredPreviewPages;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> deferredFocusRerenderPages;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, VpRefreshPlan> pendingVpRefreshPlans;

    /* renamed from: p, reason: from kotlin metadata */
    public int selectedPageInternal;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Bitmap> sharedVideoChromePlaceholders;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo deviceInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplatePreviewAdapter(@Nullable Proto.DeviceInfo deviceInfo, @NotNull Function1<? super Integer, Boolean> isVpRefreshDeferred) {
        super(TemplatePreviewFrameDiffKt.e());
        Intrinsics.checkNotNullParameter(isVpRefreshDeferred, "isVpRefreshDeferred");
        this.vpRefreshDeferredPredicate = isVpRefreshDeferred;
        this.packExportGate = new TemplatePackExportVpGate(this);
        this.refreshExecutor = new TemplateVpPreviewRefreshExecutor(this, "TemplateEditActivity");
        this.activeHolders = new LinkedHashSet();
        this.deferredPreviewPages = new LinkedHashSet();
        this.deferredFocusRerenderPages = new LinkedHashSet();
        this.pendingVpRefreshPlans = new LinkedHashMap();
        this.sharedVideoChromePlaceholders = new LinkedHashMap();
        this.deviceInfo = deviceInfo;
    }

    public static final Bitmap G(TemplatePreviewAdapter templatePreviewAdapter, int i, int i2) {
        return templatePreviewAdapter.C(i, i2);
    }

    public static final int H(TemplatePreviewAdapter templatePreviewAdapter) {
        return templatePreviewAdapter.selectedPageInternal;
    }

    public static /* synthetic */ void K(TemplatePreviewAdapter templatePreviewAdapter, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = templatePreviewAdapter.selectedPageInternal;
        }
        templatePreviewAdapter.J(i);
    }

    public final void A(int position) {
        this.refreshExecutor.m(position);
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final TemplatePackExportVpGate getPackExportGate() {
        return this.packExportGate;
    }

    @NotNull
    public Bitmap C(int widthPx, int heightPx) {
        String str = widthPx + "x" + heightPx;
        Bitmap bitmap = this.sharedVideoChromePlaceholders.get(str);
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(widthPx, heightPx, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
        this.sharedVideoChromePlaceholders.put(str, bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull TemplatePreviewViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder(holder, position, new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull TemplatePreviewViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.refreshExecutor.r(holder, position, payloads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public TemplatePreviewViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_template_preview_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        TemplatePreviewViewHolder templatePreviewViewHolder = new TemplatePreviewViewHolder(viewInflate, getDeviceInfo(), new Function2() { // from class: com.oplus.aiunit.vision.uym
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TemplatePreviewAdapter.G(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.vym
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(TemplatePreviewAdapter.H(this.i));
            }
        });
        this.activeHolders.add(templatePreviewViewHolder);
        return templatePreviewViewHolder;
    }

    public final void I() {
        Iterator<T> it = this.activeHolders.iterator();
        while (it.hasNext()) {
            ((TemplatePreviewViewHolder) it.next()).u0();
        }
    }

    public final void J(int position) {
        for (TemplatePreviewViewHolder templatePreviewViewHolder : this.activeHolders) {
            if (templatePreviewViewHolder.getBindingAdapterPosition() != position) {
                templatePreviewViewHolder.u0();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NotNull TemplatePreviewViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        int bindingAdapterPosition = holder.getBindingAdapterPosition();
        int iA = a(bindingAdapterPosition);
        this.packExportGate.l(Integer.valueOf(iA), holder);
        if (bindingAdapterPosition >= 0 && bindingAdapterPosition < getItemCount()) {
            this.packExportGate.k(Integer.valueOf(iA), holder, getItem(bindingAdapterPosition));
        }
        this.activeHolders.remove(holder);
        holder.B0();
    }

    public final void M() {
        Iterator<T> it = this.activeHolders.iterator();
        while (it.hasNext()) {
            ((TemplatePreviewViewHolder) it.next()).w0();
        }
    }

    public final void N() {
        Iterator<T> it = this.activeHolders.iterator();
        while (it.hasNext()) {
            ((TemplatePreviewViewHolder) it.next()).y0();
        }
    }

    public final void O() {
        TemplatePackExportVpGate.q(this.packExportGate, false, 1, null);
        Iterator<T> it = this.activeHolders.iterator();
        while (it.hasNext()) {
            ((TemplatePreviewViewHolder) it.next()).C0();
        }
        this.activeHolders.clear();
        this.refreshExecutor.l();
        this.packExportGate.o();
        z();
    }

    public final void P(int position) {
        this.refreshExecutor.x(position);
    }

    public final void Q(int position) {
        this.selectedPageInternal = position;
        for (TemplatePreviewViewHolder templatePreviewViewHolder : this.activeHolders) {
            TemplatePreviewViewHolder.L0(templatePreviewViewHolder, templatePreviewViewHolder.getBindingAdapterPosition() == this.selectedPageInternal, false, 2, null);
        }
    }

    public final void R(int position, @NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.refreshExecutor.A(position, frame);
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    public int a(int position) {
        Integer intOrNull;
        return (position < 0 || position >= getItemCount() || (intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(getItem(position).getPageId(), (CharSequence) "PageId"))) == null || intOrNull.intValue() <= 0) ? position : intOrNull.intValue() - 1;
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    public void b(int i) {
        this.selectedPageInternal = i;
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    public int c() {
        return getItemCount();
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    public void d(int position, @Nullable Object payload) {
        if (payload == null) {
            notifyItemChanged(position);
        } else {
            notifyItemChanged(position, payload);
        }
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    @NotNull
    public Set<TemplatePreviewViewHolder> e() {
        return this.activeHolders;
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    @NotNull
    public Set<Integer> f() {
        return this.deferredPreviewPages;
    }

    @Override // com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    /* renamed from: g, reason: from getter */
    public int getSelectedPageInternal() {
        return this.selectedPageInternal;
    }

    @Override // com.oplus.aiunit.vision.p4n
    @Nullable
    public Proto.DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @Override // com.oplus.aiunit.vision.mym
    public void h(int position) {
        this.refreshExecutor.w(position);
    }

    @Override // com.oplus.aiunit.vision.p4n
    public boolean i() {
        return this.packExportGate.getPackExportInFlight();
    }

    @Override // com.oplus.aiunit.vision.p4n
    public void j(@Nullable Integer slotIndex, @NotNull TemplatePreviewViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.packExportGate.l(slotIndex, holder);
    }

    @Override // com.oplus.aiunit.vision.p4n
    @NotNull
    public Set<Integer> k() {
        return this.deferredFocusRerenderPages;
    }

    @Override // com.oplus.aiunit.vision.p4n
    public void l(@Nullable Integer slotIndex, @NotNull TemplatePreviewViewHolder holder, @NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.packExportGate.k(slotIndex, holder, frame);
    }

    @Override // com.oplus.aiunit.vision.p4n
    public boolean n(int position) {
        return this.vpRefreshDeferredPredicate.invoke(Integer.valueOf(position)).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.mym
    @Nullable
    public TemplatePreviewViewHolder o(int position) {
        Object next;
        Iterator<T> it = this.activeHolders.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == position) {
                break;
            }
        }
        return (TemplatePreviewViewHolder) next;
    }

    @Override // com.oplus.aiunit.vision.mym
    public void onPageSelected(int position) {
        Object next;
        this.selectedPageInternal = position;
        if (position < 0 || position >= getItemCount()) {
            return;
        }
        TemplatePreviewFrame item = getItem(position);
        Iterator<T> it = this.activeHolders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((TemplatePreviewViewHolder) next).getBindingAdapterPosition() == position) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TemplatePreviewViewHolder templatePreviewViewHolder = (TemplatePreviewViewHolder) next;
        if (templatePreviewViewHolder == null || !templatePreviewViewHolder.p0()) {
            P(position);
            for (TemplatePreviewViewHolder templatePreviewViewHolder2 : this.activeHolders) {
                if (templatePreviewViewHolder2.getBindingAdapterPosition() != position) {
                    TemplatePreviewViewHolder.L0(templatePreviewViewHolder2, false, false, 2, null);
                }
            }
            return;
        }
        if (templatePreviewViewHolder.r0()) {
            hnp.a("TemplateEditActivity", "vp_preview onPageSelected recreate position=" + position + " pageId=" + item.getPageId() + " pendingRecycle=" + templatePreviewViewHolder.m0());
        } else {
            hnp.a("TemplateEditActivity", "vp_preview onPageSelected position=" + position + " pageId=" + item.getPageId());
        }
        this.refreshExecutor.t(position, item, templatePreviewViewHolder, getDeviceInfo());
    }

    @Override // com.oplus.aiunit.vision.mym
    public void p(int position, @NotNull VpRefreshPlan plan, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.refreshExecutor.B(position, plan, reason);
    }

    @Override // com.oplus.aiunit.vision.p4n
    @NotNull
    public Map<Integer, VpRefreshPlan> q() {
        return this.pendingVpRefreshPlans;
    }

    @Override // com.oplus.aiunit.vision.mym
    @Nullable
    public TemplatePreviewFrame r(int position) {
        if (position < 0 || position >= getItemCount()) {
            return null;
        }
        return getItem(position);
    }

    public final void u(int argb, @NotNull String slotId, int position) {
        TemplatePreviewViewHolder templatePreviewViewHolderO;
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        TemplatePreviewFrame templatePreviewFrameR = r(position);
        if (templatePreviewFrameR == null || (templatePreviewViewHolderO = o(position)) == null) {
            return;
        }
        templatePreviewViewHolderO.Z(argb, slotId, templatePreviewFrameR);
    }

    public final void v(int argb, int position) {
        TemplatePreviewViewHolder templatePreviewViewHolderO;
        TemplatePreviewFrame templatePreviewFrameR = r(position);
        if (templatePreviewFrameR == null || (templatePreviewViewHolderO = o(position)) == null) {
            return;
        }
        templatePreviewViewHolderO.a0(argb, templatePreviewFrameR);
    }

    public final void w() {
        Iterator<T> it = this.activeHolders.iterator();
        while (it.hasNext()) {
            ((TemplatePreviewViewHolder) it.next()).f0();
        }
    }

    public final void x(int position) {
        TemplatePreviewViewHolder templatePreviewViewHolderO = o(position);
        if (templatePreviewViewHolderO != null) {
            templatePreviewViewHolderO.i0();
        }
    }

    public final void y() {
        Iterator<T> it = this.activeHolders.iterator();
        while (it.hasNext()) {
            ((TemplatePreviewViewHolder) it.next()).h0();
        }
    }

    public void z() {
        for (Bitmap bitmap : this.sharedVideoChromePlaceholders.values()) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.sharedVideoChromePlaceholders.clear();
    }

    @Override // androidx.recyclerview.widget.ListAdapter, com.oplus.aiunit.vision.mym, com.oplus.aiunit.vision.p4n
    @NotNull
    public TemplatePreviewFrame getItem(int position) {
        Object item = super.getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return (TemplatePreviewFrame) item;
    }
}
