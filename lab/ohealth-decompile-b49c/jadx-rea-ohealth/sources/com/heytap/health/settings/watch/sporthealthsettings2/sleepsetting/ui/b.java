package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b;
import com.heytap.health.settings.watch.widget.OplusNearTimePicker;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pcj;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class b {

    public interface a {
        void a(int i, int i2);
    }

    public static /* synthetic */ void a(OplusNearTimePicker oplusNearTimePicker, COUITimeLimitPicker cOUITimeLimitPicker, int i, int i2) {
        int iE = pcj.e((i << 8) | (i2 * 15));
        if (iE == 0) {
            oplusNearTimePicker.q(2, 3);
        } else if (iE == 22) {
            oplusNearTimePicker.q(0, 0);
        } else {
            oplusNearTimePicker.q(0, 3);
        }
    }

    public static /* synthetic */ void e(Activity activity, DialogInterface dialogInterface, int i) throws SecurityException {
        dialogInterface.dismiss();
        NotificationListenerUtil.f(activity, null, null);
    }

    public static String h(int i) {
        int i2;
        Context contextA = jf8.a();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 <= 6; i3++) {
            if (((i >> i3) & 1) == 1) {
                switch (i3) {
                    case 0:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_monday_desc));
                        break;
                    case 1:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_tuesday_desc));
                        break;
                    case 2:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_wednesday_desc));
                        break;
                    case 3:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_thursday_desc));
                        break;
                    case 4:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_friday_desc));
                        break;
                    case 5:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_saturday_desc));
                        break;
                    case 6:
                        arrayList.add(contextA.getResources().getString(R$string.settings_sleep_user_all_habit_sunday_desc));
                        break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        switch (arrayList.size()) {
            case 1:
                i2 = R$string.settings_sleep_user_all_habit_day1;
                break;
            case 2:
                i2 = R$string.settings_sleep_user_all_habit_day2;
                break;
            case 3:
                i2 = R$string.settings_sleep_user_all_habit_day3;
                break;
            case 4:
                i2 = R$string.settings_sleep_user_all_habit_day4;
                break;
            case 5:
                i2 = R$string.settings_sleep_user_all_habit_day5;
                break;
            case 6:
                i2 = R$string.settings_sleep_user_all_habit_day6;
                break;
            case 7:
                i2 = R$string.settings_sleep_user_all_habit_day7;
                break;
            default:
                return "";
        }
        String str = String.format(contextA.getString(i2), arrayList.toArray());
        f2b.o("Sleep-Setting", "result: " + str);
        return str;
    }

    public static void i(final Context context, int i) {
        new AlertDismissDialog.Builder(context).setTitle(context.getResources().getString(R$string.settings_sleep_banner_notification_dialog_title)).setMessage(context.getResources().getString(i)).setPositiveButton(context.getResources().getString(R$string.settings_sleep_notification_dialog_open), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.icj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                twc.c(context, "SleepSettingChannelId");
            }
        }).setNegativeButton(context.getResources().getString(R$string.settings_sleep_banner_notification_dialog_cancel), null).setCancelable(false).create().show();
    }

    public static void j(final Context context, int i) {
        new AlertDismissDialog.Builder(context).setTitle(context.getResources().getString(R$string.settings_sleep_notification_dialog_title)).setMessage(context.getResources().getString(i)).setPositiveButton(context.getResources().getString(R$string.settings_sleep_notification_dialog_open), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jcj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                twc.d(context);
            }
        }).setNegativeButton(context.getResources().getString(R$string.settings_sleep_notification_dialog_cancel), null).setCancelable(false).create().show();
    }

    public static void k(final Activity activity) {
        new AlertDismissDialog.Builder(activity).setTitle(R$string.settings_sound_notification_title).setMessage(R$string.settings_sound_notification_content).setPositiveButton(com.heytap.health.watch.notification.R$string.settings_notification_guide_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gcj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws SecurityException {
                com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.e(activity, dialogInterface, i);
            }
        }).setNegativeButton(R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.hcj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false).create().show();
    }

    public static void l(Context context, int i, final a aVar) throws Resources.NotFoundException {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.settings_sleep_time_picker1, (ViewGroup) null);
        cOUIAlertDialogBuilder.setView(viewInflate);
        cOUIAlertDialogBuilder.setCancelable(false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.sleep_duration_tv);
        textView.setText(context.getString(R$string.settings_sleep_goal_panel_desc));
        textView.setVisibility(0);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(R$id.normal_bottom_sheet_toolbar);
        cOUIToolbar.setTitle(context.getString(R$string.settings_sleep_goal_panel_title));
        cOUIToolbar.setNavigationIcon((Drawable) null);
        cOUIToolbar.setIsTitleCenterStyle(true);
        final OplusNearTimePicker oplusNearTimePicker = (OplusNearTimePicker) viewInflate.findViewById(R$id.sleep_time_picker);
        oplusNearTimePicker.setTextVisibility(false);
        oplusNearTimePicker.setIs24HourView(Boolean.TRUE);
        oplusNearTimePicker.p(pcj.e(0), pcj.e(5632));
        oplusNearTimePicker.q(0, 3);
        oplusNearTimePicker.setMinuteFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.kcj
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return String.valueOf(i2 * 15);
            }
        });
        oplusNearTimePicker.setOnTimeChangedListener(new COUITimeLimitPicker.i() { // from class: com.oplus.aiunit.vision.lcj
            @Override // com.coui.appcompat.picker.COUITimeLimitPicker.i
            public final void a(COUITimeLimitPicker cOUITimeLimitPicker, int i2, int i3) {
                com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.a(oplusNearTimePicker, cOUITimeLimitPicker, i2, i3);
            }
        });
        if (i == 0) {
            i = 2048;
        }
        oplusNearTimePicker.setCurrentHour(Integer.valueOf(pcj.e(i)));
        oplusNearTimePicker.setCurrentMinute(Integer.valueOf(pcj.g(i) / 15));
        cOUIAlertDialogBuilder.setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mcj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                b.a aVar2 = aVar;
                OplusNearTimePicker oplusNearTimePicker2 = oplusNearTimePicker;
                aVar2.a(oplusNearTimePicker2.getCurrentHour().intValue(), oplusNearTimePicker2.getCurrentMinute().intValue() * 15);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, null);
        cOUIAlertDialogBuilder.show();
    }
}
