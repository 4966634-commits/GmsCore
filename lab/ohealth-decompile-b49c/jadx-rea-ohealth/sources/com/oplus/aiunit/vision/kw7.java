package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.device.flexadapter.FlexAdapter;
import com.heytap.health.device.flexadapter.diff.FlexAdapterDiff;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ow7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 k*\u0010\b\u0000\u0010\u0002*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\f\b\u0001\u0010\u0004*\u0006\u0012\u0002\b\u00030\u00032\u00020\u0005:\u0002lmB=\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0010\u000e\u001a\u00028\u0001\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJJ\u0010!\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u001b2\u001d\u0010 \u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0002\b\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0013¢\u0006\u0004\b&\u0010\u0015J%\u0010)\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J)\u00100\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u001b¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0013H\u0017¢\u0006\u0004\b2\u0010\u0015J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u0010\u0015J\r\u00104\u001a\u00020\u0013¢\u0006\u0004\b4\u0010\u0015J\r\u00105\u001a\u00020\u0013¢\u0006\u0004\b5\u0010\u0015J\u000f\u00106\u001a\u00020\u0013H\u0017¢\u0006\u0004\b6\u0010\u0015J\u0017\u00108\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b@\u0010AJ'\u0010D\u001a\u00020\u00132\u000e\u0010B\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\u0006\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u0004\u0018\u00018\u00002\u0006\u00107\u001a\u00020\u0017¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bJ\u0010AJ\u0017\u0010K\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bK\u0010AJ3\u0010L\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u001a\u0010\u001d\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\bL\u0010MJ3\u0010N\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u001a\u0010\u001d\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\bN\u0010MJ%\u0010Q\u001a\u0004\u0018\u00018\u0002\"\u0004\b\u0002\u001052\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00020OH\u0016¢\u0006\u0004\bQ\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010TR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010UR\u0014\u0010\u000e\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010XR\u0014\u0010[\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010^\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010]R \u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b_\u0010U\u001a\u0004\b`\u0010aR*\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006n"}, d2 = {"Lcom/oplus/aiunit/vision/kw7;", "Lcom/oplus/aiunit/vision/ow7;", "D", "Lcom/heytap/health/device/flexadapter/FlexAdapter;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/lw7;", "", "tag", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "adapterViews", "mAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Ljava/lang/String;Landroid/content/Context;Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Lcom/heytap/health/device/flexadapter/FlexAdapter;Landroidx/recyclerview/widget/RecyclerView;)V", "", "U", "()V", "data", "", "dataType", "G", "(Ljava/util/List;I)I", "Lkotlin/Function1;", "", "filter", "", "Lkotlin/ExtensionFunctionType;", "block", UserInfo.SEX_FEMALE, "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "dataList", "a0", "(Ljava/util/List;)V", "I", "group", "items", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/w07;", "type", "X", "(Lcom/oplus/aiunit/vision/w07;)V", Constants.EXTRA_INTENT_ACTION, "Z", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "K", ExifInterface.GPS_DIRECTION_TRUE, "S", "R", "b0", "position", "o", "(I)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getContext", "()Landroid/content/Context;", "j", "()Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_MANIFEST, "(I)Z", "itemView", "remove", "f", "(Lcom/oplus/aiunit/vision/ow7;Z)V", "H", "(I)Lcom/oplus/aiunit/vision/ow7;", CmcdData.STREAMING_FORMAT_SS, "(I)I", "P", "N", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILkotlin/jvm/functions/Function1;)Z", "u", "Ljava/lang/Class;", "clazz", "k", "(Ljava/lang/Class;)Ljava/lang/Object;", "Landroid/content/Context;", "Landroidx/fragment/app/FragmentActivity;", "Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/device/flexadapter/FlexAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/device/flexadapter/diff/FlexAdapterDiff;", "Lcom/heytap/health/device/flexadapter/diff/FlexAdapterDiff;", "viewDiff", TtmlNode.TAG_P, "getAllViews", "()Ljava/util/List;", "allViews", "Lkotlin/Function0;", "q", "Lkotlin/jvm/functions/Function0;", "getRefreshCallback", "()Lkotlin/jvm/functions/Function0;", "d0", "(Lkotlin/jvm/functions/Function0;)V", "refreshCallback", "r", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexAdapterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexAdapterController.kt\ncom/heytap/health/device/flexadapter/FlexAdapterController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,541:1\n1#2:542\n1869#3,2:543\n1869#3,2:545\n1869#3,2:547\n1869#3,2:549\n1869#3,2:551\n1869#3,2:553\n*S KotlinDebug\n*F\n+ 1 FlexAdapterController.kt\ncom/heytap/health/device/flexadapter/FlexAdapterController\n*L\n112#1:543,2\n124#1:545,2\n130#1:547,2\n136#1:549,2\n334#1:551,2\n373#1:553,2\n*E\n"})
/* loaded from: classes10.dex */
public class kw7<D extends ow7<?, ?>, A extends FlexAdapter<?>> implements lw7 {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final FragmentActivity activity;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<D> adapterViews;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final A mAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView recyclerView;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public FlexAdapterDiff viewDiff;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final List<D> allViews;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> refreshCallback;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J)\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/kw7$b;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "adapter", "", "oldList", "newList", "", "isInsertOperation", "<init>", "(Lcom/oplus/aiunit/vision/kw7;Landroidx/recyclerview/widget/RecyclerView$Adapter;Ljava/util/List;Ljava/util/List;Z)V", "", "position", DataCollection.COUNT, "", "onInserted", "(II)V", "onRemoved", "fromPosition", "toPosition", "onMoved", "", "payload", "onChanged", "(IILjava/lang/Object;)V", "changedPosition", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILjava/util/List;)V", "", "group", "b", "(Ljava/lang/String;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "j", "Ljava/util/List;", "k", CmcdData.STREAM_TYPE_LIVE, "Z", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFlexAdapterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexAdapterController.kt\ncom/heytap/health/device/flexadapter/FlexAdapterController$GroupAwareListUpdateCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,541:1\n1#2:542\n1869#3,2:543\n*S KotlinDebug\n*F\n+ 1 FlexAdapterController.kt\ncom/heytap/health/device/flexadapter/FlexAdapterController$GroupAwareListUpdateCallback\n*L\n449#1:543,2\n*E\n"})
    public final class b implements ListUpdateCallback {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final RecyclerView.Adapter<?> adapter;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final List<D> oldList;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final List<D> newList;

        /* renamed from: l, reason: from kotlin metadata */
        public final boolean isInsertOperation;
        public final /* synthetic */ kw7<D, A> m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull kw7 kw7Var, @NotNull RecyclerView.Adapter<?> adapter, @NotNull List<? extends D> oldList, List<? extends D> newList, boolean z) {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            this.m = kw7Var;
            this.adapter = adapter;
            this.oldList = oldList;
            this.newList = newList;
            this.isInsertOperation = z;
        }

        public final void a(int changedPosition, List<? extends D> list) {
            ow7.FlexItemMetadata metadata;
            String group;
            if (changedPosition >= list.size() || (metadata = list.get(changedPosition).getMetadata()) == null || (group = metadata.getGroup()) == null) {
                return;
            }
            int i = changedPosition;
            while (i > 0) {
                ow7.FlexItemMetadata metadata2 = list.get(i - 1).getMetadata();
                if (!Intrinsics.areEqual(metadata2 != null ? metadata2.getGroup() : null, group)) {
                    break;
                } else {
                    i--;
                }
            }
            int i2 = changedPosition;
            while (i2 < list.size() - 1) {
                int i3 = i2 + 1;
                ow7.FlexItemMetadata metadata3 = list.get(i3).getMetadata();
                if (!Intrinsics.areEqual(metadata3 != null ? metadata3.getGroup() : null, group)) {
                    break;
                } else {
                    i2 = i3;
                }
            }
            if (i < i2) {
                if (i < changedPosition) {
                    this.adapter.notifyItemRangeChanged(i, changedPosition - i, 0);
                }
                if (changedPosition < i2) {
                    this.adapter.notifyItemRangeChanged(changedPosition + 1, i2 - changedPosition, 0);
                }
            }
            f2b.c(this.m.TAG, "refreshSameGroupItems group:" + group + " range:[" + i + Consistents.SPLIT_DOS + i2 + "] changedPosition:" + changedPosition);
        }

        public final void b(String group, List<? extends D> list) {
            if (group == null || list.isEmpty()) {
                return;
            }
            int size = list.size();
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < size; i3++) {
                ow7.FlexItemMetadata metadata = list.get(i3).getMetadata();
                if (Intrinsics.areEqual(metadata != null ? metadata.getGroup() : null, group)) {
                    if (i == -1) {
                        i = i3;
                    }
                    i2 = i3;
                }
            }
            if (i != -1 && i2 != -1) {
                this.adapter.notifyItemRangeChanged(i, (i2 - i) + 1, 0);
            }
            f2b.c(this.m.TAG, "refreshSameGroupItemsByGroup group:" + group + " range:[" + i + Consistents.SPLIT_DOS + i2 + "]");
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onChanged(int position, int count, @Nullable Object payload) {
            this.adapter.notifyItemRangeChanged(position, count, payload);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onInserted(int position, int count) {
            this.adapter.notifyItemRangeInserted(position, count);
            if (!this.isInsertOperation || position >= this.newList.size()) {
                return;
            }
            a(position, this.newList);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onMoved(int fromPosition, int toPosition) {
            this.adapter.notifyItemMoved(fromPosition, toPosition);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onRemoved(int position, int count) {
            String group;
            this.adapter.notifyItemRangeRemoved(position, count);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int iMin = Math.min(count + position, this.oldList.size());
            while (position < iMin) {
                ow7.FlexItemMetadata metadata = this.oldList.get(position).getMetadata();
                if (metadata != null && (group = metadata.getGroup()) != null) {
                    linkedHashSet.add(group);
                }
                position++;
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                b((String) it.next(), this.newList);
            }
        }
    }

    public kw7(@NotNull String tag, @NotNull Context context, @NotNull FragmentActivity activity, @NotNull List<D> adapterViews, @NotNull A mAdapter, @NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adapterViews, "adapterViews");
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.context = context;
        this.activity = activity;
        this.adapterViews = adapterViews;
        this.mAdapter = mAdapter;
        this.recyclerView = recyclerView;
        this.TAG = tag + "_FlexAdapterController";
        this.viewDiff = new FlexAdapterDiff();
        this.allViews = new ArrayList();
    }

    public static final boolean L(ow7 ow7Var, ow7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.r() == ow7Var.r();
    }

    public static final boolean M(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final ow7 O(List checkViewByBlock) {
        Intrinsics.checkNotNullParameter(checkViewByBlock, "$this$checkViewByBlock");
        return (ow7) CollectionsKt.first(checkViewByBlock);
    }

    public static final ow7 Q(List checkViewByBlock) {
        Intrinsics.checkNotNullParameter(checkViewByBlock, "$this$checkViewByBlock");
        return (ow7) CollectionsKt.last(checkViewByBlock);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean V(ow7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.q() != null) {
            return (it instanceof trg) && ((trg) it).a() == null;
        }
        return true;
    }

    public static final boolean W(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit Y(w07 w07Var, ow7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.l(w07Var);
        return Unit.INSTANCE;
    }

    public static final void c0(kw7 kw7Var, int i) {
        kw7Var.recyclerView.scrollToPosition(i);
    }

    public final void E(@NotNull String group, @NotNull List<? extends D> items) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(items, "items");
        for (D d : items) {
            xx5.a.a(d.r());
            List<D> list = this.adapterViews;
            d.b0(new ow7.FlexItemMetadata(group));
            list.add(d);
        }
    }

    public final boolean F(int dataType, Function1<? super D, Boolean> filter, Function1<? super List<? extends D>, ? extends D> block) {
        ArrayList arrayList = new ArrayList();
        for (D d : this.adapterViews) {
            if (filter.invoke(d).booleanValue()) {
                arrayList.add(d);
            }
        }
        return !arrayList.isEmpty() && block.invoke(arrayList).r() == dataType;
    }

    public final int G(List<D> data, int dataType) {
        Iterator<T> it = data.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (dataType == ((ow7) it.next()).r()) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Nullable
    public final D H(int position) {
        if (position >= this.adapterViews.size()) {
            return null;
        }
        return this.adapterViews.get(position);
    }

    public final void I() {
        xx5.a.c();
        K();
        U();
    }

    @CallSuper
    public void K() {
    }

    public boolean N(int dataType) {
        int iS = s(dataType);
        return iS != -1 && iS == 0;
    }

    public boolean P(int dataType) {
        int iS = s(dataType);
        return iS != -1 && iS == this.adapterViews.size() - 1;
    }

    public final void R() {
        for (D d : this.allViews) {
            if (d.getActivate()) {
                d.j();
            }
        }
    }

    public final void S() {
        Iterator<T> it = this.allViews.iterator();
        while (it.hasNext()) {
            ((ow7) it.next()).W();
        }
    }

    public final void T() {
        Iterator<T> it = this.allViews.iterator();
        while (it.hasNext()) {
            ((ow7) it.next()).X();
        }
    }

    public final void U() {
        CollectionsKt.sort(this.adapterViews);
        this.allViews.addAll(this.adapterViews);
        List<D> list = this.adapterViews;
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.gw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(kw7.V((ow7) obj));
            }
        };
        list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.hw7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return kw7.W(function1, obj);
            }
        });
        this.mAdapter.notifyDataSetChanged();
    }

    public void X(@NotNull final w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Z("refreshView by " + type, new Function1() { // from class: com.oplus.aiunit.vision.iw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kw7.Y(type, (ow7) obj);
            }
        });
        f2b.c(this.TAG, "refreshView type:" + type + " viewList:" + this.adapterViews);
        f2b.c(this.TAG, "refreshView type:" + type + " allViews:" + this.allViews);
        Function0<Unit> function0 = this.refreshCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void Z(@NotNull String tag, @NotNull Function1<? super D, Unit> action) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        f2b.o(this.TAG, "refreshViewWithAction by " + tag);
        Iterator<T> it = this.allViews.iterator();
        while (it.hasNext()) {
            action.invoke((ow7) it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(List<D> dataList) {
        int iG;
        Iterator it = dataList.iterator();
        ArrayList<Object> arrayList = new ArrayList();
        while (it.hasNext()) {
            ow7 ow7Var = (ow7) it.next();
            if (ow7Var instanceof trg) {
                arrayList.add(ow7Var);
                it.remove();
            }
        }
        f2b.o(this.TAG, "reinitPositionStrategyList list:" + arrayList.size());
        f2b.c(this.TAG, "reinitPositionStrategyList list:" + arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            trg trgVar = (trg) it2.next();
            ure ureVarA = trgVar.a();
            if (ureVarA instanceof BelowType) {
                int iG2 = G(dataList, ((BelowType) ureVarA).getType());
                if (iG2 != -1) {
                    it2.remove();
                    Intrinsics.checkNotNull(trgVar, "null cannot be cast to non-null type D of com.heytap.health.device.flexadapter.FlexAdapterController");
                    dataList.add(iG2 + 1, (ow7) trgVar);
                }
            } else if (ureVarA instanceof AboveType) {
                int iG3 = G(dataList, ((AboveType) ureVarA).getType());
                if (iG3 != -1) {
                    it2.remove();
                    Intrinsics.checkNotNull(trgVar, "null cannot be cast to non-null type D of com.heytap.health.device.flexadapter.FlexAdapterController");
                    dataList.add(iG3, (ow7) trgVar);
                }
            } else if (ureVarA instanceof BetweenTypes) {
                BetweenTypes betweenTypes = (BetweenTypes) ureVarA;
                int position = betweenTypes.getPosition();
                if (position != -1) {
                    Class<?> clsA = betweenTypes.a();
                    ArrayList arrayList2 = new ArrayList();
                    for (D d : dataList) {
                        if (clsA.isAssignableFrom(d.getClass()) && (iG = G(dataList, d.r())) != -1) {
                            arrayList2.add(Integer.valueOf(iG));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        String str = this.TAG;
                        Intrinsics.checkNotNull(trgVar, "null cannot be cast to non-null type D of com.heytap.health.device.flexadapter.FlexAdapterController");
                        f2b.g(str, "reinitPositionStrategyList type:" + ((ow7) trgVar).getMTag() + " strategy not find " + clsA);
                    } else {
                        CollectionsKt.sort(arrayList2);
                        String str2 = this.TAG;
                        Intrinsics.checkNotNull(trgVar, "null cannot be cast to non-null type D of com.heytap.health.device.flexadapter.FlexAdapterController");
                        ow7 ow7Var2 = (ow7) trgVar;
                        f2b.o(str2, "reinitPositionStrategyList type:" + ow7Var2.getMTag() + " index:" + position + " indexs:" + arrayList2);
                        int iIntValue = ((Number) CollectionsKt.first((List) arrayList2)).intValue();
                        int iIntValue2 = ((Number) CollectionsKt.last((List) arrayList2)).intValue();
                        it2.remove();
                        dataList.add(Math.min(iIntValue + position, iIntValue2 + 1), ow7Var2);
                    }
                } else {
                    String str3 = this.TAG;
                    Intrinsics.checkNotNull(trgVar, "null cannot be cast to non-null type D of com.heytap.health.device.flexadapter.FlexAdapterController");
                    f2b.g(str3, "reinitPositionStrategyList type:" + ((ow7) trgVar).getMTag() + " strategy index is -1");
                }
            } else {
                String str4 = this.TAG;
                Intrinsics.checkNotNull(trgVar, "null cannot be cast to non-null type D of com.heytap.health.device.flexadapter.FlexAdapterController");
                f2b.g(str4, "reinitPositionStrategyList type:" + ((ow7) trgVar).getMTag() + " strategy is null");
            }
        }
        for (Object obj : arrayList) {
            if (obj instanceof ow7) {
                ow7 ow7Var3 = (ow7) obj;
                f2b.g(this.TAG, "reinitPositionStrategyList deactivate " + ow7Var3.getMTag());
                if (ow7Var3.getActivate()) {
                    ow7Var3.j();
                }
            }
        }
    }

    @CallSuper
    public void b0() {
    }

    public final void d0(@Nullable Function0<Unit> function0) {
        this.refreshCallback = function0;
    }

    @Override // com.oplus.aiunit.vision.lw7
    public void f(@NotNull final ow7<?, ?> itemView, boolean remove) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.adapterViews);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.adapterViews);
        boolean z = G(this.adapterViews, itemView.r()) == -1;
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.ew7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(kw7.L(itemView, (ow7) obj));
            }
        };
        arrayList2.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.fw7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return kw7.M(function1, obj);
            }
        });
        if (!remove) {
            arrayList2.add(itemView);
        }
        CollectionsKt.sort(arrayList2);
        a0(arrayList2);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(this.viewDiff.a(this.adapterViews, arrayList2));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.adapterViews.clear();
        this.adapterViews.addAll(arrayList2);
        diffResultCalculateDiff.dispatchUpdatesTo(new b(this, this.mAdapter, arrayList, this.adapterViews, z));
        f2b.c(this.TAG, "insertDataAndNotify viewList:" + this.adapterViews);
    }

    @Override // com.oplus.aiunit.vision.lw7
    @NotNull
    public FragmentActivity getActivity() {
        return this.activity;
    }

    @Override // com.oplus.aiunit.vision.lw7
    @NotNull
    public Context getContext() {
        return this.context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.lw7
    public boolean i(int dataType, @NotNull Function1<? super ow7<?, ?>, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return F(dataType, filter, new Function1() { // from class: com.oplus.aiunit.vision.jw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kw7.O((List) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lw7
    @NotNull
    /* renamed from: j, reason: from getter */
    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // com.oplus.aiunit.vision.lw7
    @Nullable
    public <R> R k(@NotNull Class<R> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        for (D d : this.allViews) {
            if (Intrinsics.areEqual(clazz, d.getClass())) {
                return d;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.lw7
    public boolean m(int type) {
        Object next;
        int iG;
        Iterator<T> it = this.adapterViews.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ow7) next).r() == type) {
                break;
            }
        }
        ow7 ow7Var = (ow7) next;
        f2b.o(this.TAG, "notifyViewByType: " + type + " find " + ow7Var);
        if (ow7Var == null || (iG = G(this.adapterViews, type)) == -1) {
            return false;
        }
        this.mAdapter.notifyItemChanged(iG, 0);
        return true;
    }

    @Override // com.oplus.aiunit.vision.lw7
    public void o(final int position) {
        this.recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.cw7
            @Override // java.lang.Runnable
            public final void run() {
                kw7.c0(this.i, position);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lw7
    public int s(int type) {
        return G(this.adapterViews, type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.lw7
    public boolean u(int dataType, @NotNull Function1<? super ow7<?, ?>, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return F(dataType, filter, new Function1() { // from class: com.oplus.aiunit.vision.dw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kw7.Q((List) obj);
            }
        });
    }
}
