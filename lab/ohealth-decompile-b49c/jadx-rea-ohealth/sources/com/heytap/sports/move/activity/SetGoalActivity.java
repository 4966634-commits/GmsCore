package com.heytap.sports.move.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.map.ui.view.SetGoalView;
import com.heytap.sports.move.moving.MovingActivity;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f0b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.uh6;
import com.oplus.aiunit.vision.uhk;
import com.oplus.aiunit.vision.zde;
import java.util.List;

/* loaded from: classes7.dex */
public class SetGoalActivity extends BaseActivity {
    public MovingGoal i;
    public SetGoalView j;
    public TextView k;
    public TextView l;
    public ActivityResultLauncher<Void> m;

    public class a extends ActivityResultContract<Void, Void> {
        public a() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void parseResult(int i, @Nullable Intent intent) {
            return null;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        public Intent createIntent(@NonNull Context context, Void r2) {
            return new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        }
    }

    public class b implements zde.f {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() throws Resources.NotFoundException {
            if (!this.a || f0b.a(SetGoalActivity.this)) {
                SetGoalActivity.this.va(this.a);
            } else {
                SetGoalActivity setGoalActivity = SetGoalActivity.this;
                setGoalActivity.Da(setGoalActivity);
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    private void Aa() {
        Intent intent = getIntent();
        if (intent != null) {
            this.i = (MovingGoal) intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xa(View view) {
        uh6.b(view);
        Ea(this.i.getSportMode() != 10);
    }

    public final void Ba(int i, int i2) {
        if (i == 1) {
            dxg.h("20104", "4");
            return;
        }
        if (i2 == 0) {
            if (i == 10) {
                dxg.h("20104", "5");
                return;
            } else {
                dxg.h("20104", "2");
                return;
            }
        }
        if (i2 == 1) {
            if (i == 10) {
                dxg.h("20104", "7");
                return;
            } else {
                dxg.h("20104", "3");
                return;
            }
        }
        if (i2 != 2) {
            return;
        }
        if (i == 10) {
            dxg.h("20104", "6");
        } else {
            dxg.h("20104", "1");
        }
    }

    public final void Ca() {
        this.j.saveSportGoal();
        Intent intent = new Intent(this, (Class<?>) MovingActivity.class);
        int sportMode = this.i.getSportMode();
        if (sportMode == 1) {
            this.i.setGoalType(1);
            this.i.setDoubleValue(this.j.getDoubleValue());
        } else if (sportMode == 2 || sportMode == 10) {
            this.i.setGoalType(this.j.getTypeIndex());
            if (this.i.getGoalType() == 2) {
                this.i.setLongValue(this.j.getLongValue());
            } else {
                this.i.setDoubleValue(this.j.getDoubleValue());
            }
        }
        Ba(this.i.getSportMode(), this.i.getGoalType());
        intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", this.i);
        startActivity(intent);
        finish();
    }

    public final void Da(Context context) throws Resources.NotFoundException {
        new COUIAlertDialogBuilder(context).setTitle(R$string.sports_dialog_title_enable_locate).setMessage(R$string.sports_dialog_message_need_locate).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s5i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t5i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.za(dialogInterface, i);
            }
        }).show();
    }

    public final void Ea(boolean z) {
        List<String> listG = rfa.a().g(this.i.getSportMode());
        if (listG.isEmpty()) {
            va(false);
        } else {
            new uhk().a(this, this.k, listG, new b(z));
        }
    }

    public final void Fa(int i) {
        if (i == 0) {
            if (fwk.L()) {
                this.k.setText(R$string.sports_set_goal_des_mileage_mile);
                return;
            } else {
                this.k.setText(R$string.sports_set_goal_des_mileage);
                return;
            }
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            this.k.setText(R$string.sports_set_goal_des_duration);
        } else if (fwk.K()) {
            this.k.setText(R$string.sports_set_goal_des_kj);
        } else {
            this.k.setText(R$string.sports_set_goal_des_calorie);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.sports_activity_set_goal);
        Aa();
        this.k = (TextView) findViewById(R$id.tv_set_goal_des);
        this.l = (TextView) findViewById(R$id.tv_goal);
        SetGoalView setGoalView = (SetGoalView) findViewById(R$id.sv);
        this.j = setGoalView;
        setGoalView.initBasicDataInfo(this.i.getSportMode());
        if (this.i.getSportMode() != 1) {
            Fa(this.j.getTypeIndex());
        } else if (fwk.K()) {
            this.k.setText(R$string.sports_set_goal_des_kj_walk);
        } else {
            this.k.setText(R$string.sports_set_goal_des_calorie_walk);
        }
        this.j.setOnGoalChangeListener(new SetGoalView.d() { // from class: com.oplus.aiunit.vision.p5i
            @Override // com.heytap.sports.map.ui.view.SetGoalView.d
            public final void a(int i, String str) {
                this.a.wa(i, str);
            }
        });
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.btn_start_moving);
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q5i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.xa(view);
            }
        });
        if (this.i.getSportMode() == 10 || this.i.getSportMode() == 2) {
            cOUIButton.setText(R$string.sports_start_running);
        } else if (this.i.getSportMode() == 1) {
            cOUIButton.setText(R$string.sports_start_walking);
        }
        this.mToolbar.setTitle(getResources().getString(R$string.sports_set_goal));
        initToolbar(this.mToolbar, true);
        this.m = registerForActivityResult(new a(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.r5i
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.a.ya((Void) obj);
            }
        });
    }

    public final void va(boolean z) {
        if (z) {
            this.i.setLocateError(23);
        }
        Ca();
    }

    public final /* synthetic */ void wa(int i, String str) {
        if (this.i.getSportMode() != 1) {
            Fa(i);
        }
        this.l.setText(str);
    }

    public final /* synthetic */ void ya(Void r1) {
        if (isDestroyed()) {
            f2b.o("SetGoalActivity", "ACTION_LOCATION_SOURCE_SETTINGS Activity isDestroyed");
        } else if (f0b.a(this)) {
            va(true);
        }
    }

    public final /* synthetic */ void za(DialogInterface dialogInterface, int i) {
        this.m.launch(null);
        dialogInterface.dismiss();
    }
}
