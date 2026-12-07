package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentResultListener;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.fragment.WidgetOptionSheetItem;
import com.heytap.health.watchface.business.creation.category.template.fragment.WidgetTabFragment;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.WidgetOption;
import com.oplus.aiunit.vision.WidgetSlot;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.spp;
import com.oplus.aiunit.vision.xzm;
import com.support.appcompat.R$drawable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 B2\u00020\u0001:\u0003CDEB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J5\u0010*\u001a\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00162\u0006\u0010&\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u00102R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006F"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "bindViews", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCreate", "(Landroid/os/Bundle;)V", "V0", "Lcom/oplus/aiunit/vision/tpp;", "slot", "Lcom/oplus/aiunit/vision/x2n;", "state", "Z0", "(Lcom/oplus/aiunit/vision/tpp;Lcom/oplus/aiunit/vision/x2n;)V", "", "editableSlots", "a1", "(Ljava/util/List;Lcom/oplus/aiunit/vision/x2n;)V", "", "c1", "(Lcom/oplus/aiunit/vision/tpp;)Ljava/lang/String;", "", "providerId", "e1", "(Lcom/oplus/aiunit/vision/tpp;I)Ljava/lang/String;", "slotId", "f1", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/opp;", "options", "currentProviderId", "Ljava/util/ArrayList;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "Lkotlin/collections/ArrayList;", "T0", "(Ljava/util/List;I)Ljava/util/ArrayList;", "groupKey", "sampleOption", "b1", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/opp;)Ljava/lang/String;", "groupId", "U0", "(Ljava/lang/String;)I", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter;", "slotAdapter", "n", "Ljava/lang/String;", "inlineSlotId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetAdapter;", "o", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetAdapter;", "optionAdapter", TtmlNode.TAG_P, "b", "WidgetSlotAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,264:1\n774#2:265\n865#2,2:266\n295#2,2:268\n1563#2:270\n1634#2,2:271\n295#2,2:273\n1636#2:275\n295#2,2:277\n774#2:279\n865#2,2:280\n295#2,2:282\n1491#2:284\n1516#2,3:285\n1519#2,3:295\n1869#2:298\n1869#2,2:299\n1870#2:301\n1#3:276\n382#4,7:288\n*S KotlinDebug\n*F\n+ 1 WidgetTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment\n*L\n83#1:265\n83#1:266,2\n89#1:268,2\n103#1:270\n103#1:271,2\n104#1:273,2\n103#1:275\n123#1:277,2\n135#1:279\n135#1:280,2\n138#1:282,2\n158#1:284\n158#1:285,3\n158#1:295,3\n162#1:298\n174#1:299,2\n162#1:301\n158#1:288,7\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetTabFragment extends BaseTemplateTabFragment {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    /* renamed from: l, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final WidgetSlotAdapter slotAdapter;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String inlineSlotId;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final WidgetOptionSheetAdapter optionAdapter;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B*\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR/\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter$SlotViewHolder;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "slotId", "", "onItemClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$b;", "list", "submitList", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter$SlotViewHolder;", "holder", "position", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter$SlotViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "", "j", "Ljava/util/List;", "items", "SlotViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WidgetSlotAdapter extends RecyclerView.Adapter<SlotViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Function1<String, Unit> onItemClick;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final List<WidgetSlotRow> items;

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B2\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$WidgetSlotAdapter$SlotViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "slotId", "", "onItemClick", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$b;", "item", "", "isLast", "I", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$b;Z)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "j", "value", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "arrow", CmcdData.STREAM_TYPE_LIVE, "Landroid/view/View;", "divider", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "currentSlotId", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SlotViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final TextView title;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView value;

            /* renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final ImageView arrow;

            /* renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final View divider;

            /* renamed from: m, reason: from kotlin metadata */
            @Nullable
            public String currentSlotId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SlotViewHolder(@NotNull View itemView, @NotNull final Function1<? super String, Unit> onItemClick) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
                View viewFindViewById = itemView.findViewById(R$id.tv_widget_slot_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.title = (TextView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.tv_widget_slot_value);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.value = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.iv_widget_slot_arrow);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById3;
                this.arrow = imageView;
                View viewFindViewById4 = itemView.findViewById(R$id.v_widget_slot_divider);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.divider = viewFindViewById4;
                imageView.setImageResource(R$drawable.coui_btn_next);
                itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zpp
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WidgetTabFragment.WidgetSlotAdapter.SlotViewHolder.H(this.i, onItemClick, view);
                    }
                });
            }

            public static final void H(SlotViewHolder slotViewHolder, Function1 function1, View view) {
                String str = slotViewHolder.currentSlotId;
                if (str != null) {
                    function1.invoke(str);
                }
            }

            public final void I(@NotNull WidgetSlotRow item, boolean isLast) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.currentSlotId = item.getSlotId();
                this.title.setText(item.getTitle());
                this.value.setText(item.getValue());
                this.divider.setVisibility(isLast ? 8 : 0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public WidgetSlotAdapter(@NotNull Function1<? super String, Unit> onItemClick) {
            Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
            this.onItemClick = onItemClick;
            this.items = new ArrayList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SlotViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.I(this.items.get(position), position == CollectionsKt.getLastIndex(this.items));
        }

        public final void submitList(@NotNull List<WidgetSlotRow> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.items.clear();
            this.items.addAll(list);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public SlotViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_widget_slot, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new SlotViewHolder(viewInflate, this.onItemClick);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "elementId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.WidgetTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WidgetTabFragment a(@NotNull String title, @NotNull String elementId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            WidgetTabFragment widgetTabFragment = new WidgetTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_element_id", elementId);
            widgetTabFragment.setArguments(bundle);
            return widgetTabFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment$b;", "", "", "slotId", DBHealthReviewPlan.TITLE, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.WidgetTabFragment$b, reason: from toString */
    public static final /* data */ class WidgetSlotRow {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String slotId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public WidgetSlotRow(@NotNull String slotId, @NotNull String title, @NotNull String value) {
            Intrinsics.checkNotNullParameter(slotId, "slotId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(value, "value");
            this.slotId = slotId;
            this.title = title;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getSlotId() {
            return this.slotId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WidgetSlotRow)) {
                return false;
            }
            WidgetSlotRow widgetSlotRow = (WidgetSlotRow) other;
            return Intrinsics.areEqual(this.slotId, widgetSlotRow.slotId) && Intrinsics.areEqual(this.title, widgetSlotRow.title) && Intrinsics.areEqual(this.value, widgetSlotRow.value);
        }

        public int hashCode() {
            return (((this.slotId.hashCode() * 31) + this.title.hashCode()) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "WidgetSlotRow(slotId=" + this.slotId + ", title=" + this.title + ", value=" + this.value + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 WidgetTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment\n*L\n1#1,328:1\n160#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(WidgetTabFragment.this.U0((String) t)), Integer.valueOf(WidgetTabFragment.this.U0((String) t2)));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 WidgetTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment\n*L\n1#1,328:1\n160#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public d(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((String) t, (String) t2);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 WidgetTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment\n*L\n1#1,328:1\n165#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            spp sppVar = spp.a;
            return ComparisonsKt.compareValues(Boolean.valueOf(!sppVar.b(((WidgetOption) t).getProviderId())), Boolean.valueOf(!sppVar.b(((WidgetOption) t2).getProviderId())));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 WidgetTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetTabFragment\n*L\n1#1,328:1\n166#2:329\n*E\n"})
    public static final class f<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public f(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((WidgetOption) t).getProviderId()), Integer.valueOf(((WidgetOption) t2).getProviderId()));
        }
    }

    public WidgetTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_widget);
        this.slotAdapter = new WidgetSlotAdapter(new Function1() { // from class: com.oplus.aiunit.vision.wpp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WidgetTabFragment.i1(this.i, (String) obj);
            }
        });
        this.optionAdapter = new WidgetOptionSheetAdapter(new Function1() { // from class: com.oplus.aiunit.vision.xpp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WidgetTabFragment.X0(this.i, (WidgetOptionSheetItem) obj);
            }
        });
    }

    public static final void W0(WidgetTabFragment widgetTabFragment, String str, Bundle result) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(result, "result");
        String string = result.getString("key_slot_id");
        if (string == null) {
            string = "";
        }
        if (StringsKt.isBlank(string) || widgetTabFragment.F0()) {
            return;
        }
        widgetTabFragment.p0().G2(string, result.getInt("key_provider_id"));
    }

    public static final Unit X0(WidgetTabFragment widgetTabFragment, WidgetOptionSheetItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String str = widgetTabFragment.inlineSlotId;
        if (str != null && !widgetTabFragment.F0()) {
            widgetTabFragment.p0().G2(str, item.getProviderId());
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void bindViews(View view) {
        View viewFindViewById = view.findViewById(R$id.rv_widget_slots);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.recyclerView = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.slotAdapter);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.setOverScrollMode(2);
    }

    public static final Unit i1(WidgetTabFragment widgetTabFragment, String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        widgetTabFragment.f1(slotId);
        return Unit.INSTANCE;
    }

    public final ArrayList<WidgetOptionSheetItem> T0(List<WidgetOption> options, int currentProviderId) {
        String nameId;
        xzm resourceResolver;
        ArrayList<WidgetOptionSheetItem> arrayList = new ArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : options) {
            String groupId = ((WidgetOption) obj).getGroupId();
            if (groupId == null) {
                groupId = "";
            }
            Object arrayList2 = linkedHashMap.get(groupId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(groupId, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (String str : CollectionsKt.sortedWith(linkedHashMap.keySet(), new d(new c()))) {
            List listEmptyList = (List) linkedHashMap.get(str);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<WidgetOption> listSortedWith = CollectionsKt.sortedWith(listEmptyList, new f(new e()));
            if (!listSortedWith.isEmpty()) {
                String strB1 = b1(str, (WidgetOption) CollectionsKt.first(listSortedWith));
                if (!StringsKt.isBlank(strB1)) {
                    arrayList.add(WidgetOptionSheetItem.INSTANCE.a(strB1));
                }
                for (WidgetOption widgetOption : listSortedWith) {
                    WidgetOptionSheetItem.Companion companion = WidgetOptionSheetItem.INSTANCE;
                    qnm qnmVarO0 = o0();
                    if (qnmVarO0 == null || (resourceResolver = qnmVarO0.getResourceResolver()) == null || (nameId = resourceResolver.a(widgetOption.getNameId())) == null) {
                        nameId = widgetOption.getNameId();
                    }
                    arrayList.add(companion.b(nameId, widgetOption.getProviderId(), widgetOption.getProviderId() == currentProviderId));
                }
            }
        }
        return arrayList;
    }

    public final int U0(String groupId) {
        return !Intrinsics.areEqual(groupId, TtmlNode.RUBY_BASE) ? 1 : 0;
    }

    public final void V0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new WidgetTabFragment$observeWidgetState$1(this, null), 3, null);
    }

    public final void Z0(WidgetSlot slot, TemplateUiState state) {
        this.inlineSlotId = slot.getSlotId();
        RecyclerView recyclerView = this.recyclerView;
        Object obj = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() != this.optionAdapter) {
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(this.optionAdapter);
        }
        List<WidgetOption> listE = slot.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listE) {
            if (((WidgetOption) obj2).getEnabled()) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            this.optionAdapter.submitList(CollectionsKt.emptyList());
            return;
        }
        Iterator<T> it = state.getWidget().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateWidgetSlotState) next).getSlotId(), slot.getSlotId())) {
                obj = next;
                break;
            }
        }
        TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) obj;
        this.optionAdapter.submitList(T0(arrayList, templateWidgetSlotState != null ? templateWidgetSlotState.getProviderId() : slot.getCurrentProviderId()));
    }

    public final void a1(List<WidgetSlot> editableSlots, TemplateUiState state) {
        Object next;
        this.inlineSlotId = null;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() != this.slotAdapter) {
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(this.slotAdapter);
        }
        List<WidgetSlot> list = editableSlots;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WidgetSlot widgetSlot : list) {
            Iterator<T> it = state.getWidget().b().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TemplateWidgetSlotState) next).getSlotId(), widgetSlot.getSlotId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) next;
            arrayList.add(new WidgetSlotRow(widgetSlot.getSlotId(), c1(widgetSlot), e1(widgetSlot, templateWidgetSlotState != null ? templateWidgetSlotState.getProviderId() : widgetSlot.getCurrentProviderId())));
        }
        this.slotAdapter.submitList(arrayList);
    }

    public final String b1(String groupKey, WidgetOption sampleOption) {
        xzm resourceResolver;
        String strA;
        qnm qnmVarO0 = o0();
        if (qnmVarO0 != null && (resourceResolver = qnmVarO0.getResourceResolver()) != null && (strA = resourceResolver.a(sampleOption.getGroupNameId())) != null) {
            return strA;
        }
        String groupNameId = sampleOption.getGroupNameId();
        if (groupNameId == null) {
            groupNameId = "";
        }
        return StringsKt.isBlank(groupNameId) ? groupKey : groupNameId;
    }

    public final String c1(WidgetSlot slot) {
        xzm resourceResolver;
        String strA;
        qnm qnmVarO0 = o0();
        if (qnmVarO0 != null && (resourceResolver = qnmVarO0.getResourceResolver()) != null && (strA = resourceResolver.a(slot.getNameId())) != null) {
            return strA;
        }
        String nameId = slot.getNameId();
        return StringsKt.isBlank(nameId) ? slot.getSlotId() : nameId;
    }

    public final String e1(WidgetSlot slot, int providerId) {
        Object next;
        xzm resourceResolver;
        Iterator<T> it = slot.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((WidgetOption) next).getProviderId() == providerId) {
                break;
            }
        }
        WidgetOption widgetOption = (WidgetOption) next;
        qnm qnmVarO0 = o0();
        if (qnmVarO0 != null && (resourceResolver = qnmVarO0.getResourceResolver()) != null) {
            String strA = resourceResolver.a(widgetOption != null ? widgetOption.getNameId() : null);
            if (strA != null) {
                return strA;
            }
        }
        if (spp.a.b(providerId)) {
            String string = getString(R$string.watch_face_template_widget_close);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String nameId = widgetOption != null ? widgetOption.getNameId() : null;
        if (nameId == null) {
            nameId = "";
        }
        return StringsKt.isBlank(nameId) ? String.valueOf(providerId) : nameId;
    }

    public final void f1(String slotId) {
        rpp rppVarI0;
        WidgetSlot widgetSlotE;
        Object next;
        if (F0() || (rppVarI0 = I0()) == null || (widgetSlotE = rppVarI0.e(slotId)) == null) {
            return;
        }
        List<WidgetOption> listE = widgetSlotE.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (((WidgetOption) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator<T> it = p0().g1().getValue().getWidget().b().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TemplateWidgetSlotState) next).getSlotId(), slotId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) next;
        ArrayList<WidgetOptionSheetItem> arrayListT0 = T0(arrayList, templateWidgetSlotState != null ? templateWidgetSlotState.getProviderId() : widgetSlotE.getCurrentProviderId());
        String string = getString(R$string.watch_face_template_widget_dialog_title_format, c1(widgetSlotE));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WidgetSlotBottomSheetDialogFragment.INSTANCE.a(string, slotId, arrayListT0).show(getChildFragmentManager(), "WidgetSlotBottomSheet_" + slotId);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getChildFragmentManager().setFragmentResultListener("request_key_widget_option", this, new FragmentResultListener() { // from class: com.oplus.aiunit.vision.ypp
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WidgetTabFragment.W0(this.a, str, bundle);
            }
        });
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        bindViews(view);
        V0();
    }
}
