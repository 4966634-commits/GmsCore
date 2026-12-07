package com.heytap.sports.stat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import com.heytap.sports.stat.SportHighOrderActivity;
import com.oplus.aiunit.vision.dy0;
import com.oplus.aiunit.vision.dy2;
import com.oplus.aiunit.vision.fkn;
import com.oplus.aiunit.vision.fy0;
import com.oplus.aiunit.vision.jyl;
import com.oplus.aiunit.vision.ov;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.txd;
import com.oplus.aiunit.vision.vib;
import com.oplus.aiunit.vision.wib;
import com.oplus.aiunit.vision.ypk;
import com.oplus.aiunit.vision.yr;
import com.oplus.aiunit.vision.yx0;
import com.oplus.aiunit.vision.z8h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/SportHighOrderActivity")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/sports/stat/SportHighOrderActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "sa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "sportMode", "", "Lcom/heytap/health/base/view/recyclercard/a;", "pa", "(I)Ljava/util/List;", "", "result", "qa", "(Ljava/util/List;)V", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mCOUIToolbar", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "cardRecycler", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "k", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "recyclerCardController", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Integer;", "Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "ra", "()Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "mViewModel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportHighOrderActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHighOrderActivity.kt\ncom/heytap/sports/stat/SportHighOrderActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1563#2:113\n1634#2,3:114\n1617#2,9:117\n1869#2:126\n1870#2:128\n1626#2:129\n1#3:127\n*S KotlinDebug\n*F\n+ 1 SportHighOrderActivity.kt\ncom/heytap/sports/stat/SportHighOrderActivity\n*L\n83#1:113\n83#1:114,3\n84#1:117,9\n84#1:126\n84#1:128\n84#1:129\n84#1:127\n*E\n"})
/* loaded from: classes7.dex */
public final class SportHighOrderActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public COUIToolbar mCOUIToolbar;

    /* renamed from: j, reason: from kotlin metadata */
    public RecyclerView cardRecycler;

    /* renamed from: k, reason: from kotlin metadata */
    public RecyclerCardController recyclerCardController;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Integer sportMode;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.edk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportHighOrderActivity.ta(this.i);
        }
    });

    private final SportStatisticsViewModel ra() {
        return (SportStatisticsViewModel) this.mViewModel.getValue();
    }

    private final void sa() {
        if (this.sportMode == null) {
            finish();
        }
        Integer num = this.sportMode;
        Intrinsics.checkNotNull(num);
        List<a> listPa = pa(num.intValue());
        RecyclerCardController recyclerCardController = this.recyclerCardController;
        if (recyclerCardController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerCardController");
            recyclerCardController = null;
        }
        recyclerCardController.j(listPa);
        SportStatisticsViewModel sportStatisticsViewModelRa = ra();
        Integer num2 = this.sportMode;
        Intrinsics.checkNotNull(num2);
        sportStatisticsViewModelRa.F(num2.intValue());
    }

    public static final SportStatisticsViewModel ta(SportHighOrderActivity sportHighOrderActivity) {
        return (SportStatisticsViewModel) new ViewModelProvider(sportHighOrderActivity).get(SportStatisticsViewModel.class);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sport_highorder_activity_layout);
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mCOUIToolbar = (COUIToolbar) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.high_order_recyclerview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cardRecycler = (RecyclerView) viewFindViewById2;
        Intent intent = getIntent();
        COUIToolbar cOUIToolbar = null;
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("sportMode", -1)) : null;
        this.sportMode = numValueOf;
        if (numValueOf == null || (numValueOf != null && -1 == numValueOf.intValue())) {
            finish();
        }
        RecyclerView recyclerView = this.cardRecycler;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardRecycler");
            recyclerView = null;
        }
        this.recyclerCardController = new RecyclerCardController(this, recyclerView);
        Integer num = this.sportMode;
        String string = (num != null && num.intValue() == 31) ? getString(R$string.sports_badminton_advance_record_title) : getString(R$string.sports_running_highorder);
        Intrinsics.checkNotNull(string);
        COUIToolbar cOUIToolbar2 = this.mCOUIToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setTitle(string);
        COUIToolbar cOUIToolbar3 = this.mCOUIToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
        } else {
            cOUIToolbar = cOUIToolbar3;
        }
        initToolbar(this, cOUIToolbar, true);
        sa();
        pqc.d().a("moduleid", -1).a("sport_card_name", string).b();
    }

    public final List<a> pa(int sportMode) {
        a ovVar;
        ArrayList arrayList = new ArrayList();
        if (sportMode == 31) {
            qa(arrayList);
            return arrayList;
        }
        List list = MapsKt.toList(ypk.a(sportMode).a());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) ((Pair) it.next()).getFirst()).intValue()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            switch (((Number) it2.next()).intValue()) {
                case 600010:
                    ovVar = new ov();
                    break;
                case 600011:
                    ovVar = new dy2();
                    break;
                case 600012:
                    ovVar = new z8h();
                    break;
                case 600013:
                    ovVar = new yx0();
                    break;
                case 600014:
                    ovVar = new dy0();
                    break;
                case 600015:
                    ovVar = new fy0();
                    break;
                case 600016:
                    ovVar = new fkn();
                    break;
                default:
                    ovVar = null;
                    break;
            }
            if (ovVar != null) {
                arrayList3.add(ovVar);
            }
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    public final void qa(List<a> result) {
        result.add(new vib());
        result.add(new txd());
        result.add(new wib());
        result.add(new jyl());
        result.add(new yr());
    }
}
