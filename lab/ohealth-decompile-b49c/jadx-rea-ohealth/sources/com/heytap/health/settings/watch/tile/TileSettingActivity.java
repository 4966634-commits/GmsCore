package com.heytap.health.settings.watch.tile;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.libraries.wear.companion.tiles.Tile;
import com.google.android.libraries.wear.companion.tiles.TileType;
import com.google.android.libraries.wear.companion.tiles.model.TilesModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseActivity;
import com.heytap.health.settings.watch.tile.TileAdapter;
import com.heytap.health.settings.watch.tile.TileNeedAddAdapter;
import com.heytap.health.settings.watch.tile.TileSettingActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.laq;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/settings/watch/TileSettingActivity")
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001qB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u000fR\u001a\u0010%\u001a\u00020 8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010>R\u0016\u0010G\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010>R\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0016\u0010^\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010YR\u0016\u0010a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001c\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00110b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001b0b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u001c\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001b0b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0016\u0010l\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010kR\u0016\u0010n\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010`R\u0016\u0010p\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010\"¨\u0006r"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileSettingActivity;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseActivity;", "Lcom/oplus/aiunit/vision/laq;", "Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter$a;", "Lcom/heytap/health/settings/watch/tile/TileAdapter$a;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "Q9", "Lcom/google/android/libraries/wear/companion/tiles/Tile;", "tile", "", "newPosition", "L9", "(Lcom/google/android/libraries/wear/companion/tiles/Tile;I)V", "index", "item", "O8", "(ILcom/google/android/libraries/wear/companion/tiles/Tile;)V", "Lcom/google/android/libraries/wear/companion/tiles/TileType;", "T8", "(ILcom/google/android/libraries/wear/companion/tiles/TileType;)V", "Pa", "Oa", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel;", "n", "Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel;", "tilesModel", "Landroidx/recyclerview/widget/RecyclerView;", "o", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", TtmlNode.TAG_P, "needAddRecyclerView", "Landroidx/core/widget/NestedScrollView;", "q", "Landroidx/core/widget/NestedScrollView;", "dataView", "Landroid/widget/RelativeLayout;", "r", "Landroid/widget/RelativeLayout;", "noDataView", "Landroid/widget/LinearLayout;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/LinearLayout;", "noAddTileView", "Landroid/widget/TextView;", "t", "Landroid/widget/TextView;", "indicator", "Landroid/widget/ImageView;", "u", "Landroid/widget/ImageView;", "imgNodata", "v", "noaDataTitle", "w", "noaDataDesc", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "x", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watcher", "Lcom/heytap/health/settings/watch/tile/TileAdapter;", "y", "Lcom/heytap/health/settings/watch/tile/TileAdapter;", "mAdapter", "Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter;", "z", "Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter;", "tileNeedAddAdapter", "Landroidx/recyclerview/widget/ItemTouchHelper;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/recyclerview/widget/ItemTouchHelper;", "helper", "B", "I", "itemViewHalfWidth", "C", "itemPadding", "D", "centerTilePosition", ExifInterface.LONGITUDE_EAST, "Z", "isNeedMoveTilePosition", "", UserInfo.SEX_FEMALE, "Ljava/util/List;", "activeDataList", "G", "addTileDataList", "H", "allTileDataList", "Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel$CanAddTileStatus;", "Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel$CanAddTileStatus;", "isCanAddTile", "L", "isStubModule", "M", "deviceMac", "ItemDecoration", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTileSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileSettingActivity.kt\ncom/heytap/health/settings/watch/tile/TileSettingActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,359:1\n1869#2,2:360\n*S KotlinDebug\n*F\n+ 1 TileSettingActivity.kt\ncom/heytap/health/settings/watch/tile/TileSettingActivity\n*L\n185#1:360,2\n*E\n"})
/* loaded from: classes11.dex */
public final class TileSettingActivity extends SHSettingBaseActivity implements laq, TileNeedAddAdapter.a, TileAdapter.a {

    /* renamed from: A, reason: from kotlin metadata */
    public ItemTouchHelper helper;

    /* renamed from: B, reason: from kotlin metadata */
    public int itemViewHalfWidth;

    /* renamed from: C, reason: from kotlin metadata */
    public int itemPadding;

    /* renamed from: D, reason: from kotlin metadata */
    public int centerTilePosition;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isNeedMoveTilePosition;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isStubModule;

    /* renamed from: M, reason: from kotlin metadata */
    public String deviceMac;

    /* renamed from: n, reason: from kotlin metadata */
    public TilesModel tilesModel;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: p, reason: from kotlin metadata */
    public RecyclerView needAddRecyclerView;

    /* renamed from: q, reason: from kotlin metadata */
    public NestedScrollView dataView;

    /* renamed from: r, reason: from kotlin metadata */
    public RelativeLayout noDataView;

    /* renamed from: s, reason: from kotlin metadata */
    public LinearLayout noAddTileView;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView indicator;

    /* renamed from: u, reason: from kotlin metadata */
    public ImageView imgNodata;

    /* renamed from: v, reason: from kotlin metadata */
    public TextView noaDataTitle;

    /* renamed from: w, reason: from kotlin metadata */
    public TextView noaDataDesc;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Watch watcher;

    /* renamed from: y, reason: from kotlin metadata */
    public TileAdapter mAdapter;

    /* renamed from: z, reason: from kotlin metadata */
    public TileNeedAddAdapter tileNeedAddAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "TileSettingsActivity";

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public List<Tile> activeDataList = new ArrayList();

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public List<TileType> addTileDataList = new ArrayList();

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public List<TileType> allTileDataList = new ArrayList();

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public TilesModel.CanAddTileStatus isCanAddTile = TilesModel.CanAddTileStatus.CAN_ADD_TILE;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileSettingActivity$ItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "<init>", "(Lcom/heytap/health/settings/watch/tile/TileSettingActivity;)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ItemDecoration extends RecyclerView.ItemDecoration {
        public ItemDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            if (parent.getChildLayoutPosition(view) == 0) {
                outRect.set(TileSettingActivity.this.itemPadding, 0, 0, 0);
            }
            TileAdapter tileAdapter = TileSettingActivity.this.mAdapter;
            TileAdapter tileAdapter2 = null;
            if (tileAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                tileAdapter = null;
            }
            if (tileAdapter.getJ() == 1) {
                return;
            }
            int childLayoutPosition = parent.getChildLayoutPosition(view);
            TileAdapter tileAdapter3 = TileSettingActivity.this.mAdapter;
            if (tileAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                tileAdapter2 = tileAdapter3;
            }
            if (childLayoutPosition == tileAdapter2.getJ() - 1) {
                outRect.set(0, 0, TileSettingActivity.this.itemPadding, 0);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TilesModel.CanAddTileStatus.values().length];
            try {
                iArr[TilesModel.CanAddTileStatus.CAN_ADD_TILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TilesModel.CanAddTileStatus.UNINITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TilesModel.CanAddTileStatus.AT_MAX_ACTIVE_TILES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TilesModel.CanAddTileStatus.NO_AVAILABLE_TILES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TilesModel.CanAddTileStatus.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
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

    public static final void Na(TileSettingActivity tileSettingActivity) {
        NestedScrollView nestedScrollView = tileSettingActivity.dataView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataView");
            nestedScrollView = null;
        }
        tileSettingActivity.itemPadding = (nestedScrollView.getWidth() / 2) - tileSettingActivity.itemViewHalfWidth;
    }

    public static final boolean Qa(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.a9();
    }

    public static final DevicePageType Ra(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final Unit Sa(TileSettingActivity tileSettingActivity, List list) {
        f2b.o(tileSettingActivity.TAG, "active card list changed size = " + list.size());
        RecyclerView recyclerView = null;
        if (list.size() > 2 && tileSettingActivity.isNeedMoveTilePosition && tileSettingActivity.centerTilePosition != list.size() - 2) {
            TilesModel tilesModel = tileSettingActivity.tilesModel;
            if (tilesModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
                tilesModel = null;
            }
            tilesModel.moveTileToPosition((Tile) list.get(list.size() - 1), tileSettingActivity.centerTilePosition + 1);
            tileSettingActivity.isNeedMoveTilePosition = false;
        }
        tileSettingActivity.activeDataList.clear();
        List<Tile> list2 = tileSettingActivity.activeDataList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        tileSettingActivity.addTileDataList.clear();
        for (TileType tileType : tileSettingActivity.allTileDataList) {
            int size = tileSettingActivity.activeDataList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    tileSettingActivity.addTileDataList.add(tileType);
                    break;
                }
                if (Intrinsics.areEqual(tileSettingActivity.activeDataList.get(i).getType().getComponentName().getClassName(), tileType.getComponentName().getClassName())) {
                    break;
                }
                i++;
            }
        }
        f2b.o(tileSettingActivity.TAG, "need add card list size = " + tileSettingActivity.addTileDataList.size());
        if (!tileSettingActivity.activeDataList.isEmpty() || !tileSettingActivity.addTileDataList.isEmpty()) {
            NestedScrollView nestedScrollView = tileSettingActivity.dataView;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataView");
                nestedScrollView = null;
            }
            nestedScrollView.setVisibility(0);
            RelativeLayout relativeLayout = tileSettingActivity.noDataView;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noDataView");
                relativeLayout = null;
            }
            relativeLayout.setVisibility(8);
            TileAdapter tileAdapter = tileSettingActivity.mAdapter;
            if (tileAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                tileAdapter = null;
            }
            tileAdapter.x(tileSettingActivity.activeDataList);
            TileNeedAddAdapter tileNeedAddAdapter = tileSettingActivity.tileNeedAddAdapter;
            if (tileNeedAddAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tileNeedAddAdapter");
                tileNeedAddAdapter = null;
            }
            tileNeedAddAdapter.u(tileSettingActivity.addTileDataList);
            int i2 = tileSettingActivity.centerTilePosition;
            TileAdapter tileAdapter2 = tileSettingActivity.mAdapter;
            if (tileAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                tileAdapter2 = null;
            }
            if (i2 > tileAdapter2.getJ() - 1) {
                tileSettingActivity.centerTilePosition = 0;
            }
            RecyclerView recyclerView2 = tileSettingActivity.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.scrollToPosition(tileSettingActivity.centerTilePosition);
            TileAdapter tileAdapter3 = tileSettingActivity.mAdapter;
            if (tileAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                tileAdapter3 = null;
            }
            if (tileAdapter3.getJ() > 0) {
                TextView textView = tileSettingActivity.indicator;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                    textView = null;
                }
                int i3 = tileSettingActivity.centerTilePosition + 1;
                TileAdapter tileAdapter4 = tileSettingActivity.mAdapter;
                if (tileAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    tileAdapter4 = null;
                }
                textView.setText(i3 + " / " + tileAdapter4.getJ());
            } else {
                TextView textView2 = tileSettingActivity.indicator;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                    textView2 = null;
                }
                textView2.setText("0 / 0");
            }
        }
        if (tileSettingActivity.addTileDataList.isEmpty()) {
            LinearLayout linearLayout = tileSettingActivity.noAddTileView;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noAddTileView");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            RecyclerView recyclerView3 = tileSettingActivity.needAddRecyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("needAddRecyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setVisibility(8);
        } else {
            LinearLayout linearLayout2 = tileSettingActivity.noAddTileView;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noAddTileView");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            RecyclerView recyclerView4 = tileSettingActivity.needAddRecyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("needAddRecyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ta(TileSettingActivity tileSettingActivity, List list) {
        f2b.o(tileSettingActivity.TAG, "all card list changed size = " + list.size());
        tileSettingActivity.allTileDataList.clear();
        List<TileType> list2 = tileSettingActivity.allTileDataList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        return Unit.INSTANCE;
    }

    public static final Unit Ua(TileSettingActivity tileSettingActivity, TilesModel.CanAddTileStatus canAddTileStatus) {
        f2b.o(tileSettingActivity.TAG, "can add tile status changed size = " + canAddTileStatus);
        Intrinsics.checkNotNull(canAddTileStatus);
        tileSettingActivity.isCanAddTile = canAddTileStatus;
        return Unit.INSTANCE;
    }

    private final void initView() throws IllegalStateException {
        View viewFindViewById = findViewById(R$id.home_card_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.rv_card_need_add);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.needAddRecyclerView = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.scv_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.dataView = (NestedScrollView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.rl_nodata);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.noDataView = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.indicator = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.img_nodata);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.imgNodata = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_nadata_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.noaDataTitle = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.tv_nadata_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.noaDataDesc = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.ll_no_add_tile);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.noAddTileView = (LinearLayout) viewFindViewById9;
        RecyclerView recyclerView = this.needAddRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("needAddRecyclerView");
            recyclerView = null;
        }
        rlo.d(this, recyclerView);
        rlo.d(this, findViewById(R$id.tv_add_card));
        this.itemViewHalfWidth = oth.a(this, 98.0f);
        NestedScrollView nestedScrollView = this.dataView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataView");
            nestedScrollView = null;
        }
        nestedScrollView.post(new Runnable() { // from class: com.oplus.aiunit.vision.ucn
            @Override // java.lang.Runnable
            public final void run() {
                TileSettingActivity.Na(this.i);
            }
        });
        final COUILinearLayoutManager cOUILinearLayoutManager = new COUILinearLayoutManager(this, 0, false);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(cOUILinearLayoutManager);
        final LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        linearSnapHelper.attachToRecyclerView(recyclerView4);
        COUILinearLayoutManager cOUILinearLayoutManager2 = new COUILinearLayoutManager(this, 1, false);
        RecyclerView recyclerView5 = this.needAddRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("needAddRecyclerView");
            recyclerView5 = null;
        }
        recyclerView5.setLayoutManager(cOUILinearLayoutManager2);
        ItemTouchCallBack itemTouchCallBack = new ItemTouchCallBack();
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(itemTouchCallBack);
        this.helper = itemTouchHelper;
        RecyclerView recyclerView6 = this.recyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView6 = null;
        }
        itemTouchHelper.attachToRecyclerView(recyclerView6);
        ItemTouchHelper itemTouchHelper2 = this.helper;
        if (itemTouchHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helper");
            itemTouchHelper2 = null;
        }
        this.mAdapter = new TileAdapter(itemTouchHelper2);
        RecyclerView recyclerView7 = this.recyclerView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView7 = null;
        }
        TileAdapter tileAdapter = this.mAdapter;
        if (tileAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            tileAdapter = null;
        }
        recyclerView7.setAdapter(tileAdapter);
        TileAdapter tileAdapter2 = this.mAdapter;
        if (tileAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            tileAdapter2 = null;
        }
        itemTouchCallBack.a(new com.heytap.health.settings.watch.tile.a(tileAdapter2, this.activeDataList, this));
        RecyclerView recyclerView8 = this.recyclerView;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView8 = null;
        }
        recyclerView8.addItemDecoration(new ItemDecoration());
        TileAdapter tileAdapter3 = this.mAdapter;
        if (tileAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            tileAdapter3 = null;
        }
        tileAdapter3.x(this.activeDataList);
        TileAdapter tileAdapter4 = this.mAdapter;
        if (tileAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            tileAdapter4 = null;
        }
        tileAdapter4.setOnDeleteCardListener(this);
        this.tileNeedAddAdapter = new TileNeedAddAdapter();
        RecyclerView recyclerView9 = this.needAddRecyclerView;
        if (recyclerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("needAddRecyclerView");
            recyclerView9 = null;
        }
        TileNeedAddAdapter tileNeedAddAdapter = this.tileNeedAddAdapter;
        if (tileNeedAddAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tileNeedAddAdapter");
            tileNeedAddAdapter = null;
        }
        recyclerView9.setAdapter(tileNeedAddAdapter);
        TileNeedAddAdapter tileNeedAddAdapter2 = this.tileNeedAddAdapter;
        if (tileNeedAddAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tileNeedAddAdapter");
            tileNeedAddAdapter2 = null;
        }
        tileNeedAddAdapter2.setOnAddCardListener(this);
        TileNeedAddAdapter tileNeedAddAdapter3 = this.tileNeedAddAdapter;
        if (tileNeedAddAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tileNeedAddAdapter");
            tileNeedAddAdapter3 = null;
        }
        tileNeedAddAdapter3.u(this.addTileDataList);
        RecyclerView recyclerView10 = this.needAddRecyclerView;
        if (recyclerView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("needAddRecyclerView");
            recyclerView10 = null;
        }
        recyclerView10.setNestedScrollingEnabled(false);
        this.deviceMac = lo4.managerApi.getCurrActiveMac();
        if (Oa()) {
            WearOsHelper wearOsHelper = WearOsHelper.a;
            String str = this.deviceMac;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
                str = null;
            }
            this.watcher = wearOsHelper.q(str);
        }
        Q9();
        RecyclerView recyclerView11 = this.recyclerView;
        if (recyclerView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView11;
        }
        recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.settings.watch.tile.TileSettingActivity.initView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView12, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView12, "recyclerView");
                super.onScrollStateChanged(recyclerView12, newState);
                if (newState == 0) {
                    View viewFindSnapView = linearSnapHelper.findSnapView(cOUILinearLayoutManager);
                    if (viewFindSnapView != null) {
                        this.centerTilePosition = cOUILinearLayoutManager.getPosition(viewFindSnapView);
                    }
                    TextView textView = this.indicator;
                    TileAdapter tileAdapter5 = null;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("indicator");
                        textView = null;
                    }
                    int i = this.centerTilePosition + 1;
                    TileAdapter tileAdapter6 = this.mAdapter;
                    if (tileAdapter6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        tileAdapter5 = tileAdapter6;
                    }
                    textView.setText(i + " / " + tileAdapter5.getJ());
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.laq
    public void L9(@NotNull Tile tile, int newPosition) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        f2b.o(this.TAG, " " + tile.getType().getName() + " move to new position " + newPosition);
        if (!Oa()) {
            Pa();
            return;
        }
        TilesModel tilesModel = this.tilesModel;
        if (tilesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
            tilesModel = null;
        }
        tilesModel.moveTileToPosition(tile, newPosition);
        this.centerTilePosition = newPosition;
    }

    @Override // com.heytap.health.settings.watch.tile.TileAdapter.a
    public void O8(int index, @NotNull Tile item) {
        Intrinsics.checkNotNullParameter(item, "item");
        f2b.o(this.TAG, " delete card = " + item.getType().getName());
        if (!Oa()) {
            Pa();
            return;
        }
        TilesModel tilesModel = this.tilesModel;
        if (tilesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
            tilesModel = null;
        }
        tilesModel.removeTile(item);
    }

    public final boolean Oa() {
        return lo4.devicePrimary.wearOsNodeApi.c();
    }

    public final void Pa() {
        NestedScrollView nestedScrollView = this.dataView;
        TextView textView = null;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataView");
            nestedScrollView = null;
        }
        nestedScrollView.setVisibility(8);
        RelativeLayout relativeLayout = this.noDataView;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noDataView");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(0);
        String str = this.deviceMac;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
            str = null;
        }
        boolean zBooleanValue = ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.ycn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TileSettingActivity.Qa((uv5) obj));
            }
        })).booleanValue();
        this.isStubModule = zBooleanValue;
        if (!zBooleanValue) {
            ImageView imageView = this.imgNodata;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgNodata");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.settings_card_not_connected_device);
            TextView textView2 = this.noaDataTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noaDataTitle");
                textView2 = null;
            }
            textView2.setText(R$string.settings_card_setting_not_connected_title);
            TextView textView3 = this.noaDataDesc;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noaDataDesc");
            } else {
                textView = textView3;
            }
            textView.setText(R$string.settings_card_setting_not_connected_desc);
            return;
        }
        ImageView imageView2 = this.imgNodata;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgNodata");
            imageView2 = null;
        }
        imageView2.setImageResource(R$drawable.settings_card_mcu_connected);
        String str2 = this.deviceMac;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceMac");
            str2 = null;
        }
        DevicePageType devicePageType = (DevicePageType) ur5.d(str2).a(new Function1() { // from class: com.oplus.aiunit.vision.zcn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TileSettingActivity.Ra((uv5) obj);
            }
        });
        TextView textView4 = this.noaDataTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noaDataTitle");
            textView4 = null;
        }
        textView4.setText(DevicePageType.getExceptionPageBean(devicePageType).c());
        TextView textView5 = this.noaDataDesc;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noaDataDesc");
        } else {
            textView = textView5;
        }
        textView.setText(DevicePageType.getExceptionPageBean(devicePageType).b());
    }

    public final void Q9() {
        f2b.o(this.TAG, " updateData ");
        Watch watch = this.watcher;
        if (watch == null) {
            Pa();
            return;
        }
        TilesModel tilesModel = watch.getTilesModel();
        this.tilesModel = tilesModel;
        TilesModel tilesModel2 = null;
        if (tilesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
            tilesModel = null;
        }
        tilesModel.getActiveTiles().toLiveData().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.vcn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TileSettingActivity.Sa(this.i, (List) obj);
            }
        }));
        TilesModel tilesModel3 = this.tilesModel;
        if (tilesModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
            tilesModel3 = null;
        }
        tilesModel3.getAllTileTypes().toLiveData().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.wcn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TileSettingActivity.Ta(this.i, (List) obj);
            }
        }));
        TilesModel tilesModel4 = this.tilesModel;
        if (tilesModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
        } else {
            tilesModel2 = tilesModel4;
        }
        tilesModel2.getCanAddTileStatus().toLiveData().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.xcn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TileSettingActivity.Ua(this.i, (TilesModel.CanAddTileStatus) obj);
            }
        }));
    }

    @Override // com.heytap.health.settings.watch.tile.TileNeedAddAdapter.a
    public void T8(int index, @NotNull TileType item) {
        Intrinsics.checkNotNullParameter(item, "item");
        f2b.o(this.TAG, "add card onclick " + item.getName());
        if (!Oa()) {
            Pa();
            return;
        }
        int i = a.$EnumSwitchMapping$0[this.isCanAddTile.ordinal()];
        if (i != 1) {
            if (i == 2) {
                f2b.o(this.TAG, "add card failed UNINITIALIZED");
                return;
            }
            if (i == 3) {
                f2b.o(this.TAG, "add card failed AT_MAX_ACTIVE_TILES");
                return;
            } else if (i == 4) {
                f2b.o(this.TAG, "add card failed NO_AVAILABLE_TILES");
                return;
            } else {
                if (i != 5) {
                    return;
                }
                f2b.o(this.TAG, "add card failed UNKNOWN");
                return;
            }
        }
        TilesModel tilesModel = this.tilesModel;
        if (tilesModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tilesModel");
            tilesModel = null;
        }
        tilesModel.addTile(item);
        this.isNeedMoveTilePosition = true;
        f2b.o(this.TAG, " add card = " + item.getName());
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseActivity, com.heytap.health.base.base.ToolbarActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws IllegalStateException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.setting_activity_card);
        pa(getString(R$string.settings_card_setting_title), true);
        initView();
    }
}
