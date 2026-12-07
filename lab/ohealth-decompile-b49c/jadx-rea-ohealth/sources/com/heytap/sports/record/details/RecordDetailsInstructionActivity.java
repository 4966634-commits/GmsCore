package com.heytap.sports.record.details;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.R$id;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f47;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.k7n;
import com.oplus.aiunit.vision.neh;
import com.oplus.aiunit.vision.q79;
import com.oplus.aiunit.vision.qc9;
import com.oplus.aiunit.vision.zch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/RecordDetailInstructionActivity")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsInstructionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/view/View;", "view", "", "wa", "(Landroid/view/View;)V", "", "allowViewSizeControl", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "mSportMode", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RecordDetailsInstructionActivity extends BaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public int mSportMode = -1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0006R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0006R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0006R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0006¨\u0006!"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsInstructionActivity$a;", "", "<init>", "()V", "", "KEY_INSTRUCTION_VIEW", "Ljava/lang/String;", "KEY_SPORT_MODE", "KEY_CARD_TYPE", "KEY_INTERVAL_HR_VERSION", "KEY_HEART_RATE_FAT_MODE", HeytapHealthParams.HEART_RATE, "PACE", "STEP_RATE", "STRIDE", "RUNNING_POSTURE", "RUNNING_POSTURE_TOUCHDOWN_BALANCE", "RUNNING_POSTURE_TOUCHDOWN_TIME", "RUNNING_POSTURE_VERTICAL_AMPLITUDE", "RUNNING_POSTURE_VERTICAL_STRIDE_RATIO", "RUNNING_POWER", "BADMINTON", "BADMINTON_BATTING_DISTRIBUTION", "BADMINTON_OVER_HAND_RATIO", "BADMINTON_ACTIVE_RATIO", "RUNNING_ADVANCED", "SWIM_GRADE", "SWIM_SWOLF", "CLIMB_FLOORS", "OPEN_WATER_SWIM_GPS_TIPS", "RIDE_POWER", "EXERCISE_LOAD", "EXERCISE_INTENSITY", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.details.RecordDetailsInstructionActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/record/details/RecordDetailsInstructionActivity$b", "Lcom/oplus/aiunit/vision/neh;", "", "data", "", "s0", "(Ljava/lang/Object;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends neh<Object> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.neh
        public void s0(Object data) {
            if (data instanceof View) {
                RecordDetailsInstructionActivity.this.wa((View) data);
            }
            t0("INSTRUCTION_VIEW");
            dispose();
        }
    }

    public static final boolean Aa(int i) {
        return i == 0 || i == 2 || i == 6;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ba(qc9 qc9Var, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1299803912, i, -1, "com.heytap.sports.record.details.RecordDetailsInstructionActivity.onCreate.<anonymous> (RecordDetailsInstructionActivity.kt:276)");
            }
            qc9Var.f(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean Ca(int i) {
        return ArraysKt.contains(new Integer[]{0, 2, 4, 9}, Integer.valueOf(i));
    }

    public static final boolean Da(int i) {
        return ArraysKt.contains(new Integer[]{0, 2, 4}, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wa(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        setContentView(view);
        initToolbar(this, (COUIToolbar) findViewById(R$id.toolbar), true);
    }

    public static final boolean xa(int i) {
        return false;
    }

    public static final boolean ya(int i) {
        return ArraysKt.contains(new Integer[]{0, 3, 5}, Integer.valueOf(i));
    }

    public static final boolean za(int i) {
        return i % 2 == 1;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String stringExtra;
        final f47 f47Var;
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        try {
            stringExtra = getIntent().getStringExtra("type");
        } catch (Exception e) {
            f2b.c("RecordDetailsInstructionActivity", String.valueOf(e.getMessage()));
            stringExtra = null;
        }
        this.mSportMode = getIntent().getIntExtra("sportMode", -1);
        if (!heh.b().c("INSTRUCTION_VIEW") && TextUtils.isEmpty(stringExtra)) {
            finish();
        }
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -2080463220:
                    if (stringExtra.equals("exercise_intensity")) {
                        f47Var = new f47();
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case -2005973498:
                    if (stringExtra.equals("badminton")) {
                        k7n k7nVar = new k7n();
                        k7nVar.y(Integer.valueOf(R$string.sports_badminton_bxzs));
                        k7nVar.w(new Integer[]{Integer.valueOf(R$string.sports_badminton_bf), Integer.valueOf(R$string.sports_badminton_bf_desc), Integer.valueOf(R$string.sports_badminton_gf), Integer.valueOf(R$string.sports_badminton_gf_desc), Integer.valueOf(R$string.sports_badminton_dk), Integer.valueOf(R$string.sports_badminton_dk_desc), Integer.valueOf(R$string.sports_badminton_nl), Integer.valueOf(R$string.sports_badminton_nl_desc), Integer.valueOf(R$string.sports_badminton_hy), Integer.valueOf(R$string.sports_badminton_hy_desc)});
                        f47Var = k7nVar;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case -1561599251:
                    if (stringExtra.equals("exercise_load")) {
                        k7n k7nVar2 = new k7n();
                        k7nVar2.y(Integer.valueOf(R$string.sports_exercise_load_evaluate_card_title));
                        k7nVar2.w(new Integer[]{Integer.valueOf(R$string.sports_exercise_load_instruction_title0), Integer.valueOf(R$string.sports_exercise_load_instruction_content0), Integer.valueOf(R$string.sports_exercise_load_instruction_title1), Integer.valueOf(R$string.sports_exercise_load_instruction_content1_1), Integer.valueOf(R$string.sports_exercise_load_instruction_content1_2), Integer.valueOf(R$string.sports_exercise_load_instruction_content1_3), Integer.valueOf(R$string.sports_exercise_load_instruction_title2), Integer.valueOf(R$string.sports_exercise_load_instruction_content2_1), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_1), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_content_1), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_2), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_content_2), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_3), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_content_3), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_4), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_content_4), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_5), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_content_5), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_6), Integer.valueOf(R$string.sports_home_exercise_load_evaluate_content_6)});
                        k7nVar2.x(new Function1() { // from class: com.oplus.aiunit.vision.uig
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(RecordDetailsInstructionActivity.Aa(((Integer) obj).intValue()));
                            }
                        });
                        f47Var = k7nVar2;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case -1070664917:
                    if (stringExtra.equals("badminton_active_ratio")) {
                        k7n k7nVar3 = new k7n();
                        k7nVar3.y(Integer.valueOf(R$string.sports_badminton_card_active_ratio));
                        k7nVar3.w(new Integer[]{Integer.valueOf(R$string.sports_badminton_card_active_ratio_desc)});
                        f47Var = k7nVar3;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case -891986215:
                    if (stringExtra.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                        k7n k7nVar4 = new k7n();
                        k7nVar4.y(Integer.valueOf(R$string.sports_record_detail_instruction_stride_title));
                        k7nVar4.w(new Integer[]{Integer.valueOf(R$string.sports_record_detail_instruction_stride_sub_title1), Integer.valueOf(R$string.sports_record_detail_instruction_stride_content1), Integer.valueOf(R$string.sports_record_detail_instruction_stride_sub_title2), Integer.valueOf(R$string.sports_record_detail_instruction_stride_content2), Integer.valueOf(R$string.sports_record_detail_instruction_stride_sub_title3), Integer.valueOf(R$string.sports_record_detail_instruction_stride_content3), Integer.valueOf(R$string.sports_record_detail_instruction_stride_content31), Integer.valueOf(R$string.sports_record_detail_instruction_stride_content32)});
                        k7nVar4.x(new Function1() { // from class: com.oplus.aiunit.vision.rig
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(RecordDetailsInstructionActivity.Da(((Integer) obj).intValue()));
                            }
                        });
                        f47Var = k7nVar4;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case -716115262:
                    if (stringExtra.equals("running_posture_touchdown_time")) {
                        zch zchVar = new zch();
                        zchVar.w("RunningPostureTouchdownTime");
                        f47Var = zchVar;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 3432979:
                    if (stringExtra.equals(RecordCombinedLineChart.KEY_PACE)) {
                        k7n k7nVar5 = new k7n();
                        k7nVar5.y(Integer.valueOf(R$string.sports_record_detail_instruction_pace_title));
                        k7nVar5.w(new Integer[]{Integer.valueOf(R$string.sports_record_detail_instruction_pace_sub_title1), Integer.valueOf(R$string.sports_record_detail_instruction_pace_content11), Integer.valueOf(R$string.sports_record_detail_instruction_pace_content12), Integer.valueOf(R$string.sports_record_detail_instruction_pace_sub_title2), Integer.valueOf(R$string.sports_record_detail_instruction_pace_content2), Integer.valueOf(R$string.sports_record_detail_instruction_pace_sub_title3), Integer.valueOf(R$string.sports_record_detail_instruction_pace_content3)});
                        k7nVar5.x(new Function1() { // from class: com.oplus.aiunit.vision.pig
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(RecordDetailsInstructionActivity.ya(((Integer) obj).intValue()));
                            }
                        });
                        f47Var = k7nVar5;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 273446533:
                    if (stringExtra.equals("running_power")) {
                        zch zchVar2 = new zch();
                        zchVar2.w("RunningPower");
                        f47Var = zchVar2;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 287624903:
                    if (stringExtra.equals("running_posture_touchdown_balance")) {
                        zch zchVar3 = new zch();
                        zchVar3.w("RunningPostureTouchdownBalance");
                        f47Var = zchVar3;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 290357325:
                    if (stringExtra.equals("badminton_over_hand_ratio")) {
                        k7n k7nVar6 = new k7n();
                        k7nVar6.y(Integer.valueOf(R$string.sports_badminton_card_over_hand_ratio));
                        k7nVar6.w(new Integer[]{Integer.valueOf(R$string.sports_badminton_card_over_hand_ratio_desc)});
                        f47Var = k7nVar6;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 640916825:
                    if (stringExtra.equals("badminton_batting_distribution")) {
                        k7n k7nVar7 = new k7n();
                        k7nVar7.y(Integer.valueOf(R$string.sports_record_tennis_detail_card_title_desc));
                        k7nVar7.w(new Integer[]{Integer.valueOf(R$string.sports_badminton_zs), Integer.valueOf(R$string.sports_badminton_zs_desc), Integer.valueOf(R$string.sports_badminton_fs), Integer.valueOf(R$string.sports_badminton_fs_desc), Integer.valueOf(R$string.sports_badminton_ssq), Integer.valueOf(R$string.sports_badminton_ssq_desc), Integer.valueOf(R$string.sports_badminton_xsq), Integer.valueOf(R$string.sports_badminton_xsq_desc), Integer.valueOf(R$string.sports_record_swim_stroke_others), Integer.valueOf(R$string.sports_badminton_qt_desc), Integer.valueOf(R$string.sports_badminton_feasibility), Integer.valueOf(R$string.sports_badminton_feasibility_desc)});
                        f47Var = k7nVar7;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 785767143:
                    if (stringExtra.equals("open_water_swim_gps_tips")) {
                        k7n k7nVar8 = new k7n();
                        k7nVar8.y(Integer.valueOf(R$string.sports_open_water_swim_gps_tips_title));
                        k7nVar8.w(new Integer[]{Integer.valueOf(R$string.sports_open_water_swim_gps_tips_content)});
                        k7nVar8.x(new Function1() { // from class: com.oplus.aiunit.vision.sig
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(RecordDetailsInstructionActivity.xa(((Integer) obj).intValue()));
                            }
                        });
                        f47Var = k7nVar8;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 785872456:
                    if (stringExtra.equals("running_posture")) {
                        zch zchVar4 = new zch();
                        zchVar4.w("RunningPosture");
                        f47Var = zchVar4;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 927502001:
                    if (stringExtra.equals("climb_floors")) {
                        k7n k7nVar9 = new k7n();
                        k7nVar9.y(Integer.valueOf(R$string.sports_climb_floors_instruction));
                        k7nVar9.w(new Integer[]{Integer.valueOf(R$string.sports_climb_floors_instruction_content), Integer.valueOf(R$string.sports_climb_floors_instruction_sub_title1), Integer.valueOf(R$string.sports_climb_floors_instruction_content1), Integer.valueOf(R$string.sports_climb_floors_instruction_sub_title2), Integer.valueOf(R$string.sports_climb_floors_instruction_content2)});
                        k7nVar9.x(new Function1() { // from class: com.oplus.aiunit.vision.tig
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(RecordDetailsInstructionActivity.za(((Integer) obj).intValue()));
                            }
                        });
                        f47Var = k7nVar9;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 1344953971:
                    if (stringExtra.equals("step_rate")) {
                        k7n k7nVar10 = new k7n();
                        k7nVar10.y(Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_title));
                        k7nVar10.w(new Integer[]{Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_sub_title1), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content1), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_sub_title2), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content2), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_sub_title3), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content3), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content31), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content32), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content33), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_sub_title4), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content41), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content42), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content43), Integer.valueOf(R$string.sports_record_detail_instruction_step_rate_content44)});
                        k7nVar10.x(new Function1() { // from class: com.oplus.aiunit.vision.qig
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(RecordDetailsInstructionActivity.Ca(((Integer) obj).intValue()));
                            }
                        });
                        f47Var = k7nVar10;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 1400634961:
                    if (stringExtra.equals("running_posture_vertical_amplitude")) {
                        zch zchVar5 = new zch();
                        zchVar5.w("RunningPostureVerticalAmplitude");
                        f47Var = zchVar5;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 1601106077:
                    if (stringExtra.equals("running_posture_vertical_amplitude_ratio")) {
                        zch zchVar6 = new zch();
                        zchVar6.w("RunningPostureVerticalAmplitudeRatio");
                        f47Var = zchVar6;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
                case 1930449209:
                    if (stringExtra.equals("heart_rate")) {
                        q79 q79Var = new q79();
                        q79Var.y0(this.mSportMode);
                        Intent intent = getIntent();
                        q79Var.z0(intent != null ? intent.getIntExtra("interval_hr_version", 0) : 0);
                        Intent intent2 = getIntent();
                        q79Var.x0(intent2 != null ? intent2.getIntExtra("heart_rate_fat_mode", 0) : 0);
                        f47Var = q79Var;
                        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1299803912, true, new Function2() { // from class: com.oplus.aiunit.vision.vig
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecordDetailsInstructionActivity.Ba(f47Var, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }), 1, null);
                        return;
                    }
                    break;
            }
        }
        heh.b().e("INSTRUCTION_VIEW", new b());
    }
}
