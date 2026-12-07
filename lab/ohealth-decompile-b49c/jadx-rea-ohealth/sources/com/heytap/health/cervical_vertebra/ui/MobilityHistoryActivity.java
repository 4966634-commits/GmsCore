package com.heytap.health.cervical_vertebra.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.ui.MobilityHistoryActivity;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityHistoryViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.u1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervicalVertebra/CervicalVertebraMobilityHistoryActivity")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0003 !\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "initView", "ua", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/LinearLayout;", "llEmptyView", "Landroidx/recyclerview/widget/COUIRecyclerView;", "j", "Landroidx/recyclerview/widget/COUIRecyclerView;", "recyclerView", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityHistoryViewModel;", "k", "Lkotlin/Lazy;", "ta", "()Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityHistoryViewModel;", "viewModel", "Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardAdapter;", CmcdData.STREAM_TYPE_LIVE, "sa", "()Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardAdapter;", "adapter", CmcdData.OBJECT_TYPE_MANIFEST, "HistoryCardAdapter", "HistoryCardVH", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MobilityHistoryActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public LinearLayout llEmptyView;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIRecyclerView recyclerView;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lbc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MobilityHistoryActivity.wa();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mbc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MobilityHistoryActivity.ra();
        }
    });

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00060\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R,\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardVH;", "<init>", "()V", "", "Lkotlin/Pair;", "", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", "data", "", "u", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardVH;", "getItemCount", "()I", "holder", "position", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardVH;I)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "items", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HistoryCardAdapter extends RecyclerView.Adapter<HistoryCardVH> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<Integer, List<CervicalSpineAction>>> items = new ArrayList();

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getFinalCount() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull HistoryCardVH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Pair<Integer, List<CervicalSpineAction>> pair = this.items.get(position);
            holder.H(pair.getFirst().intValue(), pair.getSecond());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public HistoryCardVH onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_cervical_vertebra_card_mobility_history, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new HistoryCardVH(viewInflate);
        }

        public final void u(@NotNull List<? extends Pair<Integer, ? extends List<CervicalSpineAction>>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.items.clear();
            this.items.addAll(data);
            notifyDataSetChanged();
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\n \u0012*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\n \u0012*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "", "year", "", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", "list", "", "H", "(ILjava/util/List;)V", Constants.EXTRA_INTENT_ACTION, "J", "(Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvYear", "Landroid/widget/LinearLayout;", "k", "Landroid/widget/LinearLayout;", "llCardContainer", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMobilityHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityHistoryActivity.kt\ncom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardVH\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1869#2,2:121\n*S KotlinDebug\n*F\n+ 1 MobilityHistoryActivity.kt\ncom/heytap/health/cervical_vertebra/ui/MobilityHistoryActivity$HistoryCardVH\n*L\n95#1:121,2\n*E\n"})
    public static final class HistoryCardVH extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        public final Context context;

        /* renamed from: j, reason: from kotlin metadata */
        public final TextView tvYear;

        /* renamed from: k, reason: from kotlin metadata */
        public final LinearLayout llCardContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HistoryCardVH(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.context = itemView.getContext();
            this.tvYear = (TextView) itemView.findViewById(R$id.tv_history_card_year);
            this.llCardContainer = (LinearLayout) itemView.findViewById(R$id.ll_history_card);
        }

        public static final void I(HistoryCardVH historyCardVH, CervicalSpineAction cervicalSpineAction, View view) {
            historyCardVH.J(cervicalSpineAction);
        }

        public final void H(int year, @NotNull List<CervicalSpineAction> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            TextView textView = this.tvYear;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.context.getString(R$string.health_cervical_vertebra_mobility_history_card_year);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(year)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            this.llCardContainer.removeAllViews();
            for (final CervicalSpineAction cervicalSpineAction : list) {
                f2b.c("MobilityHistoryActivity", "history data. year=" + year + ", timestamp=" + cervicalSpineAction.getStartTimestamp());
                View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.health_cervical_vertebra_item_history_a_record, (ViewGroup) this.llCardContainer, false);
                ((TextView) viewInflate.findViewById(R$id.tv_card_item_time)).setText(op9.d(cervicalSpineAction.getStartTimestamp(), "MMMddHHmm"));
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.obc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MobilityHistoryActivity.HistoryCardVH.I(this.i, cervicalSpineAction, view);
                    }
                });
                this.llCardContainer.addView(viewInflate);
            }
        }

        public final void J(CervicalSpineAction action) {
            u1.c().a("/cervicalVertebra/CervicalVertebraMobilityResultsActivity").withParcelable("evaluate_data", action).navigation();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar_mobility_history);
        cOUIToolbar.setTitle(getString(R$string.health_cervical_vertebra_mobility_history_records));
        initToolbar(this, cOUIToolbar, true);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.ll_mobility_history_empty_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.llEmptyView = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.rv_mobility_history_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewFindViewById2;
        this.recyclerView = cOUIRecyclerView;
        COUIRecyclerView cOUIRecyclerView2 = null;
        if (cOUIRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            cOUIRecyclerView = null;
        }
        cOUIRecyclerView.setAdapter(sa());
        COUIRecyclerView cOUIRecyclerView3 = this.recyclerView;
        if (cOUIRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            cOUIRecyclerView2 = cOUIRecyclerView3;
        }
        cOUIRecyclerView2.setLayoutManager(new LinearLayoutManager(this));
    }

    public static final HistoryCardAdapter ra() {
        return new HistoryCardAdapter();
    }

    private final void ua() {
        ta().x().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.nbc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityHistoryActivity.va(this.i, (List) obj);
            }
        }));
        ta().v();
    }

    public static final Unit va(MobilityHistoryActivity mobilityHistoryActivity, List list) {
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            LinearLayout linearLayout = mobilityHistoryActivity.llEmptyView;
            COUIRecyclerView cOUIRecyclerView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llEmptyView");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            COUIRecyclerView cOUIRecyclerView2 = mobilityHistoryActivity.recyclerView;
            if (cOUIRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                cOUIRecyclerView = cOUIRecyclerView2;
            }
            cOUIRecyclerView.setVisibility(0);
            mobilityHistoryActivity.sa().u(list);
        }
        return Unit.INSTANCE;
    }

    public static final MobilityHistoryViewModel wa() {
        return new MobilityHistoryViewModel();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_cervical_vertebra_activity_mobility_history);
        initToolbar();
        initView();
        ua();
    }

    public final HistoryCardAdapter sa() {
        return (HistoryCardAdapter) this.adapter.getValue();
    }

    public final MobilityHistoryViewModel ta() {
        return (MobilityHistoryViewModel) this.viewModel.getValue();
    }
}
