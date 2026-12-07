package com.heytap.sports.record.list;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.sport.R$string;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.list.SportModeSelectPanelFrag;
import com.heytap.sports.record.list.adapter.SportModeAdapter;
import com.heytap.sports.record.list.bean.SportModeSelectNode;
import com.heytap.sports.record.list.vm.SportTypeSelectViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016R\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/record/list/SportModeSelectPanelFrag;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "selectMode", "", "itemNode", "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "(ILcom/heytap/sports/record/list/bean/SportModeSelectNode;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mSelectMode", "Ljava/lang/Integer;", "mAllItemNode", "sportTypeChangeLiveData", "Landroidx/lifecycle/MutableLiveData;", "sportModeAdapter", "Lcom/heytap/sports/record/list/adapter/SportModeAdapter;", "setItemList", "", "onAttach", "context", "Landroid/content/Context;", "initView", "panelView", "Landroid/view/View;", "onDestroy", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportModeSelectPanelFrag extends COUIPanelFragment {
    public static final int $stable = 8;

    @NotNull
    private final String TAG;

    @Nullable
    private SportModeSelectNode mAllItemNode;

    @Nullable
    private Integer mSelectMode;

    @Nullable
    private SportModeAdapter sportModeAdapter;

    @Nullable
    private MutableLiveData<Integer> sportTypeChangeLiveData;

    public SportModeSelectPanelFrag() {
        this.TAG = "SportModeSelectPanelFrag";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8$lambda$7$lambda$6(SportModeSelectPanelFrag sportModeSelectPanelFrag, SportModeSelectNode sportNode) {
        Intrinsics.checkNotNullParameter(sportNode, "sportNode");
        f2b.c(sportModeSelectPanelFrag.TAG, "clickItem sportType:" + sportNode.getType() + ", sportName:" + sportNode.getName());
        pqc.a().a("moduleid", sportNode.getName()).a("element", 2).b();
        SportModeSelectNode inner = sportNode.getInner();
        if (inner != null) {
            Integer num = sportModeSelectPanelFrag.mSelectMode;
            Intrinsics.checkNotNull(num);
            SportModeSelectNode sportModeSelectNodeFindCurrentLevelNode = inner.findCurrentLevelNode(num.intValue());
            int type = sportModeSelectNodeFindCurrentLevelNode != null ? sportModeSelectNodeFindCurrentLevelNode.getType() : inner.getType();
            SportModeAdapter sportModeAdapter = sportModeSelectPanelFrag.sportModeAdapter;
            if (sportModeAdapter != null) {
                sportModeAdapter.w(inner, Integer.valueOf(type));
            }
        } else {
            MutableLiveData<Integer> mutableLiveData = sportModeSelectPanelFrag.sportTypeChangeLiveData;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(Integer.valueOf(sportNode.getType()));
            }
            Fragment parentFragment = sportModeSelectPanelFrag.getParentFragment();
            if (parentFragment != null && (parentFragment instanceof COUIBottomSheetDialogFragment)) {
                f2b.c(sportModeSelectPanelFrag.TAG, "SportModeChangeLiveDate() sportTypeChange dismissDialog");
                ((COUIBottomSheetDialogFragment) parentFragment).dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    private final void setItemList(int selectMode, SportModeSelectNode itemNode) {
        this.mAllItemNode = itemNode;
        if (getArguments() == null) {
            setArguments(new Bundle());
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putInt("selectMode", selectMode);
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.putSerializable("itemList", this.mAllItemNode);
            }
        }
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    @Override // com.coui.appcompat.panel.COUIPanelFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initView(@Nullable View panelView) {
        View viewInflate;
        getToolbar().setVisibility(8);
        getDragView().setVisibility(8);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
            int i = R$layout.sports_sport_mode_list;
            Intrinsics.checkNotNull(panelView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) panelView, false);
            if (viewInflate != null) {
                COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(R$id.lib_base_toolbar);
                if (cOUIToolbar != null) {
                    cOUIToolbar.setTitle(cOUIToolbar.getContext().getString(R$string.fit_sport_mode_select));
                    cOUIToolbar.setIsTitleCenterStyle(true);
                }
                SportModeSelectNode sportModeSelectNode = this.mAllItemNode;
                if (sportModeSelectNode != null) {
                    Integer num = this.mSelectMode;
                    Intrinsics.checkNotNull(num);
                    SportModeSelectNode sportModeSelectNodeFindCurrentLevelNode = sportModeSelectNode.findCurrentLevelNode(num.intValue());
                    int type = sportModeSelectNodeFindCurrentLevelNode != null ? sportModeSelectNodeFindCurrentLevelNode.getType() : -2;
                    RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.heytap.sports.R$id.sport_mode_recycle);
                    if (recyclerView != null) {
                        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
                        SportModeSelectNode sportModeSelectNode2 = this.mAllItemNode;
                        Intrinsics.checkNotNull(sportModeSelectNode2);
                        SportModeAdapter sportModeAdapter = new SportModeAdapter(sportModeSelectNode2, Integer.valueOf(type), new Function1() { // from class: com.oplus.aiunit.vision.dfk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SportModeSelectPanelFrag.initView$lambda$8$lambda$7$lambda$6(this.i, (SportModeSelectNode) obj);
                            }
                        });
                        this.sportModeAdapter = sportModeAdapter;
                        recyclerView.setAdapter(sportModeAdapter);
                    }
                }
            } else {
                viewInflate = null;
            }
        }
        ViewGroup viewGroup = panelView instanceof ViewGroup ? (ViewGroup) panelView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.mAllItemNode == null || this.mSelectMode == null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("itemList") : null;
            SportModeSelectNode sportModeSelectNode = serializable instanceof SportModeSelectNode ? (SportModeSelectNode) serializable : null;
            if (sportModeSelectNode != null) {
                this.mAllItemNode = sportModeSelectNode;
            }
            Bundle arguments2 = getArguments();
            this.mSelectMode = arguments2 != null ? Integer.valueOf(arguments2.getInt("selectMode", -2)) : null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.sportTypeChangeLiveData = ((SportTypeSelectViewModel) ViewModelProviders.of(activity).get(SportTypeSelectViewModel.class)).o();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.sportTypeChangeLiveData = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SportModeSelectPanelFrag(int i, @NotNull SportModeSelectNode itemNode) {
        this();
        Intrinsics.checkNotNullParameter(itemNode, "itemNode");
        setItemList(i, itemNode);
    }
}
