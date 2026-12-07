package com.heytap.health.daily.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.oplus.aiunit.vision.e04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hkc;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.t14;
import com.oplus.aiunit.vision.v14;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0001\u000eB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010)¨\u0006,"}, d2 = {"Lcom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "cardMode", "<init>", "(Landroid/content/Context;Lcom/heytap/health/daily/ui/itemview/CardMode;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "d", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/oplus/aiunit/vision/e04;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/e04;", "Lcom/oplus/aiunit/vision/v14;", "c", "()Lcom/oplus/aiunit/vision/v14;", "Lcom/oplus/aiunit/vision/t14;", "b", "()Lcom/oplus/aiunit/vision/t14;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "getCardMode", "()Lcom/heytap/health/daily/ui/itemview/CardMode;", "setCardMode", "(Lcom/heytap/health/daily/ui/itemview/CardMode;)V", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "getMultiLayoutAdapter", "()Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "setMultiLayoutAdapter", "(Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "multiLayoutAdapter", "", "Lcom/oplus/aiunit/vision/hkc;", "Ljava/util/List;", "viewList", "e", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConsumptionRecycleAttrHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConsumptionRecycleAttrHelper.kt\ncom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n808#2,11:104\n808#2,11:115\n808#2,11:126\n*S KotlinDebug\n*F\n+ 1 ConsumptionRecycleAttrHelper.kt\ncom/heytap/health/daily/utils/ConsumptionRecycleAttrHelper\n*L\n74#1:104,11\n85#1:115,11\n95#1:126,11\n*E\n"})
/* loaded from: classes10.dex */
public final class ConsumptionRecycleAttrHelper {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public CardMode cardMode;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public MultiLayoutAdapter multiLayoutAdapter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<hkc> viewList;

    public ConsumptionRecycleAttrHelper(@Nullable Context context, @NotNull CardMode cardMode) {
        List<hkc> listMutableListOf;
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        this.context = context;
        this.cardMode = cardMode;
        if (cardMode == CardMode.DAY) {
            listMutableListOf = new ArrayList<>();
            listMutableListOf.add(new e04(this.cardMode));
        } else {
            listMutableListOf = CollectionsKt.mutableListOf(new v14(this.cardMode), new t14(this.cardMode));
        }
        this.viewList = listMutableListOf;
    }

    @Nullable
    public final e04 a() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof e04) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (e04) arrayList.get(0);
    }

    @Nullable
    public final t14 b() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof t14) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (t14) arrayList.get(0);
    }

    @Nullable
    public final v14 c() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof v14) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (v14) arrayList.get(0);
    }

    public final void d(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.context != null) {
            f2b.o("ConsumptionRecycleAttrHelper", "initRecycleView");
            MultiLayoutAdapter multiLayoutAdapter = new MultiLayoutAdapter(this.context, this.viewList);
            this.multiLayoutAdapter = multiLayoutAdapter;
            recyclerView.setAdapter(multiLayoutAdapter);
            final Context context = recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.daily.utils.ConsumptionRecycleAttrHelper$initRecycleView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.daily.utils.ConsumptionRecycleAttrHelper$initRecycleView$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    outRect.top = oth.a(view.getContext(), 12.0f);
                    outRect.left = oth.a(view.getContext(), 16.0f);
                    outRect.right = oth.a(view.getContext(), 16.0f);
                }
            });
        }
    }
}
