package com.heytap.sporthealth.blib.weiget.share;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.R$string;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.weiget.share.SportDataSelectView;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 D2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002EFB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0007J\u001b\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010.\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0015R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00100R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00100¨\u0006G"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView;", "Landroid/widget/FrameLayout;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "list", "f", "(Ljava/util/List;)V", "Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView$OnItemClickStatusListener;", "onViewClickListener", "setOnViewClickListener", "(Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView$OnItemClickStatusListener;)V", "Landroid/view/View;", "childView", "itemData", "onItemClicked", "(Landroid/view/View;Ljava/lang/Object;)V", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recyclerView", "Lcom/coui/appcompat/button/COUIButton;", "j", "Lcom/coui/appcompat/button/COUIButton;", "getCancel", "()Lcom/coui/appcompat/button/COUIButton;", "setCancel", "(Lcom/coui/appcompat/button/COUIButton;)V", "cancel", "k", "getConfirm", "setConfirm", "confirm", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "dataTypeList", "Lcom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter;", "getAdapter", "()Lcom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter;", "setAdapter", "(Lcom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter;)V", "adapter", "n", "Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView$OnItemClickStatusListener;", "getClickListener", "()Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView$OnItemClickStatusListener;", "setClickListener", "clickListener", "o", "currentDataTypeList", TtmlNode.TAG_P, "originSelectDataTypeList", "q", "Companion", "OnItemClickStatusListener", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportDataSelectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportDataSelectView.kt\ncom/heytap/sporthealth/blib/weiget/share/SportDataSelectView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n1761#2,3:123\n*S KotlinDebug\n*F\n+ 1 SportDataSelectView.kt\ncom/heytap/sporthealth/blib/weiget/share/SportDataSelectView\n*L\n80#1:123,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SportDataSelectView extends FrameLayout implements OnViewClickListener<Object> {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerView;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public COUIButton cancel;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public COUIButton confirm;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<DataType> dataTypeList;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public SportShareOptionAdapter adapter;

    /* renamed from: n, reason: from kotlin metadata */
    public OnItemClickStatusListener<Object> clickListener;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<DataType> currentDataTypeList;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final List<DataType> originSelectDataTypeList;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView$OnItemClickStatusListener;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroid/view/View;", "view", "itemData", "", "itemStatus", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;Ljava/lang/Object;I)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemClickStatusListener<T> {
        void a(@NotNull View view, @Nullable Object itemData, int itemStatus);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportDataSelectView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataTypeList = new ArrayList();
        this.currentDataTypeList = new ArrayList();
        this.originSelectDataTypeList = new ArrayList();
        c(context);
    }

    @SuppressLint({"MissingInflatedId"})
    private final void c(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.lib_ui_share_data_list, this);
        this.recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recycler_card_data);
        this.cancel = (COUIButton) viewInflate.findViewById(R$id.btn_cancel);
        this.confirm = (COUIButton) viewInflate.findViewById(R$id.btn_confirm);
        this.adapter = new SportShareOptionAdapter(this.dataTypeList, this);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(context, 2));
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        COUIButton cOUIButton = this.cancel;
        Intrinsics.checkNotNull(cOUIButton);
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w6k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportDataSelectView.d(viewInflate, this, view);
            }
        });
        COUIButton cOUIButton2 = this.confirm;
        Intrinsics.checkNotNull(cOUIButton2);
        cOUIButton2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x6k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportDataSelectView.e(this.i, viewInflate, view);
            }
        });
    }

    public static final void d(View view, SportDataSelectView sportDataSelectView, View view2) {
        boolean z;
        view.setVisibility(8);
        OnItemClickStatusListener<Object> clickListener = sportDataSelectView.getClickListener();
        Intrinsics.checkNotNull(view);
        clickListener.a(view, sportDataSelectView.originSelectDataTypeList, 0);
        for (DataType dataType : sportDataSelectView.dataTypeList) {
            List<DataType> list = sportDataSelectView.originSelectDataTypeList;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((DataType) it.next()).getName(), dataType.getName())) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            dataType.i(z);
        }
    }

    public static final void e(SportDataSelectView sportDataSelectView, View view, View view2) {
        if (sportDataSelectView.currentDataTypeList.size() < 3) {
            iin.e(w0h.j(R$string.lib_ui_select_three_data));
            return;
        }
        if (sportDataSelectView.currentDataTypeList.size() != 3) {
            iin.e(w0h.j(R$string.lib_ui_select_more_three_data));
            return;
        }
        OnItemClickStatusListener<Object> clickListener = sportDataSelectView.getClickListener();
        Intrinsics.checkNotNull(view);
        clickListener.a(view, sportDataSelectView.currentDataTypeList, 2);
        view.setVisibility(8);
    }

    public final void f(@NotNull List<DataType> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.currentDataTypeList.clear();
        this.dataTypeList.clear();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!list.get(i).getStable()) {
                this.dataTypeList.add(list.get(i));
                if (list.get(i).getSelected()) {
                    this.currentDataTypeList.add(list.get(i));
                }
            }
        }
        this.originSelectDataTypeList.clear();
        this.originSelectDataTypeList.addAll(this.currentDataTypeList);
        SportShareOptionAdapter sportShareOptionAdapter = this.adapter;
        if (sportShareOptionAdapter != null) {
            sportShareOptionAdapter.w(this.dataTypeList);
        }
    }

    @Nullable
    public final SportShareOptionAdapter getAdapter() {
        return this.adapter;
    }

    @Nullable
    public final COUIButton getCancel() {
        return this.cancel;
    }

    @NotNull
    public final OnItemClickStatusListener<Object> getClickListener() {
        OnItemClickStatusListener<Object> onItemClickStatusListener = this.clickListener;
        if (onItemClickStatusListener != null) {
            return onItemClickStatusListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clickListener");
        return null;
    }

    @Nullable
    public final COUIButton getConfirm() {
        return this.confirm;
    }

    @Nullable
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    public void onItemClicked(@Nullable View childView, @Nullable Object itemData) {
        Intrinsics.checkNotNull(itemData, "null cannot be cast to non-null type com.heytap.sporthealth.blib.weiget.share.vb.DataType");
        DataType dataType = (DataType) itemData;
        if (dataType.getSelected()) {
            this.currentDataTypeList.add(itemData);
        } else if (this.currentDataTypeList.contains(itemData)) {
            this.currentDataTypeList.remove(itemData);
        }
        int size = this.dataTypeList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (Intrinsics.areEqual(this.dataTypeList.get(i).getName(), dataType.getName())) {
                this.dataTypeList.set(i, itemData);
                break;
            }
            i++;
        }
        SportShareOptionAdapter sportShareOptionAdapter = this.adapter;
        if (sportShareOptionAdapter != null) {
            Intrinsics.checkNotNull(sportShareOptionAdapter);
            sportShareOptionAdapter.w(this.dataTypeList);
        }
        if (this.currentDataTypeList.size() > 3) {
            iin.e(w0h.j(R$string.lib_ui_select_more_three_data));
            return;
        }
        OnItemClickStatusListener<Object> clickListener = getClickListener();
        Intrinsics.checkNotNull(childView);
        clickListener.a(childView, this.currentDataTypeList, 1);
    }

    public final void setAdapter(@Nullable SportShareOptionAdapter sportShareOptionAdapter) {
        this.adapter = sportShareOptionAdapter;
    }

    public final void setCancel(@Nullable COUIButton cOUIButton) {
        this.cancel = cOUIButton;
    }

    public final void setClickListener(@NotNull OnItemClickStatusListener<Object> onItemClickStatusListener) {
        Intrinsics.checkNotNullParameter(onItemClickStatusListener, "<set-?>");
        this.clickListener = onItemClickStatusListener;
    }

    public final void setConfirm(@Nullable COUIButton cOUIButton) {
        this.confirm = cOUIButton;
    }

    public final void setOnViewClickListener(@NotNull OnItemClickStatusListener<Object> onViewClickListener) {
        Intrinsics.checkNotNullParameter(onViewClickListener, "onViewClickListener");
        setClickListener(onViewClickListener);
    }

    public final void setRecyclerView(@Nullable RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportDataSelectView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataTypeList = new ArrayList();
        this.currentDataTypeList = new ArrayList();
        this.originSelectDataTypeList = new ArrayList();
        c(context);
    }
}
