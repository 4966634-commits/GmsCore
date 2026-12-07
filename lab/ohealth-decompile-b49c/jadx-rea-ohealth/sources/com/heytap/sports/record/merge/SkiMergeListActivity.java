package com.heytap.sports.record.merge;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.merge.SkiMergeListActivity;
import com.heytap.sports.record.merge.adapter.SkiMergeSelectAdapter;
import com.heytap.sports.record.merge.vm.SkiMergeViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.isn;
import com.oplus.aiunit.vision.pqc;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/heytap/sports/record/merge/SkiMergeListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "initView", "za", "ta", "E8", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "onDestroy", "Landroidx/appcompat/app/AlertDialog;", "Aa", "()Landroidx/appcompat/app/AlertDialog;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "mSelectedList", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter;", "k", "Lcom/heytap/sports/record/merge/adapter/SkiMergeSelectAdapter;", "mAdapter", "Lcom/coui/appcompat/checkbox/COUICheckBox;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/checkbox/COUICheckBox;", "mSelectAllCB", "Landroid/view/View;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/View;", "mCommitBT", "n", "mEmptyLayout", "Lcom/heytap/sports/record/merge/vm/SkiMergeViewModel;", "o", "Lcom/heytap/sports/record/merge/vm/SkiMergeViewModel;", "mViewModel", TtmlNode.TAG_P, "Landroidx/appcompat/app/AlertDialog;", "mLoadingDialog", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SkiMergeListActivity extends BaseActivity {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public List<? extends TrackMetadataStat> mSelectedList;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public RecyclerView mRecyclerView;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public SkiMergeSelectAdapter mAdapter;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public COUICheckBox mSelectAllCB;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public View mCommitBT;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public View mEmptyLayout;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public SkiMergeViewModel mViewModel;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mLoadingDialog;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/record/merge/SkiMergeListActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/OneTimeSport;", "data", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/OneTimeSport;)Landroid/content/Intent;", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.merge.SkiMergeListActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull OneTimeSport data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) SkiMergeListActivity.class);
            intent.putExtra("id", data.getClientDataId());
            intent.putExtra("startTime", data.getStartTimestamp());
            return intent;
        }

        public Companion() {
        }
    }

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

    private final void E8() {
        AlertDialog alertDialog = this.mLoadingDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        alertDialog.dismiss();
    }

    private final void initView() {
        setContentView(R$layout.sports_activity_ski_merge_list);
        View viewFindViewById = findViewById(R$id.root_layout);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById.findViewById(R$id.include_toolbar);
        if (cOUIToolbar != null) {
            initToolbar(this, cOUIToolbar, true);
            za();
        }
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewFindViewById.findViewById(R$id.record_list);
        if (cOUIRecyclerView != null) {
            this.mRecyclerView = cOUIRecyclerView;
            cOUIRecyclerView.setLayoutManager(new COUILinearLayoutManager(this));
            SkiMergeSelectAdapter skiMergeSelectAdapter = new SkiMergeSelectAdapter(new Function2() { // from class: com.oplus.aiunit.vision.nqi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkiMergeListActivity.wa(this.i, ((Boolean) obj).booleanValue(), (List) obj2);
                }
            });
            this.mAdapter = skiMergeSelectAdapter;
            cOUIRecyclerView.setAdapter(skiMergeSelectAdapter);
        }
        COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById.findViewById(R$id.select_all);
        if (cOUICheckBox != null) {
            this.mSelectAllCB = cOUICheckBox;
            cOUICheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.oqi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SkiMergeListActivity.xa(this.i, view);
                }
            });
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewFindViewById.findViewById(R$id.merge_commit_btn);
        this.mCommitBT = appCompatTextView;
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pqi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SkiMergeListActivity.ya(this.i, view);
            }
        });
        this.mEmptyLayout = viewFindViewById.findViewById(R$id.empty_layout);
    }

    private final void ta() {
        final SkiMergeViewModel skiMergeViewModel = (SkiMergeViewModel) ViewModelProviders.of(this).get(SkiMergeViewModel.class);
        this.mViewModel = skiMergeViewModel;
        skiMergeViewModel.w().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.qqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkiMergeListActivity.ua(this.i, (List) obj);
            }
        }));
        skiMergeViewModel.x().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.rqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkiMergeListActivity.va(skiMergeViewModel, this, (Integer) obj);
            }
        }));
        skiMergeViewModel.C(getIntent().getLongExtra("startTime", System.currentTimeMillis()));
    }

    public static final Unit ua(SkiMergeListActivity skiMergeListActivity, List list) {
        if (list == null || list.size() <= 1) {
            RecyclerView recyclerView = skiMergeListActivity.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            COUICheckBox cOUICheckBox = skiMergeListActivity.mSelectAllCB;
            if (cOUICheckBox != null) {
                cOUICheckBox.setVisibility(8);
            }
            View view = skiMergeListActivity.mEmptyLayout;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            SkiMergeSelectAdapter skiMergeSelectAdapter = skiMergeListActivity.mAdapter;
            if (skiMergeSelectAdapter != null) {
                skiMergeSelectAdapter.u(skiMergeListActivity.getIntent().getStringExtra("id"), list);
            }
            RecyclerView recyclerView2 = skiMergeListActivity.mRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            COUICheckBox cOUICheckBox2 = skiMergeListActivity.mSelectAllCB;
            if (cOUICheckBox2 != null) {
                cOUICheckBox2.setVisibility(0);
            }
            View view2 = skiMergeListActivity.mEmptyLayout;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit va(SkiMergeViewModel skiMergeViewModel, SkiMergeListActivity skiMergeListActivity, Integer num) {
        f2b.o("SkiMergeListActivity", "merge code:" + num);
        if (num != null && num.intValue() == 0) {
            pqc.a().c("moduleid", 1);
            isn.a().c(skiMergeViewModel.y());
            skiMergeListActivity.setResult(-1);
            skiMergeListActivity.finish();
        } else if (num != null && num.intValue() == 1) {
            f2b.o("SkiMergeListActivity", "merge fail time overlap");
            iin.e(skiMergeListActivity.getString(R$string.sports_record_detail_merge_list_time_overlap));
            skiMergeListActivity.E8();
        } else if (num != null && num.intValue() == -1) {
            f2b.o("SkiMergeListActivity", "merge fail");
            skiMergeListActivity.E8();
        }
        return Unit.INSTANCE;
    }

    public static final Unit wa(SkiMergeListActivity skiMergeListActivity, boolean z, List selectedList) {
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        skiMergeListActivity.mSelectedList = selectedList;
        skiMergeListActivity.za();
        COUICheckBox cOUICheckBox = skiMergeListActivity.mSelectAllCB;
        if (cOUICheckBox != null) {
            cOUICheckBox.setChecked(z);
        }
        View view = skiMergeListActivity.mCommitBT;
        if (view != null) {
            view.setVisibility(selectedList.size() > 1 ? 0 : 4);
        }
        return Unit.INSTANCE;
    }

    public static final void xa(SkiMergeListActivity skiMergeListActivity, View view) {
        SkiMergeSelectAdapter skiMergeSelectAdapter;
        if (!(view instanceof COUICheckBox) || (skiMergeSelectAdapter = skiMergeListActivity.mAdapter) == null) {
            return;
        }
        skiMergeSelectAdapter.t(((COUICheckBox) view).isChecked());
    }

    public static final void ya(SkiMergeListActivity skiMergeListActivity, View view) {
        List<? extends TrackMetadataStat> list = skiMergeListActivity.mSelectedList;
        if (list != null) {
            skiMergeListActivity.mLoadingDialog = skiMergeListActivity.Aa();
            SkiMergeViewModel skiMergeViewModel = skiMergeListActivity.mViewModel;
            if (skiMergeViewModel != null) {
                skiMergeViewModel.A(list);
            }
        }
    }

    private final void za() {
        List<? extends TrackMetadataStat> list = this.mSelectedList;
        int size = list != null ? list.size() : 0;
        setTitle(size > 0 ? getResources().getQuantityString(R$plurals.sports_record_detail_merge_list_selected_title, size, Integer.valueOf(size)) : getString(R$string.sports_record_detail_merge_list_noselected_title));
    }

    public final AlertDialog Aa() {
        return new COUIAlertDialogBuilder(this).setView(R$layout.sports_dialog_ski_merging).show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initView();
        ta();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SkiMergeSelectAdapter skiMergeSelectAdapter = this.mAdapter;
        if (skiMergeSelectAdapter != null) {
            skiMergeSelectAdapter.z();
        }
    }
}
