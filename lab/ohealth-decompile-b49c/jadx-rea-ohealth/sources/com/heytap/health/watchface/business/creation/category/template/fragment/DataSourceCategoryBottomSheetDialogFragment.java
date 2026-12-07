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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategoryBottomSheetDialogFragment;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "categoryId", "g0", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DataSourceCategoryBottomSheetDialogFragment extends COUIBottomSheetDialogFragment {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategoryBottomSheetDialogFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "Ljava/util/ArrayList;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetItem;", "Lkotlin/collections/ArrayList;", "items", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategoryBottomSheetDialogFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/util/ArrayList;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategoryBottomSheetDialogFragment;", "REQUEST_KEY_DATA_SOURCE_CATEGORY", "Ljava/lang/String;", "KEY_CATEGORY_ID", "TAG", "ARG_TITLE", "ARG_ITEMS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.DataSourceCategoryBottomSheetDialogFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DataSourceCategoryBottomSheetDialogFragment a(@NotNull String title, @NotNull ArrayList<DataSourceCategorySheetItem> items) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            DataSourceCategoryBottomSheetDialogFragment dataSourceCategoryBottomSheetDialogFragment = new DataSourceCategoryBottomSheetDialogFragment();
            dataSourceCategoryBottomSheetDialogFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("arg_title", title), TuplesKt.to("arg_items", items)));
            return dataSourceCategoryBottomSheetDialogFragment;
        }

        public Companion() {
        }
    }

    public final void g0(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        getParentFragmentManager().setFragmentResult("request_key_data_source_category", BundleKt.bundleOf(TuplesKt.to("key_category_id", categoryId)));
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
        List parcelableArrayList = arguments2 != null ? arguments2.getParcelableArrayList("arg_items") : null;
        if (parcelableArrayList == null) {
            parcelableArrayList = CollectionsKt.emptyList();
        }
        setIsHandlePanel(true);
        setSkipCollapsed(true);
        setIsShowInMaxHeight(false);
        setMainPanelFragment(DataSourceCategoryPanelFragment.INSTANCE.a(string, new ArrayList<>(parcelableArrayList)));
    }
}
