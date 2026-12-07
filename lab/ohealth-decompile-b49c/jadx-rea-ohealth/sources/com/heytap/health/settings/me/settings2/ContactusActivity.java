package com.heytap.health.settings.me.settings2;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.FileProvider;
import androidx.core.net.MailTo;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.setting.NetWorkOfficeWebViewActivity;
import com.heytap.health.settings.me.settings2.ContactusActivity;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1q;
import com.oplus.aiunit.vision.v2b;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/settings/contact")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/settings/me/settings2/ContactusActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "sa", "()Ljava/lang/String;", "", "Ba", "()Z", "ya", "wa", "Ca", "ua", "xa", "ra", "dateTimeString", "va", "(Ljava/lang/String;)Z", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactusActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactusActivity.kt\ncom/heytap/health/settings/me/settings2/ContactusActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,298:1\n13472#2,2:299\n*S KotlinDebug\n*F\n+ 1 ContactusActivity.kt\ncom/heytap/health/settings/me/settings2/ContactusActivity\n*L\n218#1:299,2\n*E\n"})
/* loaded from: classes11.dex */
public final class ContactusActivity extends BaseActivity {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            try {
                iArr[RegionUtils.AccountRegion.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionUtils.AccountRegion.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionUtils.AccountRegion.US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/settings/me/settings2/ContactusActivity$b", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            Intent intent = new Intent(ContactusActivity.this, (Class<?>) NetWorkOfficeWebViewActivity.class);
            ContactusActivity contactusActivity = ContactusActivity.this;
            intent.putExtra("website", oi.b.d() + "statement/index.html?contentType=1");
            intent.putExtra(DBHealthReviewPlan.TITLE, jf8.a().getString(R$string.settings_privacy_notice));
            contactusActivity.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            ds.setColor(Color.parseColor("#5C9DFF"));
        }
    }

