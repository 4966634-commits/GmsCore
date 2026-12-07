package com.heytap.health.cardiovascular.adapter;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.cardiovascular.adapter.CardiovascularItemAdapter;
import com.oplus.aiunit.vision.dng;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fng;
import com.oplus.aiunit.vision.g51;
import com.oplus.aiunit.vision.gng;
import com.oplus.aiunit.vision.hng;
import com.oplus.aiunit.vision.ing;
import com.oplus.aiunit.vision.tbf;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.zmg;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R8\u0010)\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\b0%j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\b`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,Rk\u0010:\u001aK\u0012\u0013\u0012\u00110\b¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0013\u0012\u001102¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u0014\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/oplus/aiunit/vision/up9;", "mData", "<init>", "(Ljava/util/List;)V", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "viewGroup", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "data", "y", "(Lcom/oplus/aiunit/vision/up9;)V", "Lcom/oplus/aiunit/vision/g51;", "u", "(I)Lcom/oplus/aiunit/vision/g51;", "Ljava/lang/Class;", "clazz", "t", "(Ljava/lang/Class;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "v", "()Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "j", "Ljava/util/HashMap;", "mTypeMap", "Landroid/util/SparseArray;", "k", "Landroid/util/SparseArray;", "mBinderArray", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "model", "Landroid/view/View;", "itemView", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/jvm/functions/Function3;", "getClickListener", "()Lkotlin/jvm/functions/Function3;", "x", "(Lkotlin/jvm/functions/Function3;)V", "clickListener", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularItemAdapter.kt\ncom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n88#1,3:179\n88#1,3:182\n88#1,3:185\n88#1,3:188\n1#2:191\n*S KotlinDebug\n*F\n+ 1 CardiovascularItemAdapter.kt\ncom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter\n*L\n70#1:179,3\n72#1:182,3\n78#1:185,3\n80#1:188,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CardiovascularItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<up9> mData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Class<?>, Integer> mTypeMap;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final SparseArray<g51<up9>> mBinderArray;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Function3<? super Integer, ? super up9, ? super View, Unit> clickListener;

    public CardiovascularItemAdapter(@NotNull List<up9> mData) {
        Intrinsics.checkNotNullParameter(mData, "mData");
        this.mData = mData;
        HashMap<Class<?>, Integer> map = new HashMap<>();
        this.mTypeMap = map;
        SparseArray<g51<up9>> sparseArray = new SparseArray<>();
        this.mBinderArray = sparseArray;
        hng hngVar = new hng();
        map.put(ing.class, 9);
        sparseArray.append(9, hngVar);
        fng fngVar = new fng();
        map.put(gng.class, 11);
        sparseArray.append(11, fngVar);
        zmg zmgVar = new zmg();
        map.put(tbf.class, 15);
        sparseArray.append(15, zmgVar);
        dng dngVar = new dng();
        map.put(eng.class, 17);
        sparseArray.append(17, dngVar);
    }

    public static final void w(CardiovascularItemAdapter cardiovascularItemAdapter, int i, up9 up9Var, View view) {
        Function3<? super Integer, ? super up9, ? super View, Unit> function3 = cardiovascularItemAdapter.clickListener;
        if (function3 != null) {
            Integer numValueOf = Integer.valueOf(i);
            Intrinsics.checkNotNull(view);
            function3.invoke(numValueOf, up9Var, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return t(this.mData.get(position).getClass());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, final int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        f2b.n("CardiovascularDetailAdapter onBindViewHolder() pos = " + position + " viewType = " + viewHolder.getItemViewType() + " ");
        final up9 up9Var = (up9) CollectionsKt.getOrNull(this.mData, position);
        if (up9Var == null) {
            throw new IllegalStateException("onBindViewHolder: item: null!");
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ty2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardiovascularItemAdapter.w(this.i, position, up9Var, view);
            }
        });
        u(viewHolder.getItemViewType()).b(viewHolder, up9Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int viewType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        f2b.n("CardiovascularDetailAdapter onCreateViewHolder() viewType = " + viewType + " ");
        return new BaseViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(u(viewType).a(), viewGroup, false));
    }

    public final int t(Class<up9> clazz) {
        Integer num = this.mTypeMap.get(clazz);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + clazz + " Not Find!").toString());
    }

    public final g51<up9> u(int viewType) {
        g51<up9> g51Var = this.mBinderArray.get(viewType);
        if (g51Var != null) {
            return g51Var;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + viewType + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    @NotNull
    public final List<up9> v() {
        return this.mData;
    }

    public final void x(@Nullable Function3<? super Integer, ? super up9, ? super View, Unit> function3) {
        this.clickListener = function3;
    }

    public final void y(@NotNull up9 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (Intrinsics.areEqual(this.mData.get(i).getClass(), data.getClass())) {
                this.mData.set(i, data);
                notifyItemChanged(i);
            }
        }
    }
}
