package com.heytap.sports.record.merge.adapter;

import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.record.merge.adapter.SkiMergeSelectAdapter;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.BG\u0012>\u0010\f\u001a:\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010!RN\u0010\f\u001a:\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$SkiMergeSelectViewHolder;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "isSelectedAll", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "selectedList", "", "selectedChanged", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$SkiMergeSelectViewHolder;", "holder", "position", "w", "(Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$SkiMergeSelectViewHolder;I)V", "getItemCount", "()I", "", "currentDataId", "data", "u", "(Ljava/lang/String;Ljava/util/List;)V", "z", "()V", "checkAll", "t", "(Z)V", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function2;", "", "Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$a;", "j", "Ljava/util/List;", "mList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SkiMergeSelectViewHolder", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkiMergeSelectAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiMergeSelectAdapter.kt\ncom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1869#2,2:145\n1869#2,2:147\n1869#2,2:149\n1#3:151\n*S KotlinDebug\n*F\n+ 1 SkiMergeSelectAdapter.kt\ncom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter\n*L\n54#1:145,2\n68#1:147,2\n77#1:149,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SkiMergeSelectAdapter extends RecyclerView.Adapter<SkiMergeSelectViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super List<? extends TrackMetadataStat>, Unit> selectedChanged;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<a<TrackMetadataStat>> mList = new ArrayList();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B4\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0017R=\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\n \u0018*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u0016\u0010-\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&R\u0016\u0010/\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010&R\u0016\u00103\u001a\u0004\u0018\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$SkiMergeSelectViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "root", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "view", "", "onClickListener", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$a;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "M", "(Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$a;)V", "Landroid/widget/TextView;", "", "L", "(Landroid/widget/TextView;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Ljava/lang/String;", "data", "J", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "K", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "j", "Landroid/view/ViewGroup;", "contentVG", "k", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, CmcdData.STREAM_TYPE_LIVE, "distance", CmcdData.OBJECT_TYPE_MANIFEST, "distanceUnit", "n", "detailLeft", "o", "detailMiddle", "Lcom/coui/appcompat/checkbox/COUICheckBox;", TtmlNode.TAG_P, "Lcom/coui/appcompat/checkbox/COUICheckBox;", "checkbox", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SkiMergeSelectViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public Function1<? super View, Unit> onClickListener;

        /* renamed from: j, reason: from kotlin metadata */
        public final ViewGroup contentVG;

        /* renamed from: k, reason: from kotlin metadata */
        @Nullable
        public final TextView title;

        /* renamed from: l, reason: from kotlin metadata */
        @Nullable
        public final TextView distance;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public final TextView distanceUnit;

        /* renamed from: n, reason: from kotlin metadata */
        @Nullable
        public final TextView detailLeft;

        /* renamed from: o, reason: from kotlin metadata */
        @Nullable
        public final TextView detailMiddle;

        /* renamed from: p, reason: from kotlin metadata */
        @Nullable
        public final COUICheckBox checkbox;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkiMergeSelectViewHolder(@NotNull View root, @NotNull Function1<? super View, Unit> onClickListener) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            this.onClickListener = onClickListener;
            ViewGroup viewGroup = (ViewGroup) root.findViewById(R$id.content_vg);
            final Function1<? super View, Unit> function1 = this.onClickListener;
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uqi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SkiMergeSelectAdapter.SkiMergeSelectViewHolder.H(function1, view);
                }
            });
            this.contentVG = viewGroup;
            this.title = (TextView) root.findViewById(R$id.record_title);
            this.distance = (TextView) root.findViewById(R$id.record_distance);
            this.distanceUnit = (TextView) root.findViewById(R$id.record_distance_unit);
            this.detailLeft = (TextView) root.findViewById(R$id.icon_left_text);
            this.detailMiddle = (TextView) root.findViewById(R$id.icon_middle_text);
            this.checkbox = (COUICheckBox) root.findViewById(R$id.select_cb);
        }

        public static final void H(Function1 function1, View view) {
            function1.invoke(view);
        }

        public final String I(TrackMetadataStat data) {
            int iE = fwk.e((int) (data.getTotalCalories() / 1000));
            return iE <= 0 ? "--" : String.valueOf(iE);
        }

        public final String J(TrackMetadataStat data) {
            Double dC = fwk.c(Double.valueOf(data.getTotalDistance() / 1000.0d));
            Intrinsics.checkNotNull(dC);
            return DataHelper.m(Double.valueOf(Math.min(dC.doubleValue(), 999.99d)));
        }

        public final String K(TrackMetadataStat data) {
            int totalTime = (int) (data.getTotalTime() / 1000);
            return totalTime >= 3600 ? yyk.o(totalTime) : yyk.r(totalTime);
        }

        public final String L(TextView textView, TrackMetadataStat trackMetadataStat) {
            String string;
            Integer numE = fuf.e(trackMetadataStat.getSportMode());
            String dateTime = DateUtils.formatDateTime(textView.getContext(), trackMetadataStat.getStartTimestamp(), 16);
            String dateTime2 = DateUtils.formatDateTime(textView.getContext(), trackMetadataStat.getStartTimestamp(), 1);
            if (numE == null) {
                string = "";
            } else {
                string = textView.getContext().getString(numE.intValue());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            return dateTime + " " + dateTime2 + " | " + string;
        }

        public final void M(@NotNull a<TrackMetadataStat> record) {
            Intrinsics.checkNotNullParameter(record, "record");
            ViewGroup viewGroup = this.contentVG;
            if (viewGroup != null) {
                viewGroup.setTag(record);
            }
            TextView textView = this.title;
            if (textView != null) {
                textView.setText(textView != null ? L(textView, record.b()) : null);
            }
            TextView textView2 = this.distance;
            if (textView2 != null) {
                textView2.setText(J(record.b()));
            }
            TextView textView3 = this.distanceUnit;
            if (textView3 != null) {
                textView3.setText(cwk.INSTANCE.c());
            }
            TextView textView4 = this.detailLeft;
            if (textView4 != null) {
                textView4.setText(K(record.b()));
            }
            TextView textView5 = this.detailMiddle;
            if (textView5 != null) {
                textView5.setText(I(record.b()));
            }
            COUICheckBox cOUICheckBox = this.checkbox;
            if (cOUICheckBox != null) {
                cOUICheckBox.setChecked(record.getCheck());
            }
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter$a;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "check", "data", "<init>", "(ZLjava/lang/Object;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "c", "(Z)V", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean check;

        /* renamed from: b, reason: from kotlin metadata */
        public T data;

        public a(boolean z, T t) {
            this.check = z;
            this.data = t;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getCheck() {
            return this.check;
        }

        public final T b() {
            return this.data;
        }

        public final void c(boolean z) {
            this.check = z;
        }
    }

    public SkiMergeSelectAdapter(@Nullable Function2<? super Boolean, ? super List<? extends TrackMetadataStat>, Unit> function2) {
        this.selectedChanged = function2;
    }

    public static final Unit y(SkiMergeSelectAdapter skiMergeSelectAdapter, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getTag() instanceof a) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.sports.record.merge.adapter.SkiMergeSelectAdapter.Record<*>");
            ((a) tag).c(!r2.getCheck());
            skiMergeSelectAdapter.v();
            skiMergeSelectAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    public final void t(boolean checkAll) {
        Iterator<T> it = this.mList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c(checkAll);
        }
        v();
        notifyDataSetChanged();
    }

    public final void u(@Nullable String currentDataId, @NotNull List<? extends TrackMetadataStat> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mList.clear();
        for (TrackMetadataStat trackMetadataStat : data) {
            this.mList.add(new a<>(currentDataId != null && Intrinsics.areEqual(currentDataId, trackMetadataStat.getClientDataId()), trackMetadataStat));
        }
        v();
        notifyDataSetChanged();
    }

    public final void v() {
        Function2<? super Boolean, ? super List<? extends TrackMetadataStat>, Unit> function2 = this.selectedChanged;
        if (function2 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = this.mList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.getCheck()) {
                    arrayList.add(aVar.b());
                }
            }
            function2.invoke(Boolean.valueOf(!this.mList.isEmpty() && arrayList.size() == this.mList.size()), arrayList);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull SkiMergeSelectViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.M(this.mList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public SkiMergeSelectViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_item_ski_merge_record_list, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new SkiMergeSelectViewHolder(viewInflate, new Function1() { // from class: com.oplus.aiunit.vision.tqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkiMergeSelectAdapter.y(this.i, (View) obj);
            }
        });
    }

    public final void z() {
        this.selectedChanged = null;
    }
}
