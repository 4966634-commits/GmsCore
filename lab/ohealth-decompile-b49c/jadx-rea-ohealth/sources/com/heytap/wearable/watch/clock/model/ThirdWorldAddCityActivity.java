package com.heytap.wearable.watch.clock.model;

import android.R;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.ui.widget.listselector.SideIndexBar;
import com.heytap.wearable.watch.R$color;
import com.heytap.wearable.watch.R$id;
import com.heytap.wearable.watch.R$layout;
import com.heytap.wearable.watch.R$string;
import com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity;
import com.heytap.wearable.watch.clock.model.TimeZoneCityItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0005WXYZ[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0013*\u00020\u00132\u0006\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00103R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010I\u001a\u00060FR\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020#0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010Q\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006\\"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/health/ui/widget/listselector/SideIndexBar$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "index", "", "position", "S", "(Ljava/lang/String;I)V", "Da", "Ka", "Landroid/view/View;", "root", "Ca", "(Landroid/view/View;)V", "id", "Ba", "(Landroid/view/View;I)Landroid/view/View;", "Ha", "keyword", "Aa", "(Ljava/lang/String;)V", "", "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "cities", "La", "(Ljava/util/List;)V", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a;", "za", "(Ljava/util/List;)Ljava/util/List;", "city", "Ia", "(Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;)V", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/coui/appcompat/searchview/COUISearchBar;", "j", "Lcom/coui/appcompat/searchview/COUISearchBar;", "searchBar", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvCancelSearch", "Lcom/heytap/health/ui/widget/listselector/SideIndexBar;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/ui/widget/listselector/SideIndexBar;", "sideIndexBar", CmcdData.OBJECT_TYPE_MANIFEST, "overlayTextView", "n", "Landroid/view/View;", "emptyLayout", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$CityListAdapter;", "o", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$CityListAdapter;", "adapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", TtmlNode.TAG_P, "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$d;", "q", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$d;", "stickyHeaderDecoration", "r", "Ljava/util/List;", "allCities", CmcdData.STREAMING_FORMAT_SS, "displayItems", "t", "Ljava/lang/String;", "currentKeyword", "Lkotlinx/coroutines/CoroutineScope;", "u", "Lkotlinx/coroutines/CoroutineScope;", "scope", "v", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "c", "CityListAdapter", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThirdWorldAddCityActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldAddCityActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n65#2,16:372\n93#2,3:388\n360#3,7:391\n*S KotlinDebug\n*F\n+ 1 ThirdWorldAddCityActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity\n*L\n100#1:372,16\n100#1:388,3\n210#1:391,7\n*E\n"})
/* loaded from: classes7.dex */
public final class ThirdWorldAddCityActivity extends BaseActivity implements SideIndexBar.a {

    /* renamed from: i, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: j, reason: from kotlin metadata */
    public COUISearchBar searchBar;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView tvCancelSearch;

    /* renamed from: l, reason: from kotlin metadata */
    public SideIndexBar sideIndexBar;

    /* renamed from: m, reason: from kotlin metadata */
    public TextView overlayTextView;

    /* renamed from: n, reason: from kotlin metadata */
    public View emptyLayout;

    /* renamed from: o, reason: from kotlin metadata */
    public CityListAdapter adapter;

    /* renamed from: p, reason: from kotlin metadata */
    public LinearLayoutManager layoutManager;

    /* renamed from: q, reason: from kotlin metadata */
    public d stickyHeaderDecoration;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public List<TimeZoneCityItem> allCities = CollectionsKt.emptyList();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<? extends a> displayItems = CollectionsKt.emptyList();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String currentKeyword = "";

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003$%&B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\n0\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$CityListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlin/Function1;", "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "", "onCityClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a;", "newItems", "submitList", "(Ljava/util/List;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "kotlin.jvm.PlatformType", "j", "Landroidx/recyclerview/widget/AsyncListDiffer;", "differ", "k", "b", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CityListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Function1<TimeZoneCityItem, Unit> onCityClick;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final AsyncListDiffer<a> differ;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$CityListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "city", "Lkotlin/Function1;", "", "onClick", "H", "(Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;Lkotlin/jvm/functions/Function1;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvCityName", "j", "tvGmtOffset", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final TextView tvCityName;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView tvGmtOffset;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R$id.watch_interconnection_tv_city_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvCityName = (TextView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.watch_interconnection_tv_gmt_offset);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvGmtOffset = (TextView) viewFindViewById2;
            }

            public static final void I(Function1 function1, TimeZoneCityItem timeZoneCityItem, View view) {
                function1.invoke(timeZoneCityItem);
            }

            public final void H(@NotNull final TimeZoneCityItem city, @NotNull final Function1<? super TimeZoneCityItem, Unit> onClick) {
                Intrinsics.checkNotNullParameter(city, "city");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.tvCityName.setText(city.getCityName());
                this.tvGmtOffset.setText(city.getGmtOffsetDisplay());
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.san
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ThirdWorldAddCityActivity.CityListAdapter.a.I(onClick, city, view);
                    }
                });
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$CityListAdapter$c;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a$b;", "header", "", "G", "(Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a$b;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvHeader", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final TextView tvHeader;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R$id.watch_interconnection_tv_header);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvHeader = (TextView) viewFindViewById;
            }

            public final void G(@NotNull a.Header header) {
                Intrinsics.checkNotNullParameter(header, "header");
                this.tvHeader.setText(header.getLetter());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CityListAdapter(@NotNull Function1<? super TimeZoneCityItem, Unit> onCityClick) {
            Intrinsics.checkNotNullParameter(onCityClick, "onCityClick");
            this.onCityClick = onCityClick;
            this.differ = new AsyncListDiffer<>(this, new DiffUtil.ItemCallback<a>() { // from class: com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity$CityListAdapter$differ$1
                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public boolean areContentsTheSame(ThirdWorldAddCityActivity.a oldItem, ThirdWorldAddCityActivity.a newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem, newItem);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public boolean areItemsTheSame(ThirdWorldAddCityActivity.a oldItem, ThirdWorldAddCityActivity.a newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return ((oldItem instanceof ThirdWorldAddCityActivity.a.Header) && (newItem instanceof ThirdWorldAddCityActivity.a.Header)) ? Intrinsics.areEqual(((ThirdWorldAddCityActivity.a.Header) oldItem).getLetter(), ((ThirdWorldAddCityActivity.a.Header) newItem).getLetter()) : (oldItem instanceof ThirdWorldAddCityActivity.a.City) && (newItem instanceof ThirdWorldAddCityActivity.a.City) && ((ThirdWorldAddCityActivity.a.City) oldItem).getData().getCityId() == ((ThirdWorldAddCityActivity.a.City) newItem).getData().getCityId();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.differ.getCurrentList().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            a aVar = this.differ.getCurrentList().get(position);
            if (aVar instanceof a.Header) {
                return 0;
            }
            if (aVar instanceof a.City) {
                return 1;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            a aVar = this.differ.getCurrentList().get(position);
            if (aVar instanceof a.Header) {
                ((c) holder).G((a.Header) aVar);
            } else {
                if (!(aVar instanceof a.City)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((a) holder).H(((a.City) aVar).getData(), this.onCityClick);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            if (viewType == 0) {
                View viewInflate = layoutInflaterFrom.inflate(R$layout.watch_interconnection_item_add_city_header, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return new c(viewInflate);
            }
            View viewInflate2 = layoutInflaterFrom.inflate(R$layout.watch_interconnection_item_add_city, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new a(viewInflate2);
        }

        public final void submitList(@NotNull List<? extends a> newItems) {
            Intrinsics.checkNotNullParameter(newItems, "newItems");
            this.differ.submitList(CollectionsKt.toList(newItems));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a$a;", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a$b;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a$a;", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a;", "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "data", "<init>", "(Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "()Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class City extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final TimeZoneCityItem data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public City(@NotNull TimeZoneCityItem data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final TimeZoneCityItem getData() {
                return this.data;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof City) && Intrinsics.areEqual(this.data, ((City) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "City(data=" + this.data + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a$b;", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$a;", "", "letter", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity$a$b, reason: from toString */
        public static final /* data */ class Header extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String letter;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Header(@NotNull String letter) {
                super(null);
                Intrinsics.checkNotNullParameter(letter, "letter");
                this.letter = letter;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final String getLetter() {
                return this.letter;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Header) && Intrinsics.areEqual(this.letter, ((Header) other).letter);
            }

            public int hashCode() {
                return this.letter.hashCode();
            }

            @NotNull
            public String toString() {
                return "Header(letter=" + this.letter + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$c;", "", "", "letter", "", "position", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity$c, reason: from toString */
    public static final /* data */ class HeaderPosition {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String letter;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int position;

        public HeaderPosition(@NotNull String letter, int i) {
            Intrinsics.checkNotNullParameter(letter, "letter");
            this.letter = letter;
            this.position = i;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLetter() {
            return this.letter;
        }

        /* renamed from: b, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderPosition)) {
                return false;
            }
            HeaderPosition headerPosition = (HeaderPosition) other;
            return Intrinsics.areEqual(this.letter, headerPosition.letter) && this.position == headerPosition.position;
        }

        public int hashCode() {
            return (this.letter.hashCode() * 31) + Integer.hashCode(this.position);
        }

        @NotNull
        public String toString() {
            return "HeaderPosition(letter=" + this.letter + ", position=" + this.position + ")";
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0005\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\r*\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0014\u0010!\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0014\u0010\"\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010#\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0014\u0010%\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010'\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*¨\u0006."}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$d;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "<init>", "(Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity;)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "", "currentHeaderPos", "(Landroidx/recyclerview/widget/RecyclerView;I)I", "position", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$c;", "b", "(I)Lcom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity$c;", "canvas", "", "letter", "top", "width", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;Ljava/lang/String;II)V", "d", "(I)I", "", UserInfo.SEX_FEMALE, "density", "I", "headerHeightPx", "headerPaddingStartPx", "textSizePx", "e", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "f", "textColor", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "backgroundPaint", CmcdData.STREAMING_FORMAT_HLS, "textPaint", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d extends RecyclerView.ItemDecoration {

        /* renamed from: a, reason: from kotlin metadata */
        public final float density;

        /* renamed from: b, reason: from kotlin metadata */
        public final int headerHeightPx;

        /* renamed from: c, reason: from kotlin metadata */
        public final int headerPaddingStartPx;

        /* renamed from: d, reason: from kotlin metadata */
        public final float textSizePx;

        /* renamed from: e, reason: from kotlin metadata */
        public final int backgroundColor;

        /* renamed from: f, reason: from kotlin metadata */
        public final int textColor;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final Paint backgroundPaint;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final Paint textPaint;

        public d() {
            float f = ThirdWorldAddCityActivity.this.getResources().getDisplayMetrics().density;
            this.density = f;
            this.headerHeightPx = (int) (34.0f * f);
            this.headerPaddingStartPx = (int) (f * 24.0f);
            float f2 = ThirdWorldAddCityActivity.this.getResources().getDisplayMetrics().scaledDensity * 14.0f;
            this.textSizePx = f2;
            int color = ThirdWorldAddCityActivity.this.getColor(R$color.watch_interconnection_world_clock_bg);
            this.backgroundColor = color;
            int iD = d(R.attr.textColorPrimary);
            this.textColor = iD;
            Paint paint = new Paint(1);
            paint.setColor(color);
            paint.setStyle(Paint.Style.FILL);
            this.backgroundPaint = paint;
            Paint paint2 = new Paint(1);
            paint2.setColor(iD);
            paint2.setTextSize(f2);
            paint2.setTypeface(Typeface.DEFAULT);
            this.textPaint = paint2;
        }

        public final void a(Canvas canvas, String letter, int top, int width) {
            float f = top;
            canvas.drawRect(0.0f, f, width, this.headerHeightPx + top, this.backgroundPaint);
            canvas.drawText(letter, this.headerPaddingStartPx, (f + (this.headerHeightPx / 2.0f)) - ((this.textPaint.descent() + this.textPaint.ascent()) / 2.0f), this.textPaint);
        }

        public final HeaderPosition b(int position) {
            for (int iCoerceAtMost = RangesKt.coerceAtMost(position, CollectionsKt.getLastIndex(ThirdWorldAddCityActivity.this.displayItems)); iCoerceAtMost >= 0; iCoerceAtMost--) {
                a aVar = (a) ThirdWorldAddCityActivity.this.displayItems.get(iCoerceAtMost);
                if (aVar instanceof a.Header) {
                    return new HeaderPosition(((a.Header) aVar).getLetter(), iCoerceAtMost);
                }
            }
            return null;
        }

        public final int c(RecyclerView parent, int currentHeaderPos) {
            a aVar;
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = parent.getChildAt(i);
                int childAdapterPosition = parent.getChildAdapterPosition(childAt);
                if (childAdapterPosition != -1 && childAdapterPosition > currentHeaderPos && (aVar = (a) CollectionsKt.getOrNull(ThirdWorldAddCityActivity.this.displayItems, childAdapterPosition)) != null && (aVar instanceof a.Header)) {
                    return childAt.getTop();
                }
            }
            return Integer.MAX_VALUE;
        }

        public final int d(int i) {
            TypedValue typedValue = new TypedValue();
            if (!ThirdWorldAddCityActivity.this.getTheme().resolveAttribute(i, typedValue, true)) {
                return ThirdWorldAddCityActivity.this.getColor(R.color.black);
            }
            int i2 = typedValue.resourceId;
            return i2 != 0 ? ThirdWorldAddCityActivity.this.getColor(i2) : typedValue.data;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            HeaderPosition headerPositionB;
            int i;
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            if (ThirdWorldAddCityActivity.this.displayItems.isEmpty()) {
                return;
            }
            LinearLayoutManager linearLayoutManager = ThirdWorldAddCityActivity.this.layoutManager;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager = null;
            }
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindFirstVisibleItemPosition >= ThirdWorldAddCityActivity.this.displayItems.size() || (headerPositionB = b(iFindFirstVisibleItemPosition)) == null) {
                return;
            }
            int iC = c(parent, headerPositionB.getPosition());
            a(c, headerPositionB.getLetter(), (1 > iC || iC > (i = this.headerHeightPx)) ? 0 : iC - i, parent.getWidth());
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011¸\u0006\u0000"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", CmcdData.STREAMING_FORMAT_SS, "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "core-ktx_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 ThirdWorldAddCityActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldAddCityActivity\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n102#2,4:98\n71#3:102\n77#4:103\n*E\n"})
    public static final class e implements TextWatcher {
        public e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable s) {
            ThirdWorldAddCityActivity thirdWorldAddCityActivity = ThirdWorldAddCityActivity.this;
            String string = s != null ? s.toString() : null;
            if (string == null) {
                string = "";
            }
            thirdWorldAddCityActivity.currentKeyword = string;
            ThirdWorldAddCityActivity thirdWorldAddCityActivity2 = ThirdWorldAddCityActivity.this;
            thirdWorldAddCityActivity2.Aa(thirdWorldAddCityActivity2.currentKeyword);
            ThirdWorldAddCityActivity.this.Ka();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
        }
    }

    public static final void Ea(COUISearchBar cOUISearchBar, ThirdWorldAddCityActivity thirdWorldAddCityActivity, View view) {
        cOUISearchBar.getSearchEditText().setText("");
        thirdWorldAddCityActivity.currentKeyword = "";
        thirdWorldAddCityActivity.Aa("");
        cOUISearchBar.getSearchEditText().clearFocus();
        cOUISearchBar.a1(false);
        thirdWorldAddCityActivity.Ka();
    }

    public static final void Fa(ThirdWorldAddCityActivity thirdWorldAddCityActivity, View view, boolean z) {
        thirdWorldAddCityActivity.Ka();
    }

    public static final void Ga(ThirdWorldAddCityActivity thirdWorldAddCityActivity) {
        COUISearchBar cOUISearchBar = thirdWorldAddCityActivity.searchBar;
        if (cOUISearchBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            cOUISearchBar = null;
        }
        thirdWorldAddCityActivity.Ca(cOUISearchBar);
    }

    public static final Unit Ja(ThirdWorldAddCityActivity thirdWorldAddCityActivity, TimeZoneCityItem city) {
        Intrinsics.checkNotNullParameter(city, "city");
        thirdWorldAddCityActivity.Ia(city);
        return Unit.INSTANCE;
    }

    public final void Aa(String keyword) {
        La(TimeZoneCityProvider.a.x(this.allCities, keyword));
    }

    public final View Ba(View view, int i) {
        if (view.getId() == i) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            View viewBa = Ba(childAt, i);
            if (viewBa != null) {
                return viewBa;
            }
        }
        return null;
    }

    public final void Ca(View root) {
        View viewBa;
        View viewBa2 = Ba(root, androidx.appcompat.R.id.search_voice_btn);
        if (viewBa2 != null) {
            viewBa2.setVisibility(8);
        }
        int identifier = getResources().getIdentifier("coui_search_voice_btn", "id", getPackageName());
        if (identifier == 0 || (viewBa = Ba(root, identifier)) == null) {
            return;
        }
        viewBa.setVisibility(8);
    }

    public final void Da() {
        final COUISearchBar cOUISearchBar = this.searchBar;
        COUISearchBar cOUISearchBar2 = null;
        if (cOUISearchBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            cOUISearchBar = null;
        }
        cOUISearchBar.setSearchAnimateType(0);
        cOUISearchBar.f0(1);
        View navigationView = cOUISearchBar.getNavigationView();
        if (navigationView != null) {
            navigationView.setVisibility(8);
        }
        cOUISearchBar.getSearchEditText().setHint(getString(R$string.watch_interconnection_search_city_hint));
        cOUISearchBar.getFunctionalButton().setVisibility(8);
        TextView textView = this.tvCancelSearch;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancelSearch");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pan
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdWorldAddCityActivity.Ea(cOUISearchBar, this, view);
            }
        });
        EditText searchEditText = cOUISearchBar.getSearchEditText();
        Intrinsics.checkNotNullExpressionValue(searchEditText, "getSearchEditText(...)");
        searchEditText.addTextChangedListener(new e());
        cOUISearchBar.getSearchEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oplus.aiunit.vision.qan
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ThirdWorldAddCityActivity.Fa(this.i, view, z);
            }
        });
        COUISearchBar cOUISearchBar3 = this.searchBar;
        if (cOUISearchBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
        } else {
            cOUISearchBar2 = cOUISearchBar3;
        }
        cOUISearchBar2.post(new Runnable() { // from class: com.oplus.aiunit.vision.ran
            @Override // java.lang.Runnable
            public final void run() {
                ThirdWorldAddCityActivity.Ga(this.i);
            }
        });
        Ka();
    }

    public final void Ha() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ThirdWorldAddCityActivity$loadCities$1(this, null), 3, null);
    }

    public final void Ia(TimeZoneCityItem city) {
        WorldClockCityData worldClockCityData = new WorldClockCityData(city.getCityId(), city.getTimezoneId(), city.getCityName(), city.getUtcOffsetSeconds(), 0, 16, null);
        Intent intent = new Intent();
        intent.putExtra("extra_city", worldClockCityData);
        setResult(-1, intent);
        finish();
    }

    public final void Ka() {
        TextView textView = this.tvCancelSearch;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancelSearch");
            textView = null;
        }
        textView.setVisibility(this.currentKeyword.length() > 0 ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.heytap.health.ui.widget.listselector.SideIndexBar] */
    public final void La(List<TimeZoneCityItem> cities) {
        RecyclerView recyclerView = null;
        if (cities.isEmpty()) {
            View view = this.emptyLayout;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emptyLayout");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            ?? r7 = this.sideIndexBar;
            if (r7 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("sideIndexBar");
            } else {
                recyclerView = r7;
            }
            recyclerView.setVisibility(8);
            return;
        }
        View view2 = this.emptyLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyLayout");
            view2 = null;
        }
        view2.setVisibility(8);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setVisibility(0);
        SideIndexBar sideIndexBar = this.sideIndexBar;
        if (sideIndexBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideIndexBar");
            sideIndexBar = null;
        }
        sideIndexBar.setVisibility(0);
        this.displayItems = za(cities);
        CityListAdapter cityListAdapter = this.adapter;
        if (cityListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            cityListAdapter = null;
        }
        cityListAdapter.submitList(this.displayItems);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.invalidateItemDecorations();
    }

    @Override // com.heytap.health.ui.widget.listselector.SideIndexBar.a
    public void S(@NotNull String index, int position) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(index, "index");
        Iterator<? extends a> it = this.displayItems.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            a next = it.next();
            if (next instanceof a.Header) {
                zAreEqual = Intrinsics.areEqual(((a.Header) next).getLetter(), index);
            } else {
                if (!(next instanceof a.City)) {
                    throw new NoWhenBranchMatchedException();
                }
                zAreEqual = Intrinsics.areEqual(((a.City) next).getData().getFirstLetter(), index);
            }
            if (zAreEqual) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            LinearLayoutManager linearLayoutManager = this.layoutManager;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager = null;
            }
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.watch_interconnection_activity_add_city);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_interconnection_add_city_title));
        initToolbar(this.mToolbar, true);
        View viewFindViewById = findViewById(R$id.watch_interconnection_search_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.searchBar = (COUISearchBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.watch_interconnection_tv_cancel_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCancelSearch = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.watch_interconnection_recycler_city_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.watch_interconnection_side_index_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.sideIndexBar = (SideIndexBar) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.watch_interconnection_tv_overlay);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.overlayTextView = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.watch_interconnection_layout_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.emptyLayout = viewFindViewById6;
        this.layoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = this.recyclerView;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        this.adapter = new CityListAdapter(new Function1() { // from class: com.oplus.aiunit.vision.oan
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThirdWorldAddCityActivity.Ja(this.i, (TimeZoneCityItem) obj);
            }
        });
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        CityListAdapter cityListAdapter = this.adapter;
        if (cityListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            cityListAdapter = null;
        }
        recyclerView2.setAdapter(cityListAdapter);
        this.stickyHeaderDecoration = new d();
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        d dVar = this.stickyHeaderDecoration;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickyHeaderDecoration");
            dVar = null;
        }
        recyclerView3.addItemDecoration(dVar);
        SideIndexBar sideIndexBar = this.sideIndexBar;
        if (sideIndexBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideIndexBar");
            sideIndexBar = null;
        }
        TextView textView2 = this.overlayTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayTextView");
        } else {
            textView = textView2;
        }
        sideIndexBar.c(textView).b(this);
        Da();
        Ha();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    public final List<a> za(List<TimeZoneCityItem> cities) {
        ArrayList arrayList = new ArrayList();
        String firstLetter = "";
        for (TimeZoneCityItem timeZoneCityItem : cities) {
            if (!Intrinsics.areEqual(timeZoneCityItem.getFirstLetter(), firstLetter)) {
                firstLetter = timeZoneCityItem.getFirstLetter();
                arrayList.add(new a.Header(firstLetter));
            }
            arrayList.add(new a.City(timeZoneCityItem));
        }
        return arrayList;
    }
}
