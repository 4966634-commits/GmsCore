package com.heytap.health.cervical_vertebra.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CervicalSpine;
import com.heytap.health.cervical_vertebra.ui.CervicalSpineListActivity;
import com.heytap.health.cervical_vertebra.viewmodel.CervicalSpineViewModel;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervical_vertebra/CervicalSpineListActivity")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0015¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", Constants.JS_ACTION_ON_RESUME, "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "mCervicalSpineTitle", "j", "mCervicalSpineDesc", "Landroidx/recyclerview/widget/COUIRecyclerView;", "k", "Landroidx/recyclerview/widget/COUIRecyclerView;", "mCervicalSpineList", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/button/COUIButton;", "mCervicalSpinePlay", "Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalSpineViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalSpineViewModel;", "mCervicalSpineViewModel", "Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewAdapter;", "n", "Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewAdapter;", "mCervicalSpineAdapter", "CervicalSpineViewAdapter", "CervicalSpineViewHolder", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalSpineListActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public TextView mCervicalSpineTitle;

    /* renamed from: j, reason: from kotlin metadata */
    public TextView mCervicalSpineDesc;

    /* renamed from: k, reason: from kotlin metadata */
    public COUIRecyclerView mCervicalSpineList;

    /* renamed from: l, reason: from kotlin metadata */
    public COUIButton mCervicalSpinePlay;

    /* renamed from: m, reason: from kotlin metadata */
    public CervicalSpineViewModel mCervicalSpineViewModel;

    /* renamed from: n, reason: from kotlin metadata */
    public CervicalSpineViewAdapter mCervicalSpineAdapter;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewHolder;", "holder", "position", "", "u", "(Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewHolder;I)V", "getItemCount", "()I", "", "Lcom/heytap/health/cervical_vertebra/bean/CervicalSpine;", "newData", "x", "(Ljava/util/List;)V", "t", "()Lcom/heytap/health/cervical_vertebra/bean/CervicalSpine;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "mDatas", "j", "I", "mClickPosition", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CervicalSpineViewAdapter extends RecyclerView.Adapter<CervicalSpineViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<CervicalSpine> mDatas = new ArrayList();

        /* renamed from: j, reason: from kotlin metadata */
        public int mClickPosition;

        public static final void v(int i, CervicalSpineViewAdapter cervicalSpineViewAdapter, View view) {
            l33.INSTANCE.b("click position: " + i + ", mClickPosition: " + cervicalSpineViewAdapter.mClickPosition);
            if (cervicalSpineViewAdapter.mClickPosition != i) {
                cervicalSpineViewAdapter.mClickPosition = i;
                cervicalSpineViewAdapter.notifyDataSetChanged();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.mDatas.size();
        }

        @Nullable
        public CervicalSpine t() {
            if (bwa.a(this.mDatas) || this.mClickPosition >= this.mDatas.size()) {
                return null;
            }
            return this.mDatas.get(this.mClickPosition);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull CervicalSpineViewHolder holder, final int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Context context = holder.itemView.getContext();
            holder.getTitle().setText(context.getString(this.mDatas.get(position).getTitle()));
            holder.getDesc().setText(context.getString(this.mDatas.get(position).getDesc()));
            holder.getCheck().setChecked(position == this.mClickPosition);
            holder.getCheck().setClickable(false);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.c33
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CervicalSpineListActivity.CervicalSpineViewAdapter.v(position, this, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public CervicalSpineViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_cervical_vertebrae_spine_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new CervicalSpineViewHolder(viewInflate);
        }

        public final void x(@NotNull List<CervicalSpine> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            this.mDatas.clear();
            this.mDatas.addAll(newData);
            notifyDataSetChanged();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CervicalSpineListActivity$CervicalSpineViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "j", "H", DBHealthReviewPlan.DESC, "Landroid/widget/RadioButton;", "k", "Landroid/widget/RadioButton;", "G", "()Landroid/widget/RadioButton;", "check", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CervicalSpineViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView title;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView desc;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final RadioButton check;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CervicalSpineViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.item_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.desc = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.item_check);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.check = (RadioButton) viewFindViewById3;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final RadioButton getCheck() {
            return this.check;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getDesc() {
            return this.desc;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTitle() {
            return this.title;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        cOUIToolbar.setTitle("");
        initToolbar(this, cOUIToolbar, true);
        View viewFindViewById = findViewById(R$id.calibration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.mCervicalSpineTitle = textView;
        CervicalSpineViewModel cervicalSpineViewModel = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineTitle");
            textView = null;
        }
        textView.setText(getString(R$string.cervical_spine));
        View viewFindViewById2 = findViewById(R$id.calibration_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.mCervicalSpineDesc = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineDesc");
            textView2 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s\n%s", Arrays.copyOf(new Object[]{getString(R$string.cervical_spine_desc), getString(R$string.cervical_spine_desc1)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
        View viewFindViewById3 = findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewFindViewById3;
        this.mCervicalSpineList = cOUIRecyclerView;
        if (cOUIRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineList");
            cOUIRecyclerView = null;
        }
        cOUIRecyclerView.setOverScrollEnable(false);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        CervicalSpineViewAdapter cervicalSpineViewAdapter = new CervicalSpineViewAdapter();
        this.mCervicalSpineAdapter = cervicalSpineViewAdapter;
        cOUIRecyclerView.setAdapter(cervicalSpineViewAdapter);
        View viewFindViewById4 = findViewById(R$id.cervical_spine_play);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        COUIButton cOUIButton = (COUIButton) viewFindViewById4;
        this.mCervicalSpinePlay = cOUIButton;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpinePlay");
            cOUIButton = null;
        }
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CervicalSpineListActivity.ra(this.i, view);
            }
        });
        CervicalSpineViewModel cervicalSpineViewModel2 = this.mCervicalSpineViewModel;
        if (cervicalSpineViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineViewModel");
            cervicalSpineViewModel2 = null;
        }
        if (cervicalSpineViewModel2.r()) {
            return;
        }
        final COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) findViewById(R$id.progress_bar_cervical_spine_list);
        cOUIInstallLoadProgress.setVisibility(0);
        COUIButton cOUIButton2 = this.mCervicalSpinePlay;
        if (cOUIButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpinePlay");
            cOUIButton2 = null;
        }
        cOUIButton2.setVisibility(4);
        CervicalSpineViewModel cervicalSpineViewModel3 = this.mCervicalSpineViewModel;
        if (cervicalSpineViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineViewModel");
        } else {
            cervicalSpineViewModel = cervicalSpineViewModel3;
        }
        cervicalSpineViewModel.p().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.b33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CervicalSpineListActivity.sa(cOUIInstallLoadProgress, this, (Float) obj);
            }
        }));
    }

    public static final void ra(CervicalSpineListActivity cervicalSpineListActivity, View view) {
        CervicalSpineViewAdapter cervicalSpineViewAdapter = cervicalSpineListActivity.mCervicalSpineAdapter;
        if (cervicalSpineViewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineAdapter");
            cervicalSpineViewAdapter = null;
        }
        CervicalSpine cervicalSpineT = cervicalSpineViewAdapter.t();
        if (cervicalSpineT == null) {
            iin.e(cervicalSpineListActivity.getString(R$string.cervical_certebra_video_not_find));
            return;
        }
        Intent intent = new Intent(cervicalSpineListActivity, (Class<?>) CervicalSpinePlayActivity.class);
        intent.putExtra("cervical_spine", cervicalSpineT);
        cervicalSpineListActivity.startActivity(intent, null);
    }

    public static final Unit sa(COUIInstallLoadProgress cOUIInstallLoadProgress, CervicalSpineListActivity cervicalSpineListActivity, Float f) {
        if (f.floatValue() < 100.0f) {
            Intrinsics.checkNotNull(f);
            int iRoundToInt = MathKt.roundToInt(f.floatValue());
            cOUIInstallLoadProgress.setProgress(iRoundToInt);
            cOUIInstallLoadProgress.setText(iRoundToInt + "%");
        } else {
            cOUIInstallLoadProgress.setVisibility(8);
            COUIButton cOUIButton = cervicalSpineListActivity.mCervicalSpinePlay;
            if (cOUIButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpinePlay");
                cOUIButton = null;
            }
            cOUIButton.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ta(CervicalSpineListActivity cervicalSpineListActivity, List list) {
        CervicalSpineViewAdapter cervicalSpineViewAdapter = cervicalSpineListActivity.mCervicalSpineAdapter;
        if (cervicalSpineViewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineAdapter");
            cervicalSpineViewAdapter = null;
        }
        Intrinsics.checkNotNull(list);
        cervicalSpineViewAdapter.x(list);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"AutoDispose"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        setContentView(R$layout.activity_cervical_spine_list);
        this.mCervicalSpineViewModel = (CervicalSpineViewModel) ViewModelProviders.of(this).get(CervicalSpineViewModel.class);
        initView();
        CervicalSpineViewModel cervicalSpineViewModel = this.mCervicalSpineViewModel;
        if (cervicalSpineViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpineViewModel");
            cervicalSpineViewModel = null;
        }
        cervicalSpineViewModel.o().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.z23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CervicalSpineListActivity.ta(this.i, (List) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332 && !bt.j().c("MainActivity")) {
            u1.c().a("/app/MainActivity").navigation();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pqc.d().c("moduleid", -1);
    }
}
