package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watchface.business.creation.category.template.fragment.WidgetOptionSheetItem;
import com.heytap.health.watchface.business.creation.category.template.fragment.WidgetSlotOptionPanelFragment;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotOptionPanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "", "dismissSheet", "Landroid/view/View;", "panelView", "initView", "(Landroid/view/View;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetSlotBottomSheetDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetSlotBottomSheetDialogFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotOptionPanelFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,223:1\n256#2,2:224\n*S KotlinDebug\n*F\n+ 1 WidgetSlotBottomSheetDialogFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotOptionPanelFragment\n*L\n73#1:224,2\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetSlotOptionPanelFragment extends COUIPanelFragment {

    @NotNull
    private static final String ARG_ITEMS = "arg_items";

    @NotNull
    private static final String ARG_SLOT_ID = "arg_slot_id";

    @NotNull
    private static final String ARG_TITLE = "arg_title";
    private static final float DIALOG_MAX_HEIGHT = 420.0f;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotOptionPanelFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "slotId", "Ljava/util/ArrayList;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "Lkotlin/collections/ArrayList;", "items", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotOptionPanelFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotOptionPanelFragment;", "", "DIALOG_MAX_HEIGHT", UserInfo.SEX_FEMALE, "ARG_TITLE", "Ljava/lang/String;", "ARG_SLOT_ID", "ARG_ITEMS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.WidgetSlotOptionPanelFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WidgetSlotOptionPanelFragment a(@NotNull String title, @NotNull String slotId, @NotNull ArrayList<WidgetOptionSheetItem> items) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(slotId, "slotId");
            Intrinsics.checkNotNullParameter(items, "items");
            WidgetSlotOptionPanelFragment widgetSlotOptionPanelFragment = new WidgetSlotOptionPanelFragment();
            widgetSlotOptionPanelFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(WidgetSlotOptionPanelFragment.ARG_TITLE, title), TuplesKt.to(WidgetSlotOptionPanelFragment.ARG_SLOT_ID, slotId), TuplesKt.to(WidgetSlotOptionPanelFragment.ARG_ITEMS, items)));
            return widgetSlotOptionPanelFragment;
        }

        public Companion() {
        }
    }

    private final void dismissSheet() {
        Fragment parentFragment = getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(WidgetSlotOptionPanelFragment widgetSlotOptionPanelFragment, String str, WidgetOptionSheetItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Fragment parentFragment = widgetSlotOptionPanelFragment.getParentFragment();
        WidgetSlotBottomSheetDialogFragment widgetSlotBottomSheetDialogFragment = parentFragment instanceof WidgetSlotBottomSheetDialogFragment ? (WidgetSlotBottomSheetDialogFragment) parentFragment : null;
        if (widgetSlotBottomSheetDialogFragment != null) {
            widgetSlotBottomSheetDialogFragment.g0(str, item.getProviderId());
        }
        widgetSlotOptionPanelFragment.dismissSheet();
        return Unit.INSTANCE;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        super.initView(panelView);
        View dragView = getDragView();
        Intrinsics.checkNotNullExpressionValue(dragView, "getDragView(...)");
        dragView.setVisibility(0);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(ARG_TITLE) : null;
        if (string == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(ARG_SLOT_ID) : null;
        final String str = string2 != null ? string2 : "";
        Bundle arguments3 = getArguments();
        List<WidgetOptionSheetItem> parcelableArrayList = arguments3 != null ? arguments3.getParcelableArrayList(ARG_ITEMS) : null;
        if (parcelableArrayList == null) {
            parcelableArrayList = CollectionsKt.emptyList();
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(requireContext());
        int i = R$layout.watch_face_dialog_template_widget_options;
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) contentView, false);
        View contentView2 = getContentView();
        ViewGroup viewGroup = contentView2 instanceof ViewGroup ? (ViewGroup) contentView2 : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        ((TextView) viewInflate.findViewById(R$id.tv_widget_options_title)).setText(string);
        final int iA = oth.a(requireContext(), DIALOG_MAX_HEIGHT);
        View viewFindViewById = viewInflate.findViewById(R$id.rv_widget_options);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.WidgetSlotOptionPanelFragment.initView.1
            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void setMeasuredDimension(Rect childrenBounds, int wSpec, int hSpec) {
                Intrinsics.checkNotNullParameter(childrenBounds, "childrenBounds");
                super.setMeasuredDimension(childrenBounds, wSpec, View.MeasureSpec.makeMeasureSpec(iA, Integer.MIN_VALUE));
            }
        });
        WidgetOptionSheetAdapter widgetOptionSheetAdapter = new WidgetOptionSheetAdapter(new Function1() { // from class: com.oplus.aiunit.vision.upp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WidgetSlotOptionPanelFragment.initView$lambda$0(this.i, str, (WidgetOptionSheetItem) obj);
            }
        });
        widgetOptionSheetAdapter.submitList(parcelableArrayList);
        recyclerView.setAdapter(widgetOptionSheetAdapter);
        recyclerView.setItemAnimator(null);
    }
}
