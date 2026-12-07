package com.heytap.sports.record.details;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.SkiFieldListFragment;
import com.heytap.sports.record.details.adapter.SkiFieldAdapter;
import com.heytap.sports.record.details.vm.HeaderMapCardViewModel;
import com.heytap.sports.record.merge.vm.SkiMergeViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kqi;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/record/details/SkiFieldListFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "Landroid/view/View;", "panelView", "", "initView", "(Landroid/view/View;)V", "", "Lcom/oplus/aiunit/vision/kqi;", "mList", "Ljava/util/List;", "Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter;", "mAdapter", "Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter;", "Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;", "mHeaderViewModel", "Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;", "Lcom/heytap/sports/record/merge/vm/SkiMergeViewModel;", "mSkiMergeViewModel", "Lcom/heytap/sports/record/merge/vm/SkiMergeViewModel;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SkiFieldListFragment extends COUIPanelFragment {

    @NotNull
    public static final String ARGUMENTS_KEY_FIELD_NAME = "field_name";

    @NotNull
    private static final String TAG = "SkiFieldListFragment";

    @Nullable
    private SkiFieldAdapter mAdapter;

    @Nullable
    private HeaderMapCardViewModel mHeaderViewModel;

    @NotNull
    private final List<kqi> mList = new ArrayList();

    @Nullable
    private SkiMergeViewModel mSkiMergeViewModel;
    public static final int $stable = 8;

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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$10$lambda$9(SkiFieldListFragment skiFieldListFragment, List list) {
        String string;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            f2b.c(TAG, "SkiField list:" + list);
            Bundle arguments = skiFieldListFragment.getArguments();
            if (arguments != null && (string = arguments.getString(ARGUMENTS_KEY_FIELD_NAME)) != null) {
                int size = list2.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    if (Intrinsics.areEqual(((kqi) list.get(i)).getName(), string)) {
                        SkiFieldAdapter skiFieldAdapter = skiFieldListFragment.mAdapter;
                        if (skiFieldAdapter != null) {
                            skiFieldAdapter.x(i);
                        }
                    } else {
                        i++;
                    }
                }
            }
            skiFieldListFragment.mList.clear();
            skiFieldListFragment.mList.addAll(list2);
            SkiFieldAdapter skiFieldAdapter2 = skiFieldListFragment.mAdapter;
            if (skiFieldAdapter2 != null) {
                skiFieldAdapter2.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6$lambda$5(SkiFieldListFragment skiFieldListFragment, View view) {
        SkiFieldAdapter skiFieldAdapter = skiFieldListFragment.mAdapter;
        if (skiFieldAdapter != null) {
            int selectedPosition = skiFieldAdapter.getSelectedPosition();
            f2b.o(TAG, "selected position:" + selectedPosition);
            kqi kqiVar = (selectedPosition < 0 || selectedPosition >= skiFieldListFragment.mList.size()) ? null : skiFieldListFragment.mList.get(selectedPosition);
            HeaderMapCardViewModel headerMapCardViewModel = skiFieldListFragment.mHeaderViewModel;
            if (headerMapCardViewModel != null) {
                headerMapCardViewModel.s(kqiVar);
            }
        }
        if (skiFieldListFragment.getParentFragment() instanceof COUIBottomSheetDialogFragment) {
            Fragment parentFragment = skiFieldListFragment.getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.coui.appcompat.panel.COUIBottomSheetDialogFragment");
            ((COUIBottomSheetDialogFragment) parentFragment).dismiss();
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        super.initView(panelView);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            f2b.o(TAG, "init HeaderMapCardViewModel");
            HeaderMapCardViewModel headerMapCardViewModel = (HeaderMapCardViewModel) ViewModelProviders.of(activity).get(HeaderMapCardViewModel.class);
            this.mHeaderViewModel = headerMapCardViewModel;
            if (headerMapCardViewModel != null) {
                headerMapCardViewModel.r(705);
            }
        }
        this.mSkiMergeViewModel = (SkiMergeViewModel) ViewModelProviders.of(this).get(SkiMergeViewModel.class);
        getToolbar().setVisibility(8);
        getDragView().setVisibility(8);
        if (panelView != null) {
            getLayoutInflater().inflate(R$layout.sports_skifield_list, (ViewGroup) panelView, true);
            COUIToolbar cOUIToolbar = (COUIToolbar) panelView.findViewById(R$id.lib_base_toolbar);
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(cOUIToolbar.getContext().getString(R$string.sports_record_detail_skifield_pannal_title));
                cOUIToolbar.setIsTitleCenterStyle(true);
            }
            RecyclerView recyclerView = (RecyclerView) panelView.findViewById(com.heytap.sports.R$id.sport_mode_recycle);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
                SkiFieldAdapter skiFieldAdapter = new SkiFieldAdapter(this.mList);
                this.mAdapter = skiFieldAdapter;
                recyclerView.setAdapter(skiFieldAdapter);
            }
            View viewFindViewById = panelView.findViewById(com.heytap.sports.R$id.confirm_button);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lqi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SkiFieldListFragment.initView$lambda$6$lambda$5(this.i, view);
                    }
                });
            }
        }
        SkiMergeViewModel skiMergeViewModel = this.mSkiMergeViewModel;
        if (skiMergeViewModel != null) {
            skiMergeViewModel.z().observe(requireActivity(), new b(new Function1() { // from class: com.oplus.aiunit.vision.mqi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkiFieldListFragment.initView$lambda$10$lambda$9(this.i, (List) obj);
                }
            }));
            skiMergeViewModel.B();
        }
    }
}
