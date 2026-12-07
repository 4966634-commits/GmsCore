package com.heytap.health.insight;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.InsightNetAdapter;
import com.heytap.health.insight.newChart.ColorfulBarViewHolder;
import com.heytap.health.insight.newChart.CombinedSignsViewHolder;
import com.heytap.health.insight.newChart.EmptyViewHolder;
import com.heytap.health.insight.newChart.HorizonViewHolder;
import com.heytap.health.insight.service.InsightDevSync;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.is9;
import com.oplus.aiunit.vision.s8a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0014(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#R!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b%\u0010\u0018¨\u0006)"}, d2 = {"Lcom/heytap/health/insight/InsightNetAdapter;", "Lcom/oplus/aiunit/vision/is9;", "Lcom/heytap/health/insight/InsightNetViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/view/ViewGroup;I)Lcom/heytap/health/insight/InsightNetViewHolder;", "holder", "position", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/insight/InsightNetViewHolder;I)V", CityBean.POS, "", "b", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "Landroidx/lifecycle/MutableLiveData;", "c", "()Landroidx/lifecycle/MutableLiveData;", "getItemCount", "()I", "getItemViewType", "(I)I", "Lcom/heytap/health/insight/service/InsightDevSync;", "Lcom/heytap/health/insight/service/InsightDevSync;", "insightSync", "Lcom/oplus/aiunit/vision/s8a;", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/s8a;", "dataChecker", "j", "holderUpdateLiveData", "d", "ItemType", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightNetAdapter implements is9<InsightNetViewHolder> {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InsightDevSync insightSync = InsightDevSync.a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataChecker = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.taa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightNetAdapter.h();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy holderUpdateLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uaa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightNetAdapter.k();
        }
    });

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/insight/InsightNetAdapter$ItemType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "UNRESOLVED_CHART_TYPE", "COMBINED_SIGN_CHART_TYPE", "HORIZON_CHART_TYPE", "FIVE_HORIZON_CHART_TYPE", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ItemType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ItemType[] $VALUES;
        private final int type;
        public static final ItemType UNRESOLVED_CHART_TYPE = new ItemType("UNRESOLVED_CHART_TYPE", 0, 20);
        public static final ItemType COMBINED_SIGN_CHART_TYPE = new ItemType("COMBINED_SIGN_CHART_TYPE", 1, 21);
        public static final ItemType HORIZON_CHART_TYPE = new ItemType("HORIZON_CHART_TYPE", 2, 22);
        public static final ItemType FIVE_HORIZON_CHART_TYPE = new ItemType("FIVE_HORIZON_CHART_TYPE", 3, 23);

        private static final /* synthetic */ ItemType[] $values() {
            return new ItemType[]{UNRESOLVED_CHART_TYPE, COMBINED_SIGN_CHART_TYPE, HORIZON_CHART_TYPE, FIVE_HORIZON_CHART_TYPE};
        }

        static {
            ItemType[] itemTypeArr$values = $values();
            $VALUES = itemTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr$values);
        }

        private ItemType(String str, int i, int i2) {
            this.type = i2;
        }

        @NotNull
        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        public static ItemType valueOf(String str) {
            return (ItemType) Enum.valueOf(ItemType.class, str);
        }

        public static ItemType[] values() {
            return (ItemType[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    public static final s8a h() {
        return new s8a();
    }

    public static final MutableLiveData k() {
        return new MutableLiveData();
    }

    @Override // com.oplus.aiunit.vision.gs9
    public void a(int pos) {
        TrackUtil.a.e(pos);
    }

    @Override // com.oplus.aiunit.vision.gs9
    @NotNull
    public String b(int pos) {
        String appTitle;
        DevSignsData devSignsData = (DevSignsData) CollectionsKt.getOrNull(this.insightSync.m(), pos);
        return (devSignsData == null || (appTitle = devSignsData.getAppTitle()) == null) ? "" : appTitle;
    }

    @Override // com.oplus.aiunit.vision.gs9
    @NotNull
    public MutableLiveData<InsightNetViewHolder> c() {
        return j();
    }

    @Override // com.oplus.aiunit.vision.gs9
    public int getItemCount() {
        return this.insightSync.m().size();
    }

    @Override // com.oplus.aiunit.vision.gs9
    public int getItemViewType(int position) {
        DevSignsData devSignsData = this.insightSync.m().get(position);
        return i().i(devSignsData) ? ItemType.COMBINED_SIGN_CHART_TYPE.getType() : i().g(devSignsData) ? ItemType.HORIZON_CHART_TYPE.getType() : i().h(devSignsData) ? ItemType.FIVE_HORIZON_CHART_TYPE.getType() : ItemType.UNRESOLVED_CHART_TYPE.getType();
    }

    public final s8a i() {
        return (s8a) this.dataChecker.getValue();
    }

    public final MutableLiveData<InsightNetViewHolder> j() {
        return (MutableLiveData) this.holderUpdateLiveData.getValue();
    }

    @Override // com.oplus.aiunit.vision.gs9
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void e(@NotNull InsightNetViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<DevSignsData> listM = this.insightSync.m();
        f2b.o("InsightNetAdapter", "onBindViewHolder pos:" + position + ", size:" + listM.size());
        holder.P(listM.get(position));
    }

    @Override // com.oplus.aiunit.vision.gs9
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public InsightNetViewHolder d(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        f2b.o("InsightNetAdapter", "onCreateViewHolder viewType:" + viewType);
        if (viewType == ItemType.COMBINED_SIGN_CHART_TYPE.getType()) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_insight_item_signs, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new CombinedSignsViewHolder(viewInflate, j());
        }
        if (viewType == ItemType.HORIZON_CHART_TYPE.getType()) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_insight_item_cross_bar, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new HorizonViewHolder(viewInflate2, j());
        }
        if (viewType == ItemType.FIVE_HORIZON_CHART_TYPE.getType()) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_insight_item_cross_bar_hr, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new ColorfulBarViewHolder(viewInflate3, j());
        }
        f2b.g("InsightNetAdapter", "unknownChartType, show upgradeView:" + viewType);
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_insight_upgrade_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate4);
        return new EmptyViewHolder(viewInflate4, j());
    }
}
