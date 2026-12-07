package com.heytap.health.settings.me.settings2;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.settings2.Setting2Adapter;
import com.oplus.aiunit.vision.i7i;
import com.oplus.aiunit.vision.s6i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000245B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u00020\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00152\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b&\u0010\"R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R,\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010(¨\u00066"}, d2 = {"Lcom/heytap/health/settings/me/settings2/Setting2Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/i7i;", "dataList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "getDataList", "()Ljava/util/List;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Lcom/heytap/health/settings/me/settings2/Setting2Adapter$b;", "listener", "setOnItemClickListener", "(Lcom/heytap/health/settings/me/settings2/Setting2Adapter$b;)V", "settingItems", "y", "(Ljava/util/List;)V", "item", "x", "(Lcom/oplus/aiunit/vision/i7i;)V", "w", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "j", "Lcom/heytap/health/settings/me/settings2/Setting2Adapter$b;", "onItemClickListener", "Ljava/lang/ref/WeakReference;", "k", "Ljava/lang/ref/WeakReference;", "contextWeakReference", "Lkotlin/Pair;", CmcdData.STREAM_TYPE_LIVE, "groupList", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetting2Adapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Setting2Adapter.kt\ncom/heytap/health/settings/me/settings2/Setting2Adapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1878#2,3:159\n1878#2,3:162\n*S KotlinDebug\n*F\n+ 1 Setting2Adapter.kt\ncom/heytap/health/settings/me/settings2/Setting2Adapter\n*L\n76#1:159,3\n123#1:162,3\n*E\n"})
/* loaded from: classes11.dex */
public final class Setting2Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<i7i> dataList;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public b onItemClickListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public WeakReference<Context> contextWeakReference;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<Integer, List<i7i>>> groupList;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/settings/me/settings2/Setting2Adapter$b;", "", "", "id", "", "b", "(Ljava/lang/String;)V", "", "checked", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Z)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull String id, boolean checked);

        void b(@NotNull String id);
    }

    public Setting2Adapter(@NotNull Context context, @NotNull List<i7i> dataList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataList = dataList;
        this.groupList = new ArrayList();
        this.contextWeakReference = new WeakReference<>(context);
        w(dataList);
    }

    public static final void u(Setting2Adapter setting2Adapter, i7i i7iVar, View view) {
        b bVar = setting2Adapter.onItemClickListener;
        if (bVar != null) {
            String strB = i7iVar.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getId(...)");
            bVar.b(strB);
        }
    }

    public static final void v(Setting2Adapter setting2Adapter, i7i i7iVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        b bVar = setting2Adapter.onItemClickListener;
        if (bVar != null) {
            String strB = i7iVar.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getId(...)");
            bVar.a(strB, z);
        }
    }

    @NotNull
    public final List<i7i> getDataList() {
        return this.dataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.groupList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.groupList.get(position).component1().intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == -1) {
            ((SettingAdapterAccountHolder) holder).N();
        }
        if (holder.getItemViewType() == 1) {
            SettingAdapterGroupHolder settingAdapterGroupHolder = (SettingAdapterGroupHolder) holder;
            List<i7i> listComponent2 = this.groupList.get(position).component2();
            if (settingAdapterGroupHolder.I().size() != listComponent2.size()) {
                settingAdapterGroupHolder.I().clear();
                settingAdapterGroupHolder.getContainer().removeAllViews();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.contextWeakReference.get());
                int size = listComponent2.size();
                for (int i = 0; i < size; i++) {
                    int i2 = R$layout.settings_setting_item_group_child;
                    if (listComponent2.get(i).f() == 4) {
                        i2 = R$layout.settings_setting_item_group_child_switch;
                    }
                    View viewInflate = layoutInflaterFrom.inflate(i2, (ViewGroup) settingAdapterGroupHolder.getContainer(), false);
                    Intrinsics.checkNotNull(viewInflate);
                    settingAdapterGroupHolder.H(new s6i(viewInflate));
                    if (i != CollectionsKt.getLastIndex(listComponent2)) {
                        settingAdapterGroupHolder.G(this.contextWeakReference.get());
                    }
                }
            }
            int i3 = 0;
            for (Object obj : listComponent2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final i7i i7iVar = (i7i) obj;
                s6i s6iVar = settingAdapterGroupHolder.I().get(i3);
                s6iVar.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String().setText(i7iVar.e());
                if (TextUtils.isEmpty(i7iVar.c())) {
                    TextView subtitle = s6iVar.getSubtitle();
                    if (subtitle != null) {
                        subtitle.setVisibility(8);
                    }
                } else {
                    TextView subtitle2 = s6iVar.getSubtitle();
                    if (subtitle2 != null) {
                        subtitle2.setVisibility(0);
                    }
                    TextView subtitle3 = s6iVar.getSubtitle();
                    if (subtitle3 != null) {
                        subtitle3.setText(i7iVar.c());
                    }
                }
                ImageView arrow = s6iVar.getArrow();
                if (arrow != null) {
                    arrow.setVisibility(i7iVar.g() ? 0 : 8);
                }
                if (i7iVar.f() != 4) {
                    s6iVar.getItemView().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b6i
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Setting2Adapter.u(this.i, i7iVar, view);
                        }
                    });
                    COUISwitch cOUISwitch = s6iVar.getSwitch();
                    if (cOUISwitch != null) {
                        cOUISwitch.setVisibility(8);
                    }
                } else {
                    COUISwitch cOUISwitch2 = s6iVar.getSwitch();
                    if (cOUISwitch2 != null) {
                        cOUISwitch2.setVisibility(0);
                    }
                    COUISwitch cOUISwitch3 = s6iVar.getSwitch();
                    if (cOUISwitch3 != null) {
                        cOUISwitch3.setChecked(i7iVar.h());
                    }
                    COUISwitch cOUISwitch4 = s6iVar.getSwitch();
                    if (cOUISwitch4 != null) {
                        cOUISwitch4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.c6i
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                Setting2Adapter.v(this.i, i7iVar, compoundButton, z);
                            }
                        });
                    }
                }
                i3 = i4;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == -1) {
            View viewInflate = LayoutInflater.from(this.contextWeakReference.get()).inflate(R$layout.settings_header_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new SettingAdapterAccountHolder(viewInflate);
        }
        if (viewType != 1) {
            return new RecyclerView.ViewHolder(new View(parent.getContext())) { // from class: com.heytap.health.settings.me.settings2.Setting2Adapter.onCreateViewHolder.1
            };
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.settings_setting_item_group, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new SettingAdapterGroupHolder(viewInflate2);
    }

    public final void setOnItemClickListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }

    public final void w(List<? extends i7i> dataList) {
        this.groupList.clear();
        for (i7i i7iVar : dataList) {
            if (i7iVar.f() == 1) {
                this.groupList.add(new Pair<>(Integer.valueOf(i7iVar.f()), new ArrayList()));
            } else if (this.groupList.isEmpty()) {
                this.groupList.add(new Pair<>(Integer.valueOf(i7iVar.f()), CollectionsKt.mutableListOf(i7iVar)));
            } else {
                ((List) ((Pair) CollectionsKt.last((List) this.groupList)).component2()).add(i7iVar);
            }
        }
        Iterator<Pair<Integer, List<i7i>>> it = this.groupList.iterator();
        while (it.hasNext()) {
            if (it.next().component2().isEmpty()) {
                it.remove();
            }
        }
    }

    public final void x(@NotNull i7i item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = 0;
        for (Object obj : this.groupList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((List) ((Pair) obj).component2()).contains(item)) {
                notifyItemChanged(i);
            }
            i = i2;
        }
    }

    public final void y(@NotNull List<i7i> settingItems) {
        Intrinsics.checkNotNullParameter(settingItems, "settingItems");
        this.dataList.clear();
        this.dataList.addAll(settingItems);
        w(this.dataList);
        notifyDataSetChanged();
    }
}
