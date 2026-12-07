package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.view.SportRunningRecordItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/sg9;", "Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/heytap/sports/home/SportsHomeViewModel;", "vm", "Landroidx/activity/ComponentActivity;", "lifecycleOwner", "<init>", "(Lcom/heytap/sports/home/SportsHomeViewModel;Landroidx/activity/ComponentActivity;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "r", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;Landroid/view/View;)V", "q", "(Landroid/view/View;)V", "o", "Lcom/heytap/sports/home/SportsHomeViewModel;", "getVm", "()Lcom/heytap/sports/home/SportsHomeViewModel;", TtmlNode.TAG_P, "Landroidx/activity/ComponentActivity;", "getLifecycleOwner", "()Landroidx/activity/ComponentActivity;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "mRecord", "", "Ljava/util/List;", "mBestRecordList", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class sg9 extends com.heytap.health.base.view.recyclercard.a {
    public static final int t = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public final SportsHomeViewModel vm;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ComponentActivity lifecycleOwner;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TrackMetadataStat mRecord;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public List<? extends TrackMetadataStat> mBestRecordList;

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

    public sg9(@Nullable SportsHomeViewModel sportsHomeViewModel, @NotNull ComponentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.vm = sportsHomeViewModel;
        this.lifecycleOwner = lifecycleOwner;
        this.mBestRecordList = new ArrayList();
    }

    public static final void s(Context context, View view) {
        if (iln.b()) {
            pqc.a().a("moduleid", 6).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_running)).b();
            u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, 100).navigation();
        }
    }

    public static final Unit t(sg9 sg9Var, View view, TrackMetadataStat trackMetadataStat) throws Resources.NotFoundException {
        sg9Var.mRecord = trackMetadataStat;
        sg9Var.r(trackMetadataStat, view);
        sg9Var.q(view);
        return Unit.INSTANCE;
    }

    public static final Unit u(sg9 sg9Var, View view, List list) {
        Intrinsics.checkNotNull(list);
        sg9Var.mBestRecordList = list;
        if (list.isEmpty()) {
            return Unit.INSTANCE;
        }
        sg9Var.q(view);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_home_run_record;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@NotNull final Context context, @NotNull final View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        f2b.o("HomeRunRecord", "renderView() cardView = " + cardView);
        ConstraintLayout constraintLayout = (ConstraintLayout) cardView.findViewById(com.heytap.sports.R$id.sports_running_records_title_layout);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pg9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sg9.s(context, view);
                }
            });
        }
        SportsHomeViewModel sportsHomeViewModel = this.vm;
        if (sportsHomeViewModel != null) {
            sportsHomeViewModel.Z().observe(this.lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.qg9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return sg9.t(this.i, cardView, (TrackMetadataStat) obj);
                }
            }));
            sportsHomeViewModel.S().observe(this.lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.rg9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return sg9.u(this.i, cardView, (List) obj);
                }
            }));
        }
    }

    public final void q(View cardView) {
        f2b.o("HomeRunRecord", "checkMedal() cardView = " + cardView);
        SportRunningRecordItem sportRunningRecordItem = (SportRunningRecordItem) cardView.findViewById(com.heytap.sports.R$id.sport_running_record);
        if (sportRunningRecordItem == null || this.mRecord == null) {
            return;
        }
        boolean z = false;
        if (this.mBestRecordList.isEmpty()) {
            sportRunningRecordItem.setMedalVisible(false);
            return;
        }
        long totalDistance = this.mBestRecordList.get(0).getTotalDistance();
        int avgPace = this.mBestRecordList.get(1).getAvgPace();
        long totalTime = this.mBestRecordList.get(2).getTotalTime();
        TrackMetadataStat trackMetadataStat = this.mRecord;
        Intrinsics.checkNotNull(trackMetadataStat);
        long totalDistance2 = trackMetadataStat.getTotalDistance();
        TrackMetadataStat trackMetadataStat2 = this.mRecord;
        Intrinsics.checkNotNull(trackMetadataStat2);
        int avgPace2 = trackMetadataStat2.getAvgPace();
        TrackMetadataStat trackMetadataStat3 = this.mRecord;
        Intrinsics.checkNotNull(trackMetadataStat3);
        long totalTime2 = trackMetadataStat3.getTotalTime();
        if (totalDistance2 >= totalDistance && totalDistance != 0) {
            z = true;
        }
        if (avgPace2 <= avgPace && avgPace != 0) {
            z = true;
        }
        sportRunningRecordItem.setMedalVisible((totalTime2 < totalTime || totalTime == 0) ? z : true);
    }

    public final void r(TrackMetadataStat record, View cardView) throws Resources.NotFoundException {
        f2b.o("HomeRunRecord", "loadRecordCard() cardView = " + cardView);
        LinearLayout linearLayout = (LinearLayout) cardView.findViewById(com.heytap.sports.R$id.sports_running_no_sports_record_layout);
        SportRunningRecordItem sportRunningRecordItem = (SportRunningRecordItem) cardView.findViewById(com.heytap.sports.R$id.sport_running_record);
        if (sportRunningRecordItem == null) {
            return;
        }
        if (record == null) {
            sportRunningRecordItem.setVisibility(8);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            f2b.o("HomeRunRecord", "recordList is Empty");
            return;
        }
        sportRunningRecordItem.setVisibility(0);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        sportRunningRecordItem.g(record, 0);
    }
}
