package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watchface.business.creation.category.template.fragment.OptionPickerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001;B®\u0001\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012K\u0010\u0012\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u0005\u0012!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001b\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b,\u0010-R/\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/RY\u0010\u0012\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R/\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00110\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u0000048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter;", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter$OptionViewHolder;", "Lkotlin/Function1;", "Landroid/view/ViewGroup;", "Lkotlin/ParameterName;", "name", "parent", "Landroid/view/View;", "itemViewProvider", "Lkotlin/Function3;", "view", "item", "", "isSelected", "", "binder", "", "keyOf", "onSelected", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "items", "initialSelectedKey", "y", "(Ljava/util/List;Ljava/lang/String;)V", "key", "z", "(Ljava/lang/String;)V", "x", "()Ljava/lang/Object;", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter$OptionViewHolder;", "holder", "position", "u", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter$OptionViewHolder;I)V", "getItemCount", "()I", "t", "(Ljava/lang/String;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "j", "Lkotlin/jvm/functions/Function3;", "k", CmcdData.STREAM_TYPE_LIVE, "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "data", "n", "Ljava/lang/String;", "selectedKey", "OptionViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionPickerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,69:1\n1#2:70\n295#3,2:71\n360#3,7:73\n*S KotlinDebug\n*F\n+ 1 OptionPickerAdapter.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter\n*L\n40#1:71,2\n42#1:73,7\n*E\n"})
/* loaded from: classes2.dex */
public final class OptionPickerAdapter<T> extends RecyclerView.Adapter<OptionViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<ViewGroup, View> itemViewProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function3<View, T, Boolean, Unit> binder;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, String> keyOf;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, Unit> onSelected;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<T> data;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String selectedKey;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter$OptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OptionViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OptionPickerAdapter(@NotNull Function1<? super ViewGroup, ? extends View> itemViewProvider, @NotNull Function3<? super View, ? super T, ? super Boolean, Unit> binder, @NotNull Function1<? super T, String> keyOf, @NotNull Function1<? super T, Unit> onSelected) {
        Intrinsics.checkNotNullParameter(itemViewProvider, "itemViewProvider");
        Intrinsics.checkNotNullParameter(binder, "binder");
        Intrinsics.checkNotNullParameter(keyOf, "keyOf");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        this.itemViewProvider = itemViewProvider;
        this.binder = binder;
        this.keyOf = keyOf;
        this.onSelected = onSelected;
        this.data = new ArrayList();
    }

    public static final void v(OptionPickerAdapter optionPickerAdapter, String str, Object obj, View view) {
        if (Intrinsics.areEqual(optionPickerAdapter.selectedKey, str)) {
            return;
        }
        int iT = optionPickerAdapter.t(optionPickerAdapter.selectedKey);
        optionPickerAdapter.selectedKey = str;
        int iT2 = optionPickerAdapter.t(str);
        if (iT >= 0) {
            optionPickerAdapter.notifyItemChanged(iT);
        }
        if (iT2 >= 0) {
            optionPickerAdapter.notifyItemChanged(iT2);
        }
        optionPickerAdapter.onSelected.invoke(obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final int t(String key) {
        if (key != null) {
            Iterator<T> it = this.data.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(this.keyOf.invoke(it.next()), key)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull OptionViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final T t = this.data.get(position);
        final String strInvoke = this.keyOf.invoke(t);
        boolean zAreEqual = Intrinsics.areEqual(strInvoke, this.selectedKey);
        Function3<View, T, Boolean, Unit> function3 = this.binder;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        function3.invoke(itemView, t, Boolean.valueOf(zAreEqual));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fpd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OptionPickerAdapter.v(this.i, strInvoke, t, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public OptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new OptionViewHolder(this.itemViewProvider.invoke(parent));
    }

    @Nullable
    public final T x() {
        for (T t : this.data) {
            if (Intrinsics.areEqual(this.keyOf.invoke(t), this.selectedKey)) {
                return t;
            }
        }
        return null;
    }

    public final void y(@NotNull List<? extends T> items, @Nullable String initialSelectedKey) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.data.clear();
        this.data.addAll(items);
        if (initialSelectedKey == null) {
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) items);
            initialSelectedKey = objFirstOrNull != null ? (String) this.keyOf.invoke(objFirstOrNull) : null;
        }
        this.selectedKey = initialSelectedKey;
        notifyDataSetChanged();
    }

    public final void z(@Nullable String key) {
        if (Intrinsics.areEqual(key, this.selectedKey)) {
            return;
        }
        int iT = t(this.selectedKey);
        this.selectedKey = key;
        int iT2 = t(key);
        if (iT >= 0) {
            notifyItemChanged(iT);
        }
        if (iT2 >= 0) {
            notifyItemChanged(iT2);
        }
    }
}
