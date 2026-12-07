package com.heytap.health.menstrual_period.ui;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.health.connect.client.records.BodyTemperatureMeasurementLocation;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import androidx.profileinstaller.ProfileVerifier;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$menu;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.ui.AddSymptomActivity;
import com.heytap.health.menstrual_period.viewmodel.AddSymptomViewModel;
import com.heytap.health.menstrual_period.viewmodel.MarkSymptomViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fsn;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.kzl;
import com.oplus.aiunit.vision.mj4;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.tj3;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual_period/AddSymptomActivity")
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0015J-\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0003¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0019\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020'2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020'2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010;R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006E²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020'8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/AddSymptomActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;", "markedSymptom", "", "ib", "(Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;Landroidx/compose/runtime/Composer;I)V", "Qa", "(Landroidx/compose/runtime/Composer;I)V", "rb", "", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "curDateSymptom", "Za", "(Ljava/util/List;Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;Landroidx/compose/runtime/Composer;I)V", "", BodyTemperatureMeasurementLocation.WRIST, "weight", "La", "(Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/runtime/Composer;I)V", "Sa", "", DBHealthReviewPlan.DESC, "data", "Lkotlin/Function0;", "onClickLine", "Na", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/text/TextStyle;", "ob", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "nb", "tb", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "qb", "()Lcom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel;", "viewModel", "Lcom/heytap/health/menstrual_period/viewmodel/MarkSymptomViewModel;", "j", "pb", "()Lcom/heytap/health/menstrual_period/viewmodel/MarkSymptomViewModel;", "markedViewModel", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "k", "Landroidx/activity/result/ActivityResultLauncher;", "launcher", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "totalState", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddSymptomActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddSymptomActivity.kt\ncom/heytap/health/menstrual_period/ui/AddSymptomActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,408:1\n1225#2,6:409\n1225#2,6:492\n1225#2,6:570\n1225#2,6:675\n1225#2,6:681\n1225#2,6:687\n1225#2,6:778\n1225#2,6:873\n1225#2,6:879\n68#3,6:415\n74#3:449\n68#3,6:535\n74#3:569\n78#3:582\n78#3:592\n68#3,6:593\n74#3:627\n78#3:673\n68#3,6:695\n74#3:729\n78#3:776\n78#4,11:421\n78#4,11:457\n91#4:490\n78#4,11:505\n78#4,11:541\n91#4:581\n91#4:586\n91#4:591\n78#4,11:599\n78#4,11:634\n91#4:667\n91#4:672\n78#4,11:701\n78#4,11:737\n91#4:770\n91#4:775\n78#4,11:790\n91#4:825\n78#4,11:835\n91#4:867\n78#4,11:892\n91#4:924\n456#5,8:432\n464#5,3:446\n456#5,8:468\n464#5,3:482\n467#5,3:487\n456#5,8:516\n464#5,3:530\n456#5,8:552\n464#5,3:566\n467#5,3:578\n467#5,3:583\n467#5,3:588\n456#5,8:610\n464#5,3:624\n456#5,8:645\n464#5,3:659\n467#5,3:664\n467#5,3:669\n456#5,8:712\n464#5,3:726\n456#5,8:748\n464#5,3:762\n467#5,3:767\n467#5,3:772\n456#5,8:801\n464#5,3:815\n467#5,3:822\n456#5,8:846\n464#5,3:860\n467#5,3:864\n456#5,8:903\n464#5,3:917\n467#5,3:921\n3737#6,6:440\n3737#6,6:476\n3737#6,6:524\n3737#6,6:560\n3737#6,6:618\n3737#6,6:653\n3737#6,6:720\n3737#6,6:756\n3737#6,6:809\n3737#6,6:854\n3737#6,6:911\n154#7:450\n154#7:486\n154#7:498\n154#7:534\n154#7:576\n154#7:577\n154#7:663\n154#7:693\n154#7:694\n154#7:766\n154#7:777\n154#7:819\n164#7:820\n164#7:821\n74#8,6:451\n80#8:485\n84#8:491\n74#8,6:499\n80#8:533\n84#8:587\n74#8,6:628\n80#8:662\n84#8:668\n73#8,7:730\n80#8:765\n84#8:771\n73#8,7:828\n80#8:863\n84#8:868\n73#8,7:885\n80#8:920\n84#8:925\n1#9:674\n87#10,6:784\n93#10:818\n97#10:826\n81#11:827\n81#11:869\n81#11:870\n81#11:871\n81#11:872\n*S KotlinDebug\n*F\n+ 1 AddSymptomActivity.kt\ncom/heytap/health/menstrual_period/ui/AddSymptomActivity\n*L\n94#1:409,6\n111#1:492,6\n125#1:570,6\n241#1:675,6\n244#1:681,6\n247#1:687,6\n316#1:778,6\n291#1:873,6\n301#1:879,6\n97#1:415,6\n97#1:449\n124#1:535,6\n124#1:569\n124#1:582\n97#1:592\n140#1:593,6\n140#1:627\n140#1:673\n257#1:695,6\n257#1:729\n257#1:776\n97#1:421,11\n102#1:457,11\n102#1:490\n114#1:505,11\n124#1:541,11\n124#1:581\n114#1:586\n97#1:591\n140#1:599,11\n145#1:634,11\n145#1:667\n140#1:672\n257#1:701,11\n265#1:737,11\n265#1:770\n257#1:775\n314#1:790,11\n314#1:825\n77#1:835,11\n77#1:867\n281#1:892,11\n281#1:924\n97#1:432,8\n97#1:446,3\n102#1:468,8\n102#1:482,3\n102#1:487,3\n114#1:516,8\n114#1:530,3\n124#1:552,8\n124#1:566,3\n124#1:578,3\n114#1:583,3\n97#1:588,3\n140#1:610,8\n140#1:624,3\n145#1:645,8\n145#1:659,3\n145#1:664,3\n140#1:669,3\n257#1:712,8\n257#1:726,3\n265#1:748,8\n265#1:762,3\n265#1:767,3\n257#1:772,3\n314#1:801,8\n314#1:815,3\n314#1:822,3\n77#1:846,8\n77#1:860,3\n77#1:864,3\n281#1:903,8\n281#1:917,3\n281#1:921,3\n97#1:440,6\n102#1:476,6\n114#1:524,6\n124#1:560,6\n140#1:618,6\n145#1:653,6\n257#1:720,6\n265#1:756,6\n314#1:809,6\n77#1:854,6\n281#1:911,6\n106#1:450\n108#1:486\n118#1:498\n123#1:534\n131#1:576\n132#1:577\n152#1:663\n259#1:693\n262#1:694\n267#1:766\n315#1:777\n323#1:819\n330#1:820\n331#1:821\n102#1:451,6\n102#1:485\n102#1:491\n114#1:499,6\n114#1:533\n114#1:587\n145#1:628,6\n145#1:662\n145#1:668\n265#1:730,7\n265#1:765\n265#1:771\n77#1:828,7\n77#1:863\n77#1:868\n281#1:885,7\n281#1:920\n281#1:925\n314#1:784,6\n314#1:818\n314#1:826\n81#1:827\n94#1:869\n241#1:870\n244#1:871\n247#1:872\n*E\n"})
/* loaded from: classes10.dex */
public final class AddSymptomActivity extends BaseActivity {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ku
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddSymptomActivity.yb(this.i);
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy markedViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vu
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddSymptomActivity.vb(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.zu
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            AddSymptomActivity.ub(this.a, (ActivityResult) obj);
        }
    });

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

    public static final Unit Ma(AddSymptomActivity addSymptomActivity, Float f, Float f2, int i, Composer composer, int i2) {
        addSymptomActivity.La(f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Oa(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit Pa(AddSymptomActivity addSymptomActivity, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        addSymptomActivity.Na(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ra(AddSymptomActivity addSymptomActivity, int i, Composer composer, int i2) {
        addSymptomActivity.Qa(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ta(final Float f, final Float f2, final AddSymptomActivity addSymptomActivity, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1397731238, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.OtherMsg.<anonymous> (AddSymptomActivity.kt:280)");
        }
        composer.startReplaceableGroup(-483455358);
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        composer.startReplaceableGroup(-1323940314);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0<ComposeUiNode> constructor = companion2.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
        composer.startReplaceableGroup(2058660585);
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, f != null, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1648717452, true, new Function3() { // from class: com.oplus.aiunit.vision.su
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AddSymptomActivity.Ua(this.i, f, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1572870, 30);
        AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, f2 != null, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(1857515115, true, new Function3() { // from class: com.oplus.aiunit.vision.tu
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AddSymptomActivity.Wa(this.i, f2, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 1572870, 30);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ua(AddSymptomActivity addSymptomActivity, Float f, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1648717452, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.OtherMsg.<anonymous>.<anonymous>.<anonymous> (AddSymptomActivity.kt:282)");
        }
        String strJ = w0h.j(R$string.menstrual_wrist);
        Intrinsics.checkNotNull(f);
        String str = f.floatValue() >= 0.0f ? "+" : "";
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(w0h.j(R$string.menstrual_wrist_data), Arrays.copyOf(new Object[]{f}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = str + str2;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.wu
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AddSymptomActivity.Va();
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        addSymptomActivity.Na(strJ, str3, (Function0) objRememberedValue, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Va() {
        u1.c().a("/wrist_temperature/WristTemperatureHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Wa(AddSymptomActivity addSymptomActivity, Float f, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1857515115, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.OtherMsg.<anonymous>.<anonymous>.<anonymous> (AddSymptomActivity.kt:297)");
        }
        String strJ = w0h.j(R$string.menstrual_weight);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.menstrual_weight_data), Arrays.copyOf(new Object[]{f}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.uu
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AddSymptomActivity.Xa();
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        addSymptomActivity.Na(strJ, str, (Function0) objRememberedValue, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Xa() {
        u1.c().a("/bodyfat/BodyFatDetailsActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit Ya(AddSymptomActivity addSymptomActivity, Float f, Float f2, int i, Composer composer, int i2) {
        addSymptomActivity.Sa(f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Float ab(AddSymptomActivity addSymptomActivity) {
        return addSymptomActivity.qb().E().getValue();
    }

    public static final Float bb(State<Float> state) {
        return state.getValue();
    }

    public static final Float cb(AddSymptomActivity addSymptomActivity) {
        return addSymptomActivity.qb().D().getValue();
    }

    public static final Float db(State<Float> state) {
        return state.getValue();
    }

    public static final boolean eb(AddSymptomActivity addSymptomActivity) {
        return (addSymptomActivity.qb().E().getValue() == null && addSymptomActivity.qb().D().getValue() == null) ? false : true;
    }

    public static final boolean fb(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit gb(AddSymptomActivity addSymptomActivity, State state, State state2, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-33466268, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.PeriodSymptomList.<anonymous> (AddSymptomActivity.kt:250)");
        }
        addSymptomActivity.La(bb(state), db(state2), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit hb(AddSymptomActivity addSymptomActivity, List list, CycleNetRepository.MarkSymptoms markSymptoms, int i, Composer composer, int i2) {
        addSymptomActivity.Za(list, markSymptoms, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit jb(AddSymptomActivity addSymptomActivity) {
        addSymptomActivity.tb();
        new fsn().b();
        addSymptomActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Unit kb(AddSymptomActivity addSymptomActivity, CycleNetRepository.MarkSymptoms markSymptoms, int i, Composer composer, int i2) {
        addSymptomActivity.ib(markSymptoms, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List lb(AddSymptomActivity addSymptomActivity) {
        return addSymptomActivity.qb().v().getValue();
    }

    public static final List<SymptomType> mb(State<? extends List<? extends SymptomType>> state) {
        return (List) state.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void rb() {
        LocalDate localDateNow;
        qb().y().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.bv
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddSymptomActivity.sb((Integer) obj);
            }
        }));
        Intent intent = getIntent();
        if (intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("symptomDate");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.time.LocalDate");
            localDateNow = (LocalDate) serializableExtra;
            if (localDateNow == null) {
                localDateNow = LocalDate.now();
            }
        }
        f2b.o("AddSymptomActivity", "querySymptomDetail localDate:" + localDateNow);
        AddSymptomViewModel addSymptomViewModelQb = qb();
        Intrinsics.checkNotNull(localDateNow);
        addSymptomViewModelQb.I(localDateNow);
        qb().K(localDateNow);
        qb().L(localDateNow);
        pb().A();
    }

    public static final Unit sb(Integer num) {
        return Unit.INSTANCE;
    }

    public static final void ub(AddSymptomActivity addSymptomActivity, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("AddSymptomActivity", "resultBack ：" + it.getResultCode());
        if (it.getResultCode() == -1) {
            Intent data = it.getData();
            String stringExtra = data != null ? data.getStringExtra("markedSymptom") : null;
            f2b.o("AddSymptomActivity", "result back:" + stringExtra);
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            addSymptomActivity.pb().z().setValue((CycleNetRepository.MarkSymptoms) new Gson().fromJson(stringExtra, CycleNetRepository.MarkSymptoms.class));
        }
    }

    public static final MarkSymptomViewModel vb(AddSymptomActivity addSymptomActivity) {
        return (MarkSymptomViewModel) new ViewModelProvider(addSymptomActivity).get(MarkSymptomViewModel.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit wb(AddSymptomActivity addSymptomActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1592196597, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.onCreate.<anonymous> (AddSymptomActivity.kt:76)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = addSymptomActivity.getString(R$string.menstrual_add_symptom);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(addSymptomActivity, string, composer, 0);
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(addSymptomActivity.pb().z(), composer, 0);
            f2b.o("AddSymptomActivity", "markedSymptom change:" + xb(stateObserveAsState));
            CycleNetRepository.MarkSymptoms markSymptomsXb = xb(stateObserveAsState);
            List<Integer> followSymptoms = markSymptomsXb != null ? markSymptomsXb.getFollowSymptoms() : null;
            if (followSymptoms == null || followSymptoms.isEmpty()) {
                composer.startReplaceGroup(1636340665);
                addSymptomActivity.Qa(composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1636398635);
                addSymptomActivity.ib(xb(stateObserveAsState), composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final CycleNetRepository.MarkSymptoms xb(State<CycleNetRepository.MarkSymptoms> state) {
        return state.getValue();
    }

    public static final AddSymptomViewModel yb(AddSymptomActivity addSymptomActivity) {
        return (AddSymptomViewModel) new ViewModelProvider(addSymptomActivity).get(AddSymptomViewModel.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void La(final Float f, final Float f2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-727942038);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-727942038, i2, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.AnotherInfo (AddSymptomActivity.kt:255)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f3 = 16;
            float f4 = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(0), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f4)), ColorKt.Color(w0h.e(R$color.menstrual_common_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f4)));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(w0h.j(R$string.menstrual_other_info), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(10), 0.0f, 0.0f, 12, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, nb(composerStartRestartGroup, (i2 >> 6) & 14), composerStartRestartGroup, 48, 0, 65532);
            composerStartRestartGroup = composerStartRestartGroup;
            mj4.b(0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, 0, 15);
            f2b.o("AddSymptomActivity", "another data:" + f + Consistents.SPLIT_DOS + f2);
            Sa(f, f2, composerStartRestartGroup, i2 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.pu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddSymptomActivity.Ma(this.i, f, f2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Na(final String str, final String str2, final Function0<Unit> function0, Composer composer, final int i) {
        String str3;
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1884653861);
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (composerStartRestartGroup.changed(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1884653861, i2, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.CommonMsgLine (AddSymptomActivity.kt:312)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(companion, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(15));
            boolean z = (i2 & 896) == 256;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.xu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddSymptomActivity.Oa(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM555paddingVpY3zN4, false, null, null, (Function0) objRememberedValue, 7, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = (i2 >> 9) & 14;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ob(composerStartRestartGroup, i3), composer2, i2 & 14, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composer2, 0);
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4370constructorimpl(10), 0.0f, 11, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ob(composer2, i3), composer2, ((i2 >> 3) & 14) | 48, 0, 65532);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.lib_base_right_arrow, composer2, 0), "", hw0.b(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(rowScopeInstance.align(companion, companion2.getCenterVertically()), Dp.m4370constructorimpl((float) 6.67d)), Dp.m4370constructorimpl((float) 11.67d))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddSymptomActivity.Pa(this.i, str, str2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Qa(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1819161895);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1819161895, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.NoDataView (AddSymptomActivity.kt:138)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierAlign = BoxScopeInstance.INSTANCE.align(companion, companion2.getCenter());
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ImageKt.Image(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, com.heytap.health.menstrual_period.R$drawable.ic_menstrual_no_data, composerStartRestartGroup, 6), "", columnScopeInstance.align(companion, companion2.getCenterHorizontally()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(27)), composerStartRestartGroup, 6);
            Modifier modifierAlign2 = columnScopeInstance.align(companion, companion2.getCenterHorizontally());
            String strJ = w0h.j(R$string.menstrual_add_symptom_no_data_title);
            long sp = TextUnitKt.getSp(16);
            int i2 = R$color.menstrual_30_4D000000;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strJ, modifierAlign2, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(i2)), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
            TextKt.m1514Text4IGK_g(w0h.j(R$string.menstrual_add_symptom_no_data_content), columnScopeInstance.align(companion, companion2.getCenterHorizontally()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(i2)), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) (null == true ? 1 : 0), 0L, (BaselineShift) (null == true ? 1 : 0), (TextGeometricTransform) (null == true ? 1 : 0), (LocaleList) null, 0L, (TextDecoration) (null == true ? 1 : 0), (Shadow) (null == true ? 1 : 0), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) (null == true ? 1 : 0), 16777212, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fv
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddSymptomActivity.Ra(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Sa(final Float f, final Float f2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1405089586);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1405089586, i2, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.OtherMsg (AddSymptomActivity.kt:278)");
            }
            AnimatedVisibilityKt.AnimatedVisibility((f == null && f2 == null) ? false : true, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(1397731238, true, new Function3() { // from class: com.oplus.aiunit.vision.qu
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AddSymptomActivity.Ta(f, f2, this, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ru
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddSymptomActivity.Ya(this.i, f, f2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Za(final List<? extends SymptomType> list, final CycleNetRepository.MarkSymptoms markSymptoms, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1677817284);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(markSymptoms) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1677817284, i2, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.PeriodSymptomList (AddSymptomActivity.kt:189)");
            }
            f2b.o("AddSymptomActivity", "PeriodSymptomList rebuild, markedSymptom:" + markSymptoms + Consistents.SPLIT_DOS + list);
            int i3 = (i2 << 3) & 896;
            kzl.e(qb(), new SymptomType.PhysicalSymptom(qb().C(SymptomType.Type.PhysicalSymptom, list), 0L, 0, null, 0L, 30, null), markSymptoms, composerStartRestartGroup, i3);
            kzl.e(qb(), new SymptomType.Feelings(qb().C(SymptomType.Type.Feelings, list), 0L, 0, 0L, null, 30, null), markSymptoms, composerStartRestartGroup, i3);
            kzl.e(qb(), new SymptomType.Skin(qb().C(SymptomType.Type.Skin, list), 0L, 0, null, 0L, 30, null), markSymptoms, composerStartRestartGroup, i3);
            kzl.e(qb(), new SymptomType.Sexual(qb().C(SymptomType.Type.Sexual, list), 0L, 0, null, 0L, 30, null), markSymptoms, composerStartRestartGroup, i3);
            kzl.e(qb(), new SymptomType.SecretionForm(qb().C(SymptomType.Type.SecretionForm, list), 0L, 0, null, 0L, 30, null), markSymptoms, composerStartRestartGroup, i3);
            kzl.e(qb(), new SymptomType.OvulationTest(qb().C(SymptomType.Type.OvulationTest, list), 0L, 0, null, 0L, 30, null), markSymptoms, composerStartRestartGroup, i3);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.gv
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddSymptomActivity.ab(this.i);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final State state = (State) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.lu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddSymptomActivity.cb(this.i);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final State state2 = (State) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.mu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(AddSymptomActivity.eb(this.i));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            AnimatedVisibilityKt.AnimatedVisibility(fb((State) objRememberedValue3), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-33466268, true, new Function3() { // from class: com.oplus.aiunit.vision.nu
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AddSymptomActivity.gb(this.i, state, state2, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ou
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddSymptomActivity.hb(this.i, list, markSymptoms, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void ib(final CycleNetRepository.MarkSymptoms markSymptoms, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2135182133);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(markSymptoms) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2135182133, i2, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.SymptomList (AddSymptomActivity.kt:92)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.cv
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddSymptomActivity.lb(this.i);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            State state = (State) objRememberedValue;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float f = 84;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(ScrollKt.verticalScroll$default(dv0.c(companion2), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(10)), composerStartRestartGroup, 6);
            Za(mb(state), markSymptoms, composerStartRestartGroup, (i2 << 3) & 1008);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = qb().w();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(boxScopeInstance.align(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), companion3.getBottomCenter()), Dp.m4370constructorimpl(f)), ColorKt.Color(w0h.e(R$color.menstrual_F3F4F6)), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
            Modifier modifierAlign = columnScopeInstance.align(companion2, companion3.getCenterHorizontally());
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierAlign);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.dv
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddSymptomActivity.jb(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            tj3.i((Function0) objRememberedValue3, ((Boolean) mutableState.getValue()).booleanValue(), SizeKt.m608width3ABfNKs(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(40)), Dp.m4370constructorimpl(220)), composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ev
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AddSymptomActivity.kb(this.i, markSymptoms, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Composable
    public final TextStyle nb(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1215948609, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.commonBoldTextStyle (AddSymptomActivity.kt:347)");
        }
        long jColorResource = ColorResources_androidKt.colorResource(R$color.menstrual_85_D9000000, composer, 0);
        long sp = TextUnitKt.getSp(14);
        Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 1);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        TextStyle textStyle = new TextStyle(jColorResource, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textStyle;
    }

    @Composable
    public final TextStyle ob(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1756972964, i, -1, "com.heytap.health.menstrual_period.ui.AddSymptomActivity.commonTextStyle (AddSymptomActivity.kt:339)");
        }
        TextStyle textStyle = new TextStyle(ColorResources_androidKt.colorResource(R$color.menstrual_85_D9000000, composer, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textStyle;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rb();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1592196597, true, new Function2() { // from class: com.oplus.aiunit.vision.av
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AddSymptomActivity.wb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.menstrual_symptom_edit, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            finish();
            return true;
        }
        if (item.getItemId() == R$id.menu_symptom_edit) {
            new fsn().a();
            this.launcher.launch(new Intent(this, (Class<?>) MarkSymptomActivity.class));
        } else if (item.getItemId() == R$id.menu_symptoms_historical) {
            this.launcher.launch(new Intent(this, (Class<?>) HistorySymptomActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }

    public final MarkSymptomViewModel pb() {
        return (MarkSymptomViewModel) this.markedViewModel.getValue();
    }

    public final AddSymptomViewModel qb() {
        return (AddSymptomViewModel) this.viewModel.getValue();
    }

    public final void tb() {
        List<SimpleSymptom> listX = qb().x();
        bk4.INSTANCE.b("AddSymptomActivity", "insertModifiedSymptom:" + listX);
        Intent intent = new Intent();
        intent.putExtra("symptomHasChanged", new Gson().toJson(listX));
        setResult(-1, intent);
        finish();
    }
}
