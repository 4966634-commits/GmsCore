package com.heytap.health.heartrate.ui.card;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.adapter.AtrialFibrilWarnAdapter;
import com.heytap.health.heartrate.ui.card.AtrialFibrilWarnCard;
import com.heytap.health.heartrate.viewmodel.AtrialFibrilWarnViewModel;
import com.oplus.aiunit.vision.oq0;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "", "ssoid", "", "setViewModelSsoid", "(Ljava/lang/String;)V", "", "dayStartTime", "d", "(J)V", "startTime", "endTime", "e", "(JJ)V", "", "Lcom/heytap/databaseengine/model/atrialfibril/AtrialFibrilWarn;", "dataList", "Ljava/util/ArrayList;", "Lcom/heytap/health/heartrate/ui/adapter/AtrialFibrilWarnAdapter$a;", "Lkotlin/collections/ArrayList;", "c", "(Ljava/util/List;)Ljava/util/ArrayList;", "Lcom/heytap/health/heartrate/viewmodel/AtrialFibrilWarnViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/heartrate/viewmodel/AtrialFibrilWarnViewModel;", "viewModel", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvTitle", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/heartrate/ui/adapter/AtrialFibrilWarnAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/heartrate/ui/adapter/AtrialFibrilWarnAdapter;", "adapter", "Lcom/heytap/health/healthbase/util/HealthFrgType;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/healthbase/util/HealthFrgType;", "getHealthFrgType", "()Lcom/heytap/health/healthbase/util/HealthFrgType;", "setHealthFrgType", "(Lcom/heytap/health/healthbase/util/HealthFrgType;)V", "healthFrgType", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/oq0;", "n", "Landroidx/lifecycle/Observer;", "dataObserver", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AtrialFibrilWarnCard extends LinearLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AtrialFibrilWarnViewModel viewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public RecyclerView recyclerView;

    /* renamed from: l, reason: from kotlin metadata */
    public AtrialFibrilWarnAdapter adapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public HealthFrgType healthFrgType;

    /* renamed from: n, reason: from kotlin metadata */
    @SuppressLint({"NotifyDataSetChanged"})
    @NotNull
    public final Observer<oq0> dataObserver;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HealthFrgType.values().length];
            try {
                iArr[HealthFrgType.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HealthFrgType.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HealthFrgType.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AtrialFibrilWarnCard(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.healthFrgType = HealthFrgType.DAY;
        Observer<oq0> observer = new Observer() { // from class: com.oplus.aiunit.vision.nq0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AtrialFibrilWarnCard.b(this.i, context, (oq0) obj);
            }
        };
        this.dataObserver = observer;
        View.inflate(context, R$layout.health_heart_rate_view_atrial_fibril_warn_record, this);
        AtrialFibrilWarnViewModel atrialFibrilWarnViewModel = (AtrialFibrilWarnViewModel) new ViewModelProvider((BaseActivity) context).get(AtrialFibrilWarnViewModel.class);
        this.viewModel = atrialFibrilWarnViewModel;
        atrialFibrilWarnViewModel.p().observe((LifecycleOwner) context, observer);
        this.tvTitle = (TextView) findViewById(R$id.tvTitle);
        View viewFindViewById = findViewById(R$id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        this.adapter = new AtrialFibrilWarnAdapter();
        this.recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        RecyclerView recyclerView = this.recyclerView;
        AtrialFibrilWarnAdapter atrialFibrilWarnAdapter = this.adapter;
        if (atrialFibrilWarnAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            atrialFibrilWarnAdapter = null;
        }
        recyclerView.setAdapter(atrialFibrilWarnAdapter);
        setVisibility(8);
    }

    public static final void b(AtrialFibrilWarnCard atrialFibrilWarnCard, Context context, oq0 cardBean) {
        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
        if (cardBean.getHealthFrgType() != atrialFibrilWarnCard.healthFrgType) {
            return;
        }
        if (cardBean.a().isEmpty()) {
            atrialFibrilWarnCard.setVisibility(8);
        } else {
            atrialFibrilWarnCard.setVisibility(0);
            AtrialFibrilWarnAdapter atrialFibrilWarnAdapter = atrialFibrilWarnCard.adapter;
            if (atrialFibrilWarnAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                atrialFibrilWarnAdapter = null;
            }
            atrialFibrilWarnAdapter.u(atrialFibrilWarnCard.c(cardBean.a()));
        }
        TextView textView = atrialFibrilWarnCard.tvTitle;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(R$string.health_heart_rate_atrial_fibril_warn);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(cardBean.a().size())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
    }

    public final ArrayList<AtrialFibrilWarnAdapter.Item> c(List<? extends AtrialFibrilWarn> dataList) {
        int i = a.$EnumSwitchMapping$0[this.healthFrgType.ordinal()];
        String str = i != 1 ? (i == 2 || i == 3) ? "MMMdd HH:mm" : "yyyMMMdd HH:mm" : "HH:mm";
        ArrayList<AtrialFibrilWarnAdapter.Item> arrayList = new ArrayList<>();
        Iterator<? extends AtrialFibrilWarn> it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(new AtrialFibrilWarnAdapter.Item(wv8.a.x(it.next().getDataCreatedTimestamp(), str), 1));
        }
        return arrayList;
    }

    public final void d(long dayStartTime) {
        e(dayStartTime, 86399999 + dayStartTime);
    }

    public final void e(long startTime, long endTime) {
        this.viewModel.o(startTime, endTime, this.healthFrgType);
    }

    @NotNull
    public final HealthFrgType getHealthFrgType() {
        return this.healthFrgType;
    }

    public final void setHealthFrgType(@NotNull HealthFrgType healthFrgType) {
        Intrinsics.checkNotNullParameter(healthFrgType, "<set-?>");
        this.healthFrgType = healthFrgType;
    }

    public final void setViewModelSsoid(@Nullable String ssoid) {
        if (ssoid != null) {
            this.viewModel.r(ssoid);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AtrialFibrilWarnCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AtrialFibrilWarnCard(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
