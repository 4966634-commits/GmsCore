package com.heytap.health.watch.records.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.watch.records.R$dimen;
import com.heytap.health.watch.records.R$drawable;
import com.heytap.health.watch.records.R$id;
import com.heytap.health.watch.records.R$layout;
import com.heytap.health.watch.records.R$string;
import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import com.heytap.health.watch.records.ui.BaseFileListFragment;
import com.heytap.health.watch.records.ui.RecordFileStatusAdapter;
import com.heytap.health.watch.records.view.BaseAdapter;
import com.heytap.health.watch.records.viewmodel.RecordChangedViewModel;
import com.oplus.aiunit.vision.PageExceptionState;
import com.oplus.aiunit.vision.RecordFileInfoWrap;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u0003:\u0001xB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0014J\u0019\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u001dH\u0004¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b/\u0010.J\u001f\u00100\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u0010.J\u001f\u00101\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010.J+\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b042\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001dH$¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H$¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J'\u0010B\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u00172\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0014¢\u0006\u0004\bF\u0010\u001cJ\u000f\u0010G\u001a\u00020\bH\u0014¢\u0006\u0004\bG\u0010\u001cJ\u000f\u0010H\u001a\u00020\u001dH\u0014¢\u0006\u0004\bH\u0010\u001fJ\u000f\u0010I\u001a\u00020\u0017H\u0014¢\u0006\u0004\bI\u0010JR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010L\u001a\u0004\bW\u0010XR\u001b\u0010\\\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010L\u001a\u0004\b[\u0010NR\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010L\u001a\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010L\u001a\u0004\bd\u0010eR$\u0010m\u001a\u0004\u0018\u00010g8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b-\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR$\u0010w\u001a\u0004\u0018\u00010\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010J\"\u0004\bv\u0010E¨\u0006y"}, d2 = {"Lcom/heytap/health/watch/records/ui/BaseFileListFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/watch/records/view/BaseAdapter$c;", "Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$b;", "<init>", "()V", "", "U0", "", "isFirst", "isEnd", "", "Lcom/oplus/aiunit/vision/hjg;", "beans", "i1", "(ZZLjava/util/List;)V", "T0", "u1", "isVisible", "t1", "(Z)V", "Landroid/content/Context;", "context", "", "packageName", "o1", "(Landroid/content/Context;Ljava/lang/String;)V", "c1", "()Z", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "f1", "isReload", "n", "index", "r1", "(Ljava/lang/Integer;)V", "position", "recordFileInfo", "t", "(ILcom/oplus/aiunit/vision/hjg;)V", ExifInterface.LONGITUDE_WEST, "x", "z", TtmlNode.START, "size", "Lcom/oplus/aiunit/vision/ocd;", "q1", "(II)Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/r4e;", "M0", "()Lcom/oplus/aiunit/vision/r4e;", "Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;", "taskInfo", "n1", "(Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;)V", "nodeId", "fileName", "", "fileId", "k1", "(Ljava/lang/String;Ljava/lang/String;J)V", "j1", "(Ljava/lang/String;)V", "b1", "a1", "L0", "I0", "()Ljava/lang/String;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Lazy;", "R0", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "vContentLayout", "Landroidx/recyclerview/widget/RecyclerView;", "o", "P0", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFileList", "Lcom/coui/appcompat/button/COUIButton;", TtmlNode.TAG_P, "F0", "()Lcom/coui/appcompat/button/COUIButton;", "btnLookFiles", "q", "S0", "vStateLayout", "Landroid/widget/ImageView;", "r", "H0", "()Landroid/widget/ImageView;", "ivStateIcon", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_SS, "Q0", "()Landroid/widget/TextView;", "tvStateTitle", "Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter;", "Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter;", "D0", "()Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter;", "setAdapter", "(Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter;)V", "adapter", "u", "I", "pageNo", "v", "pageSize", "w", "Ljava/lang/String;", "G0", "setCurrentNodeId", "currentNodeId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class BaseFileListFragment extends BaseFragment implements BaseAdapter.c, RecordFileStatusAdapter.b {

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RecordFileStatusAdapter adapter;

    /* renamed from: v, reason: from kotlin metadata */
    public int pageSize;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String currentNodeId;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy vContentLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.y71
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFileListFragment.z1(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy rvFileList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.z71
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFileListFragment.s1(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy btnLookFiles = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFileListFragment.B0(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy vStateLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFileListFragment.A1(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivStateIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFileListFragment.e1(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvStateTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.d81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFileListFragment.v1(this.i);
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    public int pageNo = 1;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ boolean j;

        public b(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<RecordFileInfoWrap> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            a4h.a(BaseFileListFragment.this.I0(), "loadData " + list);
            if (list.isEmpty()) {
                BaseFileListFragment.this.i1(this.j, true, null);
            } else {
                BaseFileListFragment.this.i1(this.j, false, list);
            }
            BaseFileListFragment.this.pageNo++;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final ConstraintLayout A1(BaseFileListFragment baseFileListFragment) {
        return (ConstraintLayout) baseFileListFragment.g0(R$id.layout_fg_state);
    }

    public static final COUIButton B0(BaseFileListFragment baseFileListFragment) {
        return (COUIButton) baseFileListFragment.g0(R$id.btn_look_files);
    }

    private final ImageView H0() {
        Object value = this.ivStateIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView Q0() {
        Object value = this.tvStateTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ConstraintLayout R0() {
        Object value = this.vContentLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final ConstraintLayout S0() {
        Object value = this.vStateLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final void U0() {
        P0().setHasFixedSize(true);
        RecyclerView recyclerViewP0 = P0();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        recyclerViewP0.setLayoutManager(new NoCrashLinearLayoutManager(contextRequireContext));
        P0().setItemAnimator(null);
        P0().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.watch.records.ui.BaseFileListFragment$initRecyclerView$1

            /* renamed from: a, reason: from kotlin metadata */
            public final int dp_top_margin;

            /* renamed from: b, reason: from kotlin metadata */
            public final int dp_vertical_padding;

            /* renamed from: c, reason: from kotlin metadata */
            public final int dp_last_bottom_padding;

            {
                this.dp_top_margin = this.d.getResources().getDimensionPixelSize(R$dimen.record_manager_margin_12);
                this.dp_vertical_padding = this.d.getResources().getDimensionPixelSize(R$dimen.record_manager_margin_16);
                this.dp_last_bottom_padding = this.d.getResources().getDimensionPixelSize(R$dimen.record_manager_margin_48);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == -1) {
                    return;
                }
                if (childAdapterPosition == 0) {
                    outRect.top = this.dp_top_margin;
                }
                outRect.bottom = this.dp_vertical_padding;
                if (parent.getAdapter() != null) {
                    BaseFileListFragment baseFileListFragment = this.d;
                    if (childAdapterPosition == r4.getJ() - 1 && baseFileListFragment.a1()) {
                        outRect.bottom = this.dp_last_bottom_padding;
                    }
                }
            }
        });
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        RecordFileStatusAdapter recordFileStatusAdapter = new RecordFileStatusAdapter(contextRequireContext2, null);
        recordFileStatusAdapter.V(R$layout.record_manager_foot_loading_more);
        b1();
        recordFileStatusAdapter.setOnLoadMoreListener(this);
        recordFileStatusAdapter.setOnItemClickListener(this);
        this.adapter = recordFileStatusAdapter;
        P0().setAdapter(this.adapter);
    }

    public static final Unit V0(BaseFileListFragment baseFileListFragment, String str) {
        a4h.a(baseFileListFragment.I0(), "autoSyncData observe " + str);
        if (str != null) {
            baseFileListFragment.j1(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit W0(BaseFileListFragment baseFileListFragment, RecordFileTaskInfo recordFileTaskInfo) {
        a4h.a(baseFileListFragment.I0(), "fileTaskInfoData observe " + recordFileTaskInfo);
        baseFileListFragment.n1(recordFileTaskInfo);
        return Unit.INSTANCE;
    }

    public static final Unit X0(BaseFileListFragment baseFileListFragment, RecordFileTaskInfo recordFileTaskInfo) {
        a4h.a(baseFileListFragment.I0(), "fileDeletedInfoData observe " + recordFileTaskInfo);
        if (recordFileTaskInfo != null) {
            String nodeId = recordFileTaskInfo.getNodeId();
            Intrinsics.checkNotNull(nodeId);
            String fileName = recordFileTaskInfo.getFileName();
            Intrinsics.checkNotNull(fileName);
            baseFileListFragment.k1(nodeId, fileName, recordFileTaskInfo.getFileId());
        }
        return Unit.INSTANCE;
    }

    public static final void Z0(BaseFileListFragment baseFileListFragment, View view) {
        Context contextRequireContext = baseFileListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        baseFileListFragment.o1(contextRequireContext, "com.coloros.soundrecorder");
    }

    public static final ImageView e1(BaseFileListFragment baseFileListFragment) {
        return (ImageView) baseFileListFragment.g0(R$id.iv_state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i1(boolean isFirst, boolean isEnd, List<RecordFileInfoWrap> beans) {
        RecordFileStatusAdapter recordFileStatusAdapter;
        RecordFileStatusAdapter recordFileStatusAdapter2;
        List<RecordFileInfoWrap> list = beans;
        boolean z = list == null || list.isEmpty();
        String strI0 = I0();
        StringBuilder sb = new StringBuilder();
        sb.append("loadViewData isFirst ");
        sb.append(isFirst);
        sb.append(" isEnd ");
        sb.append(isEnd);
        sb.append(" isDataValid ");
        sb.append(!z);
        sb.append(" beans ");
        sb.append(beans);
        a4h.a(strI0, sb.toString());
        if (isFirst && !z) {
            RecordFileStatusAdapter recordFileStatusAdapter3 = this.adapter;
            if (recordFileStatusAdapter3 != null) {
                recordFileStatusAdapter3.X(beans);
            }
            t1(true);
            if (!isEnd || (recordFileStatusAdapter2 = this.adapter) == null) {
                return;
            }
            recordFileStatusAdapter2.R();
            return;
        }
        if (isFirst && z) {
            t1(false);
            return;
        }
        if (!isFirst && !z) {
            RecordFileStatusAdapter recordFileStatusAdapter4 = this.adapter;
            if (recordFileStatusAdapter4 != null) {
                recordFileStatusAdapter4.U(beans);
                return;
            }
            return;
        }
        if (isFirst || !isEnd || (recordFileStatusAdapter = this.adapter) == null) {
            return;
        }
        recordFileStatusAdapter.R();
    }

    public static final RecyclerView s1(BaseFileListFragment baseFileListFragment) {
        return (RecyclerView) baseFileListFragment.g0(R$id.fragment_recycler_view);
    }

    public static final TextView v1(BaseFileListFragment baseFileListFragment) {
        return (TextView) baseFileListFragment.g0(R$id.tv_state_title);
    }

    public static final ConstraintLayout z1(BaseFileListFragment baseFileListFragment) {
        return (ConstraintLayout) baseFileListFragment.g0(R$id.cl_fg_content);
    }

    @Nullable
    /* renamed from: D0, reason: from getter */
    public final RecordFileStatusAdapter getAdapter() {
        return this.adapter;
    }

    public final COUIButton F0() {
        Object value = this.btnLookFiles.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIButton) value;
    }

    @Nullable
    /* renamed from: G0, reason: from getter */
    public final String getCurrentNodeId() {
        return this.currentNodeId;
    }

    @NotNull
    public String I0() {
        return "BaseFileListFragment";
    }

    public int L0() {
        return 30;
    }

    @NotNull
    public abstract PageExceptionState M0();

    public final RecyclerView P0() {
        Object value = this.rvFileList.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void T0() {
        PageExceptionState pageExceptionStateM0 = M0();
        H0().setImageResource(pageExceptionStateM0.getIcon());
        Q0().setText(pageExceptionStateM0.getTitle());
    }

    @Override // com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void W(int position, @NotNull RecordFileInfoWrap recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
    }

    public boolean a1() {
        return jhm.a.b() && c1();
    }

    public boolean b1() {
        return false;
    }

    public final boolean c1() {
        return false;
    }

    @SuppressLint({"AutoDispose"})
    public final void f1() {
        a4h.a(I0(), "loadData pageNo " + this.pageNo);
        int i = this.pageNo;
        Intrinsics.checkNotNullExpressionValue(q1(i, this.pageSize).D0(mqh.d()).h0(oc0.b()).b(new b(i == 1), new a04() { // from class: com.heytap.health.watch.records.ui.BaseFileListFragment$loadData$subscribe$2

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.heytap.health.watch.records.ui.BaseFileListFragment$loadData$subscribe$2$1", f = "BaseFileListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.heytap.health.watch.records.ui.BaseFileListFragment$loadData$subscribe$2$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ BaseFileListFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseFileListFragment baseFileListFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = baseFileListFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.u1();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                a4h.e(this.i.I0(), "loadData exception " + throwable);
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.i), fw8.a.f(), null, new AnonymousClass1(this.i, null), 2, null);
            }
        }), "subscribe(...)");
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.record_manager_file_list;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.pageSize = L0();
        this.currentNodeId = lo4.managerApi.getCurrentConnectId();
        f1();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        U0();
        F0().setVisibility(a1() ? 0 : 8);
        T0();
        F0().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BaseFileListFragment.Z0(this.i, view2);
            }
        });
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        RecordChangedViewModel recordChangedViewModel = (RecordChangedViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(RecordChangedViewModel.class);
        if (recordChangedViewModel != null) {
            recordChangedViewModel.r().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.f81
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseFileListFragment.W0(this.i, (RecordFileTaskInfo) obj);
                }
            }));
            recordChangedViewModel.p().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.g81
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseFileListFragment.X0(this.i, (RecordFileTaskInfo) obj);
                }
            }));
            recordChangedViewModel.o().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.h81
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseFileListFragment.V0(this.i, (String) obj);
                }
            }));
        }
    }

    public void j1(@Nullable String nodeId) {
    }

    public void k1(@NotNull String nodeId, @NotNull String fileName, long fileId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
    }

    @Override // com.heytap.health.watch.records.view.BaseAdapter.c
    public void n(boolean isReload) {
        f1();
    }

    public void n1(@Nullable RecordFileTaskInfo taskInfo) {
    }

    public final void o1(Context context, String packageName) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            context.startActivity(launchIntentForPackage);
            return;
        }
        iin.e(getString(R$string.record_manager_not_install_phone_app));
        a4h.e(I0(), "openAppByPackage not found packageName " + packageName);
    }

    @NotNull
    public abstract ocd<List<RecordFileInfoWrap>> q1(int start, int size);

    public final void r1(@Nullable Integer index) {
        RecordFileStatusAdapter recordFileStatusAdapter = this.adapter;
        if (recordFileStatusAdapter != null) {
            a4h.a(I0(), "removeItem index " + index);
            if (index == null || index.intValue() == -1) {
                return;
            }
            List<RecordFileInfoWrap> listJ = recordFileStatusAdapter.J();
            if (listJ != null) {
                listJ.remove(index.intValue());
            }
            recordFileStatusAdapter.notifyItemRemoved(index.intValue());
            List<RecordFileInfoWrap> listJ2 = recordFileStatusAdapter.J();
            if (listJ2 == null || listJ2.size() != 0) {
                return;
            }
            t1(false);
        }
    }

    @Override // com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void t(int position, @NotNull RecordFileInfoWrap recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
    }

    public final void t1(boolean isVisible) {
        R0().setVisibility(isVisible ? 0 : 8);
        S0().setVisibility(isVisible ? 8 : 0);
    }

    public final void u1() {
        t1(false);
        H0().setImageResource(R$drawable.record_manager_sync_failed);
        Q0().setText(R$string.record_manager_sync_fail_timeout);
    }

    @Override // com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void x(int position, @NotNull RecordFileInfoWrap recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
    }

    @Override // com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void z(int position, @NotNull RecordFileInfoWrap recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
    }
}
