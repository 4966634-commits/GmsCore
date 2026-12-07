package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$id;
import com.heytap.health.cardiovascular.R$menu;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupShareActivity;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.egf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.o8f;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/cardiovascular/QuicklyCheckupDetailActivity")
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0%0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006*"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "allowViewSizeControl", "Fa", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "wa", "(Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengine/model/AssessmentRecord;", "Ea", "()Lcom/heytap/databaseengine/model/AssessmentRecord;", "setMRecordData", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "mRecordData", "Landroidx/compose/runtime/MutableState;", "", "j", "Landroidx/compose/runtime/MutableState;", "mEcgDataId", "Lkotlin/Pair;", "k", "mUserNameToAvatar", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupDetailActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailActivity\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,201:1\n77#2:202\n77#2:215\n1225#3,6:203\n1225#3,6:209\n1225#3,6:253\n1225#3,6:264\n73#4,7:216\n80#4:251\n84#4:263\n78#5,11:223\n91#5:262\n456#6,8:234\n464#6,3:248\n467#6,3:259\n3737#7,6:242\n154#8:252\n139#9,12:270\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupDetailActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailActivity\n*L\n146#1:202\n152#1:215\n148#1:203,6\n149#1:209,6\n180#1:253,6\n191#1:264,6\n168#1:216,7\n168#1:251\n168#1:263\n168#1:223,11\n168#1:262\n168#1:234,8\n168#1:248,3\n168#1:259,3\n168#1:242,6\n179#1:252\n194#1:270,12\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupDetailActivity extends BaseActivity {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AssessmentRecord mRecordData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mEcgDataId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<String, String>> mUserNameToAvatar = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TuplesKt.to("", ""), null, 2, null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "", "KEY_INTENT_60S_RECORD", "Ljava/lang/String;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context mContext, @NotNull AssessmentRecord record) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(record, "record");
            Intent intent = new Intent(mContext, (Class<?>) QuicklyCheckupDetailActivity.class);
            intent.putExtra("KEY_INTENT_60S_RECORD", record);
            mContext.startActivity(intent);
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

    public static final String Aa(MutableState mutableState) {
        return (String) mutableState.getValue();
    }

    public static final Unit Ba(QuicklyCheckupDetailActivity quicklyCheckupDetailActivity, int i, Composer composer, int i2) {
        quicklyCheckupDetailActivity.wa(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ca(QuicklyCheckupDetailActivity quicklyCheckupDetailActivity, int i, Composer composer, int i2) {
        quicklyCheckupDetailActivity.wa(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ga(QuicklyCheckupDetailActivity quicklyCheckupDetailActivity, AccountUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        f2b.c("QuicklyCheckupDetailActivity", "requestUserNameToAvatar() avatarUrl=" + userInfo.avatarUrl + "; userInfo=" + userInfo);
        MutableState<Pair<String, String>> mutableState = quicklyCheckupDetailActivity.mUserNameToAvatar;
        String str = userInfo.userName;
        if (str == null) {
            str = "";
        }
        String str2 = userInfo.avatarUrl;
        mutableState.setValue(TuplesKt.to(str, str2 != null ? str2 : ""));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ha(QuicklyCheckupDetailActivity quicklyCheckupDetailActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-739765691, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity.onCreate.<anonymous> (QuicklyCheckupDetailActivity.kt:86)");
            }
            quicklyCheckupDetailActivity.wa(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit xa(QuicklyCheckupDetailActivity quicklyCheckupDetailActivity, final AssessmentRecord assessmentRecord, final List list, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1470838250, true, new Function3() { // from class: com.oplus.aiunit.vision.gaf
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return QuicklyCheckupDetailActivity.ya(assessmentRecord, list, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final List<Function2<Composer, Integer, Unit>> listN = o8f.n(quicklyCheckupDetailActivity, assessmentRecord, true, new Function0() { // from class: com.oplus.aiunit.vision.haf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDetailActivity.Aa(mutableState2);
            }
        });
        final QuicklyCheckupDetailActivity$Page$lambda$13$lambda$12$lambda$11$$inlined$items$default$1 quicklyCheckupDetailActivity$Page$lambda$13$lambda$12$lambda$11$$inlined$items$default$1 = new Function1() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity$Page$lambda$13$lambda$12$lambda$11$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Void invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Function2<? super Composer, ? super Integer, ? extends Unit>) obj);
            }
        };
        LazyColumn.items(listN.size(), null, new Function1<Integer, Object>() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity$Page$lambda$13$lambda$12$lambda$11$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            @Nullable
            public final Object invoke(int i) {
                return quicklyCheckupDetailActivity$Page$lambda$13$lambda$12$lambda$11$$inlined$items$default$1.invoke(listN.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity$Page$lambda$13$lambda$12$lambda$11$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            @Composable
            public final void invoke(@NotNull LazyItemScope lazyItemScope, int i, @Nullable Composer composer, int i2) {
                int i3;
                if ((i2 & 14) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 112) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if ((i3 & 731) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:148)");
                }
                Function2 function2 = (Function2) listN.get(i);
                composer.startReplaceGroup(-1298040089);
                function2.invoke(composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ya(AssessmentRecord assessmentRecord, List list, final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1470838250, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity.Page.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuicklyCheckupDetailActivity.kt:189)");
            }
            UserBodyInfo userBodyInfo = (UserBodyInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getUserBodyInfo(), UserBodyInfo.class);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.iaf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupDetailActivity.za(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            egf.h(userBodyInfo, list, (Function0) objRememberedValue, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Pair za(MutableState mutableState) {
        return (Pair) mutableState.getValue();
    }

    @Nullable
    /* renamed from: Ea, reason: from getter */
    public final AssessmentRecord getMRecordData() {
        return this.mRecordData;
    }

    public final void Fa() {
        AssessmentRecord assessmentRecord = (AssessmentRecord) getIntent().getParcelableExtra("KEY_INTENT_60S_RECORD");
        this.mRecordData = assessmentRecord;
        String ecgId = assessmentRecord != null ? assessmentRecord.getEcgId() : null;
        if (ecgId != null && ecgId.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new QuicklyCheckupDetailActivity$initData$1(this, null), 3, null);
        }
        bm.a().m().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.caf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupDetailActivity.Ga(this.i, (AccountUserInfo) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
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
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(getResources().getDrawable(R$color.lib_base_common_background_color));
        }
        Fa();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-739765691, true, new Function2() { // from class: com.oplus.aiunit.vision.baf
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupDetailActivity.Ha(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_cardiovascular_menu_details, menu);
        bc6.b(menu.findItem(R$id.health_cardiovascular_menu_share), R$drawable.lib_base_menu_share_xiaomi);
        bc6.b(menu.findItem(R$id.health_cardiovascular_detail_menu_information), R$drawable.lib_base_menu_information_xiaomi);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.health_cardiovascular_menu_share) {
            QuicklyCheckupShareActivity.Companion aVar = QuicklyCheckupShareActivity.INSTANCE;
            AssessmentRecord assessmentRecord = this.mRecordData;
            Intrinsics.checkNotNull(assessmentRecord);
            aVar.a(this, assessmentRecord);
            u03.a.x();
        } else if (item.getItemId() == R$id.health_cardiovascular_detail_menu_information) {
            u1.c().a("/cardiovascular/QuicklyCheckupDescriptionActivity").navigation(this);
            u03.a.v();
        }
        return super.onOptionsItemSelected(item);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void wa(@Nullable Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1336517664);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1336517664, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDetailActivity.Page (QuicklyCheckupDetailActivity.kt:143)");
            }
            f2b.c("QuicklyCheckupDetailActivity", "Page() onRecompose()");
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            int i3 = i2;
            final AssessmentRecord assessmentRecord = this.mRecordData;
            if (assessmentRecord == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.daf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return QuicklyCheckupDetailActivity.Ca(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = this.mEcgDataId;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = this.mUserNameToAvatar;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            final List<String> listJ = com.heytap.health.cardiovascular.util.b.INSTANCE.j(context, assessmentRecord);
            float fMo302toDpu2uoSUM = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo302toDpu2uoSUM(oth.g());
            Painter painterPainterResource = PainterResources_androidKt.painterResource(!listJ.isEmpty() ? com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_quick_checkup_red : com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_quick_checkup_green, composerStartRestartGroup, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ImageKt.Image(painterPainterResource, (String) null, AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.5598756f, false, 2, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, fMo302toDpu2uoSUM), composerStartRestartGroup, 0);
            String string = getString(R$string.health_cardiovascular_60s_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(this, string, composerStartRestartGroup, i3 & 14);
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(OverScrollModifierKt.g(SizeKt.fillMaxHeight$default(dv0.c(companion2), 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(assessmentRecord) | composerStartRestartGroup.changedInstance(listJ) | composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.eaf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupDetailActivity.xa(this.i, assessmentRecord, listJ, mutableState2, mutableState, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue3 = function1;
            }
            LazyDslKt.LazyColumn(modifierM556paddingVpY3zN4$default, null, null, false, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 0, 254);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.faf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDetailActivity.Ba(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }
}