    public static final void Aa(ContactusActivity contactusActivity, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        contactusActivity.wa();
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_contact_us);
        initToolbar(this.mToolbar, true);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.tv_contact_us_top);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(getString(R$string.settings_contact_us_text_top, sa()));
        TextView textView = (TextView) findViewById(R$id.tv_policy_statement);
        String string = getString(R$string.settings_contact_us_policy_statement_v2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = getString(R$string.settings_app_name) + " " + getString(R$string.settings_privacy_statement);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        b bVar = new b();
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null);
        int length = str.length() + iIndexOf$default;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        spannableStringBuilder.setSpan(bVar, iIndexOf$default, length, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.btn_mail_contact_us);
        if (ua()) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m54
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    ContactusActivity.ta(this.i, view);
                }
            });
        } else {
            cOUIButton.setVisibility(8);
        }
        xa();
        if (Ba()) {
            return;
        }
        findViewById(R$id.check_box_container).setVisibility(8);
    }

    public static final void ta(ContactusActivity contactusActivity, View view) throws Resources.NotFoundException {
        if (contactusActivity.ya()) {
            return;
        }
        contactusActivity.wa();
    }

    public static final void za(COUICheckBox cOUICheckBox, ContactusActivity contactusActivity, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        cOUICheckBox.setChecked(true);
        contactusActivity.wa();
    }

    public final boolean Ba() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(getApplicationContext());
        return (accountRegionB == RegionUtils.AccountRegion.RU || accountRegionB == RegionUtils.AccountRegion.EU || accountRegionB == RegionUtils.AccountRegion.US) ? false : true;
    }

    public final String Ca() throws IOException {
        String str = getCacheDir().getPath() + "/log/log.zip";
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ArrayList arrayList = new ArrayList();
        File fileD = v2b.a.d();
        File[] fileArrListFiles = fileD != null ? fileD.listFiles() : null;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                List listSplit$default = StringsKt.split$default((CharSequence) name, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default.size() > 1 && va((String) listSplit$default.get(0))) {
                    f2b.o("ContactusActivity", "zipLog " + file2.getPath() + " " + file2.length());
                    String path = file2.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    arrayList.add(path);
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        u1q.e(arrayList, str);
        f2b.c("ContactusActivity", "zipLog zip cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", length " + new File(str).length() + Consistents.SPLIT_DOS + arrayList.size());
        return str;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_contact_us);
        initToolbar();
        initView();
    }

    public final String ra() throws Resources.NotFoundException {
        TextView textView = (TextView) findViewById(R$id.model);
        TextView textView2 = (TextView) findViewById(R$id.version);
        TextView textView3 = (TextView) findViewById(R$id.phone);
        String string = getResources().getString(R$string.settings_question_type_v1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(R$string.settings_contact_us_text2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getResources().getString(R$string.settings_contact_us_text4_v2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getResources().getString(R$string.settings_contact_us_text5_v1);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = getResources().getString(R$string.settings_contact_us_text6_v1);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string + "\n\n" + string2 + ":\n\n" + string3 + ":\n" + ((Object) textView.getText()) + "\n" + ((Object) textView3.getText()) + "\n\n" + string4 + ":\n" + ((Object) textView2.getText()) + "\n\n" + string5 + ":\n";
    }

    public final String sa() {
        RegionUtils.AccountRegion accountRegionB = nl0.b(getApplicationContext());
        f2b.c("ContactusActivity", "getEmail region = " + accountRegionB);
        int i = accountRegionB == null ? -1 : a.$EnumSwitchMapping$0[accountRegionB.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? "ohealth@heytap.com" : "support_ohealth_us@heytap.com" : "support_ohealth_eu@heytap.com" : "support_ohealth_in@heytap.com";
    }

    public final boolean ua() {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(MailTo.MAILTO_SCHEME));
        intent.addCategory("android.intent.category.DEFAULT");
        Intrinsics.checkNotNullExpressionValue(getPackageManager().queryIntentActivities(intent, 0), "queryIntentActivities(...)");
        return !r3.isEmpty();
    }

    public final boolean va(String dateTimeString) {
        try {
            return LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern("yyyy_MM_dd_HH")).isAfter(LocalDateTime.now().minusHours(24L));
        } catch (Exception unused) {
            return false;
        }
    }

    public final void wa() throws Resources.NotFoundException {
        Uri uriForFile;
        String strRa = ra();
        boolean zIsChecked = ((COUICheckBox) findViewById(R$id.check_box)).isChecked();
        String strSa = sa();
        f2b.c("ContactusActivity", "sendMail " + zIsChecked + ", email: " + strSa);
        String strCa = zIsChecked ? Ca() : "";
        if (strCa == null || strCa.length() == 0) {
            uriForFile = null;
        } else {
            uriForFile = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".log.provider", new File(strCa));
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", strRa);
        intent.putExtra("android.intent.extra.EMAIL", new String[]{strSa});
        intent.putExtra("android.intent.extra.SUBJECT", getString(R$string.settings_email_subject));
        if (uriForFile != null) {
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
        }
        intent.setFlags(1);
        intent.setType("message/rfc822");
        startActivity(intent);
    }

    public final void xa() {
        TextView textView = (TextView) findViewById(R$id.model);
        TextView textView2 = (TextView) findViewById(R$id.phone);
        TextView textView3 = (TextView) findViewById(R$id.version);
        String str = "\t\t" + tg0.d;
        String str2 = "\t\t" + Build.MODEL;
        String str3 = "\t\t" + getString(R$string.settings_unbound_device);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            str3 = "\t\t" + userDeviceInfoH.getModel();
            str = (str + "\n\t\t") + userDeviceInfoH.getFirmwareVersion();
        }
        textView.setText(str3);
        textView3.setText(str);
        textView2.setText(str2);
    }

    public final boolean ya() {
        if (!Ba()) {
            return false;
        }
        final COUICheckBox cOUICheckBox = (COUICheckBox) findViewById(R$id.check_box);
        if (cOUICheckBox.isChecked()) {
            return false;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        cOUIAlertDialogBuilder.setCancelable(false);
        cOUIAlertDialogBuilder.setTitle(R$string.settings_tip_agree_report);
        cOUIAlertDialogBuilder.setPositiveButton(R$string.settings_agree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n54
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                ContactusActivity.za(cOUICheckBox, this, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(R$string.settings_disagree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.o54
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                ContactusActivity.Aa(this.i, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
        return true;
    }
}
