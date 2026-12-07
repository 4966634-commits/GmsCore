package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotBottomSheetDialogFragment;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "slotId", "", "providerId", "g0", "(Ljava/lang/String;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WidgetSlotBottomSheetDialogFragment extends COUIBottomSheetDialogFragment {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotBottomSheetDialogFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "slotId", "Ljava/util/ArrayList;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetOptionSheetItem;", "Lkotlin/collections/ArrayList;", "items", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotBottomSheetDialogFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/WidgetSlotBottomSheetDialogFragment;", "REQUEST_KEY_WIDGET_OPTION", "Ljava/lang/String;", "KEY_SLOT_ID", "KEY_PROVIDER_ID", "ARG_TITLE", "ARG_SLOT_ID", "ARG_ITEMS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.WidgetSlotBottomSheetDialogFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WidgetSlotBottomSheetDialogFragment a(@NotNull String title, @NotNull String slotId, @NotNull ArrayList<WidgetOptionSheetItem> items) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(slotId, "slotId");
            Intrinsics.checkNotNullParameter(items, "items");
            WidgetSlotBottomSheetDialogFragment widgetSlotBottomSheetDialogFragment = new WidgetSlotBottomSheetDialogFragment();
            widgetSlotBottomSheetDialogFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("arg_title", title), TuplesKt.to("arg_slot_id", slotId), TuplesKt.to("arg_items", items)));
            return widgetSlotBottomSheetDialogFragment;
        }

        public Companion() {
        }
    }

    public final void g0(@NotNull String slotId, int providerId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        getParentFragmentManager().setFragmentResult("request_key_widget_option", BundleKt.bundleOf(TuplesKt.to("key_slot_id", slotId), TuplesKt.to("key_provider_id", Integer.valueOf(providerId))));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("arg_title") : null;
        if (string == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("arg_slot_id") : null;
        String str = string2 != null ? string2 : "";
        Bundle arguments3 = getArguments();
        List parcelableArrayList = arguments3 != null ? arguments3.getParcelableArrayList("arg_items") : null;
        if (parcelableArrayList == null) {
            parcelableArrayList = CollectionsKt.emptyList();
        }
        setIsHandlePanel(true);
        setIsShowInMaxHeight(false);
        setSkipCollapsed(true);
        setMainPanelFragment(WidgetSlotOptionPanelFragment.INSTANCE.a(string, str, new ArrayList<>(parcelableArrayList)));
    }
}
